package net.pubnative.mediation.config.model;
/* loaded from: classes5.dex */
public class PubnativeConfigAPIResponseModel {
    public PubnativeConfigModel config;
    public String error_message;
    public String status;

    /* loaded from: classes5.dex */
    public interface Status {
        public static final String ERROR = "error";
        public static final String OK = "ok";
    }
}
