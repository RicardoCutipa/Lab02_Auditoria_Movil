package com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP;

import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP;
import java.util.Map;
/* loaded from: classes.dex */
public class oA extends NP {
    private int Zd;
    private int lc;

    /* loaded from: classes.dex */
    public static class EW extends NP.EW {
        private int AJB = 640;
        private int YB = 320;

        public EW lc(boolean z) {
            this.oIF = z;
            return this;
        }

        public EW EW(int i, int i2) {
            this.AJB = i;
            this.YB = i2;
            return this;
        }

        public EW NP(boolean z) {
            this.lc = z;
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

        @Deprecated
        public EW EW(String str) {
            this.oA = str;
            return this;
        }

        @Deprecated
        public EW EW(int i) {
            this.bTk = i;
            return this;
        }

        public EW EW(Map<String, String> map) {
            this.seu = map;
            return this;
        }

        public oA EW() {
            return new oA(this);
        }
    }

    public int EW() {
        return this.lc;
    }

    public int NP() {
        return this.Zd;
    }

    private oA(EW ew) {
        super(ew);
        this.lc = ew.AJB;
        this.Zd = ew.YB;
    }
}
