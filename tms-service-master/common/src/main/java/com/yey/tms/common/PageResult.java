package com.yey.tms.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author yey
 * @since 2026-05-14
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private List<T> list;
    private long total;
    private long pageSize;
    private long pageNumber;

    public static <T> PageResult<T> of(List<T> list, long total, long pageSize, long pageNumber) {
        return new PageResult<>(list, total, pageSize, pageNumber);
    }
}