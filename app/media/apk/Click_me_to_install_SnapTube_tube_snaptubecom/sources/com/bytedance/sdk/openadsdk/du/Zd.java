package com.bytedance.sdk.openadsdk.du;
/* loaded from: classes.dex */
public enum Zd {
    TYPE_2G("2g"),
    TYPE_3G("3g"),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI("wifi"),
    TYPE_MOBILE("mobile"),
    TYPE_UNKNOWN("unknown");
    
    private String dZO;

    Zd(String str) {
        this.dZO = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.dZO;
    }
}
