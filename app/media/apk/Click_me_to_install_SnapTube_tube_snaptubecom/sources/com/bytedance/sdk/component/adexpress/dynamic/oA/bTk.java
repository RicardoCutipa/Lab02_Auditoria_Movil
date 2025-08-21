package com.bytedance.sdk.component.adexpress.dynamic.oA;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.NP.dms;
import com.bytedance.sdk.component.adexpress.dynamic.oA.oA;
import com.snaptube.ads.mraid.SnapAdConstants;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.pubnative.library.request.PubnativeAsset;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk {
    private static HashMap<String, String> oIF;
    private JSONObject EW;
    private JSONObject NP;
    private EW Zd;
    private com.bytedance.sdk.component.adexpress.dynamic.Zd.Zd bTk;
    private com.bytedance.sdk.component.adexpress.dynamic.Zd.lc lc;
    private lc oA;

    /* loaded from: classes.dex */
    public static class EW {
        float EW;
        float NP;
        boolean lc;

        public static EW EW(JSONObject jSONObject) {
            EW ew = new EW();
            if (jSONObject != null) {
                ew.EW = (float) jSONObject.optDouble("width");
                ew.NP = (float) jSONObject.optDouble("height");
                ew.lc = jSONObject.optBoolean("isLandscape");
            }
            return ew;
        }
    }

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        oIF = hashMap;
        hashMap.put("subtitle", PubnativeAsset.DESCRIPTION);
        oIF.put("source", "source|app.app_name");
        oIF.put("screenshot", "dynamic_creative.screenshot");
    }

    public bTk(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.EW = jSONObject;
        this.NP = jSONObject2;
        this.lc = new com.bytedance.sdk.component.adexpress.dynamic.Zd.lc(jSONObject2);
        this.Zd = EW.EW(jSONObject3);
        this.bTk = com.bytedance.sdk.component.adexpress.dynamic.Zd.Zd.EW(jSONObject4);
    }

    private void NP(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        com.bytedance.sdk.component.adexpress.dynamic.Zd.lc lcVar;
        Object EW2;
        Object EW3;
        Object EW4;
        Object EW5;
        if (dzo == null || (lcVar = this.lc) == null || (EW2 = lcVar.EW("image.0.url")) == null) {
            return;
        }
        String valueOf = String.valueOf(EW2);
        if (TextUtils.isEmpty(valueOf) || (EW3 = this.lc.EW("title")) == null) {
            return;
        }
        String valueOf2 = String.valueOf(EW3);
        if (TextUtils.isEmpty(valueOf2) || (EW4 = this.lc.EW(PubnativeAsset.DESCRIPTION)) == null) {
            return;
        }
        String valueOf3 = String.valueOf(EW4);
        if (TextUtils.isEmpty(valueOf3) || (EW5 = this.lc.EW("icon")) == null) {
            return;
        }
        String valueOf4 = String.valueOf(EW5);
        if (TextUtils.isEmpty(valueOf4)) {
            return;
        }
        Object EW6 = this.lc.EW("app.app_name");
        Object EW7 = this.lc.EW("source");
        if (EW6 == null && EW7 == null) {
            return;
        }
        if (EW6 == null) {
            EW6 = EW7;
        }
        String valueOf5 = String.valueOf(EW6);
        if (TextUtils.isEmpty(valueOf5)) {
            return;
        }
        dzo.EW("imageUrl", valueOf);
        dzo.EW("title", valueOf2);
        dzo.EW(PubnativeAsset.DESCRIPTION, valueOf3);
        dzo.EW("icon", valueOf4);
        dzo.EW("app_name", valueOf5);
        dzo.EW(true);
    }

    public com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO EW(double d, int i, double d2, String str, dms dmsVar) {
        JSONObject jSONObject;
        this.lc.EW();
        try {
            jSONObject = new JSONObject(this.bTk.NP);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO EW2 = EW(Zd.EW(this.EW, jSONObject), (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO) null);
        EW(EW2);
        oA oAVar = new oA(d, i, d2, str, dmsVar);
        oA.EW ew = new oA.EW();
        EW ew2 = this.Zd;
        ew.EW = ew2.EW;
        ew.NP = ew2.NP;
        ew.lc = 0.0f;
        oAVar.EW(ew);
        oAVar.EW(EW2, 0.0f, 0.0f);
        oAVar.EW();
        com.bytedance.sdk.component.adexpress.dynamic.Zd.NP np = oAVar.EW;
        if (np.Zd == 65536.0f) {
            return null;
        }
        return np.bTk;
    }

    private void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        int EW2;
        if (dzo == null) {
            return;
        }
        if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc() != null) {
            EW2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().Jjt();
        } else {
            EW2 = com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW());
        }
        int NP = com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), EW2);
        EW ew = this.Zd;
        float min = ew.lc ? ew.EW : Math.min(ew.EW, NP);
        if (this.Zd.NP == 0.0f) {
            dzo.oA(min);
            dzo.AJB().oA().AJB("auto");
            dzo.bTk(0.0f);
            return;
        }
        dzo.oA(min);
        int NP2 = com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW(), com.bytedance.sdk.component.adexpress.Zd.dZO.NP(com.bytedance.sdk.component.adexpress.Zd.EW()));
        EW ew2 = this.Zd;
        dzo.bTk(ew2.lc ? ew2.NP : Math.min(ew2.NP, NP2));
        dzo.AJB().oA().AJB("fixed");
    }

    public com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO EW(JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("type");
        if (TextUtils.equals(optString, "custom-component-vessel")) {
            int optInt = jSONObject.optInt("componentId");
            if (this.bTk != null) {
                lc lcVar = new lc();
                this.oA = lcVar;
                JSONObject EW2 = lcVar.EW(this.bTk.EW, optInt, jSONObject);
                if (EW2 != null) {
                    jSONObject = EW2;
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO EW3 = EW(jSONObject);
        EW3.EW(dzo);
        JSONArray optJSONArray = jSONObject.optJSONArray("children");
        if (optJSONArray == null) {
            EW3.EW((List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO>) null);
            return EW3;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONArray optJSONArray2 = optJSONArray.optJSONArray(i);
            if (optJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(optString, "tag-group")) {
                    length = EW3.AJB().oA().XS();
                } else {
                    length = optJSONArray2.length();
                }
                for (int i2 = 0; i2 < length; i2++) {
                    com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO EW4 = EW(optJSONArray2.optJSONObject(i2), EW3);
                    if (com.bytedance.sdk.component.adexpress.Zd.NP() && "skip-with-time".equals(EW3.AJB().NP()) && !"transparent".equals(EW3.rHn()) && !TextUtils.isEmpty(EW3.rHn())) {
                        EW4.lc(EW3.rHn());
                    }
                    arrayList.add(EW4);
                    arrayList3.add(EW4);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            EW3.EW(arrayList);
        }
        if (arrayList2.size() > 0) {
            EW3.NP(arrayList2);
        }
        return EW3;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO EW(JSONObject jSONObject) {
        String EW2;
        JSONObject jSONObject2;
        String optString = jSONObject.optString("type");
        String optString2 = jSONObject.optString("id");
        JSONObject optJSONObject = jSONObject.optJSONObject("values");
        seu.EW(optString, optJSONObject);
        JSONObject EW3 = seu.EW(optString, seu.EW(jSONObject.optJSONArray("sceneValues")), optJSONObject);
        com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo = new com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO();
        if (TextUtils.isEmpty(optString2)) {
            dzo.NP(String.valueOf(dzo.hashCode()));
        } else {
            dzo.NP(optString2);
        }
        if (optJSONObject != null) {
            NP(dzo);
            dzo.lc((float) optJSONObject.optDouble(SnapAdConstants.KEY_X));
            dzo.Zd((float) optJSONObject.optDouble(SnapAdConstants.KEY_Y));
            dzo.oA((float) optJSONObject.optDouble("width"));
            dzo.bTk((float) optJSONObject.optDouble("height"));
            dzo.oIF(optJSONObject.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.Zd.oA oAVar = new com.bytedance.sdk.component.adexpress.dynamic.Zd.oA();
            oAVar.EW(optString);
            oAVar.NP(optJSONObject.optString("data"));
            oAVar.lc(optJSONObject.optString("dataExtraInfo"));
            com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk EW4 = com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk.EW(optJSONObject);
            oAVar.EW(EW4);
            com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk EW5 = com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk.EW(EW3);
            if (EW5 == null) {
                oAVar.NP(EW4);
            } else {
                oAVar.NP(EW5);
            }
            EW(EW4);
            EW(EW5);
            if (TextUtils.equals(optString, "video-image-budget") && (jSONObject2 = this.NP) != null) {
                EW(oAVar, jSONObject2.optInt("image_mode"));
            }
            String NP = oAVar.NP();
            com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk oA = oAVar.oA();
            if (oIF.containsKey(NP) && !oA.FEW()) {
                oA.fg(oIF.get(NP));
            }
            if (oA.FEW()) {
                EW2 = oAVar.lc();
            } else {
                EW2 = EW(oAVar.lc());
            }
            if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                if (TextUtils.equals(NP, "star") || TextUtils.equals(NP, "text_star")) {
                    EW2 = EW("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(NP, "score-count") || TextUtils.equals(NP, "score-count-type-1") || TextUtils.equals(NP, "score-count-type-2")) {
                    EW2 = EW("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(NP) && EW4.Qz()) {
                    EW2 = EW("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(EW()) && (TextUtils.equals("logo-union", optString) || TextUtils.equals("logo", optString))) {
                oAVar.NP(EW2 + "adx:" + EW());
            } else {
                oAVar.NP(EW2);
            }
            dzo.EW(oAVar);
        }
        return dzo;
    }

    private void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.oA oAVar, int i) {
        int lastIndexOf;
        if (i != 5 && i != 15 && i != 50 && i != 154) {
            oAVar.EW(AppearanceType.IMAGE);
            String EW2 = seu.EW(AppearanceType.IMAGE);
            com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk oA = oAVar.oA();
            oA.fg(EW2);
            oAVar.oIF().fg(EW2);
            String EW3 = seu.EW(AppearanceType.IMAGE, "clickArea");
            if (!TextUtils.isEmpty(EW3)) {
                oA.Jjt(EW3);
                oAVar.oIF().Jjt(EW3);
            }
            JSONObject eg = oA.eg();
            if (eg != null) {
                oA.rHn(eg.optString("imageLottieTosPath"));
                oA.ypP(eg.optBoolean("animationsLoop"));
                oA.XiW(eg.optInt("lottieAppNameMaxLength"));
                oA.MsH(eg.optInt("lottieAdDescMaxLength"));
                oA.PVN(eg.optInt("lottieAdTitleMaxLength"));
            }
            oAVar.NP(EW2);
            if (EW2 != null && (lastIndexOf = EW2.lastIndexOf(".")) > 0) {
                String substring = EW2.substring(0, lastIndexOf);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("width", EW(substring + ".width"));
                    jSONObject.put("height", EW(substring + ".height"));
                } catch (JSONException unused) {
                }
                oAVar.lc(jSONObject.toString());
            }
            oA.bfb();
            return;
        }
        oAVar.EW("video");
        String EW4 = seu.EW("video");
        oAVar.oA().fg(EW4);
        String EW5 = seu.EW("video", "clickArea");
        if (!TextUtils.isEmpty(EW5)) {
            oAVar.oA().Jjt(EW5);
            oAVar.oIF().Jjt(EW5);
        }
        oAVar.oIF().fg(EW4);
        oAVar.NP(EW4);
        oAVar.oA().nv();
    }

    private String EW(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.lc.NP(str2)) {
                String valueOf = String.valueOf(this.lc.EW(str2));
                if (!TextUtils.isEmpty(valueOf)) {
                    return valueOf;
                }
            }
        }
        return "";
    }

    private String EW() {
        com.bytedance.sdk.component.adexpress.dynamic.Zd.lc lcVar = this.lc;
        if (lcVar == null) {
            return "";
        }
        return String.valueOf(lcVar.EW("adx_name"));
    }

    private void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk btk) {
        if (btk == null) {
            return;
        }
        String KW = btk.KW();
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            String lc = com.bytedance.sdk.component.adexpress.Zd.dZO.lc(com.bytedance.sdk.component.adexpress.Zd.EW());
            if ("zh".equals(lc)) {
                lc = "cn";
            }
            if (!TextUtils.isEmpty(lc) && btk.bTk() != null) {
                String optString = btk.bTk().optString(lc);
                if (!TextUtils.isEmpty(optString)) {
                    KW = optString;
                }
            }
        }
        if (TextUtils.isEmpty(KW)) {
            return;
        }
        int indexOf = KW.indexOf("{{");
        int indexOf2 = KW.indexOf("}}");
        if (indexOf >= 0 && indexOf2 >= 0 && indexOf2 >= indexOf) {
            String EW2 = EW(KW.substring(indexOf + 2, indexOf2));
            StringBuilder sb = new StringBuilder(KW.substring(0, indexOf));
            if (!TextUtils.isEmpty(EW2)) {
                sb.append(EW2);
            }
            sb.append(KW.substring(indexOf2 + 2));
            btk.ypP(sb.toString());
            return;
        }
        btk.ypP(KW);
    }
}
