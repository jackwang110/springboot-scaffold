package com.yourcompany.project.common.result;

import lombok.Getter;

@Getter
public enum ResultCode {

    SUCCESS(200, "Operation successful"),

    BAD_REQUEST(400, "Bad request"),
    UNAUTHORIZED(401, "Unauthorized"),
    FORBIDDEN(403, "Forbidden"),
    NOT_FOUND(404, "Resource not found"),
    METHOD_NOT_ALLOWED(405, "Method not allowed"),

    INTERNAL_SERVER_ERROR(500, "Internal server error"),
    SERVICE_UNAVAILABLE(503, "Service unavailable"),

    INVALID_PARAMETER(1001, "Invalid parameter"),
    PARAMETER_MISSING(1002, "Parameter missing"),
    DATA_NOT_FOUND(1003, "Data not found"),
    DATA_ALREADY_EXISTS(1004, "Data already exists"),
    DUPLICATE_KEY(1005, "Duplicate key"),

    BUSINESS_ERROR(2001, "Business error"),
    VALIDATION_ERROR(2002, "Validation error"),

    DATABASE_ERROR(3001, "Database error"),
    CACHE_ERROR(3002, "Cache error"),

    THIRD_PARTY_SERVICE_ERROR(4001, "Third party service error"),
    TIMEOUT_ERROR(4002, "Timeout error");

    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public static ResultCode getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (ResultCode resultCode : ResultCode.values()) {
            if (resultCode.getCode().equals(code)) {
                return resultCode;
            }
        }
        return null;
    }
}
