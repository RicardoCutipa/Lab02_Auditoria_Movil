package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AJB implements com.bytedance.adsdk.EW.NP.NP.EW {
    private com.bytedance.adsdk.EW.NP.NP.EW[] EW;
    private String NP;
    private com.bytedance.adsdk.EW.NP.EW.EW lc;

    public AJB(String str) {
        this.NP = str;
    }

    public void EW(com.bytedance.adsdk.EW.NP.NP.EW[] ewArr) {
        this.EW = ewArr;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public String NP() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.NP);
        sb.append("(");
        com.bytedance.adsdk.EW.NP.NP.EW[] ewArr = this.EW;
        if (ewArr != null && ewArr.length > 0) {
            int i = 0;
            while (true) {
                com.bytedance.adsdk.EW.NP.NP.EW[] ewArr2 = this.EW;
                if (i >= ewArr2.length) {
                    break;
                }
                sb.append(ewArr2[i].NP());
                sb.append(RequestTimeModel.DELIMITER);
                i++;
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        com.bytedance.adsdk.EW.NP.EW.EW ew = new com.bytedance.adsdk.EW.NP.EW.EW();
        this.lc = ew;
        ew.EW(this.NP);
        Object[] objArr = new Object[this.EW.length];
        int i = 0;
        while (true) {
            com.bytedance.adsdk.EW.NP.NP.EW[] ewArr = this.EW;
            if (i < ewArr.length) {
                com.bytedance.adsdk.EW.NP.NP.EW ew2 = ewArr[i];
                if (ew2 != null) {
                    objArr[i] = ew2.EW(map);
                }
                i++;
            } else {
                this.lc.EW(objArr);
                return com.bytedance.adsdk.EW.oIF.EW(this.NP).EW(map.get("default_key"), objArr);
            }
        }
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public com.bytedance.adsdk.EW.NP.Zd.oA EW() {
        return com.bytedance.adsdk.EW.NP.Zd.NP.METHOD;
    }
}
