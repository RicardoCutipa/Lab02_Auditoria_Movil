package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import com.bytedance.sdk.openadsdk.core.model.UtC;
import o.i02;
/* loaded from: classes.dex */
public class Jjt {
    private long EW;
    private String NP;
    private com.bykv.vk.openvk.EW.EW.EW.lc.lc Zd;
    private int lc;
    private UtC oA;

    /* loaded from: classes.dex */
    public static class EW {
        private i02 YB;
        private int bTk;
        private int dZO;
        private int oA;
        private int oIF;
        private int seu;
        private long EW = 0;
        private long NP = 0;
        private long lc = 0;
        private boolean Zd = false;
        private boolean AJB = false;

        private void dms() {
            long j = this.lc;
            if (j > 0) {
                long j2 = this.EW;
                if (j2 > j) {
                    long j3 = j2 % j;
                    this.EW = j3;
                    if (j3 == 0) {
                        this.EW = j;
                    }
                }
            }
        }

        public boolean AJB() {
            return this.AJB;
        }

        public long EW() {
            return this.EW;
        }

        public long NP() {
            return this.NP;
        }

        public boolean YB() {
            return this.Zd;
        }

        public int Zd() {
            return this.oA;
        }

        public int bTk() {
            long j = this.lc;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.EW * 100) / j), 100);
        }

        public int dZO() {
            return this.dZO;
        }

        public long lc() {
            return this.lc;
        }

        public int oA() {
            return this.bTk;
        }

        public int oIF() {
            return this.oIF;
        }

        public int seu() {
            return this.seu;
        }

        public i02 ypP() {
            return this.YB;
        }

        public void EW(long j) {
            this.EW = j;
            dms();
        }

        public void NP(long j) {
            this.NP = j;
        }

        public void Zd(int i) {
            this.seu = i;
        }

        public void lc(long j) {
            this.lc = j;
            dms();
        }

        public void NP(int i) {
            this.bTk = i;
        }

        public void EW(int i) {
            this.oA = i;
        }

        public void lc(int i) {
            this.oIF = i;
        }

        public void EW(boolean z) {
            this.Zd = z;
        }

        public void EW(i02 i02Var) {
            this.YB = i02Var;
        }
    }

    public Jjt(long j, String str, int i, com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, UtC utC) {
        this.EW = j;
        this.NP = str;
        this.lc = i;
        this.Zd = lcVar;
        this.oA = utC;
    }

    public long EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    public com.bykv.vk.openvk.EW.EW.EW.lc.lc Zd() {
        return this.Zd;
    }

    public int lc() {
        return this.lc;
    }

    public UtC oA() {
        return this.oA;
    }
}
