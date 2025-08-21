package com.bytedance.adsdk.EW;

import com.bytedance.adsdk.ugeno.lc.EW;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements com.bytedance.adsdk.ugeno.lc.EW {

    /* renamed from: com.bytedance.adsdk.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0081EW implements EW.InterfaceC0095EW {
        private com.bytedance.adsdk.EW.NP.EW EW;
        private String NP;

        private C0081EW(String str) {
            this.NP = str;
            this.EW = com.bytedance.adsdk.EW.NP.EW.EW(str);
        }

        public static C0081EW EW(String str) {
            return new C0081EW(str);
        }

        @Override // com.bytedance.adsdk.ugeno.lc.EW.InterfaceC0095EW
        public Object EW(JSONObject jSONObject) {
            com.bytedance.adsdk.EW.NP.EW ew = this.EW;
            if (ew == null) {
                return this.NP;
            }
            Object EW = ew.EW(jSONObject);
            if (EW instanceof String) {
                return EW;
            }
            if (EW instanceof com.bytedance.adsdk.EW.NP.EW.EW) {
                return String.valueOf(oIF.EW((com.bytedance.adsdk.EW.NP.EW.EW) EW));
            }
            return String.valueOf(EW);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lc.EW
    public EW.InterfaceC0095EW EW(String str) {
        return C0081EW.EW(str);
    }
}
