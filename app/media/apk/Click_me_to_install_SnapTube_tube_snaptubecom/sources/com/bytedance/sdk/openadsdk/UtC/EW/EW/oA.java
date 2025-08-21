package com.bytedance.sdk.openadsdk.UtC.EW.EW;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.YB;
import com.bytedance.sdk.openadsdk.core.model.phC;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.xW;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA implements bTk {
    public static Boolean EW;
    private static Boolean bTk;
    protected com.bytedance.sdk.openadsdk.core.model.lc NP;
    protected String Zd;
    protected UtC lc;
    protected int oA;
    private final WeakReference<Context> oIF;

    public oA(Context context, UtC utC, String str) {
        this.oIF = new WeakReference<>(context);
        this.lc = utC;
        this.NP = utC.XN();
        this.Zd = str;
        if (PS.EW() == null) {
            PS.NP(context);
        }
    }

    private static boolean oIF() {
        if (bTk == null) {
            bTk = Boolean.valueOf(WDI.dZO(PS.EW()));
        }
        return bTk.booleanValue();
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public void EW(boolean z) {
    }

    public Context NP() {
        WeakReference<Context> weakReference = this.oIF;
        if (weakReference != null && weakReference.get() != null) {
            return this.oIF.get();
        }
        return PS.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public void Zd() {
        if (NP() == null) {
            return;
        }
        if (lc()) {
            this.lc.lc(true);
        } else if (EW()) {
            this.lc.lc(true);
        } else if (bTk()) {
        } else {
            if (oA()) {
                this.lc.lc(true);
            } else if (this.lc.XN() == null && this.lc.eZ() != null) {
                xW.EW(NP(), this.lc.eZ(), this.lc, WDI.EW(this.Zd), this.Zd, true);
                this.lc.lc(true);
            }
        }
    }

    public boolean bTk() {
        phC drW;
        IPMiBroadcastReceiver EW2;
        try {
            UtC utC = this.lc;
            if (utC == null || (drW = utC.drW()) == null || TextUtils.isEmpty(drW.NP())) {
                return false;
            }
            if (drW.EW() && this.lc.XN() != null && !TextUtils.isEmpty(this.lc.XN().lc()) && (EW2 = IPMiBroadcastReceiver.EW(NP())) != null) {
                EW2.EW(this.lc.XN().lc(), this.lc);
            }
            Context NP = NP();
            String NP2 = drW.NP();
            UtC utC2 = this.lc;
            final boolean EW3 = lc.EW(NP, NP2, utC2, WDI.NP(utC2), null, true);
            MP.NP(new dZO("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.UtC.EW.EW.oA.1
                @Override // java.lang.Runnable
                public void run() {
                    if (EW3) {
                        seu.EW("oem_store", "1");
                    } else {
                        seu.EW("oem_store", "-2");
                    }
                }
            });
            return EW3;
        } catch (Throwable th) {
            ypP.EW("GPDownLoader", th.getMessage());
            return false;
        }
    }

    public boolean lc() {
        com.bytedance.sdk.openadsdk.core.Zd.EW(this.lc, this.Zd, 1, null);
        YB XS = this.lc.XS();
        if (XS == null) {
            com.bytedance.sdk.openadsdk.core.Zd.EW(this.lc, this.Zd, -1, null);
            return false;
        }
        HashMap hashMap = new HashMap();
        EW(hashMap);
        String EW2 = XS.EW();
        Context NP = NP();
        UtC utC = this.lc;
        if (lc.EW(NP, EW2, utC, WDI.NP(utC), hashMap, true)) {
            return true;
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(this.lc, this.Zd, "open_fallback_url", hashMap);
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public boolean oA() {
        if (this.NP != null && EW(NP(), this.NP.EW(), this.NP.lc())) {
            return true;
        }
        return false;
    }

    public static boolean EW(Context context, String str, String str2, String str3, UtC utC) {
        if (!TextUtils.isEmpty(str3) && str3.contains("_landingpage")) {
            str3 = str3.replace("_landingpage", "");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, str3, "store_open", (JSONObject) null);
                return true;
            } catch (Throwable unused) {
            }
        }
        if (context != null && str2 != null && !TextUtils.isEmpty(str2)) {
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                Uri parse = Uri.parse("market://details?id=".concat(str2));
                intent2.setData(parse);
                for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent2, 65536)) {
                    if (resolveInfo.activityInfo.packageName.equals("com.android.vending") && context.getPackageManager().getLaunchIntentForPackage("com.android.vending") != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(parse);
                        intent3.setPackage("com.android.vending");
                        if (!(context instanceof Activity)) {
                            intent3.setFlags(268435456);
                        }
                        context.startActivity(intent3);
                        com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, str3, "store_open", (JSONObject) null);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
            }
        }
        return false;
    }

    public static boolean EW(UtC utC, String str, Context context, String str2, Map<String, Object> map) {
        Intent EW2;
        if (utC != null && utC.aKF() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (EW2 = WDI.EW(context, str)) == null) {
                return false;
            }
            EW2.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                EW2.addFlags(268435456);
            }
            context.startActivity(EW2);
            if (map == null) {
                map = new HashMap<>();
            }
            if (utC != null && utC.bv() == 0) {
                map.put("auto_click", Boolean.valueOf(!utC.Zd()));
            }
            map.put("can_query_install", Integer.valueOf(oIF() ? 1 : 0));
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public void EW(int i) {
        this.oA = i;
    }

    public boolean EW(Context context, String str, String str2) {
        return EW(context, str, str2, this.Zd, this.lc);
    }

    private void EW(Map<String, Object> map) {
        UtC utC = this.lc;
        if (utC != null && utC.bv() == 0) {
            UtC utC2 = this.lc;
            map.put("auto_click", Boolean.valueOf((utC2 == null || utC2.Zd()) ? false : true));
        }
        UtC utC3 = this.lc;
        if (utC3 != null && utC3.bv() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.oA >= 11));
        }
        map.put("can_query_install", Integer.valueOf(oIF() ? 1 : 0));
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public boolean EW() {
        if (this.NP == null) {
            return false;
        }
        UtC utC = this.lc;
        if (utC == null || utC.aKF() != 0) {
            String lc = this.NP.lc();
            if (TextUtils.isEmpty(lc)) {
                return false;
            }
            Context NP = NP();
            if (!oIF() || WDI.NP(NP, lc)) {
                return EW(this.lc, lc, NP, this.Zd, new HashMap());
            }
            return false;
        }
        return false;
    }
}
