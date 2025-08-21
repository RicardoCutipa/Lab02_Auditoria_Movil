package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private boolean AJB;
    private String EW;
    private int NP;
    private C0161EW Zd;
    private String dZO;
    private String dms;
    private String lc;
    private boolean oA;
    private long seu;
    private int ypP;
    private List<UtC> bTk = new ArrayList();
    private List<dZO> oIF = new ArrayList();
    private volatile boolean YB = false;

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0161EW extends UtC.EW {
        private int EW;

        public void EW(int i) {
            this.EW = i;
        }

        public JSONObject NP() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", bTk());
                jSONObject.put("md5", oIF());
                jSONObject.put("url", dZO());
                jSONObject.put("data", seu());
                jSONObject.put("diff_data", AJB());
                jSONObject.put("version", oA());
                jSONObject.put("dynamic_creative", YB());
                jSONObject.put("count_down_time", EW());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        public int EW() {
            return this.EW;
        }

        public static C0161EW EW(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0161EW c0161ew = new C0161EW();
            c0161ew.lc(jSONObject.optString("id"));
            c0161ew.Zd(jSONObject.optString("md5"));
            c0161ew.oA(jSONObject.optString("url"));
            c0161ew.bTk(jSONObject.optString("data"));
            c0161ew.oIF(jSONObject.optString("diff_data"));
            c0161ew.NP(jSONObject.optString("version"));
            c0161ew.dZO(jSONObject.optString("dynamic_creative"));
            c0161ew.EW(jSONObject.optInt("count_down_time"));
            if (EW(c0161ew)) {
                return c0161ew;
            }
            return null;
        }

        private static boolean EW(C0161EW c0161ew) {
            return (c0161ew == null || TextUtils.isEmpty(c0161ew.bTk()) || TextUtils.isEmpty(c0161ew.dZO())) ? false : true;
        }
    }

    public void AJB() {
        this.YB = false;
    }

    public String EW() {
        UtC oA = oA();
        if (oA != null) {
            return oA.xU();
        }
        return "";
    }

    public int NP() {
        return this.NP;
    }

    public boolean YB() {
        if (this.ypP == 1) {
            return true;
        }
        return false;
    }

    public boolean Zd() {
        List<UtC> list = this.bTk;
        return list != null && list.size() > 0;
    }

    public boolean bTk() {
        if (dZO() != null && lc() != null && lc().size() > 1) {
            this.oA = true;
        } else {
            this.oA = false;
            EW((C0161EW) null);
        }
        return this.oA;
    }

    public C0161EW dZO() {
        return this.Zd;
    }

    public String dms() {
        return this.dms;
    }

    public List<UtC> lc() {
        return this.bTk;
    }

    public UtC oA() {
        if (this.bTk.size() > 0) {
            return this.bTk.get(0);
        }
        return null;
    }

    public boolean oIF() {
        return this.AJB;
    }

    public boolean seu() {
        return this.YB;
    }

    @Nullable
    public JSONObject ypP() {
        try {
            JSONObject jSONObject = new JSONObject();
            C0161EW dZO = dZO();
            if (dZO != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject NP = dZO.NP();
                if (NP != null) {
                    jSONObject2.put("tpl_info", NP);
                    jSONObject.put("choose_ui_data", jSONObject2);
                }
            }
            List<UtC> list = this.bTk;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.bTk.size(); i++) {
                    jSONArray.put(this.bTk.get(i).Xlf());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("is_choose_ad_original", this.AJB);
            jSONObject.put("multi_ad_style", this.ypP);
            jSONObject.put("request_id", this.EW);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("AdInfo", "toJsonObj: ", th);
            return null;
        }
    }

    public void NP(String str) {
        this.lc = str;
    }

    public void Zd(String str) {
        this.dms = str;
    }

    public void lc(String str) {
        this.dZO = str;
    }

    public void NP(int i) {
        this.ypP = i;
    }

    public static EW NP(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            EW ew = new EW();
            JSONObject optJSONObject = jSONObject.optJSONObject("choose_ui_data");
            if (optJSONObject != null) {
                ew.EW(optJSONObject);
            }
            ew.NP(jSONObject.optInt("multi_ad_style", 0));
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    UtC EW = com.bytedance.sdk.openadsdk.core.NP.EW(optJSONArray.optJSONObject(i));
                    if (EW != null) {
                        EW.seu(ew.YB());
                        arrayList.add(EW);
                    }
                }
                ew.EW(arrayList);
            }
            ew.EW(jSONObject.optBoolean("is_choose_ad_original", false));
            ew.EW(jSONObject.optString("request_id", ""));
            return ew;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("AdInfo", "fromJson: ", th);
            return null;
        }
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void EW(int i) {
        this.NP = i;
    }

    public void EW(UtC utC) {
        this.bTk.add(utC);
    }

    public void EW(List<UtC> list) {
        this.bTk = list;
    }

    public void EW(dZO dzo) {
        this.oIF.add(dzo);
    }

    public void EW(long j) {
        this.seu = j;
    }

    public static Map<String, UtC> EW(EW ew) {
        if (ew == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (UtC utC : ew.lc()) {
            if (!TextUtils.isEmpty(utC.Dz())) {
                hashMap.put(utC.Dz(), utC);
            }
        }
        if (hashMap.size() != 0) {
            return hashMap;
        }
        return null;
    }

    public void EW(boolean z) {
        this.AJB = z;
    }

    public void EW(C0161EW c0161ew) {
        this.Zd = c0161ew;
        if (c0161ew == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.EW.NP.NP.EW(UtC.EW.EW(c0161ew, ""));
    }

    public void EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        EW(C0161EW.EW(jSONObject.optJSONObject("tpl_info")));
    }
}
