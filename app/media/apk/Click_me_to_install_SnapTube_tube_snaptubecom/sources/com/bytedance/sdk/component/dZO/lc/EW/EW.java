package com.bytedance.sdk.component.dZO.lc.EW;

import android.text.TextUtils;
import com.bytedance.sdk.component.dZO.lc.NP;
/* loaded from: classes.dex */
public class EW {
    private String EW;
    private int NP = 0;
    private long Zd;
    private long bTk;
    private long lc;
    private long oA;

    public String EW() {
        return this.EW;
    }

    public int NP() {
        return this.NP;
    }

    public long Zd() {
        return this.Zd;
    }

    public long bTk() {
        return this.bTk;
    }

    public long lc() {
        return this.lc;
    }

    public long oA() {
        return this.oA;
    }

    public String toString() {
        return this.EW + " times=" + this.NP + ",waitMaxTime=" + this.oA + ",runMaxTime=" + this.bTk + ",runTotalTime=" + this.Zd + ",waitTotalTime=" + this.lc;
    }

    public void EW(NP np) {
        synchronized (this) {
            try {
                if (TextUtils.isEmpty(this.EW)) {
                    this.EW = np.NP();
                }
                this.lc += np.bTk();
                this.Zd += np.oIF();
                this.oA = Math.max(this.oA, np.bTk());
                this.bTk = Math.max(this.bTk, np.oIF());
                this.NP++;
            } catch (Throwable th) {
                throw th;
            }
        }
        np.bTk();
        np.oIF();
        toString();
    }
}
