package com.mbridge.msdk.f;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.GoogleApiAvailability;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import java.util.ArrayList;
import java.util.Iterator;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public final class c {
    public static String a = "";
    private static boolean b = false;

    public static boolean a(boolean z) {
        return b && z;
    }

    public static boolean b() {
        if (!af.a().a("cronet_engine_open", false) || !b) {
            return false;
        }
        return true;
    }

    public static boolean c() {
        return b;
    }

    private static String d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create(1, "org.chromium.net.impl.JavaCronetProvider"));
        arrayList.add(Pair.create(2, "org.chromium.net.impl.NativeCronetProvider"));
        arrayList.add(Pair.create(3, "com.google.android.gms.net.PlayServicesCronetProvider"));
        arrayList.add(Pair.create(4, "com.google.android.gms.net.GmsCoreCronetProvider"));
        try {
            StringBuilder sb = new StringBuilder();
            ClassLoader classLoader = com.mbridge.msdk.foundation.controller.c.m().c().getClassLoader();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                if (!TextUtils.isEmpty(classLoader.loadClass((String) pair.second).getConstructor(Context.class).newInstance(com.mbridge.msdk.foundation.controller.c.m().c()).getClass().getName())) {
                    if (sb.length() > 0) {
                        sb.append(RequestTimeModel.DELIMITER);
                    }
                    sb.append(pair.first);
                }
            }
            return sb.toString();
        } catch (Throwable th) {
            ad.b("CronetEnvCheckUtil", th.getMessage());
            return "";
        }
    }

    public static void a() {
        if (af.a().a("cronet_env_check", false)) {
            try {
                GoogleApiAvailability.getInstance().getApkVersion(com.mbridge.msdk.foundation.controller.c.m().c());
                GoogleApiAvailability.getInstance().verifyGooglePlayServicesIsAvailable(com.mbridge.msdk.foundation.controller.c.m().c(), 11925000);
                try {
                    String d = d();
                    boolean z = !TextUtils.isEmpty(d);
                    b = z;
                    if (z) {
                        a = d;
                    }
                } catch (Throwable th) {
                    ad.b("CronetEnvCheckUtil", th.getMessage());
                }
            } catch (Throwable th2) {
                ad.b("CronetEnvCheckUtil", th2.getMessage());
                b = false;
            }
        }
    }
}
