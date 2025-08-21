package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class PS {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context EW = null;
    private static volatile du<com.bytedance.sdk.openadsdk.Zd.EW> NP = null;
    private static int lc = -1;

    /* loaded from: classes.dex */
    public static class EW {
        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application EW;

        static {
            try {
                Object NP = NP();
                EW = (Application) NP.getClass().getMethod("getApplication", null).invoke(NP, null);
                com.bytedance.sdk.component.utils.ypP.EW("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("MyApplication", "application get failed", th);
            }
        }

        @Nullable
        public static Application EW() {
            return EW;
        }

        private static Object NP() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }

    public static Context EW() {
        if (EW == null) {
            NP(null);
        }
        return EW;
    }

    public static void NP(Context context) {
        if (EW == null) {
            synchronized (PS.class) {
                try {
                    if (EW == null) {
                        if (context != null) {
                            EW = context;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                EW = applicationContext;
                            }
                            return;
                        }
                        try {
                            Application EW2 = EW.EW();
                            if (EW2 != null) {
                                EW = EW2;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static com.bytedance.sdk.openadsdk.core.settings.bTk Zd() {
        return com.bytedance.sdk.openadsdk.core.settings.dms.YeO();
    }

    public static du<com.bytedance.sdk.openadsdk.Zd.EW> lc() {
        if (NP == null) {
            synchronized (PS.class) {
                try {
                    if (NP == null) {
                        NP = new fg(EW);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    public static com.bytedance.sdk.openadsdk.Wd.lc.NP oA() {
        if (!com.bytedance.sdk.openadsdk.core.settings.seu.EW()) {
            return com.bytedance.sdk.openadsdk.Wd.lc.lc.EW();
        }
        return com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW();
    }

    public static Context EW(Context context) {
        if (context == null) {
            context = EW();
        }
        if (context instanceof Application) {
            return context;
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static int NP() {
        Context EW2;
        if (lc < 0 && (EW2 = EW()) != null) {
            lc = ViewConfiguration.get(EW2).getScaledTouchSlop();
        }
        return lc;
    }
}
