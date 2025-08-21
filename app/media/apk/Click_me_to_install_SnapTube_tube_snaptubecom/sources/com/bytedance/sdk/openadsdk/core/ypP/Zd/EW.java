package com.bytedance.sdk.openadsdk.core.ypP.Zd;

import com.bytedance.adsdk.ugeno.core.Jjt;
import com.bytedance.sdk.component.adexpress.NP.dms;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW extends dms {
    private JSONObject EW;
    private Jjt NP;
    private float Zd;
    private float lc;

    /* renamed from: com.bytedance.sdk.openadsdk.core.ypP.Zd.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0169EW extends dms.EW {
        private JSONObject EW;
        private Jjt NP;
        private float Zd;
        private float lc;

        public C0169EW NP(float f) {
            this.Zd = f;
            return this;
        }

        public C0169EW EW(JSONObject jSONObject) {
            this.EW = jSONObject;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.NP.dms.EW
        /* renamed from: NP */
        public EW EW() {
            return new EW(this);
        }

        public C0169EW EW(Jjt jjt) {
            this.NP = jjt;
            return this;
        }

        public C0169EW EW(float f) {
            this.lc = f;
            return this;
        }
    }

    public EW(C0169EW c0169ew) {
        super(c0169ew);
        this.EW = c0169ew.EW;
        this.NP = c0169ew.NP;
        this.lc = c0169ew.lc;
        this.Zd = c0169ew.Zd;
    }

    public Jjt KW() {
        return this.NP;
    }

    public JSONObject MsH() {
        return this.EW;
    }

    public float PVN() {
        return this.Zd;
    }

    public float XiW() {
        return this.lc;
    }
}
