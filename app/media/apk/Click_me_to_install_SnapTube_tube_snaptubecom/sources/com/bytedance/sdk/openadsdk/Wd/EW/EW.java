package com.bytedance.sdk.openadsdk.Wd.EW;

import java.math.BigDecimal;
import java.math.RoundingMode;
/* loaded from: classes.dex */
public class EW {
    int AJB;
    String EW;
    String Jjt;
    float Mw;
    int NP;
    int PS;
    int Wd;
    float YB;
    float Zd;
    int bTk;
    float dZO;
    float dms;
    float lc;
    float oA;
    float oIF;
    float seu;
    float ypP;
    int UtC = -1;
    String du = "";

    /* renamed from: com.bytedance.sdk.openadsdk.Wd.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0134EW {
        EW EW = new EW();

        public C0134EW AJB(float f) {
            this.EW.AJB(f);
            return this;
        }

        public C0134EW EW(String str) {
            this.EW.NP(str);
            return this;
        }

        public C0134EW NP(float f) {
            this.EW.NP(f);
            return this;
        }

        public C0134EW Zd(float f) {
            this.EW.Zd(f);
            return this;
        }

        public C0134EW bTk(float f) {
            this.EW.bTk(f);
            return this;
        }

        public C0134EW dZO(float f) {
            this.EW.dZO(f);
            return this;
        }

        public C0134EW lc(float f) {
            this.EW.lc(f);
            return this;
        }

        public C0134EW oA(float f) {
            this.EW.oA(f);
            return this;
        }

        public C0134EW oIF(float f) {
            this.EW.oIF(f);
            return this;
        }

        public C0134EW seu(float f) {
            this.EW.seu(f);
            return this;
        }

        public C0134EW EW(int i) {
            this.EW.NP(i);
            return this;
        }

        public C0134EW NP(int i) {
            this.EW.oA(i);
            return this;
        }

        public C0134EW lc(int i) {
            this.EW.bTk(i);
            return this;
        }

        public C0134EW EW(float f) {
            this.EW.EW(f);
            return this;
        }

        public C0134EW NP(String str) {
            this.EW.lc(str);
            return this;
        }

        public EW EW() {
            return this.EW;
        }
    }

    public float AJB() {
        return this.dZO;
    }

    public int EW() {
        return this.UtC;
    }

    public BigDecimal Jjt() {
        return new BigDecimal(this.dms).setScale(3, RoundingMode.HALF_UP);
    }

    public int Mw() {
        return this.Wd;
    }

    public String NP() {
        return this.du;
    }

    public String PS() {
        return this.Jjt;
    }

    public float UtC() {
        return this.Mw;
    }

    public float Wd() {
        return this.ypP;
    }

    public float YB() {
        return this.seu;
    }

    public int Zd() {
        return this.NP;
    }

    public float bTk() {
        return this.Zd;
    }

    public int dZO() {
        return this.bTk;
    }

    public float dms() {
        return this.YB;
    }

    public int du() {
        return this.PS;
    }

    public String lc() {
        return this.EW;
    }

    public float oA() {
        return this.lc;
    }

    public float oIF() {
        return this.oA;
    }

    public float seu() {
        return this.oIF;
    }

    public int ypP() {
        return this.AJB;
    }

    public void AJB(float f) {
        this.Mw = f;
    }

    public void EW(int i) {
        this.UtC = i;
    }

    public void NP(String str) {
        this.EW = str;
    }

    public void Zd(float f) {
        this.oIF = f;
    }

    public void bTk(float f) {
        this.seu = f;
    }

    public void dZO(float f) {
        this.ypP = f;
    }

    public void lc(float f) {
        this.oA = f;
    }

    public void oA(float f) {
        this.dZO = f;
    }

    public void oIF(float f) {
        this.YB = f;
    }

    public void seu(float f) {
        this.dms = f;
    }

    public void EW(String str) {
        this.du = str;
    }

    public void NP(int i) {
        this.NP = i;
    }

    public void Zd(int i) {
        this.AJB = i;
    }

    public void bTk(int i) {
        this.PS = i;
    }

    public void lc(int i) {
        this.bTk = i;
    }

    public void oA(int i) {
        this.Wd = i;
    }

    public void EW(float f) {
        this.lc = f;
    }

    public void NP(float f) {
        this.Zd = f;
    }

    public void lc(String str) {
        this.Jjt = str;
    }
}
