package com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oA;
import java.util.Map;
/* loaded from: classes.dex */
public class bTk extends NP {
    private int Zd;
    private int bTk;
    private int dZO;
    private int lc;
    private String oA;
    private String oIF;

    /* loaded from: classes.dex */
    public static class EW extends NP.EW {
        private int Jjt;
        private String Wd;
        private int dms;
        private String ypP;
        private int AJB = 640;
        private int YB = 320;

        public EW EW(String str) {
            this.ypP = str;
            return this;
        }

        public EW NP(@NonNull String str) {
            this.Wd = str;
            return this;
        }

        @Deprecated
        public EW lc(String str) {
            this.oA = str;
            return this;
        }

        public EW EW(int i) {
            this.dms = i;
            return this;
        }

        public EW NP(int i) {
            this.Jjt = i;
            return this;
        }

        @Deprecated
        public EW lc(int i) {
            this.bTk = i;
            return this;
        }

        public EW EW(@NonNull Map<String, String> map) {
            this.seu = map;
            return this;
        }

        public EW NP(boolean z) {
            this.lc = z;
            return this;
        }

        public EW lc(boolean z) {
            this.oIF = z;
            return this;
        }

        public EW EW(int i, int i2) {
            this.AJB = i;
            this.YB = i2;
            return this;
        }

        public EW EW(boolean z) {
            this.EW = z;
            return this;
        }

        public EW EW(float f) {
            this.NP = f;
            return this;
        }

        public EW EW(String str, Object obj) {
            Map<String, Object> map = this.Zd;
            if (map != null) {
                map.put(str, obj);
            }
            return this;
        }

        public bTk EW() {
            return new bTk(this);
        }
    }

    public Zd EW() {
        Zd EW2 = new Zd.EW().NP(this.oA).NP(this.bTk).EW(oIF()).EW(dZO()).NP(seu()).lc(YB()).Zd(ypP()).lc(oA()).EW(PS()).EW(UtC()).EW(Wd()).EW();
        if (EW2.AJB() != null && AJB() != null) {
            EW2.AJB().putAll(AJB());
        }
        return EW2;
    }

    public String Jjt() {
        return this.oA;
    }

    public int Mw() {
        return this.bTk;
    }

    public oA NP() {
        oA EW2 = new oA.EW().EW(lc(), Zd()).EW(oIF()).EW(dZO()).NP(seu()).EW(YB()).EW(ypP()).lc(oA()).EW();
        if (EW2.AJB() != null && AJB() != null) {
            EW2.AJB().putAll(AJB());
        }
        return EW2;
    }

    public String PS() {
        return this.oIF;
    }

    public int UtC() {
        return this.dZO;
    }

    public int Zd() {
        return this.Zd;
    }

    public int lc() {
        return this.lc;
    }

    private bTk(EW ew) {
        super(ew);
        this.lc = ew.AJB;
        this.Zd = ew.YB;
        this.oA = ew.ypP;
        this.bTk = ew.dms;
        this.oIF = ew.Wd;
        this.dZO = ew.Jjt;
    }
}
