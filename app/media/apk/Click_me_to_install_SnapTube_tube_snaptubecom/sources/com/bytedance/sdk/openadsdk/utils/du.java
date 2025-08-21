package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.core.act.AdActAction;
import java.util.HashMap;
import o.w91;
/* loaded from: classes2.dex */
public class du {
    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.Wd.EW.NP NP(String str, int i, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        com.bytedance.sdk.openadsdk.Wd.EW.NP np = new com.bytedance.sdk.openadsdk.Wd.EW.NP();
        np.EW(str);
        np.EW(utC);
        np.NP(WDI.EW(utC));
        np.EW(i);
        np.EW(false);
        np.NP(utC.ktR());
        return np;
    }

    public static boolean EW(Context context, final String str, final com.bytedance.sdk.openadsdk.core.model.UtC utC, final String str2) {
        if (context instanceof Activity) {
            if (!EW((Activity) context)) {
                context = null;
            }
        } else {
            Activity NP = com.bytedance.sdk.openadsdk.core.Jjt.EW().oA().NP();
            if (NP != null && EW(NP)) {
                context = NP;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.PS.EW();
        }
        if (context == null) {
            return false;
        }
        final String EW = WDI.EW(utC);
        if (!com.bytedance.sdk.component.utils.Jjt.EW(str)) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(NP(str2, 5, utC));
            return false;
        }
        final String NP2 = com.bytedance.sdk.openadsdk.core.model.UtC.NP(context, utC);
        if (!TextUtils.isEmpty(NP2)) {
            try {
                final CustomTabsIntent.d dVar = new CustomTabsIntent.d();
                dVar.i(false);
                dVar.h(2);
                final Context context2 = context;
                new AdActAction(context, utC, str2, str).EW(new AdActAction.BindCustomTabsServiceCallback() { // from class: com.bytedance.sdk.openadsdk.utils.du.1
                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindFail(int i, String str3) {
                        com.bytedance.sdk.openadsdk.Wd.EW.NP NP3 = du.NP(str2, i, utC);
                        NP3.lc(str3);
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(NP3);
                        du.NP(context2, str, utC, str2, EW);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindSuccess(w91 w91Var) {
                        if (w91Var != null) {
                            try {
                                CustomTabsIntent.d.this.e(w91Var);
                            } catch (Throwable th) {
                                String message = th.getMessage();
                                com.bytedance.sdk.component.utils.ypP.EW("OpenUtils", message);
                                com.bytedance.sdk.openadsdk.Wd.EW.NP NP3 = du.NP(str2, 13, utC);
                                NP3.lc(message);
                                com.bytedance.sdk.openadsdk.Zd.lc.EW(NP3);
                                du.NP(context2, str, utC, str2, EW);
                                return;
                            }
                        }
                        CustomTabsIntent a = CustomTabsIntent.d.this.a();
                        if (!(context2 instanceof Activity)) {
                            a.a.addFlags(268435456);
                        }
                        com.bytedance.sdk.openadsdk.core.act.lc.EW(context2, NP2, a, Uri.parse(str));
                        Context context3 = context2;
                        if (context3 instanceof TTBaseActivity) {
                            ((TTBaseActivity) context3).NP(true);
                        }
                        com.bytedance.sdk.openadsdk.Wd.EW.NP NP4 = du.NP(str2, 100, utC);
                        NP4.EW(true);
                        NP4.NP(8);
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(NP4);
                    }
                });
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                com.bytedance.sdk.component.utils.ypP.EW("OpenUtils", message);
                com.bytedance.sdk.openadsdk.Wd.EW.NP NP3 = NP(str2, 12, utC);
                NP3.lc(message);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(NP3);
                return NP(context, str, utC, str2, EW);
            }
        }
        return NP(context, str, utC, str2, EW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean NP(Context context, String str, com.bytedance.sdk.openadsdk.core.model.UtC utC, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.Wd.EW.NP NP = NP(str2, 100, utC);
                NP.EW(true);
                NP.NP(2);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(NP);
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                com.bytedance.sdk.openadsdk.Wd.EW.NP NP2 = NP(str2, 7, utC);
                NP2.lc(message);
                NP2.NP(2);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(NP2);
                return false;
            }
        } catch (Throwable th2) {
            String message2 = th2.getMessage();
            com.bytedance.sdk.openadsdk.Wd.EW.NP NP3 = NP(str2, 6, utC);
            NP3.lc(message2);
            NP3.NP(2);
            com.bytedance.sdk.openadsdk.Zd.lc.EW(NP3);
            return false;
        }
    }

    public static boolean EW(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean EW(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static boolean NP(Context context, String str, com.bytedance.sdk.openadsdk.core.model.UtC utC, String str2) {
        if (context instanceof Activity) {
            if (!EW((Activity) context)) {
                context = null;
            }
        } else {
            Activity NP = com.bytedance.sdk.openadsdk.core.Jjt.EW().oA().NP();
            if (NP != null && EW(NP)) {
                context = NP;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.PS.EW();
        }
        Context context2 = context;
        if (context2 != null && EW(str)) {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(parse);
            HashMap hashMap = new HashMap();
            hashMap.put("deeplink_url", str);
            hashMap.put("jsb_deeplink", 1);
            if (com.bytedance.sdk.openadsdk.UtC.EW.EW.lc.EW()) {
                return com.bytedance.sdk.openadsdk.UtC.EW.EW.lc.EW(context2, str, utC, WDI.NP(utC), hashMap, true);
            }
            if (WDI.dZO(context2)) {
                if (WDI.EW(context2, intent)) {
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str2, "open_url_app", hashMap);
                    try {
                        if (!(context2 instanceof Activity)) {
                            intent.addFlags(268435456);
                        }
                        context2.startActivity(intent);
                        com.bytedance.sdk.openadsdk.Zd.ypP.EW().EW(hashMap).EW(utC, str2);
                        return true;
                    } catch (Throwable unused) {
                    }
                }
                return false;
            }
            try {
                if (!(context2 instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str2, "open_url_app", hashMap);
                context2.startActivity(intent);
                com.bytedance.sdk.openadsdk.Zd.ypP.EW().EW(hashMap).EW(utC, str2);
                return true;
            } catch (Exception unused2) {
                return false;
            }
        }
        return false;
    }
}
