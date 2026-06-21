package com.yey.tms.system.service;

import com.mybatisflex.core.service.IService;
import com.yey.tms.common.IdsRequest;
import com.yey.tms.common.PageResult;
import com.yey.tms.system.entity.Site;
import com.yey.tms.system.pojo.dto.SiteDTO;
import com.yey.tms.system.pojo.dto.SitePageDTO;

/**
 * @author yey
 * @since 2026-05-14
 */
public interface SiteService extends IService<Site> {
    PageResult<Site> page(SitePageDTO dto);

    Integer add(SiteDTO dto);

    void update(SiteDTO dto);

    void delete(IdsRequest request);
}