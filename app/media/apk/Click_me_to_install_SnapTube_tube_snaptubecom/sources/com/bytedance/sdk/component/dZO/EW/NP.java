package com.bytedance.sdk.component.dZO.EW;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.rkJ;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class NP extends rkJ implements lc {
    private final HandlerThread NP;

    public NP(HandlerThread handlerThread, rkJ.EW ew) {
        super(handlerThread.getLooper(), ew);
        this.NP = handlerThread;
    }

    @Override // com.bytedance.sdk.component.dZO.EW.lc
    public void EW() {
        removeCallbacksAndMessages(null);
        WeakReference<rkJ.EW> weakReference = this.EW;
        if (weakReference != null) {
            weakReference.clear();
            this.EW = null;
        }
    }

    public void NP() {
        HandlerThread handlerThread = this.NP;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public void EW(rkJ.EW ew) {
        this.EW = new WeakReference<>(ew);
    }
}
