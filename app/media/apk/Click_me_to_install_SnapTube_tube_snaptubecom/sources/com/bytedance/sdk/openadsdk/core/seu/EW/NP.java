package com.bytedance.sdk.openadsdk.core.seu.EW;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.EW;
import com.bytedance.sdk.openadsdk.core.model.Jjt;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.XiW;
import com.bytedance.sdk.openadsdk.core.model.du;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.ypP;
import com.bytedance.sdk.openadsdk.core.ypP.oA.lc;
import com.google.android.gms.common.internal.ImagesContract;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.pubnative.library.request.PubnativeAsset;
import o.e05;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    public static String EW = "https://pag_open_icon_id/appicon.png";
    private static String NP = "";

    public static String EW() {
        return NP;
    }

    public static boolean NP() {
        return true;
    }

    public static JSONObject EW(float f, float f2, boolean z, @NonNull UtC utC) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "android");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f);
            jSONObject2.put("height", f2);
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            if ((utC instanceof du) && ((du) utC).FD()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("choose_ui_data", jSONObject3);
                EW.C0161EW hN = ((du) utC).hN();
                JSONObject NP2 = hN.NP();
                if (TextUtils.isEmpty(hN.seu())) {
                    NP2.put("data", NP(hN));
                }
                jSONObject3.put("tpl_info", NP2);
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("creatives", jSONArray);
                for (UtC utC2 : ((du) utC).NS()) {
                    JSONObject EW2 = EW(false, utC2);
                    if (EW2 != null) {
                        EW2.put("template_Plugin", NP(utC2.Uo()));
                        EW2.put("diff_template_Plugin", EW(utC2.Uo()));
                        jSONArray.put(EW2);
                    }
                }
                return jSONObject;
            }
            jSONObject.put("creative", EW(false, utC));
            jSONObject.put("template_Plugin", NP(utC.Uo()));
            jSONObject.put("diff_template_Plugin", EW(utC.Uo()));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private static JSONObject NP(UtC utC) {
        JSONObject jSONObject = new JSONObject();
        try {
            DF.EW(jSONObject, utC);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String NP(UtC.EW ew) {
        com.bytedance.sdk.component.adexpress.EW.lc.NP lc;
        if (ew != null) {
            String seu = ew.seu();
            return (!TextUtils.isEmpty(seu) || (lc = com.bytedance.sdk.component.adexpress.EW.NP.NP.lc(ew.bTk())) == null) ? seu : lc.oA();
        }
        return "";
    }

    public static JSONObject EW(float f, float f2, boolean z, @NonNull UtC utC, String str, lc lcVar) {
        NP = "";
        JSONObject jSONObject = null;
        if (utC == null) {
            return null;
        }
        try {
            jSONObject = utC.Xlf();
            EW(jSONObject, utC, str);
            JSONObject NP2 = DF.NP(utC);
            NP2.put("language", ypP.NP());
            jSONObject.put("xSetting", NP2);
            jSONObject.put("xAdInfo", EW(str, NP(utC), utC));
            JSONObject jSONObject2 = new JSONObject();
            DF.NP(jSONObject2);
            jSONObject2.put("platform", "android");
            jSONObject.put("xAppInfo", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("width", f);
            jSONObject3.put("height", f2);
            if (z) {
                jSONObject3.put("isLandscape", true);
            }
            jSONObject.put("xSize", jSONObject3);
            lcVar.EW("adv3");
            XiW uZU = utC.uZU();
            if (uZU != null) {
                String Zd = uZU.Zd();
                if (!TextUtils.isEmpty(Zd)) {
                    jSONObject.put("xTemplate", new JSONObject(Zd));
                    NP = "getTemplate success by local data";
                    lcVar.NP(ImagesContract.LOCAL);
                } else {
                    String EW2 = com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW().EW("adv3", uZU.EW(), uZU.NP());
                    if (!TextUtils.isEmpty(EW2)) {
                        jSONObject.put("xTemplate", new JSONObject(EW2));
                        NP = "getTemplate success by db data";
                        lcVar.NP(ImagesContract.LOCAL);
                    } else {
                        String str2 = "local db data is null id is " + uZU.EW() + " md5 is " + uZU.NP();
                        NP = str2;
                        lcVar.EW(3, str2, "net");
                    }
                }
            }
        } catch (Exception e) {
            String str3 = "load template exception " + e.getMessage();
            NP = str3;
            lcVar.EW(3, str3, "net");
        }
        return jSONObject;
    }

    private static void EW(JSONObject jSONObject, UtC utC, String str) {
        e05 kso;
        if (utC == null || jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("h265_video")) {
                jSONObject.remove("h265_video");
            }
            if (!jSONObject.has("video") || (kso = utC.kso()) == null) {
                return;
            }
            JSONObject o2 = kso.o();
            if (o2 != null) {
                if ("open_ad".equals(str)) {
                    o2.put("video_duration", PS.Zd().rHn(String.valueOf(utC.KO())));
                } else {
                    o2.put("video_duration", kso.u() * kso.n());
                }
            }
            jSONObject.put("video", o2);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static JSONObject EW(String str, JSONObject jSONObject, UtC utC) {
        if (utC == null) {
            return jSONObject;
        }
        try {
            if ("open_ad".equals(str)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("app_name", seu.NP().bTk());
                int oIF = seu.NP().oIF();
                if (oIF != 0) {
                    int rkJ = utC.rkJ();
                    if (9 == rkJ) {
                        jSONObject2.put("app_icon", EW);
                    } else if (10 == rkJ) {
                        jSONObject2.put("app_icon", "@".concat(String.valueOf(oIF)));
                    }
                }
                jSONObject.put("open_app_info", jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject EW(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray optJSONArray = jSONObject2.optJSONArray("keys");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String optString = optJSONArray.optString(i);
                    if (jSONObject.has(optString)) {
                        jSONObject3.put(optString, jSONObject.opt(optString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String EW(UtC.EW ew) {
        if (ew != null) {
            return ew.AJB();
        }
        return "";
    }

    public static JSONObject EW(boolean z, @NonNull UtC utC) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", utC.sq());
            if (utC.vx() != null) {
                if (utC.vx() != null && !TextUtils.isEmpty(utC.vx().EW())) {
                    jSONObject.put("icon", utC.vx().EW());
                } else {
                    jSONObject.put("icon", "");
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (utC.FEW() != null) {
                for (int i = 0; i < utC.FEW().size(); i++) {
                    Jjt jjt = utC.FEW().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", jjt.lc());
                    jSONObject2.put("width", jjt.NP());
                    jSONObject2.put("url", jjt.EW());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put(AppearanceType.IMAGE, jSONArray);
            jSONObject.put("image_mode", utC.Gx());
            jSONObject.put("interaction_type", utC.ktR());
            jSONObject.put("interaction_method", utC.PS());
            jSONObject.put("is_compliance_template", NP());
            jSONObject.put("title", utC.OfG());
            jSONObject.put(PubnativeAsset.DESCRIPTION, utC.AVU());
            jSONObject.put("source", utC.pi());
            if (utC.XN() != null) {
                jSONObject.put("comment_num", utC.XN().oA());
                jSONObject.put("score", utC.XN().Zd());
                jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, utC.XN().bTk());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, utC.XN().dZO());
            }
            e05 kso = utC.kso();
            if (kso != null) {
                JSONObject o2 = kso.o();
                o2.put("video_duration", kso.u() * kso.n());
                jSONObject.put("video", o2);
            }
            if (utC.Uo() != null) {
                jSONObject.put("dynamic_creative", utC.Uo().YB());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String EW(UtC utC, String str) {
        List<Jjt> FEW;
        if (utC != null && (FEW = utC.FEW()) != null && FEW.size() > 0) {
            for (Jjt jjt : FEW) {
                if (jjt != null && TextUtils.equals(str, jjt.EW())) {
                    return jjt.oIF();
                }
            }
        }
        return null;
    }

    public static Map<String, String> EW(UtC utC) {
        HashMap hashMap = null;
        if (utC == null) {
            return null;
        }
        List<Jjt> FEW = utC.FEW();
        if (FEW != null && FEW.size() > 0) {
            hashMap = new HashMap();
            for (Jjt jjt : FEW) {
                if (jjt != null) {
                    hashMap.put(jjt.EW(), jjt.oIF());
                }
            }
            Jjt vx = utC.vx();
            if (vx != null) {
                hashMap.put(vx.EW(), vx.oIF());
            }
        }
        return hashMap;
    }
}
