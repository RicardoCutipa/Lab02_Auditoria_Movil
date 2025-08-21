package com.pgl.ssdk;

import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
/* loaded from: classes3.dex */
public class v0 {
    public static String a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod(QuickDownloadConfigProvider.METHOD_GET, String.class).invoke(null, str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
