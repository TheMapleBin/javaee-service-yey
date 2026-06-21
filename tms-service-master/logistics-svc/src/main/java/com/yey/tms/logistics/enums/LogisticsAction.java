package com.yey.tms.logistics.enums;

/**
 * 物流动作枚举 - 状态机模式
 * 与 tjb 的简单字符串 action 字段不同，yey 使用枚举 + 状态机来控制物流流转的合法性。
 *
 * @author yey
 * @since 2026-05-14
 */
public enum LogisticsAction {
    ACCEPT("接单", 1),
    PICKUP("取货", 2),
    IN_TRANSIT("运输中", 3),
    ARRIVE("到达", 4),
    DELIVER("签收", 5);

    private final String desc;
    private final int step;

    LogisticsAction(String desc, int step) {
        this.desc = desc;
        this.step = step;
    }

    public String getDesc() {
        return desc;
    }

    public int getStep() {
        return step;
    }

    /**
     * 判断是否可以转换到目标状态。
     * 物流动作只能向前或保持，不能回退。
     */
    public boolean canTransitionTo(LogisticsAction target) {
        return target != null && target.step >= this.step;
    }

    /**
     * 获取下一个动作。如果已经是最后一个动作，返回自身。
     */
    public LogisticsAction next() {
        LogisticsAction[] values = values();
        int nextIndex = this.ordinal() + 1;
        return nextIndex < values.length ? values[nextIndex] : this;
    }
}
