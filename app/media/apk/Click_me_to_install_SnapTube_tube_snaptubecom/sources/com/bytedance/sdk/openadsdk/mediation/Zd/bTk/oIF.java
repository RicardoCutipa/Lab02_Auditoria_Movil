package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ad.guardian.GuardianManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF extends Zd {
    private EW AJB;
    private List<oA> bTk;
    private final String dZO;
    private String oIF;
    private final String seu;

    /* loaded from: classes.dex */
    public static class EW {
        public String EW;
        public String NP;
        public String lc;

        public EW(String str, String str2, String str3) {
            this.EW = str;
            this.NP = str2;
            this.lc = str3;
        }
    }

    public oIF(String str, String str2, String str3, String str4, int i, String str5) {
        super(str, str2, str3, str4, i);
        this.dZO = GuardianManager.COUNT;
        this.seu = "effective_time";
        this.oIF = str5;
        if (!TextUtils.isEmpty(str2)) {
            this.AJB = new EW("freq", TtmlNode.TAG_SPAN, "rule_id");
        } else {
            this.AJB = new EW("waterfall_show_freq", "waterfall_show_span", "waterfall_show_rule_id");
        }
    }

    public void EW(String str, int i) {
        for (oA oAVar : dms()) {
            if (TextUtils.equals(oAVar.lc(), str)) {
                oAVar.NP(i);
                return;
            }
        }
    }

    public String YB() {
        try {
            JSONArray jSONArray = new JSONArray(this.oIF);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                jSONObject.put(GuardianManager.COUNT, 0);
                jSONObject.put("effective_time", bTk.EW(jSONObject.getLong(this.AJB.NP)));
            }
            this.oIF = jSONArray.toString();
        } catch (JSONException unused) {
        }
        return this.oIF;
    }

    public synchronized List<oA> dms() {
        oIF AJB;
        List<oA> list = this.bTk;
        if (list != null && list.size() != 0) {
            return this.bTk;
        }
        this.bTk = new ArrayList();
        if (this.oIF == null && (AJB = dms.EW().AJB(this.EW)) != null) {
            this.oIF = AJB.oIF;
        }
        if (TextUtils.isEmpty(this.oIF)) {
            return this.bTk;
        }
        try {
            JSONArray jSONArray = new JSONArray(this.oIF);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                oA oAVar = new oA();
                String string = jSONObject.getString(this.AJB.lc);
                if (!TextUtils.isEmpty(string)) {
                    oAVar.EW(jSONObject.optInt(this.AJB.EW));
                    oAVar.EW(jSONObject.optLong(this.AJB.NP));
                    oAVar.EW(string);
                    if (jSONObject.has(GuardianManager.COUNT)) {
                        oAVar.NP(jSONObject.optInt(GuardianManager.COUNT));
                    }
                    if (jSONObject.has("effective_time")) {
                        oAVar.NP(jSONObject.optLong("effective_time"));
                    }
                    this.bTk.add(oAVar);
                }
            }
        } catch (JSONException unused) {
        }
        if (this.bTk.size() > 0) {
            Collections.sort(this.bTk, new Comparator<oA>() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF.1
                @Override // java.util.Comparator
                /* renamed from: EW */
                public int compare(oA oAVar2, oA oAVar3) {
                    int i2 = ((oAVar2.NP() - oAVar3.NP()) > 0L ? 1 : ((oAVar2.NP() - oAVar3.NP()) == 0L ? 0 : -1));
                    if (i2 == 0) {
                        return 0;
                    }
                    if (i2 > 0) {
                        return 1;
                    }
                    return -1;
                }
            });
        }
        return this.bTk;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.bTk.Zd
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.EW + "', showRulesVersion='" + this.lc + "', timingMode=" + this.oA + "}IntervalFreqctlBean{freqctlRules=" + this.bTk + ", freqctlRulesJson='" + this.oIF + "'}";
    }

    public String ypP() {
        try {
            JSONArray jSONArray = new JSONArray();
            for (oA oAVar : dms()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(this.AJB.EW, oAVar.EW());
                jSONObject.put(this.AJB.NP, oAVar.NP());
                jSONObject.put(this.AJB.lc, oAVar.lc());
                jSONObject.put(GuardianManager.COUNT, oAVar.oA());
                jSONObject.put("effective_time", oAVar.Zd());
                jSONArray.put(jSONObject);
            }
            this.oIF = jSONArray.toString();
        } catch (JSONException unused) {
        }
        return this.oIF;
    }

    public void EW(String str, long j) {
        for (oA oAVar : dms()) {
            if (TextUtils.equals(oAVar.lc(), str)) {
                oAVar.NP(j);
                return;
            }
        }
    }
}
