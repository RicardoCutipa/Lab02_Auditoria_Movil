package com.bytedance.sdk.openadsdk.component.bTk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class NP implements Handler.Callback {
    private final com.bytedance.sdk.openadsdk.component.dZO.EW NP;
    private EW lc;
    private boolean oIF;
    private Handler EW = new Handler(Looper.myLooper(), this);
    private int Zd = 0;
    private int oA = 5;
    private int bTk = 0;

    public NP(com.bytedance.sdk.openadsdk.component.dZO.EW ew) {
        this.NP = ew;
    }

    public void EW(int i) {
        this.Zd = i;
        int i2 = this.oA - i;
        this.NP.EW(i2);
        if (i <= 0) {
            EW ew = this.lc;
            if (ew != null && !this.oIF) {
                ew.NP();
                this.oIF = true;
            }
            i = 0;
        }
        boolean z = i2 >= this.bTk;
        EW ew2 = this.lc;
        if (ew2 != null) {
            ew2.EW(i, i2, z);
        }
    }

    public void NP(int i) {
        this.bTk = i;
    }

    public void Zd() {
        Handler handler = this.EW;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 100 && this.EW != null) {
            int i = message.arg1;
            EW(i);
            if (i > 0) {
                Message obtain = Message.obtain();
                obtain.what = 100;
                obtain.arg1 = i - 1;
                this.EW.sendMessageDelayed(obtain, 1000L);
            }
        }
        return true;
    }

    public void lc() {
        if (this.EW != null) {
            Message obtain = Message.obtain();
            obtain.what = 100;
            obtain.arg1 = this.Zd;
            this.EW.sendMessage(obtain);
        }
    }

    public void oA() {
        this.EW.removeCallbacksAndMessages(null);
        this.EW = null;
    }

    public void NP() {
        Handler handler = this.EW;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(100, this.oA, 0));
        }
    }

    public void EW(float f) {
        int i = (int) f;
        this.oA = i;
        if (i <= 0) {
            this.oA = 5;
        }
    }

    public void EW(EW ew) {
        this.lc = ew;
    }

    public int EW() {
        return this.bTk;
    }
}
