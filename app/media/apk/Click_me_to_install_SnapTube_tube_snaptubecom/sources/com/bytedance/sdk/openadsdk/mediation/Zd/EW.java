package com.bytedance.sdk.openadsdk.mediation.Zd;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class EW {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context EW;
    private static volatile Zd NP;
    private static volatile com.bytedance.sdk.openadsdk.mediation.dZO.lc.EW<com.bytedance.sdk.openadsdk.mediation.dZO.EW> lc;

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.Zd.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0177EW {
        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application EW;

        static {
            try {
                Object NP = NP();
                EW = (Application) NP.getClass().getMethod("getApplication", null).invoke(NP, null);
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA("MyApplication", "application get failed", th);
            }
        }

        public static Application EW() {
            return EW;
        }

        private static Object NP() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }

    public static Context EW() {
        if (EW == null) {
            EW(null);
        }
        return EW;
    }

    public static com.bytedance.sdk.openadsdk.mediation.dZO.lc.EW<com.bytedance.sdk.openadsdk.mediation.dZO.EW> NP() {
        if (lc == null) {
            synchronized (EW.class) {
                try {
                    if (lc == null) {
                        lc = new com.bytedance.sdk.openadsdk.mediation.dZO.lc.NP(EW);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return lc;
    }

    public static Zd lc() {
        if (NP == null) {
            synchronized (Zd.class) {
                try {
                    if (NP == null) {
                        NP = new Zd();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    public static synchronized void EW(Context context) {
        synchronized (EW.class) {
            if (EW == null) {
                synchronized (EW.class) {
                    if (C0177EW.EW() != null) {
                        try {
                            Application EW2 = C0177EW.EW();
                            EW = EW2;
                            if (EW2 != null) {
                                return;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (context != null) {
                        EW = context.getApplicationContext();
                    }
                }
            }
        }
    }
}
