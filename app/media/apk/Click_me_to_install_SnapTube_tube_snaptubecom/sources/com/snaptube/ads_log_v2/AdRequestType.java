package com.snaptube.ads_log_v2;

import android.text.TextUtils;
/* loaded from: classes3.dex */
public enum AdRequestType {
    REAL_TIME("real_time"),
    PRE_TIME("pre_time");
    
    public final String name;

    AdRequestType(String str) {
        this.name = str;
    }

    public static AdRequestType find(String str) {
        AdRequestType[] values;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (AdRequestType adRequestType : values()) {
            if (TextUtils.equals(adRequestType.name, str)) {
                return adRequestType;
            }
        }
        return null;
    }
}
