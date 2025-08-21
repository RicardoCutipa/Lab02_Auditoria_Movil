package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsCallback;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.Wd.EW.Zd;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import o.p32;
import o.q91;
import o.w91;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private static String EW = null;
    private static int NP = -1;
    private static volatile boolean Zd = false;
    private static ActServiceConnection bTk = null;
    private static int lc = -1;
    private static Boolean oA;

    private EW() {
    }

    public static int NP(Context context) {
        return !TextUtils.isEmpty(EW(context)) ? 1 : 0;
    }

    public static int lc() {
        return lc;
    }

    public static String EW(final Context context) {
        String str = EW;
        if (str != null) {
            return str;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
            String str2 = resolveActivity != null ? resolveActivity.activityInfo.packageName : null;
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            ArrayList arrayList = new ArrayList();
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                Intent intent2 = new Intent();
                intent2.setAction("android.support.customtabs.action.CustomTabsService");
                intent2.setPackage(resolveInfo.activityInfo.packageName);
                if (packageManager.resolveService(intent2, 0) != null) {
                    arrayList.add(resolveInfo.activityInfo.packageName);
                }
            }
            if (arrayList.isEmpty()) {
                EW = null;
            } else if (!TextUtils.isEmpty(str2) && !EW(context, intent) && arrayList.contains(str2)) {
                EW = str2;
            } else {
                EW = (String) arrayList.get(0);
            }
            if (!TextUtils.isEmpty(EW)) {
                synchronized (EW.class) {
                    if (!Zd) {
                        NP np = new NP() { // from class: com.bytedance.sdk.openadsdk.core.act.EW.1
                            @Override // com.bytedance.sdk.openadsdk.core.act.NP
                            public void EW(final q91 q91Var) {
                                Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.act.EW.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        boolean z;
                                        try {
                                            CustomTabsCallback customTabsCallback = new CustomTabsCallback();
                                            p32 p32Var = new p32() { // from class: com.bytedance.sdk.openadsdk.core.act.EW.1.1.1
                                                @Override // o.p32
                                                public void onGreatestScrollPercentageIncreased(int i, @NonNull Bundle bundle) {
                                                }

                                                @Override // o.p32
                                                public void onSessionEnded(boolean z2, @NonNull Bundle bundle) {
                                                }

                                                @Override // o.p32
                                                public void onVerticalScrollEvent(boolean z2, @NonNull Bundle bundle) {
                                                }
                                            };
                                            w91 c = q91Var.c(customTabsCallback);
                                            boolean z2 = false;
                                            if (c != null) {
                                                z = c.g(Bundle.EMPTY);
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                int unused = EW.NP = 1;
                                                boolean h = c.h(p32Var, Bundle.EMPTY);
                                                if (h) {
                                                    int unused2 = EW.lc = 1;
                                                }
                                                z2 = h;
                                            } else {
                                                int unused3 = EW.NP = 0;
                                            }
                                            if (!z || !z2) {
                                                Boolean unused4 = EW.oA = Boolean.FALSE;
                                            } else {
                                                Boolean unused5 = EW.oA = Boolean.TRUE;
                                            }
                                        } catch (Throwable th) {
                                            ypP.EW("CustomTabsHelper", th.getMessage());
                                        }
                                        ActServiceConnection actServiceConnection = EW.bTk;
                                        if (EW.Zd && actServiceConnection != null) {
                                            try {
                                                context.unbindService(actServiceConnection);
                                            } catch (Throwable unused6) {
                                            }
                                        }
                                    }
                                });
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.act.NP
                            public void EW() {
                                ActServiceConnection unused = EW.bTk = null;
                            }
                        };
                        if (bTk == null) {
                            bTk = new ActServiceConnection(np);
                        }
                        q91.a(context, EW, bTk);
                        Zd = true;
                    }
                }
            }
        } catch (Throwable th) {
            ypP.EW("CustomTabsHelper", th.getMessage());
        }
        com.bytedance.sdk.openadsdk.Wd.lc.EW("act_package_name", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.act.EW.2
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, EW.EW);
                return Zd.NP().EW("act_package_name").NP(jSONObject.toString());
            }
        });
        return EW;
    }

    public static int NP() {
        return NP;
    }

    public static void NP(int i) {
        lc = i;
    }

    private static boolean EW(Context context, Intent intent) {
        List<ResolveInfo> queryIntentActivities;
        try {
            queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
        } catch (RuntimeException unused) {
            Log.e("CustomTabsHelper", "Runtime exception while getting specialized handlers");
        }
        if (queryIntentActivities.size() == 0) {
            return false;
        }
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            IntentFilter intentFilter = resolveInfo.filter;
            if (intentFilter != null && intentFilter.countDataAuthorities() != 0 && intentFilter.countDataPaths() != 0 && resolveInfo.activityInfo != null) {
                return true;
            }
        }
        return false;
    }

    public static int EW() {
        Boolean bool = oA;
        return (bool != null && bool.booleanValue()) ? 1 : 0;
    }

    public static void EW(int i) {
        NP = i;
    }
}
