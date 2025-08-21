package com.bytedance.sdk.openadsdk.core.dms.NP;

import com.bytedance.sdk.openadsdk.core.dms.NP.lc;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends lc implements Comparable<NP> {
    private final float EW;

    /* loaded from: classes.dex */
    public static class EW {
        private final String EW;
        private final float NP;
        private lc.EnumC0158lc lc = lc.EnumC0158lc.TRACKING_URL;
        private boolean Zd = false;

        public EW(String str, float f) {
            this.EW = str;
            this.NP = f;
        }

        public NP EW() {
            return new NP(this.NP, this.EW, this.lc, Boolean.valueOf(this.Zd));
        }
    }

    public boolean EW(float f) {
        return this.EW <= f && !oA();
    }

    public JSONObject NP() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", lc());
        jSONObject.put("trackingFraction", this.EW);
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dms.NP.lc
    public void j_() {
        super.j_();
    }

    private NP(float f, String str, lc.EnumC0158lc enumC0158lc, Boolean bool) {
        super(str, enumC0158lc, bool);
        this.EW = f;
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(NP np) {
        if (np != null) {
            float f = this.EW;
            float f2 = np.EW;
            if (f > f2) {
                return 1;
            }
            return f < f2 ? -1 : 0;
        }
        return 1;
    }
}
