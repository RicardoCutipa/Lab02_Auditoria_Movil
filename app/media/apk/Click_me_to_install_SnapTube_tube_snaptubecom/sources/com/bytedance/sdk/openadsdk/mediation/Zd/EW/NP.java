package com.bytedance.sdk.openadsdk.mediation.Zd.EW;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes.dex */
public class NP {
    private boolean EW;
    private EW NP;
    private boolean Zd;
    private EW lc;

    private synchronized void NP(@NonNull EW ew) {
        try {
            if (this.EW && ew != null && ew.NP != 2) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationLink", "unLink : " + ew.EW);
                EW ew2 = ew.lc;
                EW ew3 = ew.Zd;
                if (ew3 == null) {
                    this.NP = ew2;
                } else {
                    ew3.lc = ew2;
                    ew.Zd = null;
                }
                if (ew2 == null) {
                    this.lc = ew3;
                } else {
                    ew2.Zd = ew3;
                    ew.lc = null;
                }
                Zd();
            }
        } finally {
        }
    }

    private void Zd() {
        if (!com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().AJB() && !com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().YB()) {
            return;
        }
        EW ew = this.NP;
        StringBuilder sb = new StringBuilder();
        if (ew != null) {
            sb.append(ew.EW);
            sb.append("->");
            while (true) {
                ew = ew.lc;
                if (ew != null) {
                    sb.append(ew.EW);
                    sb.append("->");
                } else {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationLink", sb);
                    return;
                }
            }
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar) {
        if (oAVar != null) {
            this.EW = oAVar.oA();
        }
    }

    public boolean lc() {
        return this.EW;
    }

    public synchronized void EW(@NonNull EW ew) {
        try {
            if (this.EW && ew != null) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationLink", "addNewNodeLink : " + ew.EW);
                EW ew2 = this.lc;
                ew.Zd = ew2;
                this.lc = ew;
                if (ew2 == null) {
                    this.NP = ew;
                } else {
                    ew2.lc = ew;
                }
                Zd();
            }
        } finally {
        }
    }

    /* loaded from: classes.dex */
    public static class EW {
        public String EW;
        int NP;
        EW Zd;
        EW lc;

        public EW() {
            this.EW = "";
            this.NP = 1;
        }

        public EW(String str, int i) {
            this.EW = str;
            this.NP = i;
        }
    }

    public synchronized void EW(@NonNull EW ew, int i) {
        int i2;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationLink", "updateNodeStatusLink : " + ew.EW + " , status " + i);
        if (this.EW && (i2 = ew.NP) != 2 && i2 != 3) {
            ew.NP = i;
            if (i == 2) {
                this.Zd = true;
                return;
            }
            if (i == 3) {
                NP(ew);
            }
        }
    }

    public synchronized boolean NP() {
        if (this.EW) {
            return this.Zd;
        }
        return false;
    }

    public synchronized void EW(List<Jjt> list) {
        try {
            HashSet hashSet = new HashSet();
            for (Jjt jjt : list) {
                hashSet.add(jjt.Mw());
            }
            EW ew = this.NP;
            while (ew != null) {
                EW ew2 = ew.lc;
                if (!hashSet.contains(ew.EW)) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationLink", "bidding callback filter id: ".concat(String.valueOf(hashSet)));
                    NP(ew);
                }
                ew = ew2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean EW() {
        EW ew = this.NP;
        if (ew == null) {
            return false;
        }
        for (EW ew2 = ew; ew2 != null; ew2 = ew2.lc) {
            if (ew2.NP == 2) {
                return true;
            }
            if (ew.NP == 1) {
                return false;
            }
        }
        return false;
    }
}
