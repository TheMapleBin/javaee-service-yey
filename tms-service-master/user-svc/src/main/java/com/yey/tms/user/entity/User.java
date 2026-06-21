package com.yey.tms.user.entity;

import com.mybatisflex.annotation.Table;
import com.yey.tms.database.BaseModel;
import com.yey.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * TMS鐢ㄦ埛琛?瀹炰綋绫汇€? *
 * @author yey
 * @since 2026-03-05
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(value = "base_user", onInsert = CommonFieldSetter.class)
public class User extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鐢ㄦ埛鍚?     */
    private String username;

    /**
     * 瀵嗙爜锛堝搱甯屽€硷級
     */
    private String password;

    /**
     * 鑱旂郴鐢佃瘽
     */
    private String tel;

    /**
     * 閭
     */
    private String email;

}

