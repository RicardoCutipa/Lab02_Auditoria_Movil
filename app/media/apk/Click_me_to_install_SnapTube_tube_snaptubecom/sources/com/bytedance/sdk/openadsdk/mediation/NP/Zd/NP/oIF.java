package com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP;

import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP;
import java.util.Map;
/* loaded from: classes.dex */
public class oIF extends NP {
    private int Zd;
    private int bTk;
    private int lc;
    private int oA;
    private String oIF;

    /* loaded from: classes.dex */
    public static class EW extends NP.EW {
        private int AJB = 640;
        private int YB = 320;
        private int ypP = 1;
        private int dms = 2;
        private String Wd = "";

        public EW EW(int i, int i2) {
            this.AJB = i;
            this.YB = i2;
            return this;
        }

        public EW NP(int i) {
            this.dms = i;
            return this;
        }

        @Deprecated
        public EW Zd(int i) {
            this.bTk = i;
            return this;
        }

        public EW lc(int i) {
            Map<String, Object> map = this.Zd;
            if (map != null) {
                map.put("key_mute_status", Integer.valueOf(i));
            }
            return this;
        }

        public EW NP(boolean z) {
            this.lc = z;
            return this;
        }

        public EW EW(int i) {
            this.ypP = i;
            return this;
        }

        @Deprecated
        public EW NP(String str) {
            this.oA = str;
            return this;
        }

        public EW lc(boolean z) {
            this.oIF = z;
            return this;
        }

        public EW EW(String str) {
            this.Wd = str;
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

        public EW EW(Map<String, String> map) {
            this.seu = map;
            return this;
        }

        public oIF EW() {
            return new oIF(this);
        }
    }

    public int EW() {
        return this.lc;
    }

    public int Jjt() {
        return this.bTk;
    }

    public String NP() {
        return this.oIF;
    }

    public int Zd() {
        int i = this.oA;
        if (i <= 0) {
            return 1;
        }
        if (i > 3) {
            return 3;
        }
        return i;
    }

    public int lc() {
        return this.Zd;
    }

    private oIF(EW ew) {
        super(ew);
        this.lc = ew.AJB;
        this.Zd = ew.YB;
        this.oA = ew.ypP;
        this.oIF = ew.Wd;
        this.bTk = ew.dms;
    }
}
