package com.yourcompany.project.common.constant;

public class SystemConstant {

    public static final String CHARSET_UTF8 = "UTF-8";
    public static final String CHARSET_GBK = "GBK";

    public static final String CONTENT_TYPE_JSON = "application/json";
    public static final String CONTENT_TYPE_XML = "application/xml";
    public static final String CONTENT_TYPE_FORM = "application/x-www-form-urlencoded";
    public static final String CONTENT_TYPE_MULTIPART = "multipart/form-data";

    public static final String HEADER_TOKEN = "Authorization";
    public static final String HEADER_REQUEST_ID = "X-Request-Id";
    public static final String HEADER_USER_ID = "X-User-Id";
    public static final String HEADER_TIMESTAMP = "X-Timestamp";
    public static final String HEADER_SIGNATURE = "X-Signature";

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String TOKEN_SECRET = "your-secret-key-change-in-production";

    public static final String SEPARATOR_COMMA = ",";
    public static final String SEPARATOR_SEMICOLON = ";";
    public static final String SEPARATOR_SLASH = "/";
    public static final String SEPARATOR_BACK_SLASH = "\\";
    public static final String SEPARATOR_UNDERSCORE = "_";
    public static final String SEPARATOR_HYPHEN = "-";
    public static final String SEPARATOR_DOT = ".";

    public static final String EMPTY_STRING = "";
    public static final String NULL_STRING = "null";
    public static final String SPACE_STRING = " ";

    public static final Integer ZERO = 0;
    public static final Integer ONE = 1;
    public static final Integer TWO = 2;
    public static final Integer THREE = 3;
    public static final Integer TEN = 10;
    public static final Integer HUNDRED = 100;
    public static final Integer THOUSAND = 1000;

    public static final Long ZERO_LONG = 0L;
    public static final Long ONE_LONG = 1L;
    public static final Long TEN_LONG = 10L;
    public static final Long HUNDRED_LONG = 100L;
    public static final Long THOUSAND_LONG = 1000L;

    public static final Boolean TRUE = true;
    public static final Boolean FALSE = false;

    public static final int MAX_PAGE_SIZE = 100;
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int DEFAULT_PAGE_NUM = 1;

    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String TIME_FORMAT = "HH:mm:ss";
    public static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String DATETIME_COMPACT_FORMAT = "yyyyMMddHHmmss";
    public static final String DATE_COMPACT_FORMAT = "yyyyMMdd";

    public static final String REDIS_KEY_PREFIX = "project:";
    public static final String REDIS_KEY_LOCK_PREFIX = "project:lock:";
    public static final String REDIS_KEY_CACHE_PREFIX = "project:cache:";
    public static final int REDIS_LOCK_EXPIRE_TIME = 30;
    public static final int REDIS_CACHE_EXPIRE_TIME = 3600;

    public static final String YES = "Y";
    public static final String NO = "N";
    public static final String YES_VALUE = "1";
    public static final String NO_VALUE = "0";

    public static final String SUCCESS_CODE = "0000";
    public static final String FAIL_CODE = "9999";
    public static final String ERROR_CODE = "5000";

    public static final String SUPER_ADMIN_ROLE = "SUPER_ADMIN";
    public static final String ADMIN_ROLE = "ADMIN";
    public static final String USER_ROLE = "USER";

    public static final String SYSTEM_USER = "system";
    public static final String ANONYMOUS_USER = "anonymous";
}
