package com.bytedance.sdk.openadsdk.Zd.EW;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class Mw {
    public static Mw EW = new Mw();
    private EW NP;
    private volatile boolean Zd;
    private final Map<String, EW> lc = new HashMap();

    /* loaded from: classes.dex */
    public static class EW {
        private final int EW;
        private final int NP;

        public EW(int i, int i2) {
            this.EW = (i < 0 || i > 5) ? 3 : 3;
            this.NP = i2 < 10 ? 30 : i2;
        }

        public int EW() {
            return this.EW;
        }

        public int NP() {
            return this.NP;
        }
    }

    private int NP() {
        EW ew = this.NP;
        if (ew != null) {
            return ew.EW();
        }
        return 3;
    }

    private int lc() {
        EW ew = this.NP;
        if (ew != null) {
            return ew.NP();
        }
        return 30;
    }

    public void EW(EW ew) {
        this.NP = ew;
    }

    public void EW(String str, EW ew) {
        if (TextUtils.isEmpty(str) || ew == null) {
            return;
        }
        this.lc.put(str, ew);
    }

    public int NP(String str) {
        EW ew = this.lc.get(str);
        if (ew == null) {
            return lc();
        }
        return ew.NP();
    }

    public int EW(String str) {
        if (EW()) {
            EW ew = this.lc.get(str);
            if (ew == null) {
                return NP();
            }
            return ew.EW();
        }
        return 4;
    }

    public boolean EW() {
        return this.Zd;
    }

    public void EW(boolean z) {
        this.Zd = z;
    }
}
