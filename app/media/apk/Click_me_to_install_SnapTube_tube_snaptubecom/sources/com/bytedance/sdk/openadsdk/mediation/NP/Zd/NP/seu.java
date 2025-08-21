package com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import java.util.Map;
/* loaded from: classes.dex */
public class seu extends NP {
    private boolean AJB;
    private int Zd;
    private boolean bTk;
    @Deprecated
    private int dZO;
    private int lc;
    private String oA;
    private int oIF;
    private boolean seu;

    /* loaded from: classes.dex */
    public static class EW extends NP.EW {
        private boolean Mw;
        private boolean PS;
        private String ypP;
        private int AJB = 1080;
        private int YB = 1920;
        private boolean dms = false;
        private int Wd = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        @Deprecated
        private int Jjt = 1;

        public EW EW(boolean z) {
            this.PS = z;
            return this;
        }

        @Deprecated
        public EW NP(int i) {
            this.bTk = i;
            return this;
        }

        public EW Zd(int i) {
            Map<String, Object> map = this.Zd;
            if (map != null) {
                map.put("key_mute_status", Integer.valueOf(i));
            }
            return this;
        }

        public EW lc(int i) {
            this.Wd = i;
            return this;
        }

        public EW oA(boolean z) {
            this.Mw = z;
            return this;
        }

        @Deprecated
        public EW EW(int i) {
            this.Jjt = i;
            return this;
        }

        public EW NP(boolean z) {
            this.EW = z;
            return this;
        }

        public EW lc(boolean z) {
            this.lc = z;
            return this;
        }

        public EW EW(int i, int i2) {
            this.AJB = i;
            this.YB = i2;
            return this;
        }

        @Deprecated
        public EW NP(String str) {
            this.oA = str;
            return this;
        }

        public EW Zd(boolean z) {
            this.oIF = z;
            return this;
        }

        public EW EW(String str) {
            this.ypP = str;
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

        public EW EW(@NonNull Map<String, String> map) {
            this.seu = map;
            return this;
        }

        public seu EW() {
            return new seu(this);
        }
    }

    public int EW() {
        return this.lc;
    }

    public int Jjt() {
        return this.oIF;
    }

    @Deprecated
    public int Mw() {
        return this.dZO;
    }

    public int NP() {
        return this.Zd;
    }

    public boolean PS() {
        return this.seu;
    }

    public boolean UtC() {
        return this.AJB;
    }

    public boolean Zd() {
        return this.bTk;
    }

    public String lc() {
        return this.oA;
    }

    private seu(EW ew) {
        super(ew);
        this.lc = ew.AJB;
        this.Zd = ew.YB;
        this.oA = ew.ypP;
        this.bTk = ew.dms;
        this.oIF = ew.Wd;
        this.dZO = ew.Jjt;
        this.seu = ew.Mw;
        this.AJB = ew.PS;
    }
}
