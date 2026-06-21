package com.yey.tms.common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author yey
 * @since 2026-03-05
 */
@Data
public class PageQuery implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260305L;

    private int pageNumber = 1;

    private int pageSize = 10;

    public int safePageNumber() {
        return pageNumber > 0 ? pageNumber : 1;
    }

    public int safePageSize() {
        return pageSize > 0 ? pageSize : 10;
    }
}