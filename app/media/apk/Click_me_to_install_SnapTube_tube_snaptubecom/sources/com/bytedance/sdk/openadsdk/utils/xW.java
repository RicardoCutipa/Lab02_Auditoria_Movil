package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;
/* loaded from: classes2.dex */
public class xW {
    public long EW;
    private long NP;

    private xW(boolean z) {
        if (z) {
            Zd();
        }
    }

    public static xW EW() {
        return new xW(true);
    }

    public static xW NP() {
        return new xW(false);
    }

    public void Zd() {
        this.EW = System.currentTimeMillis();
        this.NP = SystemClock.elapsedRealtime();
    }

    public long lc() {
        return SystemClock.elapsedRealtime() - this.NP;
    }

    public boolean oA() {
        if (this.NP > 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        return String.valueOf(this.EW);
    }

    public long EW(xW xWVar) {
        return Math.abs(xWVar.NP - this.NP);
    }
}
