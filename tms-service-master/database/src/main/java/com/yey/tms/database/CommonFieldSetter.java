package com.yey.tms.database;

import com.mybatisflex.annotation.InsertListener;
import com.mybatisflex.annotation.UpdateListener;

import java.time.LocalDateTime;

/**
 * @author yey
 * @since 2026-03-19
 */
public class CommonFieldSetter implements InsertListener, UpdateListener {
    @Override
    public void onInsert(Object o) {
        if (o instanceof BaseModel baseModel) {
            LocalDateTime now = LocalDateTime.now();
            String username = username();
            baseModel.setCreateTime(now);
            baseModel.setCreateUser(username);
            baseModel.setModifyTime(now);
            baseModel.setModifyUser(username);
        }
    }

    private static String username() {
        // todo 瀹屽杽鐢ㄦ埛淇℃伅鑾峰彇
        return "admin";
    }

    @Override
    public void onUpdate(Object o) {
        if (o instanceof BaseModel baseModel) {
            LocalDateTime now = LocalDateTime.now();
            String username = username();
            baseModel.setModifyTime(now);
            baseModel.setModifyUser(username);
        }
    }
}

