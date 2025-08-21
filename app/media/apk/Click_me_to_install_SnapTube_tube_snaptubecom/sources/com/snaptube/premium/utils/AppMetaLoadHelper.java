package com.snaptube.premium.utils;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.snaptube.premium.app.PhoenixApplication;
@Keep
/* loaded from: classes4.dex */
public class AppMetaLoadHelper {
    @Nullable
    private static Bundle getAppMeta() {
        try {
            Context y = PhoenixApplication.y();
            return y.getPackageManager().getApplicationInfo(y.getPackageName(), 128).metaData;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean getAppMetaBoolean(String str, boolean z) {
        Bundle appMeta = getAppMeta();
        if (appMeta != null) {
            return appMeta.getBoolean(str, z);
        }
        return z;
    }

    public static String getAppMetaString(String str, String str2) {
        Bundle appMeta = getAppMeta();
        if (appMeta != null) {
            return appMeta.getString(str, str2);
        }
        return str2;
    }
}
