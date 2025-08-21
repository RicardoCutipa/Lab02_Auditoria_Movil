package net.pubnative.mediation.exception;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes5.dex */
public @interface AdErrorCode {
    public static final int AD_BLOCK = 17;
    public static final int AD_FILL_TIMED_OUT = 10;
    public static final int ALL_CONFIG_EXCEPTION = 12;
    public static final int BID_EXCEPTION = 16;
    public static final int CONFIG_PARAMETERS_EXCEPTION = 4;
    public static final int DB_EXCEPTION = 15;
    public static final int FREQUENCY_CONTROL_EXCEPTION = 7;
    public static final int ILLEGAL_ARGUMENT_EXCEPTION = 3;
    public static final int ILLEGAL_POS_SIZE = 13;
    public static final int MEDIATION_EXCEPTION = 5;
    public static final int NETWORK_EXCEPTION = 1;
    public static final int NEW_USER_PROTECT_EXCEPTION = 11;
    public static final int NOT_INIT = 14;
    public static final int NOT_LOADED = 9;
    public static final int NO_FILL_EXCEPTION = 6;
    public static final int RESOURCE_NOT_READY = 8;
    public static final int TIMEOUT_EXCEPTION = 2;
    public static final int UNKNOWN_EXCEPTION = 0;
}
