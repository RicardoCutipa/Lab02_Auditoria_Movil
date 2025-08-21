package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.EW;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.xW;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import o.e05;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class du extends UtC {
    private UtC dZO;
    private final EW oIF;
    private boolean seu;

    public du(EW ew) {
        this.oIF = ew;
        this.dZO = ew.oA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public oA AJB() {
        return this.dZO.AJB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String AVU() {
        return this.dZO.AVU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Abv() {
        this.dZO.Abv();
    }

    public EW Ax() {
        return this.oIF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject BNu() {
        return this.dZO.BNu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Bp() {
        return this.dZO.Bp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public AdSlot DF() {
        return this.dZO.DF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean DQ() {
        return this.dZO.EW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject Do() {
        return this.dZO.Do();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String Dz() {
        return this.dZO.Dz();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(oA oAVar) {
        this.dZO.EW(oAVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public double Er() {
        return this.dZO.Er();
    }

    public boolean FD() {
        return this.oIF.bTk();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<Jjt> FEW() {
        return this.dZO.FEW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Fm() {
        return this.dZO.Fm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public Map<String, Object> Fs() {
        return this.dZO.Fs();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public xW GQq() {
        return this.dZO.GQq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Gx() {
        return this.dZO.Gx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean HYR() {
        return this.dZO.HYR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject Ig() {
        return this.dZO.Ig();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int JWZ() {
        return this.dZO.JWZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String Jd() {
        return this.dZO.Jd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public rHn Jjt() {
        return this.dZO.Jjt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Jr() {
        return this.dZO.Jr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int KO() {
        return this.dZO.KO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int KW() {
        return this.dZO.KW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Kg() {
        return this.dZO.NP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Kps() {
        return this.dZO.Kps();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Lac() {
        return this.dZO.Lac();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int MOF() {
        return this.dZO.MOF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int MP() {
        return this.dZO.MP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Me() {
        return this.dZO.Me();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int MsH() {
        return this.dZO.MsH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Mw() {
        return this.dZO.Mw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    @Nullable
    public String NG() {
        return this.dZO.NG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(int i) {
        this.dZO.NP(i);
    }

    @NonNull
    public List<UtC> NS() {
        List<UtC> lc = this.oIF.lc();
        if (lc != null) {
            return lc;
        }
        return new ArrayList();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String OfG() {
        return this.dZO.OfG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Oj() {
        this.dZO.Oj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public com.bytedance.sdk.openadsdk.core.ypP.bTk.EW Opr() {
        return this.dZO.Opr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean PKB() {
        return this.dZO.PKB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int PS() {
        return this.dZO.PS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String PVN() {
        return this.dZO.PVN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public com.bytedance.sdk.openadsdk.core.dms.EW Pfm() {
        return this.dZO.Pfm();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Prr() {
        return this.dZO.Prr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Ps() {
        return this.dZO.Ps();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String QK() {
        return this.dZO.QK();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean QPg() {
        return this.dZO.QPg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int QXx() {
        return this.dZO.QXx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Qw() {
        return this.dZO.Qw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Qz() {
        this.dZO.Qz();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String Rif() {
        return this.dZO.Rif();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Sp() {
        return this.dZO.Sp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean TTc() {
        return this.dZO.TTc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean TgP() {
        return this.dZO.TgP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public UtC.EW Uo() {
        return this.dZO.Uo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int UtC() {
        return this.dZO.UtC();
    }

    public boolean UuK() {
        return this.seu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean VPP() {
        return this.dZO.VPP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean VS() {
        return this.dZO.VS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String VdK() {
        return this.dZO.VdK();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean WDI() {
        return this.dZO.WDI();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public long Wd() {
        return this.dZO.Wd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Ws() {
        return this.dZO.Ws();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int XDO() {
        return this.dZO.XDO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public lc XN() {
        return this.dZO.XN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public YB XS() {
        return this.dZO.XS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int XiW() {
        return this.dZO.XiW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject Xlf() {
        return this.dZO.Xlf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public Zd YB() {
        return this.dZO.YB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean YG() {
        return this.dZO.YG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean YeO() {
        return this.dZO.YeO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean YoF() {
        return this.dZO.YoF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Yx() {
        return this.dZO.Yx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Zd(int i) {
        this.dZO.Zd(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean ZdT() {
        return this.dZO.ZdT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public Jjt Zw() {
        return this.dZO.Zw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean aHt() {
        return this.dZO.aHt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int aKF() {
        return this.dZO.aKF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean amr() {
        return this.dZO.amr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int av() {
        return this.dZO.av();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean bG() {
        return this.dZO.bG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String bTk() {
        return this.dZO.bTk();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public e05 bfb() {
        return this.dZO.bfb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int bv() {
        return this.dZO.bv();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void by() {
        this.dZO.by();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<FilterWord> chG() {
        return this.dZO.chG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean ck() {
        return this.dZO.ck();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public com.bytedance.sdk.openadsdk.core.ypP.bTk.EW cl() {
        return this.dZO.cl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean dZO() {
        return this.dZO.dZO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int dms() {
        return this.dZO.dms();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public phC drW() {
        return this.dZO.drW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean ds() {
        return this.dZO.ds();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int du() {
        return this.dZO.du();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean eO() {
        EW ew = this.oIF;
        if (ew != null && ew.YB()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<String> eUA() {
        return this.dZO.eUA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String eZ() {
        return this.dZO.eZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int eg() {
        return this.dZO.eg();
    }

    public boolean equals(Object obj) {
        return this.dZO.equals(obj);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int fH() {
        return this.dZO.fH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject fYV() {
        return this.dZO.fYV();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String fg() {
        return this.dZO.fg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String gJT() {
        return this.dZO.gJT();
    }

    public EW.C0161EW hN() {
        return this.oIF.dZO();
    }

    public int hashCode() {
        return this.dZO.hashCode();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void irZ() {
        this.dZO.irZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int jio() {
        return this.dZO.jio();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int ke() {
        return this.dZO.ke();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public e05 kso() {
        return this.dZO.kso();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int ktR() {
        return this.dZO.ktR();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(int i) {
        this.dZO.lc(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<String> ltG() {
        return this.dZO.ltG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String ly() {
        return this.dZO.ly();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public seu nY() {
        return this.dZO.nY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean nt() {
        return this.dZO.nt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public e05 nv() {
        return this.dZO.nv();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oA(String str) {
        this.dZO.oA(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String oIF() {
        return this.dZO.oIF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public long oKG() {
        return this.dZO.oKG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean oKp() {
        return this.dZO.oKp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean oO() {
        return this.dZO.oO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String oPi() {
        return this.dZO.oPi();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<String> ob() {
        return this.dZO.ob();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public long pW() {
        return this.dZO.pW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int pZ() {
        return this.dZO.pZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int phC() {
        return this.dZO.phC();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String pi() {
        return this.dZO.pi();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int qcH() {
        return this.dZO.qcH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean rHn() {
        return this.dZO.rHn();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int rkJ() {
        return this.dZO.rkJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public float sZ() {
        return this.dZO.sZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void seu(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String sq() {
        return this.dZO.sq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String tKy() {
        return this.dZO.tKy();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean uF() {
        return this.dZO.uF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean uKl() {
        return this.dZO.uKl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public XiW uZU() {
        return this.dZO.uZU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean uqo() {
        return this.dZO.uqo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean vWG() {
        return this.dZO.vWG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int vn() {
        return this.dZO.vn();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public Jjt vx() {
        return this.dZO.vx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean wtv() {
        return this.dZO.wtv();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int xPu() {
        return this.dZO.xPu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public dms xQO() {
        return this.dZO.xQO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int xS() {
        return this.dZO.xS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String xU() {
        return this.dZO.xU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String xW() {
        return this.dZO.xW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean xp() {
        return this.dZO.xp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String xs() {
        return this.dZO.xs();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public com.bytedance.sdk.component.seu.NP.EW yf() {
        return this.dZO.yf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String yh() {
        return this.dZO.yh();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int ypP() {
        return this.dZO.ypP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean zFT() {
        return this.dZO.zFT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean zLM() {
        return this.dZO.zLM();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String ztV() {
        return this.dZO.ztV();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void AJB(int i) {
        this.dZO.AJB(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void DF(int i) {
        this.dZO.DF(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(PS ps) {
        this.dZO.EW(ps);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Jjt(int i) {
        this.dZO.Jjt(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void KW(int i) {
        this.dZO.KW(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void MP(int i) {
        this.dZO.MP(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void MsH(int i) {
        this.dZO.MsH(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Mw(int i) {
        this.dZO.Mw(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(double d) {
        this.dZO.NP(d);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void PS(int i) {
        this.dZO.PS(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void PVN(int i) {
        this.dZO.PVN(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Ps(int i) {
        this.dZO.Ps(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Uo(int i) {
        this.dZO.Uo(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void UtC(int i) {
        this.dZO.UtC(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void WDI(int i) {
        this.dZO.WDI(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Wd(int i) {
        this.dZO.Wd(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void XiW(int i) {
        this.dZO.XiW(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void YB(int i) {
        this.dZO.YB(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Zd(boolean z) {
        this.dZO.Zd(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void bTk(String str) {
        this.dZO.bTk(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dZO(String str) {
        this.dZO.dZO(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dms(int i) {
        this.dZO.dms(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void du(int i) {
        this.dZO.du(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void fH(int i) {
        this.dZO.fH(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void fg(int i) {
        this.dZO.fg(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void jio(int i) {
        this.dZO.jio(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void kso(int i) {
        this.dZO.kso(i);
    }

    public void ktR(int i) {
        List<UtC> lc = this.oIF.lc();
        lc.size();
        if (i >= lc.size()) {
            i = 0;
        } else if (i < 0) {
            return;
        }
        this.dZO = lc.get(i);
        this.seu = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(Jjt jjt) {
        this.dZO.lc(jjt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void nY(int i) {
        this.dZO.nY(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oA(int i) {
        this.dZO.oA(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oIF(String str) {
        this.dZO.oIF(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void phC(int i) {
        this.dZO.phC(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void pi(int i) {
        this.dZO.pi(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void qcH(int i) {
        this.dZO.qcH(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void rHn(int i) {
        this.dZO.rHn(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void rkJ(int i) {
        this.dZO.rkJ(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public PS seu() {
        return this.dZO.seu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void uZU(int i) {
        this.dZO.uZU(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void vWG(int i) {
        this.dZO.vWG(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void xW(int i) {
        this.dZO.xW(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void ypP(int i) {
        this.dZO.ypP(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void AJB(String str) {
        this.dZO.AJB(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(Zd zd) {
        this.dZO.EW(zd);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Jjt(String str) {
        this.dZO.Jjt(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Mw(String str) {
        this.dZO.Mw(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(JSONObject jSONObject) {
        this.dZO.NP(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void PS(String str) {
        this.dZO.PS(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void PVN(String str) {
        this.dZO.PVN(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Ps(String str) {
        this.dZO.Ps(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void UtC(String str) {
        this.dZO.UtC(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Wd(String str) {
        this.dZO.Wd(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void XiW(String str) {
        this.dZO.XiW(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void YB(String str) {
        this.dZO.YB(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Zd(JSONObject jSONObject) {
        this.dZO.Zd(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void bTk(int i) {
        this.dZO.bTk(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dZO(int i) {
        this.dZO.dZO(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dms(String str) {
        this.dZO.dms(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void du(String str) {
        this.dZO.du(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void fH(String str) {
        this.dZO.fH(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void fg(String str) {
        this.dZO.fg(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(JSONObject jSONObject) {
        this.dZO.lc(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oA(JSONObject jSONObject) {
        this.dZO.oA(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oIF(int i) {
        this.dZO.oIF(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void phC(String str) {
        this.dZO.phC(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void rHn(String str) {
        this.dZO.rHn(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void rkJ(String str) {
        this.dZO.rkJ(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void seu(String str) {
        this.dZO.seu(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void ypP(String str) {
        this.dZO.ypP(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void AJB(boolean z) {
        this.dZO.AJB(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(rHn rhn) {
        this.dZO.EW(rhn);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(Jjt jjt) {
        this.dZO.NP(jjt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Zd() {
        return this.dZO.Zd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void bTk(boolean z) {
        this.dZO.bTk(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dZO(boolean z) {
        this.dZO.dZO(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(e05 e05Var) {
        this.dZO.lc(e05Var);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean oA() {
        return this.dZO.oA();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oIF(boolean z) {
        this.dZO.oIF(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void seu(int i) {
        this.dZO.seu(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(int i) {
        this.dZO.EW(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(long j) {
        this.dZO.NP(j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(boolean z) {
        this.dZO.lc(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oA(boolean z) {
        this.dZO.oA(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(int i, int i2) {
        this.dZO.EW(i, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(e05 e05Var) {
        this.dZO.NP(e05Var);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(long j) {
        this.dZO.lc(j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(double d) {
        this.dZO.EW(d);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(boolean z) {
        this.dZO.NP(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(seu seuVar) {
        this.dZO.EW(seuVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(com.bytedance.sdk.openadsdk.core.ypP.bTk.EW ew) {
        this.dZO.NP(ew);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(AdSlot adSlot) {
        this.dZO.EW(adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(UtC.EW ew) {
        this.dZO.EW(ew);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(XiW xiW) {
        this.dZO.EW(xiW);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(e05 e05Var) {
        this.dZO.EW(e05Var);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(ypP ypp) {
        this.dZO.EW(ypp);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(Jjt jjt) {
        this.dZO.EW(jjt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(lc lcVar) {
        this.dZO.EW(lcVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(YB yb) {
        this.dZO.EW(yb);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(FilterWord filterWord) {
        this.dZO.EW(filterWord);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(Map<String, Object> map) {
        this.dZO.EW(map);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(float f) {
        this.dZO.EW(f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(com.bytedance.sdk.openadsdk.core.dms.EW ew) {
        this.dZO.EW(ew);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(dms dmsVar) {
        this.dZO.EW(dmsVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(boolean z) {
        this.dZO.EW(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(com.bytedance.sdk.openadsdk.core.ypP.bTk.EW ew) {
        this.dZO.EW(ew);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(phC phc) {
        this.dZO.EW(phc);
    }
}
