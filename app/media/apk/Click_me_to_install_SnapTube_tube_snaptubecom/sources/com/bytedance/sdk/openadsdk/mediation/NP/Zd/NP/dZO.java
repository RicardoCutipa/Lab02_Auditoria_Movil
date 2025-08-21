package com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP;
import java.util.Map;
/* loaded from: classes.dex */
public class dZO extends NP {
    private int Zd;
    private int bTk;
    private String lc;
    private String oA;

    /* loaded from: classes.dex */
    public static class EW extends NP.EW {
        private int dms;
        private String AJB = "";
        private int YB = 0;
        private String ypP = "";

        public EW EW(@NonNull String str) {
            this.AJB = str;
            return this;
        }

        public EW NP(String str) {
            this.ypP = str;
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

        public EW EW(int i) {
            this.YB = i;
            return this;
        }

        public EW NP(int i) {
            this.dms = i;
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

        @Deprecated
        public EW lc(String str) {
            this.oA = str;
            return this;
        }

        public EW EW(boolean z) {
            this.EW = z;
            return this;
        }

        public EW lc(boolean z) {
            this.oIF = z;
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

        public dZO EW() {
            return new dZO(this);
        }
    }

    public String EW() {
        return this.lc;
    }

    public int NP() {
        return this.Zd;
    }

    public int Zd() {
        return this.bTk;
    }

    public String lc() {
        return this.oA;
    }

    private dZO(EW ew) {
        super(ew);
        this.lc = ew.AJB;
        this.Zd = ew.YB;
        this.oA = ew.ypP;
        this.bTk = ew.dms;
    }
}
