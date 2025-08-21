package com.bytedance.sdk.openadsdk.core.dms;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.HashSet;
import java.util.Set;
import net.pubnative.library.request.PubnativeAsset;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private int AJB;
    private String Jjt;
    NP NP;
    private String YB;
    private String Zd;
    private String bTk;
    private double dZO;
    lc lc;
    private String oA;
    private String oIF;
    private int seu;
    Zd EW = new Zd(this);
    private final Set<AJB> ypP = new HashSet();
    private String dms = "VAST_ACTION_BUTTON";
    private boolean Wd = false;

    private JSONArray Mw() {
        JSONArray jSONArray = new JSONArray();
        for (AJB ajb : this.ypP) {
            if (ajb != null) {
                jSONArray.put(ajb.Zd());
            }
        }
        return jSONArray;
    }

    public JSONObject AJB() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("videoTrackers", this.EW.EW());
        NP np = this.NP;
        if (np != null) {
            jSONObject.put("vastIcon", np.EW());
        }
        lc lcVar = this.lc;
        if (lcVar != null) {
            jSONObject.put("endCard", lcVar.EW());
        }
        jSONObject.put("title", this.Zd);
        jSONObject.put(PubnativeAsset.DESCRIPTION, this.oA);
        jSONObject.put("clickThroughUrl", this.bTk);
        jSONObject.put("videoUrl", this.oIF);
        jSONObject.put("videDuration", this.dZO);
        jSONObject.put(Format.Fields.TAG, this.YB);
        jSONObject.put("videoWidth", this.seu);
        jSONObject.put("videoHeight", this.AJB);
        jSONObject.put("viewabilityVendor", Mw());
        return jSONObject;
    }

    public Zd EW() {
        return this.EW;
    }

    public void Jjt() {
        this.Wd = true;
    }

    public NP NP() {
        return this.NP;
    }

    public Set<AJB> Wd() {
        return this.ypP;
    }

    public String YB() {
        return this.YB;
    }

    public String Zd() {
        return this.Zd;
    }

    public String bTk() {
        return this.bTk;
    }

    public double dZO() {
        return this.dZO;
    }

    public int dms() {
        return this.AJB;
    }

    public lc lc() {
        return this.lc;
    }

    public String oA() {
        return this.oA;
    }

    public String oIF() {
        return this.oIF;
    }

    public String seu() {
        lc lcVar;
        String str = this.bTk;
        if (!TextUtils.isEmpty(this.Jjt)) {
            String str2 = this.Jjt;
            this.Jjt = null;
            return str2;
        }
        String str3 = this.dms;
        str3.hashCode();
        if (!str3.equals("VAST_ICON")) {
            if (str3.equals("VAST_END_CARD") && (lcVar = this.lc) != null && !TextUtils.isEmpty(lcVar.dZO)) {
                str = this.lc.dZO;
            }
        } else {
            NP np = this.NP;
            if (np != null && !TextUtils.isEmpty(np.dZO)) {
                str = this.NP.dZO;
            }
        }
        this.dms = "VAST_ACTION_BUTTON";
        return str;
    }

    public int ypP() {
        return this.seu;
    }

    public void EW(NP np) {
        if (np != null) {
            np.EW(this.oIF);
        }
        this.NP = np;
    }

    public void NP(String str) {
        this.oA = str;
    }

    public void Zd(String str) {
        this.oIF = str;
    }

    public void bTk(String str) {
        this.YB = str;
        this.EW.EW(str);
    }

    public void lc(String str) {
        this.bTk = str;
    }

    public void oA(String str) {
        this.dms = str;
    }

    public void oIF(String str) {
        this.Jjt = str;
    }

    public void NP(int i) {
        this.AJB = i;
    }

    public void EW(lc lcVar) {
        if (lcVar != null) {
            lcVar.EW(this.oIF);
        }
        this.lc = lcVar;
    }

    public void EW(String str) {
        this.Zd = str;
    }

    public void EW(double d) {
        this.dZO = d;
    }

    public static EW EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        EW ew = new EW();
        ew.EW.EW(jSONObject.optJSONObject("videoTrackers"));
        ew.NP = NP.EW(jSONObject.optJSONObject("vastIcon"));
        ew.lc = lc.NP(jSONObject.optJSONObject("endCard"));
        ew.Zd = jSONObject.optString("title");
        ew.oA = jSONObject.optString(PubnativeAsset.DESCRIPTION);
        ew.bTk = jSONObject.optString("clickThroughUrl");
        ew.oIF = jSONObject.optString("videoUrl");
        ew.dZO = jSONObject.optDouble("videDuration");
        ew.YB = jSONObject.optString(Format.Fields.TAG);
        ew.seu = jSONObject.optInt("videoWidth");
        ew.seu = jSONObject.optInt("videoHeight");
        ew.ypP.addAll(AJB.EW(jSONObject.optJSONArray("viewabilityVendor")));
        return ew;
    }

    public void EW(UtC utC) {
        this.EW.EW(utC);
        NP np = this.NP;
        if (np != null) {
            np.EW(utC);
        }
        lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.EW(utC);
        }
    }

    public void EW(int i) {
        this.seu = i;
    }

    public void EW(Set<AJB> set) {
        if (set == null || set.size() <= 0) {
            return;
        }
        this.ypP.addAll(set);
    }
}
