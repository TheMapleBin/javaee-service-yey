package com.yey.tms.system.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.system.entity.Site;
import com.yey.tms.system.mapper.SiteMapper;
import com.yey.tms.system.pojo.dto.SiteDTO;
import com.yey.tms.system.pojo.dto.SitePageDTO;
import com.yey.tms.system.service.SiteService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
@Service
public class SiteServiceImpl extends ServiceImpl<SiteMapper, Site> implements SiteService {
    @Override
    public PageResult<Site> page(SitePageDTO dto) {
        List<Site> filtered = list().stream()
                .filter(site -> contains(site.getSiteCode(), dto.getSiteCode()))
                .filter(site -> contains(site.getSiteName(), dto.getSiteName()))
                .filter(site -> keyword(site, dto.getKeyword()))
                .toList();
        return page(filtered, dto.safePageNumber(), dto.safePageSize());
    }

    @Override
    public Integer add(SiteDTO dto) {
        Site site = new Site();
        copy(dto, site);
        save(site);
        return site.getId();
    }

    @Override
    public void update(SiteDTO dto) {
        if (dto.getId() == null) {
            throw new IllegalArgumentException("站点ID不能为空");
        }
        Site site = getById(dto.getId());
        if (site == null) {
            throw new IllegalArgumentException("站点不存在");
        }
        copy(dto, site);
        updateById(site);
    }

    @Override
    public void delete(IdsRequest request) {
        List<Integer> ids = request.normalizedIds();
        if (CollectionUtils.isEmpty(ids)) {
            throw new IllegalArgumentException("请选择要删除的站点");
        }
        ids.forEach(this::removeById);
    }

    private void copy(SiteDTO dto, Site site) {
        site.setSiteCode(trimToNull(dto.getSiteCode()));
        site.setSiteName(trimToNull(dto.getSiteName()));
        site.setLongitude(dto.getLongitude());
        site.setLatitude(dto.getLatitude());
        site.setProvince(trimToNull(dto.getProvince()));
        site.setCity(trimToNull(dto.getCity()));
        site.setDistrict(trimToNull(dto.getDistrict()));
        site.setAddress(trimToNull(dto.getAddress()));
    }

    private boolean keyword(Site site, String keyword) {
        return !StringUtils.hasText(keyword)
                || contains(site.getSiteCode(), keyword)
                || contains(site.getSiteName(), keyword)
                || contains(site.getAddress(), keyword);
    }

    private boolean contains(String source, String keyword) {
        return !StringUtils.hasText(keyword) || (source != null && source.contains(keyword));
    }

    private String trimToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }

    private PageResult<Site> page(List<Site> list, int pageNumber, int pageSize) {
        int from = Math.min((pageNumber - 1) * pageSize, list.size());
        int to = Math.min(from + pageSize, list.size());
        return PageResult.of(list.subList(from, to), list.size(), pageSize, pageNumber);
    }
}