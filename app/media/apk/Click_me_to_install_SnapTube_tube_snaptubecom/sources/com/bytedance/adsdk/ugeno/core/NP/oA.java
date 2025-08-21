package com.bytedance.adsdk.ugeno.core.NP;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.core.ypP;
import com.bytedance.adsdk.ugeno.oIF.seu;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA implements seu.EW {
    private boolean EW;
    private int NP;
    private Context Zd;
    private com.bytedance.adsdk.ugeno.NP.lc bTk;
    private ypP lc;
    private AJB oA;
    private Handler oIF = new seu(Looper.getMainLooper(), this);

    public oA(Context context, AJB ajb, com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        this.Zd = context;
        this.oA = ajb;
        this.bTk = lcVar;
    }

    public void EW(ypP ypp) {
        this.lc = ypp;
    }

    public void EW() {
        AJB ajb = this.oA;
        if (ajb == null) {
            return;
        }
        JSONObject lc = ajb.lc();
        try {
            this.NP = Integer.parseInt(com.bytedance.adsdk.ugeno.lc.NP.EW(lc.optString("interval", "8000"), this.bTk.AJB()));
            this.EW = lc.optBoolean("repeat");
            this.oIF.sendEmptyMessageDelayed(1001, this.NP);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oIF.seu.EW
    public void EW(Message message) {
        if (message.what != 1001) {
            return;
        }
        ypP ypp = this.lc;
        if (ypp != null) {
            AJB ajb = this.oA;
            com.bytedance.adsdk.ugeno.NP.lc lcVar = this.bTk;
            ypp.EW(ajb, lcVar, lcVar);
        }
        if (this.EW) {
            this.oIF.sendEmptyMessageDelayed(1001, this.NP);
        } else {
            this.oIF.removeMessages(1001);
        }
    }
}
