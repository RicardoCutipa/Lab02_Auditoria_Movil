package com.bytedance.sdk.openadsdk.mediation.EW.lc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class Zd extends Handler {
    private final WeakReference<EW> EW;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(Message message);
    }

    public Zd(Looper looper, EW ew) {
        super(looper);
        this.EW = new WeakReference<>(ew);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        EW ew = this.EW.get();
        if (ew != null && message != null) {
            ew.EW(message);
        }
    }
}
