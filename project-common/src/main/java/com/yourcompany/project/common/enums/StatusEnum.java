package com.yourcompany.project.common.enums;

import lombok.Getter;

@Getter
public enum StatusEnum {

    ENABLE(1, "Enabled"),
    DISABLE(0, "Disabled");

    private final Integer code;
    private final String description;

    StatusEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public static StatusEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (StatusEnum status : StatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    public boolean isEnabled() {
        return ENABLE.getCode().equals(this.code);
    }

    public boolean isDisabled() {
        return DISABLE.getCode().equals(this.code);
    }
}
