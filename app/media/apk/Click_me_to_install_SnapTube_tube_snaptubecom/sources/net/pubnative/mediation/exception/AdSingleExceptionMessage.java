package net.pubnative.mediation.exception;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes5.dex */
public @interface AdSingleExceptionMessage {
    public static final String AD_BLOCK = "ad block";
    public static final String BID_FAIL = "bid fail";
    public static final String DB_EXCEPTION = "db_exception";
    public static final String FREQUENCY_CONTROL = "frequency_error";
    public static final String ILLEGAL_ARGUMENT_EXCEPTION = "illegal argument fail";
    public static final String NETWORK_EXCEPTION = "network_error";
    public static final String NOT_INIT = "not init";
    public static final String NO_FILL = "no_fill";
    public static final String POS_INFO_ILLEGAL = "pos_info_illegal";
    public static final String POS_NO_CONFIG = "pos_no_config";
    public static final String POS_SIZE_ILLEGAL = "pos_size_illegal";
    public static final String REQUEST_GROUP_FAIL = "request_group_fail";
    public static final String RESOURCE_NOT_READY = "resource_not_ready";
    public static final String SDK_INITIALIZE_ERROR = "sdk_initialize_error";
    public static final String TIMEOUT_NO_FILL = "timeout_no_fill";
    public static final String TIMEOUT_NO_RESPONSE = "timeout_no_response";
    public static final String UNKNOWN = "unknown";
}
