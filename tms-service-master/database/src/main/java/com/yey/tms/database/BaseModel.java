package com.yey.tms.database;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author yey
 * @since 2026-03-19
 */
@Data
public class BaseModel {
    /**
     * 涓婚敭ID
     */
    @Id(keyType = KeyType.Auto)
    private Integer id;
    /**
     * 鍒涘缓鏃堕棿
     */
    private LocalDateTime createTime;
    /**
     * 鍒涘缓浜?     */
    private String createUser;
    /**
     * 淇敼鏃堕棿
     */
    private LocalDateTime modifyTime;
    /**
     * 淇敼浜?     */
    private String modifyUser;
    /**
     * 閫昏緫鍒犻櫎鏍囪锛?锛氭湭鍒犻櫎锛?锛氬凡鍒犻櫎锛?     */
    @Column(isLogicDelete = true)
    private Boolean isDelete;
}

