package com.showroom.erp.common.constants;

public final class ApiConstants {

    public static final String API_V1_PREFIX = "/api/v1";
    public static final String SYSTEM_BASE_PATH = API_V1_PREFIX + "/system";

    public static final String DEFAULT_SUCCESS_MESSAGE = "Request completed successfully";
    public static final String VALIDATION_ERROR_CODE = "VALIDATION_ERROR";
    public static final String CONSTRAINT_VIOLATION_ERROR_CODE = "CONSTRAINT_VIOLATION";
    public static final String MALFORMED_REQUEST_ERROR_CODE = "MALFORMED_REQUEST";
    public static final String RESOURCE_NOT_FOUND_ERROR_CODE = "RESOURCE_NOT_FOUND";
    public static final String BAD_REQUEST_ERROR_CODE = "BAD_REQUEST";
    public static final String INTERNAL_SERVER_ERROR_CODE = "INTERNAL_SERVER_ERROR";

    private ApiConstants() {
        // Constants class
    }
}
