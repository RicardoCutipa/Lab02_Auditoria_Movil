package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.xW;
import java.util.List;
import java.util.Map;
import o.e05;
import o.uz1;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class UtC {
    protected boolean EW;
    public static final String lc = uz1.a("_", new CharSequence[]{"is", WDI.phC()});
    public static final String Zd = uz1.a("_", new CharSequence[]{"is", WDI.phC(), "sample"});
    public static final String oA = uz1.a("_", new CharSequence[]{WDI.phC(), "strategy"});
    protected static int bTk = 330;
    private long oIF = 0;
    protected boolean NP = false;

    /* loaded from: classes.dex */
    public static class EW {
        private String AJB;
        private String EW;
        private String NP;
        private String Wd;
        private String YB;
        private String Zd;
        private String bTk;
        private List<Integer> dZO;
        private String dms;
        private String lc;
        private String oA;
        private String oIF;
        private String seu;
        private String ypP;

        @NonNull
        public static com.bytedance.sdk.component.adexpress.EW.lc.Zd EW(EW ew, String str) {
            return com.bytedance.sdk.component.adexpress.EW.lc.Zd.EW().EW(ew.bTk()).NP(ew.oIF()).lc(ew.dZO()).Zd(ew.seu()).oA(ew.oA()).bTk(str);
        }

        @NonNull
        public static com.bytedance.sdk.openadsdk.core.ypP.bTk.EW NP(EW ew, String str) {
            return new com.bytedance.sdk.openadsdk.core.ypP.bTk.EW().EW(ew.bTk()).NP(ew.Mw()).lc(ew.Jjt()).Zd(ew.PS()).oA(str);
        }

        public String AJB() {
            return this.oA;
        }

        public String Jjt() {
            return this.ypP;
        }

        public String Mw() {
            return this.dms;
        }

        public String PS() {
            return this.Wd;
        }

        public boolean Wd() {
            if (!TextUtils.isEmpty(this.AJB) && this.AJB.equals("v3")) {
                return true;
            }
            return false;
        }

        public String YB() {
            return this.oIF;
        }

        public String Zd() {
            return this.seu;
        }

        public String bTk() {
            return this.EW;
        }

        public String dZO() {
            return this.lc;
        }

        public String dms() {
            return this.AJB;
        }

        public List<Integer> lc() {
            return this.dZO;
        }

        public String oA() {
            return this.bTk;
        }

        public String oIF() {
            return this.NP;
        }

        public String seu() {
            return this.Zd;
        }

        public String ypP() {
            return this.YB;
        }

        public void AJB(String str) {
            this.AJB = str;
        }

        public void YB(String str) {
            this.ypP = str;
        }

        public void Zd(String str) {
            this.NP = str;
        }

        public void bTk(String str) {
            this.Zd = str;
        }

        public void dZO(String str) {
            this.oIF = str;
        }

        public void dms(String str) {
            this.Wd = str;
        }

        public void lc(String str) {
            this.EW = str;
        }

        public void oA(String str) {
            this.lc = str;
        }

        public void oIF(String str) {
            this.oA = str;
        }

        public void seu(String str) {
            this.YB = str;
        }

        public void ypP(String str) {
            this.dms = str;
        }

        public void NP(String str) {
            this.bTk = str;
        }

        public void EW(List<Integer> list) {
            this.dZO = list;
        }

        public void EW(String str) {
            this.seu = str;
        }
    }

    public UtC() {
        this.EW = false;
        this.EW = com.bytedance.sdk.openadsdk.fg.EW.EW("is_new_playable", false);
    }

    public static boolean Zd(UtC utC) {
        return (utC == null || utC.kso() == null || utC.kso().c() != 1) ? false : true;
    }

    private static long bTk(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    public static boolean lc(UtC utC) {
        return (utC == null || utC.kso() == null || utC.kso().r() != 7 || rHn.oIF(utC)) ? false : true;
    }

    public static boolean oA(UtC utC) {
        if (utC == null) {
            return false;
        }
        int Gx = utC.Gx();
        return utC.ZdT() || Gx == 5 || Gx == 15 || Gx == 50;
    }

    private static double oIF(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    public abstract oA AJB();

    public abstract void AJB(int i);

    public abstract void AJB(String str);

    public abstract void AJB(boolean z);

    public abstract String AVU();

    public abstract void Abv();

    public abstract JSONObject BNu();

    public abstract boolean Bp();

    public abstract AdSlot DF();

    public abstract void DF(int i);

    public abstract boolean DQ();

    public abstract JSONObject Do();

    public abstract String Dz();

    public abstract void EW(double d);

    public abstract void EW(float f);

    public abstract void EW(int i);

    public abstract void EW(int i, int i2);

    public abstract void EW(AdSlot adSlot);

    public abstract void EW(FilterWord filterWord);

    public abstract void EW(com.bytedance.sdk.openadsdk.core.dms.EW ew);

    public abstract void EW(Jjt jjt);

    public abstract void EW(PS ps);

    public abstract void EW(EW ew);

    public abstract void EW(XiW xiW);

    public abstract void EW(YB yb);

    public abstract void EW(Zd zd);

    public abstract void EW(dms dmsVar);

    public abstract void EW(lc lcVar);

    public abstract void EW(oA oAVar);

    public abstract void EW(phC phc);

    public abstract void EW(rHn rhn);

    public abstract void EW(seu seuVar);

    public abstract void EW(ypP ypp);

    public abstract void EW(com.bytedance.sdk.openadsdk.core.ypP.bTk.EW ew);

    public abstract void EW(Map<String, Object> map);

    public abstract void EW(e05 e05Var);

    public abstract void EW(boolean z);

    public boolean EW() {
        int Mw = Mw();
        return (Ps() != 2 || Mw == 5 || Mw == 6 || Mw == 19 || Mw == 12) ? false : true;
    }

    public abstract double Er();

    public abstract List<Jjt> FEW();

    public abstract boolean Fm();

    public abstract Map<String, Object> Fs();

    public abstract xW GQq();

    public abstract int Gx();

    public abstract boolean HYR();

    public abstract JSONObject Ig();

    public abstract int JWZ();

    public abstract String Jd();

    public abstract rHn Jjt();

    public abstract void Jjt(int i);

    public abstract void Jjt(String str);

    public abstract int Jr();

    public abstract int KO();

    public abstract int KW();

    public abstract void KW(int i);

    public abstract boolean Kg();

    public abstract int Kps();

    public abstract int Lac();

    public abstract int MOF();

    public abstract int MP();

    public abstract void MP(int i);

    public abstract int Me();

    public abstract int MsH();

    public abstract void MsH(int i);

    public abstract int Mw();

    public abstract void Mw(int i);

    public abstract void Mw(String str);

    @Nullable
    public abstract String NG();

    public long NP() {
        return this.oIF;
    }

    public abstract void NP(double d);

    public abstract void NP(int i);

    public abstract void NP(long j);

    public abstract void NP(Jjt jjt);

    public abstract void NP(com.bytedance.sdk.openadsdk.core.ypP.bTk.EW ew);

    public abstract void NP(e05 e05Var);

    public abstract void NP(JSONObject jSONObject);

    public abstract void NP(boolean z);

    public abstract String OfG();

    public abstract void Oj();

    public abstract com.bytedance.sdk.openadsdk.core.ypP.bTk.EW Opr();

    public abstract boolean PKB();

    public abstract int PS();

    public abstract void PS(int i);

    public abstract void PS(String str);

    public abstract String PVN();

    public abstract void PVN(int i);

    public abstract void PVN(String str);

    public abstract com.bytedance.sdk.openadsdk.core.dms.EW Pfm();

    public abstract int Prr();

    public abstract int Ps();

    public abstract void Ps(int i);

    public abstract void Ps(String str);

    public abstract String QK();

    public abstract boolean QPg();

    public abstract int QXx();

    public abstract int Qw();

    public abstract void Qz();

    public abstract String Rif();

    public abstract boolean Sp();

    public abstract boolean TTc();

    public abstract boolean TgP();

    public abstract EW Uo();

    public abstract void Uo(int i);

    public abstract int UtC();

    public abstract void UtC(int i);

    public abstract void UtC(String str);

    public abstract boolean VPP();

    public abstract boolean VS();

    public abstract String VdK();

    public abstract void WDI(int i);

    public abstract boolean WDI();

    public abstract long Wd();

    public abstract void Wd(int i);

    public abstract void Wd(String str);

    public abstract int Ws();

    public abstract int XDO();

    public abstract lc XN();

    public abstract YB XS();

    public abstract int XiW();

    public abstract void XiW(int i);

    public abstract void XiW(String str);

    public abstract JSONObject Xlf();

    public abstract Zd YB();

    public abstract void YB(int i);

    public abstract void YB(String str);

    public abstract boolean YG();

    public abstract boolean YeO();

    public abstract boolean YoF();

    public abstract boolean Yx();

    public abstract void Zd(int i);

    public abstract void Zd(JSONObject jSONObject);

    public abstract void Zd(boolean z);

    public abstract boolean Zd();

    public abstract boolean ZdT();

    public abstract Jjt Zw();

    public abstract boolean aHt();

    public abstract int aKF();

    public abstract boolean amr();

    public abstract int av();

    public abstract boolean bG();

    public abstract String bTk();

    public abstract void bTk(int i);

    public abstract void bTk(String str);

    public abstract void bTk(boolean z);

    public abstract e05 bfb();

    public abstract int bv();

    public abstract void by();

    public abstract List<FilterWord> chG();

    public abstract boolean ck();

    public abstract com.bytedance.sdk.openadsdk.core.ypP.bTk.EW cl();

    public abstract void dZO(int i);

    public abstract void dZO(String str);

    public abstract void dZO(boolean z);

    public boolean dZO() {
        return (TextUtils.isEmpty(bTk()) || TextUtils.isEmpty(oIF())) ? false : true;
    }

    public abstract int dms();

    public abstract void dms(int i);

    public abstract void dms(String str);

    public abstract phC drW();

    public abstract boolean ds();

    public abstract int du();

    public abstract void du(int i);

    public abstract void du(String str);

    public abstract boolean eO();

    public abstract List<String> eUA();

    public abstract String eZ();

    public abstract int eg();

    public abstract int fH();

    public abstract void fH(int i);

    public abstract void fH(String str);

    public abstract JSONObject fYV();

    public abstract String fg();

    public abstract void fg(int i);

    public abstract void fg(String str);

    public abstract String gJT();

    public abstract void irZ();

    public abstract int jio();

    public abstract void jio(int i);

    public abstract int ke();

    public abstract e05 kso();

    public abstract void kso(int i);

    public abstract int ktR();

    public abstract void lc(int i);

    public abstract void lc(long j);

    public abstract void lc(Jjt jjt);

    public abstract void lc(e05 e05Var);

    public abstract void lc(JSONObject jSONObject);

    public abstract void lc(boolean z);

    public abstract List<String> ltG();

    public abstract String ly();

    public abstract seu nY();

    public abstract void nY(int i);

    public abstract boolean nt();

    public abstract e05 nv();

    public abstract void oA(int i);

    public abstract void oA(String str);

    public abstract void oA(JSONObject jSONObject);

    public abstract void oA(boolean z);

    public abstract boolean oA();

    public abstract String oIF();

    public abstract void oIF(int i);

    public abstract void oIF(String str);

    public abstract void oIF(boolean z);

    public abstract long oKG();

    public abstract boolean oKp();

    public abstract boolean oO();

    public abstract String oPi();

    public abstract List<String> ob();

    public abstract long pW();

    public abstract int pZ();

    public abstract int phC();

    public abstract void phC(int i);

    public abstract void phC(String str);

    public abstract String pi();

    public abstract void pi(int i);

    public abstract int qcH();

    public abstract void qcH(int i);

    public abstract void rHn(int i);

    public abstract void rHn(String str);

    public abstract boolean rHn();

    public abstract int rkJ();

    public abstract void rkJ(int i);

    public abstract void rkJ(String str);

    public abstract float sZ();

    public abstract PS seu();

    public abstract void seu(int i);

    public abstract void seu(String str);

    public abstract void seu(boolean z);

    public abstract String sq();

    public abstract String tKy();

    public abstract boolean uF();

    public abstract boolean uKl();

    public abstract XiW uZU();

    public abstract void uZU(int i);

    public abstract boolean uqo();

    public abstract void vWG(int i);

    public abstract boolean vWG();

    public abstract int vn();

    public abstract Jjt vx();

    public abstract boolean wtv();

    public abstract int xPu();

    public abstract dms xQO();

    public abstract int xS();

    public abstract String xU();

    public abstract String xW();

    public abstract void xW(int i);

    public abstract boolean xp();

    public abstract String xs();

    public abstract com.bytedance.sdk.component.seu.NP.EW yf();

    public abstract String yh();

    public abstract int ypP();

    public abstract void ypP(int i);

    public abstract void ypP(String str);

    public abstract boolean zFT();

    public abstract boolean zLM();

    public abstract String ztV();

    public static boolean NP(UtC utC) {
        return (EW(utC) || lc(utC)) ? false : true;
    }

    public static boolean bTk(UtC utC) {
        Object obj;
        if (utC == null) {
            return false;
        }
        try {
            Map<String, Object> Fs = utC.Fs();
            if (Fs == null || (obj = Fs.get(TTAdConstant.SDK_BIDDING_TYPE)) == null) {
                return false;
            }
            return 2 == Integer.parseInt(obj.toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("MaterialMeta", th.getMessage());
            return false;
        }
    }

    public static JSONObject lc(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.ypP.EW("MaterialMeta", e.getMessage());
            }
        }
        return null;
    }

    public static double NP(String str) {
        return oIF(lc(str));
    }

    public static int Zd(String str) {
        return EW(lc(str));
    }

    public void EW(long j) {
        this.oIF = j;
    }

    public static boolean EW(UtC utC, boolean z, boolean z2, boolean z3, boolean z4) {
        if (EW(utC) || z4 || utC == null || utC.kso() == null || TextUtils.isEmpty(utC.kso().N())) {
            return false;
        }
        return lc(utC) ? z3 : (utC.kso() == null || utC.kso().c() != 1) ? z : z2;
    }

    public static String NP(Context context, UtC utC) {
        if (context != null && utC != null) {
            try {
                if (utC.ktR() != 8) {
                    if (utC.AJB().EW()) {
                    }
                }
                String EW2 = com.bytedance.sdk.openadsdk.core.act.EW.EW(context);
                if (TextUtils.isEmpty(EW2)) {
                    return null;
                }
                return EW2;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("MaterialMeta", th.getMessage());
            }
        }
        return null;
    }

    public static UtC lc() {
        return new fH();
    }

    public static boolean EW(UtC utC) {
        return (utC == null || utC.kso() == null || utC.kso().r() != 1) ? false : true;
    }

    public static com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW(String str, UtC utC) {
        utC.WDI(0);
        int Kps = utC.Kps();
        return new com.bytedance.sdk.openadsdk.core.Wd.EW.NP(str, utC.nv(), utC.bfb(), utC.eg(), utC.QXx(), Kps != 3 ? Kps != 7 ? Kps != 8 ? 3 : 2 : 1 : 4);
    }

    public static long EW(String str) {
        return bTk(lc(str));
    }

    public static int EW(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public static String EW(Context context, UtC utC) {
        if (context == null || utC == null || !((utC.Kps() == 8 || utC.Kps() == 7) && utC.WDI())) {
            return null;
        }
        String NP = NP(context, utC);
        if (TextUtils.isEmpty(NP) || com.bytedance.sdk.openadsdk.core.act.EW.EW() != 1) {
            return null;
        }
        return NP;
    }
}
