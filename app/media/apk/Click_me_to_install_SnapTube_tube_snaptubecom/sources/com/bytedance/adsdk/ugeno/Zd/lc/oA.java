package com.bytedance.adsdk.ugeno.Zd.lc;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bytedance.adsdk.ugeno.oIF.seu;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.Map;
/* loaded from: classes.dex */
public class oA extends EW implements seu.EW {
    private int AJB;
    private Handler YB;
    private int seu;
    private int ypP;

    public oA(Context context) {
        super(context);
        this.AJB = 0;
        this.YB = new seu(Looper.getMainLooper(), this);
        this.ypP = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.Zd.lc.EW
    public boolean EW(Object... objArr) {
        Map<String, String> map = this.oA;
        if (map != null) {
            int EW = com.bytedance.adsdk.ugeno.oIF.lc.EW(map.get("loop"), 0);
            this.seu = EW;
            if (EW <= 0) {
                this.ypP = -1;
            } else {
                this.ypP = EW;
            }
            this.AJB = com.bytedance.adsdk.ugeno.oIF.lc.EW(this.oA.get(IntentUtil.DURATION), 0);
        }
        this.YB.sendEmptyMessageDelayed(1001, this.AJB);
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.oIF.seu.EW
    public void EW(Message message) {
        int i;
        int i2;
        if (message.what != 1001) {
            return;
        }
        Log.d("UGBaseEventMonitor", "handleMsg: execute timer event" + this.ypP);
        this.EW.EW(this.NP, this.bTk, this.lc.NP());
        int i3 = this.ypP + (-1);
        this.ypP = i3;
        if (i3 < 0 && (i2 = this.AJB) != 0) {
            this.YB.sendEmptyMessageDelayed(1001, i2);
        } else if (i3 > 0 && (i = this.AJB) != 0) {
            this.YB.sendEmptyMessageDelayed(1001, i);
        } else {
            this.YB.removeMessages(1001);
        }
    }
}
