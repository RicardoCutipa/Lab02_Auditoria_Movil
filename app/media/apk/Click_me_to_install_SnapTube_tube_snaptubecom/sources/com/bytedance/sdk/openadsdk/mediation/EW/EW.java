package com.bytedance.sdk.openadsdk.mediation.EW;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleAdapterUtils;
import com.bytedance.sdk.openadsdk.mediation.dZO.bTk;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    public static String EW = "tt_msdk_adslot_info";
    public static String NP = "tt_msdk_water_orgin_type";
    public static String Zd = "tt_msdk_water_fall_ab_test";
    public static String bTk = "tt_msdk_client_req_id";
    public static String lc = "tt_msdk_water_sub_ad_type";
    public static String oA = "tt_msdk_theme_status";
    private static final EW oIF = new EW();
    private Map<String, PAGMAdapter> dZO = new ConcurrentHashMap();
    private Map<String, PAGMAdapter> seu = new ConcurrentHashMap();

    public static EW EW() {
        return oIF;
    }

    private PAGMAdapter lc(String str) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW NP2 = com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().NP(str);
        String str2 = "";
        boolean z = false;
        if (NP2 != null) {
            try {
                String NP3 = NP2.lc().NP();
                if (!TextUtils.isEmpty(NP3)) {
                    Class.forName(NP3);
                    z = true;
                    str2 = NP3;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        if (!z) {
            str2 = NP.EW(str);
        }
        return (PAGMAdapter) Class.forName(str2).newInstance();
    }

    public synchronized PAGMAdapter NP(String str) {
        PAGMAdapter pAGMAdapter;
        PAGMAdapter pAGMAdapter2;
        try {
            pAGMAdapter2 = (!this.seu.containsKey(str) || this.seu.get(str) == null) ? null : this.seu.get(str);
            if (pAGMAdapter2 == null) {
                try {
                    pAGMAdapter2 = lc(str);
                    if (pAGMAdapter2 != null) {
                        this.seu.put(str, pAGMAdapter2);
                    }
                } catch (Throwable th) {
                    pAGMAdapter = pAGMAdapter2;
                    th = th;
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "Get adapter fail, errorMsg: " + th.getMessage());
                    bTk.EW(str, (com.bytedance.sdk.openadsdk.mediation.lc.lc) null, (com.bytedance.sdk.openadsdk.mediation.NP.lc) null, (Jjt) null, new com.bytedance.sdk.openadsdk.mediation.NP.EW(49013, "Get adapter fail, errorMsg: " + th.getMessage()));
                    pAGMAdapter2 = pAGMAdapter;
                    return pAGMAdapter2;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            pAGMAdapter = null;
        }
        return pAGMAdapter2;
    }

    public JSONObject Zd() {
        JSONObject jSONObject = new JSONObject();
        for (String str : NP.EW()) {
            PAGMAdapter EW2 = EW().EW(str);
            if (EW2 != null) {
                try {
                    jSONObject.put(str, EW2.getAdapterVersion());
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }

    public synchronized PAGMAdapter EW(String str) {
        PAGMAdapter pAGMAdapter;
        pAGMAdapter = null;
        try {
            if (this.dZO.containsKey(str) && this.dZO.get(str) != null) {
                pAGMAdapter = this.dZO.get(str);
            }
            if (pAGMAdapter == null && (pAGMAdapter = lc(str)) != null) {
                this.dZO.put(str, pAGMAdapter);
            }
        } finally {
            return pAGMAdapter;
        }
        return pAGMAdapter;
    }

    public void EW(Context context, Jjt jjt, Map<String, Object> map, PAGMRtbCallback pAGMRtbCallback) {
        try {
            PAGMAdapter EW2 = EW(jjt.Wd());
            if (EW2 != null) {
                EW2.getBiddingToken(EW(context, EW2, jjt, map), pAGMRtbCallback);
            } else {
                pAGMRtbCallback.onFailure(new PAGMErrorModel(70003, "get adn adapter fail"));
            }
        } catch (Throwable th) {
            pAGMRtbCallback.onFailure(new PAGMErrorModel(70003, "get bidding token crash: " + th.getMessage()));
        }
    }

    public Map<String, PAGMAdapter> NP() {
        return this.dZO;
    }

    public JSONObject lc() {
        JSONObject jSONObject = new JSONObject();
        for (String str : NP.EW()) {
            PAGMAdapter EW2 = EW().EW(str);
            if (EW2 != null) {
                try {
                    jSONObject.put(str, EW2.getSDKVersionInfo());
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMAdapterManager", th.getMessage());
                }
            }
        }
        return jSONObject;
    }

    private PAGMRtbConfiguration EW(Context context, @NonNull PAGMAdapter pAGMAdapter, Jjt jjt, Map<String, Object> map) {
        return new PAGMRtbConfiguration(context, EW(jjt, map), EW(pAGMAdapter, map));
    }

    private Bundle EW(Jjt jjt, Map<String, Object> map) {
        Bundle EW2 = EW(jjt.xW());
        EW2.putString("adn_slot_id", jjt.Mw());
        EW2.putInt("ad_type", jjt.ypP());
        return EW2;
    }

    public static int EW(Map<String, Object> map) {
        if (map != null && map.containsKey("key_mute_status")) {
            Object obj = map.get("key_mute_status");
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return -1;
    }

    public static Bundle EW(@NonNull PAGMAdapter pAGMAdapter, Map<String, Object> map) {
        try {
            Bundle bundle = (Bundle) map.get("publisher_bundle");
            if (bundle == null) {
                return new Bundle();
            }
            Bundle bundle2 = bundle.getBundle(pAGMAdapter.getClass().getName());
            return bundle2 != null ? bundle2 : new Bundle();
        } catch (Throwable unused) {
            return new Bundle();
        }
    }

    public static Bundle EW(int i, String str, JSONObject jSONObject, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.lc EW2 = com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().EW(str);
        JSONObject jSONObject2 = null;
        JSONObject EW3 = (EW2 == null || i != 1) ? null : EW2.EW();
        if (EW3 != null) {
            try {
                jSONObject2 = new JSONObject(EW3.toString());
            } catch (JSONException unused) {
            }
            if (jSONObject != null && jSONObject2 != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    try {
                        String next = keys.next();
                        jSONObject2.put(next, jSONObject.opt(next));
                    } catch (JSONException unused2) {
                    }
                }
            }
            jSONObject = jSONObject2;
        }
        Bundle EW4 = EW(jSONObject);
        if (map != null) {
            EW4.putString(PAGMConst.KEY_MEDIATION_LINK_ID, String.valueOf(map.get(PAGMConst.KEY_MEDIATION_LINK_ID)));
            EW4.putString(PAGMConst.KEY_MEDIATION_REQ_ID, String.valueOf(map.get(PAGMConst.KEY_MEDIATION_REQ_ID)));
            EW4.putString(PAGMConst.KEY_MEDIATION_PRIME_RIT, String.valueOf(map.get(PAGMConst.KEY_MEDIATION_PRIME_RIT)));
            try {
                EW4.putInt(VungleAdapterUtils.KEY_SUB_AD_TYPE, ((Integer) map.get("tt_ad_sub_type")).intValue());
                EW4.putLong(PAGMConst.KEY_MEDIATION_WATERFALL_ID, ((Long) map.get(PAGMConst.KEY_MEDIATION_WATERFALL_ID)).longValue());
            } catch (Throwable unused3) {
            }
            EW4.putString(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION, String.valueOf(map.get(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION)));
            Object obj = map.get(PAGMConst.KEY_MEDIATION_BIDDING_PARAMS);
            if (obj instanceof String) {
                EW4.putString(PAGMConst.KEY_MEDIATION_BIDDING_PARAMS, String.valueOf(obj));
            }
            try {
                Object obj2 = map.get("key_mediation_rit_req_type");
                if (obj2 instanceof Integer) {
                    EW4.putInt(PAGMConst.KEY_MEDIATION_REQ_TYPE, ((Integer) obj2).intValue());
                }
            } catch (Exception unused4) {
            }
        }
        EW4.putString("adn_name", str);
        return EW4;
    }

    public static Bundle EW(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    bundle.putString(next, jSONObject.getString(next));
                }
            } catch (Throwable unused) {
            }
        }
        return bundle;
    }

    @NonNull
    public JSONArray EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, Context context, Jjt jjt) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONArray.put(jSONObject);
        if (lcVar != null && context != null && jjt != null) {
            try {
                PAGMAdapter EW2 = EW(jjt.Wd());
                if (EW2 != null) {
                    PAGMBannerSize mappingSize = PAGMBannerUtils.mappingSize(EW(1, jjt.Wd(), jjt.xW(), (Map<String, Object>) null), new PAGMBannerSize(lcVar.UtC(), lcVar.du()), EW2.supportBannerSizeCollection(context));
                    if (mappingSize != null) {
                        jSONObject.put("width", mappingSize.getWidth());
                        jSONObject.put("height", mappingSize.getHeight());
                    } else {
                        jSONObject.put("width", -1);
                        jSONObject.put("height", -1);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return jSONArray;
    }
}
