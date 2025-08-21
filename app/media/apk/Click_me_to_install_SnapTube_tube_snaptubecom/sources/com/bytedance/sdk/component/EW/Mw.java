package com.bytedance.sdk.component.EW;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class Mw {
    public final int EW;
    public final String NP;
    public final String Zd;
    public final String bTk;
    public final String dZO;
    public final String lc;
    public final String oA;
    public final String oIF;

    /* loaded from: classes.dex */
    public static final class EW {
        private String EW;
        private String NP;
        private String Zd;
        private String bTk;
        private String lc;
        private String oA;
        private String oIF;

        private EW() {
        }

        public EW EW(String str) {
            this.EW = str;
            return this;
        }

        public EW NP(String str) {
            this.NP = str;
            return this;
        }

        public EW Zd(String str) {
            this.Zd = str;
            return this;
        }

        public EW bTk(String str) {
            this.bTk = str;
            return this;
        }

        public EW lc(String str) {
            this.lc = str;
            return this;
        }

        public EW oA(String str) {
            this.oA = str;
            return this;
        }

        public EW oIF(String str) {
            this.oIF = str;
            return this;
        }

        public Mw EW() {
            return new Mw(this);
        }
    }

    public static EW EW() {
        return new EW();
    }

    public String toString() {
        return "methodName: " + this.Zd + ", params: " + this.oA + ", callbackId: " + this.bTk + ", type: " + this.lc + ", version: " + this.NP + ", ";
    }

    private Mw(String str, int i) {
        this.NP = null;
        this.lc = null;
        this.Zd = null;
        this.oA = null;
        this.bTk = str;
        this.oIF = null;
        this.EW = i;
        this.dZO = null;
    }

    public static Mw EW(String str, int i) {
        return new Mw(str, i);
    }

    public static boolean EW(Mw mw) {
        return mw == null || mw.EW != 1 || TextUtils.isEmpty(mw.Zd) || TextUtils.isEmpty(mw.oA);
    }

    private Mw(EW ew) {
        this.NP = ew.EW;
        this.lc = ew.NP;
        this.Zd = ew.lc;
        this.oA = ew.Zd;
        this.bTk = ew.oA;
        this.oIF = ew.bTk;
        this.EW = 1;
        this.dZO = ew.oIF;
    }
}
