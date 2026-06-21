package com.yey.tms.order.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yey.tms.common.PageResult;
import com.yey.tms.order.entity.Order;
import com.yey.tms.order.entity.OrderItem;
import com.yey.tms.order.mapper.OrderItemMapper;
import com.yey.tms.order.mapper.OrderMapper;
import com.yey.tms.order.pojo.dto.DriverWaybillActionDTO;
import com.yey.tms.order.pojo.dto.DriverWaybillQueryDTO;
import com.yey.tms.order.pojo.dto.DriverWaybillReceiveDTO;
import com.yey.tms.order.pojo.dto.MaterialPageDTO;
import com.yey.tms.order.pojo.dto.OrderDetailDTO;
import com.yey.tms.order.pojo.dto.OrderItemSyncDTO;
import com.yey.tms.order.pojo.dto.OrderPageDTO;
import com.yey.tms.order.pojo.dto.OrderSyncDTO;
import com.yey.tms.order.pojo.vo.DriverWaybillVO;
import com.yey.tms.order.pojo.vo.MaterialVO;
import com.yey.tms.order.pojo.vo.OrderDetailVO;
import com.yey.tms.order.pojo.vo.OrderItemVO;
import com.yey.tms.order.pojo.vo.OrderVO;
import com.yey.tms.order.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import static com.yey.tms.order.entity.table.OrderItemTableDef.ORDER_ITEM;
import static com.yey.tms.order.entity.table.OrderTableDef.ORDER;

