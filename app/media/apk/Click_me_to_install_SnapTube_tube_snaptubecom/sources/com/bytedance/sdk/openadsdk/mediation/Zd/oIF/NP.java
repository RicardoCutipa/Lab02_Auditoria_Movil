package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;

import com.bytedance.sdk.openadsdk.mediation.NP.lc;
import com.mbridge.msdk.MBridgeConstans;
/* loaded from: classes.dex */
public class NP {
    private int AJB;
    private String NP;
    private int bTk;
    private String dZO;
    private int lc;
    private String oIF;
    private String seu;
    private int Zd = 1;
    private int oA = 0;
    public int EW = 0;
    private boolean YB = false;
    private double ypP = -1.0d;
    private String dms = MBridgeConstans.ENDCARD_URL_TYPE_PL;
    private String Wd = "";

    public static com.bytedance.sdk.openadsdk.mediation.NP.lc EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        if (lcVar == null) {
            return null;
        }
        lc.EW ew = new lc.EW();
        ew.EW(lcVar.UtC(), lcVar.du()).lc(lcVar.fg()).Zd(lcVar.phC()).NP(lcVar.Ps()).oA(lcVar.rHn()).lc(lcVar.fH()).EW(lcVar.rkJ()).Zd(lcVar.XiW()).bTk(lcVar.PVN()).oIF(lcVar.MsH()).EW(lcVar.ypP()).EW(lcVar.dms()).dZO(lcVar.Wd()).lc(lcVar.YB()).EW(lcVar.dZO()).NP(lcVar.seu()).NP(lcVar.oIF()).oA(lcVar.bTk()).oA(lcVar.AJB()).Zd(lcVar.KW()).seu(lcVar.nY()).bTk(lcVar.DF());
        return ew.EW();
    }

    public int Uo() {
        return this.EW;
    }

    public String WDI() {
        return this.seu;
    }

    public String XDO() {
        return this.Wd;
    }

    public double Yx() {
        return this.ypP;
    }

    public void Zd(String str) {
        this.AJB = com.bytedance.sdk.openadsdk.mediation.YB.dms.EW(str);
    }

    public void bTk(String str) {
        this.dZO = str;
    }

    public void dZO(String str) {
        this.NP = str;
    }

    public String jio() {
        return this.dZO;
    }

    public int kso() {
        return this.Zd;
    }

    public boolean ktR() {
        return this.YB;
    }

    public void oA(String str) {
        this.seu = str;
    }

    public void oIF(String str) {
        this.oIF = str;
    }

    public String oKp() {
        return this.dms;
    }

    public int pi() {
        return this.oA;
    }

    public String qcH() {
        return this.NP;
    }

    public void seu(int i) {
        this.oA = i;
    }

    public String uZU() {
        return this.oIF;
    }

    public int vWG() {
        return this.bTk;
    }

    public int xW() {
        return this.AJB;
    }

    public void bTk(int i) {
        this.bTk = i;
    }

    public void dZO(int i) {
        this.Zd = i;
    }

    public void oA(int i) {
        this.EW = i;
    }

    public void oIF(int i) {
        this.lc = i;
    }

    public void EW(oA oAVar) {
        if (oAVar != null) {
            this.YB = oAVar.pi();
            this.ypP = oAVar.eZ();
            this.dms = String.valueOf(oAVar.oKp());
            this.Wd = oAVar.XDO();
        }
    }
}
