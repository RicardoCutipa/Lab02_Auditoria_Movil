package com.bytedance.sdk.openadsdk.mediation.dZO;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class lc {
    protected String AJB;
    protected String EW;
    protected String Jjt;
    protected String Mw;
    protected String NP;
    protected int PS;
    public String PVN;
    protected long UtC;
    protected int Wd;
    public String XiW;
    protected String YB;
    protected String Zd;
    protected String bTk;
    protected String dZO;
    protected String dms;
    public String fH;
    protected String lc;
    protected String oA;
    protected String oIF;
    protected String phC;
    public boolean rHn;
    public String rkJ;
    protected long seu;
    protected String ypP;
    protected int du = -1;
    protected int fg = -1;
    protected Map<String, Object> Ps = new HashMap();
    private long MsH = -1;

    public lc AJB(String str) {
        this.YB = str;
        return this;
    }

    public lc EW(int i) {
        this.dms = String.valueOf(i);
        return this;
    }

    public void Jjt(String str) {
        this.XiW = str;
    }

    public lc NP(String str) {
        this.dZO = str;
        return this;
    }

    public void Wd(String str) {
        this.rkJ = str;
    }

    public lc YB(String str) {
        this.phC = str;
        return this;
    }

    public lc Zd(String str) {
        this.NP = str;
        return this;
    }

    public lc bTk(String str) {
        this.Zd = str;
        return this;
    }

    public lc dZO(String str) {
        this.bTk = str;
        return this;
    }

    public void dms(String str) {
        this.fH = str;
    }

    public lc lc(String str) {
        this.AJB = str;
        return this;
    }

    public lc oA(String str) {
        this.lc = str;
        return this;
    }

    public lc oIF(String str) {
        this.oA = str;
        return this;
    }

    public lc seu(String str) {
        this.oIF = str;
        return this;
    }

    public lc ypP(String str) {
        this.PVN = str;
        return this;
    }

    public lc EW(long j) {
        this.UtC = j;
        return this;
    }

    public lc NP(long j) {
        this.seu = j;
        return this;
    }

    public lc Zd(int i) {
        this.Mw = String.valueOf(i);
        return this;
    }

    public lc bTk(int i) {
        this.du = i;
        return this;
    }

    public lc lc(int i) {
        this.Jjt = String.valueOf(i);
        return this;
    }

    public lc oA(int i) {
        this.PS = i;
        return this;
    }

    public lc oIF(int i) {
        this.fg = i;
        return this;
    }

    public lc EW(String str) {
        this.EW = str;
        return this;
    }

    public lc NP(int i) {
        this.Wd = i;
        return this;
    }

    public lc lc(long j) {
        this.MsH = j;
        return this;
    }

    public static lc NP() {
        return new lc();
    }

    public lc EW(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.Ps.put(str, obj);
        }
        return this;
    }

    public lc EW(Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            this.Ps.putAll(map);
        }
        return this;
    }

    public void EW(boolean z) {
        this.rHn = z;
    }

    public long EW() {
        return this.MsH;
    }
}
