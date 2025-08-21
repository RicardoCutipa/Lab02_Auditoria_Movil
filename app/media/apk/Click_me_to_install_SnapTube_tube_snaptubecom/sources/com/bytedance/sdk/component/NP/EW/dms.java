package com.bytedance.sdk.component.NP.EW;

import com.google.firebase.perf.FirebasePerformance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class dms {
    public YB EW;
    public com.bytedance.sdk.component.lc.EW.EW NP = new com.bytedance.sdk.component.lc.EW.EW();

    /* loaded from: classes.dex */
    public static class EW {
        com.bytedance.sdk.component.NP.EW.EW EW;
        Map<String, List<String>> NP;
        String Zd;
        Wd bTk;
        String dZO;
        oIF lc;
        Object oA;
        int oIF;

        public EW() {
            this.NP = new HashMap();
        }

        public EW EW(com.bytedance.sdk.component.NP.EW.EW ew) {
            this.EW = ew;
            return this;
        }

        public EW NP(String str) {
            return EW(oIF.lc(str));
        }

        public EW EW(String str) {
            this.dZO = str;
            return this;
        }

        public EW NP(String str, String str2) {
            if (!this.NP.containsKey(str)) {
                this.NP.put(str, new ArrayList());
            }
            this.NP.get(str).add(str2);
            return this;
        }

        public EW(dms dmsVar) {
            this.lc = dmsVar.NP();
            this.Zd = dmsVar.lc();
            this.NP = dmsVar.Zd();
            this.oA = dmsVar.EW();
            this.bTk = dmsVar.dZO();
            this.EW = dmsVar.oA();
            this.oIF = dmsVar.oIF();
            this.dZO = dmsVar.bTk();
        }

        public EW EW(int i) {
            this.oIF = i;
            return this;
        }

        public EW EW(Object obj) {
            this.oA = obj;
            return this;
        }

        public EW EW(oIF oif) {
            this.lc = oif;
            return this;
        }

        public dms NP() {
            return new dms() { // from class: com.bytedance.sdk.component.NP.EW.dms.EW.1
                @Override // com.bytedance.sdk.component.NP.EW.dms
                public Object EW() {
                    return EW.this.oA;
                }

                @Override // com.bytedance.sdk.component.NP.EW.dms
                public oIF NP() {
                    return EW.this.lc;
                }

                @Override // com.bytedance.sdk.component.NP.EW.dms
                public Map Zd() {
                    return EW.this.NP;
                }

                @Override // com.bytedance.sdk.component.NP.EW.dms
                public String bTk() {
                    return EW.this.dZO;
                }

                @Override // com.bytedance.sdk.component.NP.EW.dms
                public Wd dZO() {
                    return EW.this.bTk;
                }

                @Override // com.bytedance.sdk.component.NP.EW.dms
                public String lc() {
                    return EW.this.Zd;
                }

                @Override // com.bytedance.sdk.component.NP.EW.dms
                public com.bytedance.sdk.component.NP.EW.EW oA() {
                    return EW.this.EW;
                }

                @Override // com.bytedance.sdk.component.NP.EW.dms
                public int oIF() {
                    return EW.this.oIF;
                }

                public String toString() {
                    return "";
                }
            };
        }

        public EW EW(String str, String str2) {
            return NP(str, str2);
        }

        public EW EW() {
            return EW(FirebasePerformance.HttpMethod.GET, (Wd) null);
        }

        private EW EW(String str, Wd wd) {
            this.Zd = str;
            this.bTk = wd;
            return this;
        }

        public EW EW(Wd wd) {
            return EW(FirebasePerformance.HttpMethod.POST, wd);
        }
    }

    public abstract Object EW();

    public void EW(YB yb) {
        this.EW = yb;
    }

    public abstract oIF NP();

    public abstract Map<String, List<String>> Zd();

    public abstract String bTk();

    public Wd dZO() {
        return null;
    }

    public abstract String lc();

    public abstract com.bytedance.sdk.component.NP.EW.EW oA();

    public abstract int oIF();

    public EW seu() {
        return new EW(this);
    }
}
