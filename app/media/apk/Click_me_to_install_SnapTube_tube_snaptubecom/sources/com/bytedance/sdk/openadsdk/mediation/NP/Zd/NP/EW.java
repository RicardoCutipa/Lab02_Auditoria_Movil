package com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP;

import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP;
import java.util.Map;
/* loaded from: classes.dex */
public class EW extends NP {
    private int Zd;
    private boolean bTk;
    private int lc;
    private int oA;
    private String oIF;

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0175EW extends NP.EW {
        private int AJB = 640;
        private int YB = 320;
        private int ypP = 3;
        private boolean dms = false;
        private String Wd = "";

        public C0175EW EW(String str) {
            this.Wd = str;
            return this;
        }

        public C0175EW NP(boolean z) {
            this.EW = z;
            return this;
        }

        public C0175EW Zd(boolean z) {
            this.oIF = z;
            return this;
        }

        public C0175EW lc(boolean z) {
            this.lc = z;
            return this;
        }

        public C0175EW EW(int i, int i2) {
            this.AJB = i;
            this.YB = i2;
            return this;
        }

        @Deprecated
        public C0175EW NP(String str) {
            this.oA = str;
            return this;
        }

        @Deprecated
        public C0175EW lc(int i) {
            this.bTk = i;
            return this;
        }

        public C0175EW NP(int i) {
            Map<String, Object> map = this.Zd;
            if (map != null) {
                map.put("key_mute_status", Integer.valueOf(i));
            }
            return this;
        }

        public C0175EW EW(int i) {
            this.ypP = i;
            return this;
        }

        public C0175EW EW(boolean z) {
            this.dms = z;
            return this;
        }

        public C0175EW EW(float f) {
            this.NP = f;
            return this;
        }

        public C0175EW EW(String str, Object obj) {
            Map<String, Object> map = this.Zd;
            if (map != null) {
                map.put(str, obj);
            }
            return this;
        }

        public C0175EW EW(Map<String, String> map) {
            this.seu = map;
            return this;
        }

        public EW EW() {
            return new EW(this);
        }
    }

    public int EW() {
        return this.lc;
    }

    public int NP() {
        return this.Zd;
    }

    public boolean Zd() {
        return this.bTk;
    }

    public int lc() {
        return this.oA;
    }

    private EW(C0175EW c0175ew) {
        super(c0175ew);
        this.lc = c0175ew.AJB;
        this.Zd = c0175ew.YB;
        this.oA = c0175ew.ypP;
        this.bTk = c0175ew.dms;
        this.oIF = c0175ew.Wd;
    }
}
