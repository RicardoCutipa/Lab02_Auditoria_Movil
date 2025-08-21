package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class fH {
    public static ConcurrentHashMap<Integer, fH> EW = new ConcurrentHashMap<>();
    private int Zd;
    private String bTk;
    private int oA;
    private String NP = "";
    private String lc = "";

    private void bTk() {
        this.NP = "";
        this.lc = "";
        this.Zd = 0;
        this.oA = 0;
    }

    public String EW() {
        return this.bTk;
    }

    public String NP() {
        return this.NP;
    }

    public int Zd() {
        return this.Zd;
    }

    public String lc() {
        return this.lc;
    }

    public int oA() {
        return this.oA;
    }

    public static void lc(int i) {
        fH fHVar;
        if (i == 0) {
            return;
        }
        if (EW == null) {
            EW = new ConcurrentHashMap<>();
        }
        if (!EW.containsKey(Integer.valueOf(i)) || (fHVar = EW.get(Integer.valueOf(i))) == null) {
            return;
        }
        fHVar.NP(1);
    }

    public void EW(int i) {
        this.Zd = i;
    }

    public void NP(int i) {
        this.oA = i;
    }

    public static void NP(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC == null || TextUtils.isEmpty(utC.yh())) {
            return;
        }
        int KO = utC.KO();
        Integer valueOf = Integer.valueOf(KO);
        if (KO == 0) {
            return;
        }
        if (EW == null) {
            EW = new ConcurrentHashMap<>();
        }
        fH fHVar = EW.containsKey(valueOf) ? EW.get(valueOf) : null;
        if (fHVar == null) {
            fHVar = new fH();
        }
        String xU = utC.xU();
        if (TextUtils.isEmpty(xU) || !xU.equals(fHVar.EW())) {
            fHVar.bTk();
            fHVar.EW(utC);
            EW.put(valueOf, fHVar);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC != null) {
            String xU = utC.xU();
            if (!TextUtils.isEmpty(xU)) {
                this.bTk = xU;
            }
            String eZ = utC.eZ();
            if (TextUtils.isEmpty(eZ) && utC.ZdT()) {
                eZ = utC.Pfm().seu();
            }
            if (!TextUtils.isEmpty(eZ)) {
                String[] split = eZ.split("/");
                if (split.length >= 3) {
                    this.NP = split[2];
                }
            }
            if (utC.XN() == null || TextUtils.isEmpty(utC.XN().lc())) {
                return;
            }
            this.lc = utC.XN().lc();
        }
    }

    public static void lc(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        fH fHVar;
        if (utC == null) {
            return;
        }
        int KO = utC.KO();
        Integer valueOf = Integer.valueOf(KO);
        if (KO == 0) {
            return;
        }
        if (EW == null) {
            EW = new ConcurrentHashMap<>();
        }
        if (!EW.containsKey(valueOf) || (fHVar = EW.get(valueOf)) == null) {
            return;
        }
        fHVar.EW(1);
    }
}
