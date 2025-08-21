package com.snaptube.ads_log_v2;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.snaptube.ads_log_v2.AdLogV2Event;
/* loaded from: classes3.dex */
public class a {
    public static PackageInfo a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean b(Context context, String str) {
        if (a(context, str) != null) {
            return true;
        }
        return false;
    }

    public static void c(long j, String str, boolean z) {
        b.g().j(AdLogV2Event.a.b(AdLogV2Action.SDK_INITIALIZE_COMPLETE).m(str).F(Boolean.valueOf(z)).f(Long.valueOf(j)).a());
    }
}
