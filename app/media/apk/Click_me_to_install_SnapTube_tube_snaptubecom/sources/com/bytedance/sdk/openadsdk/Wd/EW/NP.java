package com.bytedance.sdk.openadsdk.Wd.EW;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.WDI;
/* loaded from: classes.dex */
public class NP {
    private String EW;
    private UtC NP;
    private int Zd;
    private String bTk;
    private String lc;
    private boolean oA;
    private int oIF;
    private int dZO = 0;
    private int seu = 0;

    public String EW() {
        return this.EW;
    }

    public UtC NP() {
        return this.NP;
    }

    public int Zd() {
        return this.Zd;
    }

    public String bTk() {
        return this.bTk;
    }

    public int dZO() {
        return this.dZO;
    }

    public String lc() {
        UtC utC;
        if (TextUtils.isEmpty(this.lc) && (utC = this.NP) != null) {
            this.lc = WDI.EW(utC);
        }
        return this.lc;
    }

    public boolean oA() {
        return this.oA;
    }

    public int oIF() {
        return this.oIF;
    }

    public int seu() {
        return this.seu;
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(String str) {
        this.lc = str;
    }

    public void Zd(int i) {
        this.seu = i;
    }

    public void EW(UtC utC) {
        this.NP = utC;
    }

    public void NP(int i) {
        this.oIF = i;
    }

    public void EW(int i) {
        this.Zd = i;
    }

    public void EW(boolean z) {
        this.oA = z;
    }

    public void lc(String str) {
        this.bTk = str;
    }

    public void lc(int i) {
        this.dZO = i;
    }
}