/**
 * @author yey
 * @since 2026-04-02
 */
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
    private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final OrderItemMapper orderItemMapper;
    private final Map<String, List<DriverWaybillVO>> driverWaybills = new ConcurrentHashMap<>();
    private final AtomicLong waybillIds = new AtomicLong(System.currentTimeMillis());

    public OrderServiceImpl(OrderItemMapper orderItemMapper) {
        this.orderItemMapper = orderItemMapper;
    }

    @Override
    @Transactional
    public void sync(OrderSyncDTO dto) {
        if (!StringUtils.hasText(dto.getOrderCode())) {
            throw new IllegalArgumentException("订单号不能为空");
        }
        String orderCode = dto.getOrderCode().trim();
        Order existing = getOne(QueryWrapper.create().where(ORDER.ORDER_CODE.eq(orderCode)));
        Order order = Order.builder()
                .erpId(trimToNull(dto.getErpId()))
                .orderCode(orderCode)
                .customer(trimToNull(dto.getCustomer()))
                .orderDate(parseDate(dto.getOrderDate(), "订单日期"))
                .orderStatus(trimToNull(dto.getOrderStatus()))
                .carrierCompany(trimToNull(dto.getCarrierCompany()))
                .deliveryDate(parseDate(dto.getDeliveryDate(), "发货日期"))
                .warehouseCode(trimToNull(dto.getWarehouseCode()))
                .deliveryProvince(trimToNull(dto.getDeliveryProvince()))
                .deliveryCity(trimToNull(dto.getDeliveryCity()))
                .deliveryDistrict(trimToNull(dto.getDeliveryDistrict()))
                .deliveryAddress(trimToNull(dto.getDeliveryAddress()))
                .deliveryTel(trimToNull(dto.getDeliveryTel()))
                .quantity(dto.getQuantity())
                .build();
        if (existing == null) {
            save(order);
        } else {
            order.setId(existing.getId());
            updateById(order);
        }
        orderItemMapper.deleteByQuery(QueryWrapper.create().where(ORDER_ITEM.ORDER_CODE.eq(orderCode)));
        List<OrderItem> items = buildItems(dto, orderCode);
        if (!items.isEmpty()) {
            orderItemMapper.insertBatch(items);
        }
    }

    @Override
    public PageResult<Order> page(OrderPageDTO dto) {
        List<Order> filtered = list().stream()
                .filter(order -> contains(order.getOrderCode(), dto.getOrderCode()))
                .filter(order -> contains(order.getCustomer(), dto.getCustomer()))
                .filter(order -> contains(order.getOrderStatus(), dto.getOrderStatus()))
                .filter(order -> keyword(order, dto.getKeyword()))
                .sorted(Comparator.comparing(Order::getCreateTime, Comparator.nullsLast(Comparator.reverseOrder())))
                .toList();
        return page(filtered, dto.safePageNumber(), dto.safePageSize());
    }

    @Override
    public Map<String, Object> detail(OrderDetailDTO dto) {
        if (!StringUtils.hasText(dto.getOrderCode())) {
            throw new IllegalArgumentException("订单号不能为空");
        }
        Order order = getOne(QueryWrapper.create().where(ORDER.ORDER_CODE.eq(dto.getOrderCode().trim())));
        if (order == null) {
            throw new IllegalArgumentException("订单不存在");
        }
        List<OrderItem> items = orderItemMapper.selectListByQuery(QueryWrapper.create().where(ORDER_ITEM.ORDER_CODE.eq(order.getOrderCode())));
        return Map.of("order", order, "items", items, "logistics", List.of());
    }

    @Override
    public PageResult<MaterialVO> materialPage(MaterialPageDTO dto) {
        Map<String, List<OrderItem>> grouped = orderItemMapper.selectAll().stream()
                .filter(item -> StringUtils.hasText(item.getMaterialCode()))
                .collect(Collectors.groupingBy(OrderItem::getMaterialCode, LinkedHashMap::new, Collectors.toList()));
        List<MaterialVO> materials = new ArrayList<>();
        int index = 1;
        for (Map.Entry<String, List<OrderItem>> entry : grouped.entrySet()) {
            List<OrderItem> items = entry.getValue();
            OrderItem first = items.get(0);
            MaterialVO vo = new MaterialVO();
            vo.setId(index++);
            vo.setMaterialCode(entry.getKey());
            vo.setMaterialName(first.getMaterialName());
            vo.setManufacturer(first.getManufacturer());
            vo.setUnit(first.getUnit());
            vo.setTotalQuantity(items.stream().map(OrderItem::getQuantity).filter(v -> v != null).mapToInt(Integer::intValue).sum());
            List<BigDecimal> prices = items.stream().map(OrderItem::getUnitPrice).filter(v -> v != null).toList();
            vo.setAvgUnitPrice(prices.isEmpty() ? BigDecimal.ZERO : prices.stream().reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(prices.size()), 2, RoundingMode.HALF_UP));
            vo.setOrderCount((int) items.stream().map(OrderItem::getOrderCode).filter(StringUtils::hasText).distinct().count());
            vo.setUpdateTime(items.stream().map(OrderItem::getModifyTime).filter(v -> v != null).max(LocalDateTime::compareTo).orElse(first.getCreateTime()));
            materials.add(vo);
        }
        List<MaterialVO> filtered = materials.stream()
                .filter(material -> contains(material.getMaterialCode(), dto.getMaterialCode()))
                .filter(material -> contains(material.getMaterialName(), dto.getMaterialName()))
                .filter(material -> contains(material.getManufacturer(), dto.getManufacturer()))
                .filter(material -> !StringUtils.hasText(dto.getKeyword())
                        || contains(material.getMaterialCode(), dto.getKeyword())
                        || contains(material.getMaterialName(), dto.getKeyword())
                        || contains(material.getManufacturer(), dto.getKeyword()))
                .toList();
        return page(filtered, dto.safePageNumber(), dto.safePageSize());
    }

    @Override
    public PageResult<DriverWaybillVO> driverWaybillPage(DriverWaybillQueryDTO dto) {
        if (!StringUtils.hasText(dto.getDriverUsername())) {
            throw new IllegalArgumentException("司机账号不能为空");
        }
        List<DriverWaybillVO> list = driverWaybills.getOrDefault(dto.getDriverUsername(), List.of());
        return page(list, dto.safePageNumber(), dto.safePageSize());
    }

    @Override
    public Map<String, Object> receiveDriverOrder(DriverWaybillReceiveDTO dto) {
        if (!StringUtils.hasText(dto.getDriverUsername())) {
            throw new IllegalArgumentException("司机账号不能为空");
        }
        List<String> orderCodes = parseOrderCodes(dto.getOrderCode());
        if (orderCodes.isEmpty()) {
            throw new IllegalArgumentException("订单号不能为空");
        }
        validateProof(dto.getProvince(), dto.getCity(), dto.getDistrict(), dto.getAddress(), dto.getImages());
        List<DriverWaybillVO> list = driverWaybills.computeIfAbsent(dto.getDriverUsername(), key -> new ArrayList<>());
        List<DriverWaybillVO> success = new ArrayList<>();
        List<String> failed = new ArrayList<>();
        for (String code : orderCodes) {
            Order order = getOne(QueryWrapper.create().where(ORDER.ORDER_CODE.eq(code)));
            boolean duplicate = list.stream().anyMatch(item -> code.equals(item.getOrderCode()));
            if (order == null || duplicate) {
                failed.add(code);
                continue;
            }
            DriverWaybillVO vo = new DriverWaybillVO();
            vo.setId(waybillIds.incrementAndGet());
            vo.setOrderCode(order.getOrderCode());
            vo.setCustomer(order.getCustomer());
            vo.setDeliveryCity(order.getDeliveryCity());
            vo.setDeliveryAddress(join(order.getDeliveryDistrict(), order.getDeliveryAddress()));
            vo.setStatus("在途");
            vo.setReceiveTime(now());
            applyProof(vo, "接收", dto.getProvince(), dto.getCity(), dto.getDistrict(), dto.getAddress(), dto.getLongitude(), dto.getLatitude(), dto.getRemark(), dto.getImages());
            list.add(0, vo);
            success.add(vo);
        }
        if (success.isEmpty()) {
            throw new IllegalArgumentException("接收失败，请检查订单号和提交信息");
        }
        return Map.of("successCount", success.size(), "failedOrderCodes", failed, "list", success);
    }

    @Override
    public Map<String, Object> submitDriverAction(DriverWaybillActionDTO dto) {
        if (!StringUtils.hasText(dto.getDriverUsername())) {
            throw new IllegalArgumentException("司机账号不能为空");
        }
        if (CollectionUtils.isEmpty(dto.getOrderCodes())) {
            throw new IllegalArgumentException("请先选择订单");
        }
        String actionLabel = actionLabel(dto.getActionKey());
        String status = actionStatus(dto.getActionKey());
        validateProof(dto.getProvince(), dto.getCity(), dto.getDistrict(), dto.getAddress(), dto.getImages());
        List<DriverWaybillVO> list = driverWaybills.getOrDefault(dto.getDriverUsername(), List.of());
        Set<String> targetCodes = dto.getOrderCodes().stream().filter(StringUtils::hasText).collect(Collectors.toSet());
        List<String> missing = targetCodes.stream()
                .filter(code -> list.stream().noneMatch(item -> code.equals(item.getOrderCode())))
                .toList();
        if (!missing.isEmpty()) {
            throw new IllegalArgumentException("以下订单不存在：" + String.join("、", missing));
        }
        list.stream().filter(item -> targetCodes.contains(item.getOrderCode())).forEach(item -> {
            item.setStatus(status);
            applyProof(item, actionLabel, dto.getProvince(), dto.getCity(), dto.getDistrict(), dto.getAddress(), dto.getLongitude(), dto.getLatitude(), dto.getRemark(), dto.getImages());
        });
        return Map.of("count", targetCodes.size());
    }

    @Override
    public PageResult<OrderVO> queryPage(OrderPageDTO query) {
        QueryWrapper qw = QueryWrapper.create();
        if (StringUtils.hasText(query.getOrderCode())) {
            qw.and(ORDER.ORDER_CODE.like(query.getOrderCode()));
        }
        if (StringUtils.hasText(query.getCustomer())) {
            qw.and(ORDER.CUSTOMER.like(query.getCustomer()));
        }
        if (StringUtils.hasText(query.getOrderStatus())) {
            qw.and(ORDER.ORDER_STATUS.like(query.getOrderStatus()));
        }
        if (StringUtils.hasText(query.getKeyword())) {
            qw.and(wrapper -> wrapper
                    .where(ORDER.ORDER_CODE.like(query.getKeyword()))
                    .or(ORDER.CUSTOMER.like(query.getKeyword()))
                    .or(ORDER.ORDER_STATUS.like(query.getKeyword())));
        }
        qw.orderBy(ORDER.CREATE_TIME.desc());
        com.mybatisflex.core.paginate.Page<Order> page = getMapper().paginate(query.safePageNumber(), query.safePageSize(), qw);
        List<OrderVO> records = page.getRecords().stream().map(this::toOrderVO).toList();
        return PageResult.of(records, (int) page.getTotalRow(), query.safePageSize(), query.safePageNumber());
    }

    @Override
    public OrderDetailVO getDetail(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("订单ID不能为空");
        }
        Order order = getById(id);
        if (order == null) {
            throw new IllegalArgumentException("订单不存在");
        }
        List<OrderItem> items = orderItemMapper.selectListByQuery(
                QueryWrapper.create().where(ORDER_ITEM.ORDER_CODE.eq(order.getOrderCode())));
        return toOrderDetailVO(order, items);
    }

    private OrderVO toOrderVO(Order order) {
        OrderVO vo = new OrderVO();
        vo.setId(order.getId());
        vo.setOrderCode(order.getOrderCode());
        vo.setCustomer(order.getCustomer());
        vo.setOrderStatus(order.getOrderStatus());
        vo.setDeliveryCity(order.getDeliveryCity());
        vo.setDeliveryAddress(order.getDeliveryAddress());
        vo.setQuantity(order.getQuantity());
        vo.setCreateTime(order.getCreateTime());
        return vo;
    }

    private OrderDetailVO toOrderDetailVO(Order order, List<OrderItem> items) {
        OrderDetailVO vo = new OrderDetailVO();
        vo.setId(order.getId());
        vo.setOrderCode(order.getOrderCode());
        vo.setCustomer(order.getCustomer());
        vo.setOrderDate(order.getOrderDate());
        vo.setOrderStatus(order.getOrderStatus());
        vo.setCarrierCompany(order.getCarrierCompany());
        vo.setDeliveryDate(order.getDeliveryDate());
        vo.setWarehouseCode(order.getWarehouseCode());
        vo.setDeliveryProvince(order.getDeliveryProvince());
        vo.setDeliveryCity(order.getDeliveryCity());
        vo.setDeliveryDistrict(order.getDeliveryDistrict());
        vo.setDeliveryAddress(order.getDeliveryAddress());
        vo.setDeliveryTel(order.getDeliveryTel());
        vo.setQuantity(order.getQuantity());
        vo.setCreateTime(order.getCreateTime());
        vo.setItems(items.stream().map(this::toOrderItemVO).toList());
        return vo;
    }

    private OrderItemVO toOrderItemVO(OrderItem item) {
        OrderItemVO vo = new OrderItemVO();
        vo.setId(item.getId());
        vo.setMaterialCode(item.getMaterialCode());
        vo.setMaterialName(item.getMaterialName());
        vo.setQuantity(item.getQuantity());
        vo.setUnit(item.getUnit());
        vo.setUnitPrice(item.getUnitPrice());
        return vo;
    }

    private List<OrderItem> buildItems(OrderSyncDTO dto, String orderCode) {
        if (dto.getItems() == null) {
            return List.of();
        }
        List<OrderItem> items = new ArrayList<>();
        for (OrderItemSyncDTO itemDto : dto.getItems()) {
            String itemOrderCode = StringUtils.hasText(itemDto.getOrderCode()) ? itemDto.getOrderCode().trim() : orderCode;
            if (!orderCode.equals(itemOrderCode)) {
                throw new IllegalArgumentException("明细中的订单编码必须与主订单一致");
            }
            if (!StringUtils.hasText(itemDto.getMaterialCode())) {
                throw new IllegalArgumentException("物料编码不能为空");
            }
            items.add(OrderItem.builder()
                    .erpId(trimToNull(itemDto.getErpId()))
                    .orderCode(itemOrderCode)
                    .materialCode(itemDto.getMaterialCode().trim())
                    .materialName(trimToNull(itemDto.getMaterialName()))
                    .quantity(itemDto.getQuantity())
                    .unit(trimToNull(itemDto.getUnit()))
                    .unitPrice(itemDto.getUnitPrice())
                    .manufacturer(trimToNull(itemDto.getManufacturer()))
                    .build());
        }
        return items;
    }

    private void validateProof(String province, String city, String district, String address, List<Integer> images) {
        if (!StringUtils.hasText(province) || !StringUtils.hasText(city) || !StringUtils.hasText(district)) {
            throw new IllegalArgumentException("请选择省市区");
        }
        if (!StringUtils.hasText(address)) {
            throw new IllegalArgumentException("请填写详细地址");
        }
        if (images == null || images.isEmpty()) {
            throw new IllegalArgumentException("请上传图片");
        }
    }

    private void applyProof(DriverWaybillVO vo, String actionType, String province, String city, String district, String address, String longitude, String latitude, String remark, List<Integer> images) {
        vo.setLatestActionType(actionType);
        vo.setLatestActionTime(now());
        vo.setCurrentLocationText(join(province, city, district, address));
        vo.setLongitude(defaultString(longitude));
        vo.setLatitude(defaultString(latitude));
        vo.setRemark(defaultString(remark));
        vo.setImages(new ArrayList<>(images));
        vo.setImageCount(images.size());
    }

    private List<String> parseOrderCodes(String value) {
        if (!StringUtils.hasText(value)) {
            return List.of();
        }
        return List.of(value.split("[\\s,，]+"))
                .stream()
                .map(String::trim)
                .filter(StringUtils::hasText)
                .toList();
    }

    private String actionLabel(String actionKey) {
        return switch (defaultString(actionKey)) {
            case "arrived" -> "到达";
            case "completed" -> "完成";
            case "abnormal" -> "异常完成";
            default -> throw new IllegalArgumentException("不支持的操作类型");
        };
    }

    private String actionStatus(String actionKey) {
        return switch (defaultString(actionKey)) {
            case "arrived" -> "到达";
            case "completed" -> "完成";
            case "abnormal" -> "异常完成";
            default -> throw new IllegalArgumentException("不支持的操作类型");
        };
    }

    private boolean keyword(Order order, String keyword) {
        return !StringUtils.hasText(keyword)
                || contains(order.getOrderCode(), keyword)
                || contains(order.getCustomer(), keyword)
                || contains(order.getOrderStatus(), keyword);
    }

    private boolean contains(String source, String keyword) {
        return !StringUtils.hasText(keyword) || (source != null && source.contains(keyword));
    }

    private <T> PageResult<T> page(List<T> list, int pageNumber, int pageSize) {
        int from = Math.min((pageNumber - 1) * pageSize, list.size());
        int to = Math.min(from + pageSize, list.size());
        return PageResult.of(list.subList(from, to), list.size(), pageSize, pageNumber);
    }

    private LocalDate parseDate(String value, String fieldName) {
        if (!StringUtils.hasText(value)) {
            return null;
        }
        try {
            return LocalDate.parse(value.trim());
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException(fieldName + "格式必须为yyyy-MM-dd", ex);
        }
    }

    private String trimToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }

    private String defaultString(String value) {
        return value == null ? "" : value;
    }

    private String now() {
        return LocalDateTime.now().format(DATE_TIME);
    }

    private String join(String... values) {
        return String.join("", java.util.Arrays.stream(values).filter(StringUtils::hasText).toList());
    }
}