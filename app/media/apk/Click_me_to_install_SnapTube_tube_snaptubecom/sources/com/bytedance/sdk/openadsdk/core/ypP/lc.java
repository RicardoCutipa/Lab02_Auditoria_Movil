package com.bytedance.sdk.openadsdk.core.ypP;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.ypP;
import com.google.android.gms.common.internal.ImagesContract;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import net.pubnative.library.request.PubnativeAsset;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private static String EW = "";

    public static boolean EW(int i) {
        return i == 10 || i == 9;
    }

    public static boolean NP(UtC utC) {
        if (utC == null || utC.rkJ() != 10) {
            return false;
        }
        return true;
    }

    private static JSONArray lc(UtC utC) {
        try {
            UtC.EW Uo = utC.Uo();
            if (Uo != null) {
                JSONObject jSONObject = new JSONObject(Uo.YB());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("original_price", Double.valueOf(jSONObject.optDouble("original_price", 0.0d)));
                jSONObject2.putOpt("price_unit", jSONObject.optString("price_unit"));
                jSONObject2.putOpt("discount", Double.valueOf(jSONObject.optDouble("discount", 0.0d)));
                jSONObject2.putOpt("product_name", jSONObject.optString("dpa_product_name"));
                jSONObject2.putOpt(PubnativeAsset.DESCRIPTION, jSONObject.optString("dpa_description"));
                JSONArray optJSONArray = jSONObject.optJSONArray("dpa_images");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    jSONObject2.putOpt(AppearanceType.IMAGE, optJSONArray.get(0));
                }
                jSONObject2.putOpt("brand_name", jSONObject.optString("dpa_brand_name"));
                jSONObject2.putOpt("sale_price_i18n", Integer.valueOf(jSONObject.optInt("sale_price_i18n")));
                jSONObject2.putOpt("real_price", Double.valueOf(jSONObject.optDouble("real_price", 0.0d)));
                jSONObject2.put("button_text", utC.sq());
                JSONArray jSONArray = new JSONArray();
                JSONArray optJSONArray2 = jSONObject.optJSONArray("dpa_related_products");
                if (optJSONArray2 != null) {
                    jSONArray.put(jSONObject2);
                    for (int i = 0; i < optJSONArray2.length(); i++) {
                        try {
                            JSONObject jSONObject3 = optJSONArray2.getJSONObject(i);
                            jSONObject3.put("button_text", utC.sq());
                            jSONArray.put(jSONObject3);
                        } catch (Throwable unused) {
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static JSONObject EW(UtC utC, String str) {
        JSONObject Xlf = utC.Xlf();
        try {
            Xlf.put("show_dislike", utC.YG());
            Xlf.put("language", ypP.NP());
            if ("open_ad".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                String bTk = seu.NP().bTk();
                int oIF = seu.NP().oIF();
                jSONObject.put("app_name", bTk);
                jSONObject.put("app_icon_id", "@".concat(String.valueOf(oIF)));
                Xlf.put("open_app_info", jSONObject);
            }
            Xlf.put("os", "Android");
            JSONArray lc = lc(utC);
            if (lc != null) {
                Xlf.put("dpa_data", lc);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("UgenUtils", "parseUGenDataInfo exception", th.getMessage());
        }
        return Xlf;
    }

    public static boolean EW(UtC utC) {
        return utC != null && utC.rkJ() == 7;
    }

    public static String EW() {
        return EW;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static JSONObject EW(UtC utC, com.bytedance.sdk.openadsdk.core.ypP.oA.lc lcVar) {
        UtC.EW Uo;
        JSONObject jSONObject;
        lcVar.EW("ad");
        String str = "";
        EW = "";
        ?? r4 = 0;
        try {
            Uo = utC.Uo();
            if (Uo != null) {
                str = Uo.PS();
                if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(Uo.Mw()) && !TextUtils.isEmpty(Uo.bTk())) {
                    str = com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW().EW("ad", Uo.bTk(), Uo.Mw());
                }
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (JSONException unused) {
                }
                try {
                    EW = "getTemplate success";
                    lcVar.NP(ImagesContract.LOCAL);
                    return jSONObject;
                } catch (JSONException unused2) {
                    String concat = "parse json exception data is ".concat(String.valueOf(str));
                    EW = concat;
                    lcVar.EW(2, concat, ImagesContract.LOCAL);
                    return null;
                }
            }
            String str2 = "local data is null id is " + Uo.bTk() + " md5 is " + Uo.Mw();
            EW = str2;
            lcVar.EW(3, str2, "net");
            return null;
        } catch (Throwable th2) {
            r4 = Uo;
            th = th2;
            String str3 = "get template error " + th.getMessage();
            EW = str3;
            lcVar.EW(2, str3, ImagesContract.LOCAL);
            return r4;
        }
    }
}
