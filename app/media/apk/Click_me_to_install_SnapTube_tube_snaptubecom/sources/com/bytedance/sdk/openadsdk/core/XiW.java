package com.bytedance.sdk.openadsdk.core;

import androidx.annotation.MainThread;
/* loaded from: classes.dex */
public class XiW {
    private static XiW EW;
    private com.bytedance.sdk.openadsdk.core.model.EW NP;
    private com.bytedance.sdk.openadsdk.EW.oA.EW Zd;
    private com.bytedance.sdk.openadsdk.EW.Zd.NP bTk;
    private com.bytedance.sdk.openadsdk.core.model.UtC lc;
    private com.bytedance.sdk.openadsdk.EW.lc.NP oA;

    private XiW() {
    }

    @MainThread
    public static XiW EW() {
        if (EW == null) {
            EW = new XiW();
        }
        return EW;
    }

    public com.bytedance.sdk.openadsdk.core.model.UtC NP() {
        return this.lc;
    }

    public com.bytedance.sdk.openadsdk.EW.lc.NP Zd() {
        return this.oA;
    }

    public void bTk() {
        this.lc = null;
        this.NP = null;
        this.Zd = null;
        this.oA = null;
        this.bTk = null;
    }

    public com.bytedance.sdk.openadsdk.EW.oA.EW lc() {
        return this.Zd;
    }

    public com.bytedance.sdk.openadsdk.EW.Zd.NP oA() {
        return this.bTk;
    }

    public com.bytedance.sdk.openadsdk.core.model.EW oIF() {
        return this.NP;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        this.lc = utC;
    }

    public void EW(com.bytedance.sdk.openadsdk.EW.lc.NP np) {
        this.oA = np;
    }

    public void EW(com.bytedance.sdk.openadsdk.EW.oA.EW ew) {
        this.Zd = ew;
    }

    public void EW(com.bytedance.sdk.openadsdk.EW.Zd.NP np) {
        this.bTk = np;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.model.EW ew) {
        this.NP = ew;
    }
}
