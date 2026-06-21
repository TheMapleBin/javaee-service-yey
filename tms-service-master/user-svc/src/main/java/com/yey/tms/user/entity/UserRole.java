package com.yey.tms.user.entity;

import com.mybatisflex.annotation.Table;
import com.yey.tms.database.BaseModel;
import com.yey.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * TMS鐢ㄦ埛瑙掕壊鍏宠仈琛?瀹炰綋绫汇€? *
 * @author yey
 * @since 2026-03-19
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "rel_user_role", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class UserRole extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鐢ㄦ埛ID锛堝叧鑱旂敤鎴疯〃锛?     */
    private Integer userId;

    /**
     * 瑙掕壊ID锛堝叧鑱旇鑹茶〃锛?     */
    private Integer roleId;

}

