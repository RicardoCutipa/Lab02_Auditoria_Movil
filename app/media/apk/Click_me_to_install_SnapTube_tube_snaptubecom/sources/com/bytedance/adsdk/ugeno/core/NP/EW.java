package com.bytedance.adsdk.ugeno.core.NP;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.core.oIF;
import com.bytedance.adsdk.ugeno.core.ypP;
import com.bytedance.adsdk.ugeno.oIF.seu;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements seu.EW {
    private int EW;
    private ypP NP;
    private AJB Zd;
    private Handler bTk = new seu(Looper.getMainLooper(), this);
    private Context lc;
    private com.bytedance.adsdk.ugeno.NP.lc oA;

    public EW(Context context, AJB ajb, com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        this.lc = context;
        this.Zd = ajb;
        this.oA = lcVar;
    }

    public void EW(ypP ypp) {
        this.NP = ypp;
    }

    public void EW() {
        AJB ajb = this.Zd;
        if (ajb == null) {
            return;
        }
        try {
            int parseInt = Integer.parseInt(com.bytedance.adsdk.ugeno.lc.NP.EW(ajb.lc().optString("delay"), this.oA.AJB()));
            this.EW = parseInt;
            this.bTk.sendEmptyMessageDelayed(1001, parseInt);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oIF.seu.EW
    public void EW(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject lc = this.Zd.lc();
        if (TextUtils.equals(lc.optString("type"), "onAnimation")) {
            String optString = lc.optString("nodeId");
            com.bytedance.adsdk.ugeno.NP.lc lcVar = this.oA;
            com.bytedance.adsdk.ugeno.NP.lc lc2 = lcVar.NP(lcVar).lc(optString);
            new oIF(lc2.seu(), com.bytedance.adsdk.ugeno.core.EW.EW(lc.optJSONObject("animatorSet"), lc2)).EW();
        } else {
            ypP ypp = this.NP;
            if (ypp != null) {
                AJB ajb = this.Zd;
                com.bytedance.adsdk.ugeno.NP.lc lcVar2 = this.oA;
                ypp.EW(ajb, lcVar2, lcVar2);
            }
        }
        this.bTk.removeMessages(1001);
    }
}
