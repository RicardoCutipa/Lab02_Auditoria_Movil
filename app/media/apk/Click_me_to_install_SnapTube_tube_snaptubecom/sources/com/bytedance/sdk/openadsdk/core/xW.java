package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Zd.NP;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.multipro.NP.EW;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class xW {
    private static boolean EW = false;

    public static void EW(boolean z) {
        EW = z;
    }

    public static boolean NP(Context context, String str, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i, String str2, boolean z) {
        try {
            Intent EW2 = EW(context, str, utC, i, (PAGNativeAd) null, (PangleAd) null, str2, z, true);
            if (!(context instanceof Activity)) {
                EW2.addFlags(268435456);
            }
            context.startActivity(EW2);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static com.bytedance.sdk.openadsdk.Wd.EW.NP EW(int i, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        com.bytedance.sdk.openadsdk.Wd.EW.NP np = new com.bytedance.sdk.openadsdk.Wd.EW.NP();
        np.EW(NP.EW.EW);
        np.EW(utC);
        np.NP(com.bytedance.sdk.openadsdk.utils.WDI.EW(utC));
        np.EW(i);
        np.EW(false);
        np.NP(utC.ktR());
        return np;
    }

    public static boolean EW(Context context, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i, @Nullable PAGNativeAd pAGNativeAd, @Nullable PangleAd pangleAd, String str, @Nullable com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk btk, boolean z, int i2) {
        String EW2;
        com.bytedance.sdk.openadsdk.Zd.lc.EW(EW(-1, utC));
        if (context != null && utC != null && i != -1) {
            com.bytedance.sdk.openadsdk.core.model.YB XS = utC.XS();
            HashMap hashMap = new HashMap();
            if (utC.bv() == 0) {
                hashMap.put("dpl_probability_jump", Boolean.valueOf(i2 >= 11));
            }
            if (i2 != 0 && utC.ZdT()) {
                hashMap.put("dsp_click_type", Integer.valueOf(i2));
            }
            if (XS != null && !TextUtils.isEmpty(XS.EW())) {
                if (EW(context, utC, i, str, z, hashMap)) {
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(EW(2, utC));
                    return true;
                }
                if (XS.lc() != 2 || utC.Gx() == 5 || utC.Gx() == 15) {
                    if (XS.lc() == 1 && !TextUtils.isEmpty(XS.NP())) {
                        EW2 = XS.NP();
                    } else {
                        EW2 = EW(utC);
                    }
                } else if (btk != null) {
                    if (!btk.EW()) {
                        if (btk.oA()) {
                            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, "open_fallback_url", hashMap);
                            com.bytedance.sdk.openadsdk.Zd.lc.EW(EW(3, utC));
                            return true;
                        }
                        EW2 = EW(XS, utC);
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(EW(3, utC));
                    } else {
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, "open_fallback_url", hashMap);
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(EW(3, utC));
                        return true;
                    }
                } else {
                    EW2 = EW(XS, utC);
                }
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, "open_fallback_url", hashMap);
            } else {
                EW2 = EW(utC);
            }
            String str2 = EW2;
            if (utC.bv() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
                String substring = str2.substring(str2.indexOf("?id=") + 4);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(EW(4, utC));
                return com.bytedance.sdk.openadsdk.UtC.EW.EW.Zd.EW(context, str2, substring, str, utC);
            }
            return EW(context, utC, i, pAGNativeAd, pangleAd, str, z, str2);
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(EW(1, utC));
        return false;
    }

    private static String EW(com.bytedance.sdk.openadsdk.core.model.YB yb, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (!TextUtils.isEmpty(yb.NP())) {
            return yb.NP();
        }
        return EW(utC);
    }

    private static String EW(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC.ZdT() && utC.Pfm() != null) {
            return utC.Pfm().seu();
        }
        return utC.eZ();
    }

    public static boolean EW(Context context, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i, String str, boolean z, Map<String, Object> map) {
        if (utC == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.YB XS = utC.XS();
        if (XS != null && !TextUtils.isEmpty(XS.EW())) {
            if (map == null) {
                map = new HashMap<>();
            }
            Map<String, Object> map2 = map;
            String EW2 = XS.EW();
            if (com.bytedance.sdk.openadsdk.UtC.EW.EW.lc.EW()) {
                return com.bytedance.sdk.openadsdk.UtC.EW.EW.lc.EW(context, EW2, utC, i, map2, z);
            }
            Uri parse = Uri.parse(EW2);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(parse);
            if (com.bytedance.sdk.openadsdk.utils.WDI.dZO(context)) {
                WDI.NP NP = com.bytedance.sdk.openadsdk.utils.WDI.NP(context, intent);
                if (NP.NP > 0) {
                    if (PS.Zd().dZO()) {
                        com.bytedance.sdk.openadsdk.utils.WDI.EW(utC, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 1);
                    map2.put("matched_count", Integer.valueOf(NP.NP));
                    map2.put("url", EW2);
                    ComponentName componentName = NP.EW;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, "open_url_app", map2);
                    try {
                        context.startActivity(intent);
                        com.bytedance.sdk.openadsdk.Zd.ypP.EW().EW(map2).EW(utC, str);
                        com.bytedance.sdk.openadsdk.Zd.lc.EW("dp_start_act_success", utC, str, map2);
                        return true;
                    } catch (Exception e) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("exception", e.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        Zd.EW(utC, str, -4, jSONObject);
                        if (!PS.Zd().dZO()) {
                            EW(context, utC.eZ(), utC, i, str, z);
                            com.bytedance.sdk.component.utils.ypP.EW("WebHelper", "openDetailPage() -> context.startActivity(intent) fail :", e);
                        }
                        return false;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                Zd.EW(utC, str, -3, jSONObject2);
            } else {
                try {
                    if (PS.Zd().dZO()) {
                        com.bytedance.sdk.openadsdk.utils.WDI.EW(utC, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 0);
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, "open_url_app", map2);
                    context.startActivity(intent);
                    com.bytedance.sdk.openadsdk.Zd.ypP.EW().EW(map2).EW(utC, str);
                    return true;
                } catch (Throwable unused3) {
                }
            }
            return false;
        }
        Zd.EW(utC, str, XS == null ? -1 : -2, XS != null ? XS.Zd() : null);
        return false;
    }

    public static boolean EW(Context context, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str, boolean z, String str2) {
        if (TextUtils.isEmpty(str2) && !com.bytedance.sdk.openadsdk.core.model.rHn.NP(utC)) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(EW(5, utC));
            return false;
        }
        int ktR = utC.ktR();
        if (ktR != 2 && ktR != 8) {
            com.bytedance.sdk.component.utils.NP.EW(context, EW(context, str2, utC, i, pAGNativeAd, pangleAd, str, z), null);
            EW = false;
            return true;
        }
        return com.bytedance.sdk.openadsdk.utils.du.EW(context, str2, utC, NP.EW.EW);
    }

    public static boolean EW(Context context, String str, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i, String str2, boolean z) {
        try {
            context.startActivity(EW(context, str, utC, i, (PAGNativeAd) null, (PangleAd) null, str2, z));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent EW(Context context, String str, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i, @Nullable PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z) {
        return EW(context, str, utC, i, pAGNativeAd, pangleAd, str2, z, false);
    }

    private static Intent EW(Context context, String str, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i, @Nullable PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z, boolean z2) {
        Intent intent;
        if (!z2 && com.bytedance.sdk.openadsdk.core.model.rHn.NP(utC) && (pAGNativeAd != null || pangleAd != null)) {
            intent = new Intent(context, TTPlayableLandingPageActivity.class);
            intent.putExtra("ad_pending_download", EW(utC, z));
            String ypP = com.bytedance.sdk.openadsdk.core.model.rHn.ypP(utC);
            if (!TextUtils.isEmpty(ypP)) {
                if (ypP.contains("?")) {
                    str = ypP + "&orientation=portrait";
                } else {
                    str = ypP + "?orientation=portrait";
                }
            }
        } else {
            intent = (z2 || utC.ktR() != 3 || !(utC.Mw() == 2 || (utC.Mw() == 1 && EW)) || utC.aHt()) ? new Intent(context, TTLandingPageActivity.class) : new Intent(context, TTVideoLandingPageLink2Activity.class);
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", utC.Dz());
        intent.putExtra("web_title", utC.OfG());
        intent.putExtra("sdk_version", BuildConfig.VERSION_CODE);
        intent.putExtra("adid", utC.QK());
        intent.putExtra("log_extra", utC.yh());
        com.bytedance.sdk.openadsdk.multipro.NP.EW ew = null;
        intent.putExtra(CampaignEx.JSON_KEY_ICON_URL, utC.vx() == null ? null : utC.vx().EW());
        intent.putExtra("event_tag", str2);
        intent.putExtra("source", i);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, utC.Xlf().toString());
        } else {
            XiW.EW().bTk();
            XiW.EW().EW(utC);
        }
        if (utC.Gx() == 5 || utC.Gx() == 15 || utC.Gx() == 50) {
            if (pAGNativeAd != null) {
                if (pAGNativeAd instanceof EW.InterfaceC0187EW) {
                    ew = ((EW.InterfaceC0187EW) pAGNativeAd).bTk();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.EW.NP.EW.NP) {
                    ew = ((com.bytedance.sdk.openadsdk.EW.NP.EW.NP) pAGNativeAd).NP();
                }
                if (ew != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, ew.EW().toString());
                }
            }
            if ((pangleAd instanceof com.bytedance.sdk.openadsdk.core.lc.bTk) && (ew = ((com.bytedance.sdk.openadsdk.core.lc.bTk) pangleAd).lc()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, ew.EW().toString());
            }
            if (ew != null) {
                intent.putExtra("video_is_auto_play", ew.Zd);
                if (com.bytedance.sdk.component.utils.ypP.Zd()) {
                    ew.EW().toString();
                }
            }
        }
        return intent;
    }

    private static boolean EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, boolean z) {
        if (z && utC != null && utC.ktR() == 4) {
            return com.bytedance.sdk.openadsdk.core.model.rHn.NP(utC);
        }
        return false;
    }
}
