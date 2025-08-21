package com.bytedance.sdk.openadsdk.Zd;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements com.bytedance.sdk.component.bTk.EW.Zd.EW.NP {
    private static final Set<String> AJB = new HashSet(Arrays.asList("insight_log"));
    private static final Map<String, String> YB = new HashMap<String, String>() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.1
        {
            put("id", "extra_id");
            put("source", "extra_source");
            put("url", "extra_url");
            put("toolType", "extra_tool_type");
            put("storeOpenType", "store_open_type");
            put("errorCode", "error_code");
            put("md5", "extra_md5");
            put("areaType", "area_type");
            put("rectInfo", "rect_info");
        }
    };
    public final String EW;
    private String Jjt;
    private String Mw;
    protected final JSONObject NP;
    private String PS;
    private String Ps;
    private String UtC;
    private String Wd;
    private long Zd;
    private final String bTk;
    private int dZO;
    private JSONObject dms;
    private String du;
    private String fH;
    private com.bytedance.sdk.openadsdk.Zd.NP.EW fg;
    private boolean lc;
    private long oA;
    private int oIF;
    private String phC;
    private int rHn;
    private int seu;
    private final AtomicBoolean ypP;

    /* renamed from: com.bytedance.sdk.openadsdk.Zd.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0135EW {
        private JSONObject AJB;
        public int EW;
        private com.bytedance.sdk.openadsdk.Zd.NP.EW Jjt;
        private final long Mw;
        private String NP;
        private int PS;
        private int UtC;
        private com.bytedance.sdk.openadsdk.Zd.NP.NP Wd;
        private String YB;
        private String Zd;
        private String bTk;
        private String dZO;
        private String dms;
        private boolean du;
        private String fg;
        private String lc;
        private String oA;
        private String oIF;
        private String seu;
        private final int ypP;

        public C0135EW(long j, UtC utC) {
            this.PS = -1;
            this.UtC = -1;
            this.EW = -1;
            if (utC != null) {
                this.du = rHn.NP(utC);
                this.PS = utC.PS();
                this.UtC = utC.Mw();
                this.EW = utC.Gx();
            }
            this.Mw = j;
            this.ypP = com.bytedance.sdk.component.utils.Jjt.lc(com.bytedance.sdk.openadsdk.core.PS.EW());
        }

        public C0135EW NP(String str) {
            this.lc = str;
            return this;
        }

        public C0135EW Zd(String str) {
            this.oA = str;
            return this;
        }

        public C0135EW bTk(String str) {
            this.seu = str;
            return this;
        }

        public C0135EW dZO(String str) {
            this.fg = str;
            return this;
        }

        public C0135EW lc(String str) {
            this.Zd = str;
            return this;
        }

        public C0135EW oA(String str) {
            this.dZO = str;
            return this;
        }

        public C0135EW oIF(String str) {
            this.oIF = str;
            return this;
        }

        public C0135EW EW(String str) {
            this.dms = str;
            return this;
        }

        public C0135EW EW(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.AJB = jSONObject;
            return this;
        }

        public void EW(com.bytedance.sdk.openadsdk.Zd.NP.EW ew) {
            com.bytedance.sdk.openadsdk.bTk.NP.EW().EW(this.Zd, this.fg, this.oIF, this.lc);
            this.Jjt = ew;
            final EW ew2 = new EW(this);
            try {
                com.bytedance.sdk.openadsdk.Zd.NP.NP np = this.Wd;
                if (np != null) {
                    np.EW(ew2.NP, this.Mw);
                } else {
                    new com.bytedance.sdk.openadsdk.Zd.NP.lc().EW(ew2.NP, this.Mw);
                }
            } catch (Throwable unused) {
            }
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                MP.lc(new com.bytedance.sdk.component.dZO.dZO("dispatchEvent") { // from class: com.bytedance.sdk.openadsdk.Zd.EW.EW.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(ew2);
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(ew2);
            }
        }
    }

    public EW(String str, JSONObject jSONObject) {
        this.bTk = "adiff";
        this.ypP = new AtomicBoolean(false);
        this.dms = new JSONObject();
        this.EW = str;
        this.NP = jSONObject;
    }

    private boolean EW(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, MBridgeConstans.ENDCARD_URL_TYPE_PL) || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.hashCode();
        char c = 65535;
        switch (str2.hashCode()) {
            case 111399750:
                if (str2.equals("umeng")) {
                    c = 0;
                    break;
                }
                break;
            case 278118976:
                if (str2.equals("event_v1")) {
                    c = 1;
                    break;
                }
                break;
            case 278118978:
                if (str2.equals("event_v3")) {
                    c = 2;
                    break;
                }
                break;
            case 1844205361:
                if (str2.equals("app_union")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
                return true;
            default:
                return false;
        }
    }

    private boolean NP(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 111399750:
                if (str.equals("umeng")) {
                    c = 0;
                    break;
                }
                break;
            case 278118976:
                if (str.equals("event_v1")) {
                    c = 1;
                    break;
                }
                break;
            case 278118978:
                if (str.equals("event_v3")) {
                    c = 2;
                    break;
                }
                break;
            case 1844205361:
                if (str.equals("app_union")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
                return true;
            default:
                return false;
        }
    }

    private void bTk() {
        JSONObject jSONObject = this.dms;
        if (jSONObject == null) {
            if (!EW(this.PS, this.Mw, this.Ps)) {
                return;
            }
        } else {
            String optString = jSONObject.optString("value");
            String optString2 = this.dms.optString("category");
            String optString3 = this.dms.optString("log_extra");
            if (EW(this.PS, this.Mw, this.Ps)) {
                if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                    return;
                }
                if (!TextUtils.isEmpty(optString2) && !NP(optString2)) {
                    return;
                }
            } else if ((!TextUtils.isEmpty(optString) && !TextUtils.equals(optString, MBridgeConstans.ENDCARD_URL_TYPE_PL)) || (!TextUtils.isEmpty(this.PS) && !TextUtils.equals(this.PS, MBridgeConstans.ENDCARD_URL_TYPE_PL))) {
                if ((!TextUtils.isEmpty(this.Mw) && NP(this.Mw)) || (!TextUtils.isEmpty(optString2) && NP(optString2))) {
                    if (TextUtils.isEmpty(this.Ps) && TextUtils.isEmpty(optString3)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        this.Zd = com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW.incrementAndGet();
    }

    private void oIF() throws JSONException {
        this.NP.putOpt("app_log_url", this.fH);
        this.NP.putOpt(Format.Fields.TAG, this.Wd);
        this.NP.putOpt("label", this.Jjt);
        this.NP.putOpt("category", this.Mw);
        if (!TextUtils.isEmpty(this.PS)) {
            try {
                this.NP.putOpt("value", Long.valueOf(Long.parseLong(this.PS)));
            } catch (NumberFormatException unused) {
                this.NP.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.du)) {
            try {
                this.NP.putOpt("ext_value", Long.valueOf(Long.parseLong(this.du)));
            } catch (Exception unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.Ps)) {
            this.NP.putOpt("log_extra", this.Ps);
        }
        if (!TextUtils.isEmpty(this.phC)) {
            try {
                this.NP.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.phC)));
            } catch (NumberFormatException unused3) {
            }
        }
        EW(this.NP, this.Jjt);
        try {
            this.NP.putOpt("nt", Integer.valueOf(this.rHn));
        } catch (Exception unused4) {
        }
        Iterator<String> keys = this.dms.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.NP.putOpt(next, this.dms.opt(next));
        }
    }

    public String Zd() {
        return this.EW;
    }

    public JSONObject lc() {
        if (this.ypP.get()) {
            return this.NP;
        }
        try {
            oIF();
        } catch (Throwable unused) {
        }
        if (this.NP.has("ad_extra_data")) {
            Object opt = this.NP.opt("ad_extra_data");
            if (opt != null) {
                try {
                    if (opt instanceof JSONObject) {
                        com.bytedance.sdk.component.utils.ypP.EW("AdEvent", "ad_extra_data is JSONObject");
                        this.NP.put("ad_extra_data", EW((JSONObject) opt).toString());
                    } else if (opt instanceof String) {
                        this.NP.put("ad_extra_data", EW(new JSONObject((String) opt)).toString());
                    }
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.ypP.EW("AdEvent", "json error", e.getMessage());
                }
            }
            this.ypP.set(true);
            return this.NP;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adiff", this.EW);
            if (this.lc) {
                jSONObject.put("interaction_method", this.oIF);
                jSONObject.put("real_interaction_method", this.dZO);
                jSONObject.put("image_mode", this.seu);
            }
            this.NP.put("ad_extra_data", jSONObject.toString());
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.ypP.EW("AdEvent", "json error", e2.getMessage());
        }
        this.ypP.set(true);
        return this.NP;
        return this.NP;
    }

    public boolean oA() {
        Set<String> dms;
        if (this.NP == null || (dms = com.bytedance.sdk.openadsdk.core.PS.Zd().dms()) == null) {
            return false;
        }
        String optString = this.NP.optString("label");
        if (TextUtils.isEmpty(optString)) {
            if (TextUtils.isEmpty(this.Jjt)) {
                return false;
            }
            return dms.contains(this.Jjt);
        }
        return dms.contains(optString);
    }

    private void NP(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : YB.keySet()) {
            try {
                if (jSONObject.has(str)) {
                    Object opt = jSONObject.opt(str);
                    jSONObject.remove(str);
                    jSONObject.put(YB.get(str), opt);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private JSONObject EW(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("adiff")) {
                jSONObject.put("adiff", this.EW);
            }
            if (this.lc) {
                if (!jSONObject.has("interaction_method")) {
                    jSONObject.put("interaction_method", this.oIF);
                }
                if (!jSONObject.has("real_interaction_method")) {
                    jSONObject.put("real_interaction_method", this.dZO);
                }
                if (!jSONObject.has("image_mode")) {
                    jSONObject.put("image_mode", this.seu);
                }
            }
            if (com.bytedance.sdk.openadsdk.fg.EW.EW("replace_log_extra_key", false)) {
                NP(jSONObject);
            }
            jSONObject.put("pangle_client_unique_id", "pangle-" + this.EW + "-" + System.currentTimeMillis());
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("AdEvent", th.getMessage() == null ? "error " : th.getMessage());
            return jSONObject;
        }
    }

    public EW(C0135EW c0135ew) {
        this.bTk = "adiff";
        this.ypP = new AtomicBoolean(false);
        this.dms = new JSONObject();
        if (!TextUtils.isEmpty(c0135ew.NP)) {
            this.EW = c0135ew.NP;
        } else {
            this.EW = com.bytedance.sdk.openadsdk.utils.rHn.EW();
        }
        this.fg = c0135ew.Jjt;
        this.Ps = c0135ew.bTk;
        this.Wd = c0135ew.lc;
        this.Jjt = c0135ew.Zd;
        if (!TextUtils.isEmpty(c0135ew.oA)) {
            this.Mw = c0135ew.oA;
        } else {
            this.Mw = "app_union";
        }
        this.phC = c0135ew.YB;
        this.PS = c0135ew.dZO;
        this.du = c0135ew.seu;
        this.UtC = c0135ew.oIF;
        this.rHn = c0135ew.ypP;
        this.fH = c0135ew.dms;
        this.dms = c0135ew.AJB = c0135ew.AJB != null ? c0135ew.AJB : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.NP = jSONObject;
        if (!TextUtils.isEmpty(c0135ew.dms)) {
            try {
                jSONObject.put("app_log_url", c0135ew.dms);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.ypP.EW("AdEvent", e.getMessage());
            }
        }
        this.oIF = c0135ew.PS;
        this.dZO = c0135ew.UtC;
        this.seu = c0135ew.EW;
        this.lc = c0135ew.du;
        this.oA = System.currentTimeMillis();
        bTk();
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW.NP
    public long NP() {
        return this.Zd;
    }

    public JSONObject EW(boolean z) {
        JSONObject lc = lc();
        try {
            if (z) {
                JSONObject jSONObject = new JSONObject(lc.toString());
                JSONObject optJSONObject = jSONObject.optJSONObject(SnapAdConstants.KEY_PARAMS);
                if (optJSONObject != null) {
                    optJSONObject.remove("app_log_url");
                }
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(lc.toString());
            jSONObject2.remove("app_log_url");
            return jSONObject2;
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("AdEvent", e.getMessage());
            return lc;
        }
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW.NP
    public JSONObject EW(String str) {
        return lc();
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW.NP
    public long EW() {
        return this.oA;
    }

    private static void EW(JSONObject jSONObject, String str) {
        try {
            Set<String> set = AJB;
            if (!set.contains(str) && !set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("AdEvent", th);
        }
    }
}
