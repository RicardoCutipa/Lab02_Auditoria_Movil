package com.bytedance.sdk.openadsdk.mediation;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc;
import com.mopub.mraid.ImpressionData;
import java.util.HashMap;
/* loaded from: classes.dex */
public class NP extends PAGRevenueInfo {
    private final lc EW;
    private final String NP;
    private HashMap<String, String> Zd = null;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW lc;

    public NP(lc lcVar, String str) {
        this.EW = lcVar;
        this.NP = str;
    }

    public PAGAdEcpmInfo EW(HashMap<String, String> hashMap) {
        this.Zd = hashMap;
        if (this.EW != null) {
            if (this.NP.equals("Native")) {
                return EW(this.lc.seu(), this.lc.Mw(), this.lc.PS(), this.lc.UtC(), this.Zd);
            }
            return EW(this.EW.NP(), this.EW.lc(), this.EW.Zd(), this.EW.oA(), this.Zd);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo
    public PAGAdEcpmInfo getShowEcpm() {
        if (this.EW != null) {
            if (this.NP.equals("Native")) {
                return EW(this.lc.seu(), this.lc.Mw(), this.lc.PS(), this.lc.UtC(), this.Zd);
            }
            return EW(this.EW.NP(), this.EW.lc(), this.EW.Zd(), this.EW.oA(), this.Zd);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo
    public PAGAdEcpmInfo getWinEcpm() {
        if (this.EW != null) {
            if (this.NP.equals("Native")) {
                return EW(this.lc.AJB(), this.lc.Mw(), this.lc.PS(), this.lc.UtC(), null);
            }
            return EW(this.EW.EW(), this.EW.lc(), this.EW.Zd(), this.EW.oA(), null);
        }
        return null;
    }

    public NP(lc lcVar, String str, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew) {
        this.EW = lcVar;
        this.NP = str;
        this.lc = ew;
    }

    private PAGAdEcpmInfo EW(Zd zd, String str, String str2, String str3, HashMap<String, String> hashMap) {
        if (zd != null) {
            String lc = zd.lc();
            String oIF = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().oIF();
            if (!TextUtils.isEmpty(lc)) {
                try {
                    if (hashMap != null) {
                        String str4 = hashMap.get("cpm");
                        String str5 = hashMap.get(ImpressionData.CURRENCY);
                        r5 = TextUtils.isEmpty(str4) ? -1.0d : Double.parseDouble(str4);
                        if (!TextUtils.isEmpty(str5)) {
                            oIF = str5;
                        }
                    } else {
                        r5 = Double.parseDouble(lc);
                        if (r5 > 0.0d) {
                            r5 /= 100.0d;
                        }
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA(PAGUserInfoForSegment.TAG, "getEcpmFail: ", th.getMessage());
                }
            }
            return new PAGAdEcpmInfo(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().bTk(), this.EW.oIF(), this.NP, zd.EW(), zd.NP(), zd.Zd(), oIF, r5, str, str2, str3);
        }
        return null;
    }
}
