package com.bytedance.sdk.openadsdk.UtC.EW.EW;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.Zd.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.phC;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.xW;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd implements bTk {
    protected com.bytedance.sdk.openadsdk.core.model.lc EW;
    protected UtC NP;
    protected int bTk;
    protected String lc;
    private final WeakReference<Context> oIF;
    protected boolean Zd = false;
    protected final AtomicBoolean oA = new AtomicBoolean(false);
    private boolean dZO = false;

    public Zd(Context context, UtC utC, String str) {
        this.oIF = new WeakReference<>(context);
        this.NP = utC;
        this.EW = utC.XN();
        this.lc = str;
        if (PS.EW() == null) {
            PS.NP(context);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public void EW(boolean z) {
        this.dZO = z;
    }

    public boolean NP() {
        com.bytedance.sdk.openadsdk.core.Zd.EW(this.NP, this.lc, 1, null);
        if (this.NP.XS() != null) {
            String EW = this.NP.XS().EW();
            if (!TextUtils.isEmpty(EW)) {
                Uri parse = Uri.parse(EW);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                WDI.NP NP = WDI.NP(lc(), intent);
                if (NP.NP > 0) {
                    if (!(lc() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    try {
                        Map<String, Object> hashMap = new HashMap<>();
                        EW(hashMap);
                        hashMap.put("matched_count", Integer.valueOf(NP.NP));
                        hashMap.put("url", EW);
                        ComponentName componentName = NP.EW;
                        if (componentName != null) {
                            intent.setComponent(componentName);
                        }
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(this.NP, this.lc, "open_url_app", hashMap);
                        lc().startActivity(intent);
                        ypP.EW().EW(hashMap).EW(this.NP, this.lc);
                        com.bytedance.sdk.openadsdk.Zd.lc.EW("dp_start_act_success", this.NP, this.lc, hashMap);
                        return true;
                    } catch (Throwable th) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("exception", th.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        com.bytedance.sdk.openadsdk.core.Zd.EW(this.NP, this.lc, -4, jSONObject);
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("intent", intent.toString());
                        jSONObject2.put("can_query_install", 1);
                    } catch (Exception unused2) {
                    }
                    com.bytedance.sdk.openadsdk.core.Zd.EW(this.NP, this.lc, -3, jSONObject2);
                }
            } else {
                UtC utC = this.NP;
                com.bytedance.sdk.openadsdk.core.Zd.EW(utC, this.lc, -2, utC.XS().Zd());
            }
            if (!this.Zd || this.oA.get()) {
                this.Zd = true;
                Map<String, Object> hashMap2 = new HashMap<>();
                EW(hashMap2);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(this.NP, this.lc, "open_fallback_url", hashMap2);
                return false;
            }
            return false;
        }
        com.bytedance.sdk.openadsdk.core.Zd.EW(this.NP, this.lc, -1, null);
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public void Zd() {
        if (lc() == null) {
            return;
        }
        if (NP()) {
            this.oA.set(true);
            this.NP.lc(true);
        } else if (EW()) {
            this.NP.lc(true);
        } else if (bTk()) {
        } else {
            if (oA()) {
                this.NP.lc(true);
            } else if (this.NP.XN() == null && this.NP.eZ() != null) {
                xW.EW(lc(), this.NP.eZ(), this.NP, WDI.EW(this.lc), this.lc, true);
                this.NP.lc(true);
            }
        }
    }

    public boolean bTk() {
        phC drW;
        IPMiBroadcastReceiver EW;
        try {
            UtC utC = this.NP;
            if (utC == null || (drW = utC.drW()) == null || TextUtils.isEmpty(drW.NP())) {
                return false;
            }
            if (drW.EW() && this.NP.XN() != null && !TextUtils.isEmpty(this.NP.XN().lc()) && (EW = IPMiBroadcastReceiver.EW(lc())) != null) {
                EW.EW(this.NP.XN().lc(), this.NP);
            }
            final boolean EW2 = NP.EW(lc(), drW.NP(), this.NP);
            MP.NP(new dZO("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.UtC.EW.EW.Zd.1
                @Override // java.lang.Runnable
                public void run() {
                    if (EW2) {
                        seu.EW("oem_store", "1");
                    } else {
                        seu.EW("oem_store", "-2");
                    }
                }
            });
            return EW2;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("GPDownLoader", th.getMessage());
            return false;
        }
    }

    public Context lc() {
        WeakReference<Context> weakReference = this.oIF;
        if (weakReference != null && weakReference.get() != null) {
            return this.oIF.get();
        }
        return PS.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public boolean oA() {
        this.oA.set(true);
        if (this.EW != null && EW(lc(), this.EW.EW(), this.EW.lc())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public void EW(int i) {
        this.bTk = i;
    }

    public boolean EW(Context context, String str, String str2) {
        return EW(context, str, str2, this.lc, this.NP);
    }

    public static boolean EW(Context context, String str, String str2, String str3, UtC utC) {
        if (lc.EW()) {
            return oA.EW(context, str, str2, str3, utC);
        }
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

    private void EW(Map<String, Object> map) {
        UtC utC = this.NP;
        if (utC != null && utC.bv() == 0) {
            UtC utC2 = this.NP;
            map.put("auto_click", Boolean.valueOf((utC2 == null || utC2.Zd()) ? false : true));
        }
        UtC utC3 = this.NP;
        if (utC3 != null && utC3.bv() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.bTk >= 11));
        }
        map.put("can_query_install", 1);
    }

    @Override // com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk
    public boolean EW() {
        Intent EW;
        if (this.EW == null) {
            return false;
        }
        UtC utC = this.NP;
        if (utC == null || utC.aKF() != 0) {
            String lc = this.EW.lc();
            if (TextUtils.isEmpty(lc) || !WDI.NP(lc(), lc) || (EW = WDI.EW(lc(), lc)) == null) {
                return false;
            }
            EW.putExtra("START_ONLY_FOR_ANDROID", true);
            try {
                lc().startActivity(EW);
                HashMap hashMap = new HashMap();
                EW(hashMap);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(this.NP, this.lc, "click_open", hashMap);
                return true;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("GPDownLoader", th.getMessage());
                return false;
            }
        }
        return false;
    }
}
