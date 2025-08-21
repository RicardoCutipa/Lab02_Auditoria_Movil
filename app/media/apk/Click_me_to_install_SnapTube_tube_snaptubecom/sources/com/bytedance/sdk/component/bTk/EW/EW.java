package com.bytedance.sdk.component.bTk.EW;
/* loaded from: classes.dex */
public class EW {
    private boolean AJB;
    private com.bytedance.sdk.component.bTk.EW.EW.oA EW;
    private com.bytedance.sdk.component.bTk.EW.NP.lc NP;
    private int YB;
    private com.bytedance.sdk.component.bTk.EW.Zd.NP.EW Zd;
    private com.bytedance.sdk.component.bTk.EW.Zd.NP.EW bTk;
    private boolean dZO;
    private long dms;
    private com.bytedance.sdk.component.bTk.EW.Zd.NP.EW lc;
    private com.bytedance.sdk.component.bTk.EW.Zd.NP.EW oA;
    private com.bytedance.sdk.component.bTk.EW.Zd.NP.EW oIF;
    private oA seu;
    private int ypP;

    /* renamed from: com.bytedance.sdk.component.bTk.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0113EW {
        private com.bytedance.sdk.component.bTk.EW.NP.lc EW;
        private com.bytedance.sdk.component.bTk.EW.Zd.NP.EW NP;
        private com.bytedance.sdk.component.bTk.EW.Zd.NP.EW Zd;
        private boolean bTk;
        private com.bytedance.sdk.component.bTk.EW.EW.oA dZO;
        private com.bytedance.sdk.component.bTk.EW.Zd.NP.EW lc;
        private com.bytedance.sdk.component.bTk.EW.Zd.NP.EW oA;
        private oA oIF;
        private boolean seu;
        private long ypP;
        private int AJB = 5000;
        private int YB = 10;

        public C0113EW EW(long j) {
            this.ypP = j;
            return this;
        }

        public C0113EW NP(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW ew) {
            this.NP = ew;
            return this;
        }

        public C0113EW Zd(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW ew) {
            this.Zd = ew;
            return this;
        }

        public C0113EW lc(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW ew) {
            this.lc = ew;
            return this;
        }

        public C0113EW EW(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW ew) {
            this.oA = ew;
            return this;
        }

        public C0113EW NP(int i) {
            this.YB = i;
            return this;
        }

        public C0113EW EW(com.bytedance.sdk.component.bTk.EW.EW.oA oAVar) {
            this.dZO = oAVar;
            return this;
        }

        public C0113EW EW(oA oAVar) {
            this.oIF = oAVar;
            return this;
        }

        public C0113EW EW(boolean z) {
            this.bTk = z;
            return this;
        }

        public C0113EW EW(com.bytedance.sdk.component.bTk.EW.NP.lc lcVar) {
            this.EW = lcVar;
            return this;
        }

        public C0113EW EW(int i) {
            this.AJB = i;
            return this;
        }

        public EW EW() {
            EW ew = new EW();
            ew.NP = this.EW;
            ew.lc = this.NP;
            ew.Zd = this.lc;
            ew.oA = this.Zd;
            ew.bTk = this.oA;
            ew.dZO = this.bTk;
            ew.seu = this.oIF;
            ew.EW = this.dZO;
            ew.AJB = this.seu;
            ew.ypP = this.YB;
            ew.YB = this.AJB;
            ew.dms = this.ypP;
            return ew;
        }
    }

    public com.bytedance.sdk.component.bTk.EW.NP.lc AJB() {
        return this.NP;
    }

    public boolean YB() {
        return this.dZO;
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW bTk() {
        return this.oIF;
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW dZO() {
        return this.Zd;
    }

    public int dms() {
        return this.ypP;
    }

    public long oA() {
        return this.dms;
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW oIF() {
        return this.lc;
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW seu() {
        return this.oA;
    }

    public int ypP() {
        return this.YB;
    }

    private EW() {
        this.YB = 200;
        this.ypP = 10;
    }

    public oA Zd() {
        return this.seu;
    }

    public boolean lc() {
        return this.AJB;
    }

    public com.bytedance.sdk.component.bTk.EW.Zd.NP.EW NP() {
        return this.bTk;
    }

    public com.bytedance.sdk.component.bTk.EW.EW.oA EW() {
        return this.EW;
    }
}
