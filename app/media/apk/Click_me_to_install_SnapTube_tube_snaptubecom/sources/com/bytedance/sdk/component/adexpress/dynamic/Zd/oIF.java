package com.bytedance.sdk.component.adexpress.dynamic.Zd;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.adexpress.dynamic.oA.YB;
import io.intercom.android.sdk.models.carousel.ActionType;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF {
    public int EW;
    public String NP;
    private bTk Zd;
    private String bTk;
    public JSONObject lc;
    private oA oA;

    public oIF(oA oAVar) {
        this.oA = oAVar;
        this.EW = oAVar.EW();
        this.NP = oAVar.lc();
        this.lc = oAVar.oA().XN();
        this.bTk = oAVar.Zd();
        if (com.bytedance.sdk.component.adexpress.Zd.lc() == 1) {
            this.Zd = oAVar.oIF();
        } else {
            this.Zd = oAVar.oA();
        }
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            this.Zd = oAVar.oA();
        }
    }

    private boolean Fs() {
        if ((com.bytedance.sdk.component.adexpress.Zd.NP() && (this.oA.NP().contains("logo-union") || this.oA.NP().contains("logounion") || this.oA.NP().contains("logoad"))) || "logo-union".equals(this.oA.NP()) || "logounion".equals(this.oA.NP()) || "logoad".equals(this.oA.NP())) {
            return true;
        }
        return false;
    }

    private boolean fYV() {
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            return false;
        }
        if ((TextUtils.isEmpty(this.NP) || !this.NP.contains("adx:")) && !YB.NP()) {
            return false;
        }
        return true;
    }

    public String AJB() {
        int i = this.EW;
        if (i != 2 && i != 13) {
            return "";
        }
        return this.NP;
    }

    public int AVU() {
        return this.Zd.xW();
    }

    public int DF() {
        return this.Zd.NP();
    }

    public int Dz() {
        return this.Zd.Do();
    }

    public int EW() {
        return (int) this.Zd.Wd();
    }

    public String FEW() {
        return this.Zd.ZdT();
    }

    public int Gx() {
        return this.Zd.TTc();
    }

    public String Jd() {
        return this.Zd.xS();
    }

    public float Jjt() {
        return this.Zd.YB();
    }

    public double KW() {
        return this.Zd.dZO();
    }

    public int MP() {
        return this.Zd.oA();
    }

    public int MsH() {
        return EW(this.Zd.rHn());
    }

    public int Mw() {
        return EW(this.Zd.XiW());
    }

    public int NP() {
        return (int) this.Zd.PS();
    }

    public int OfG() {
        return this.Zd.MP();
    }

    public float PS() {
        return this.Zd.ypP();
    }

    public int PVN() {
        String vWG = this.Zd.vWG();
        if (!"skip-with-time-skip-btn".equals(this.oA.NP()) && !ActionType.SKIP.equals(this.oA.NP()) && !TextUtils.equals("skip-with-countdowns-skip-btn", this.oA.NP())) {
            if (!"skip-with-time-countdown".equals(this.oA.NP()) && !"skip-with-time".equals(this.oA.NP())) {
                if (this.EW == 10 && TextUtils.equals(this.Zd.uZU(), "click")) {
                    return 5;
                }
                if (Fs() && fYV()) {
                    return 0;
                }
                if (Fs()) {
                    return 7;
                }
                if ("feedback-dislike".equals(this.oA.NP())) {
                    return 3;
                }
                if (!TextUtils.isEmpty(vWG) && !vWG.equals("none")) {
                    if (!vWG.equals("video") && (this.oA.EW() != 7 || !TextUtils.equals(vWG, "normal"))) {
                        if (vWG.equals("normal")) {
                            return 1;
                        }
                        if (!vWG.equals("creative") && !"slide".equals(this.Zd.uZU())) {
                            return 0;
                        }
                        return 2;
                    } else if (com.bytedance.sdk.component.adexpress.Zd.NP() && this.oA.oA() != null && this.oA.oA().av()) {
                        return 11;
                    } else {
                        return 4;
                    }
                }
            }
            return 0;
        }
        return 6;
    }

    public boolean Ps() {
        return this.Zd.pi();
    }

    public double QK() {
        return this.Zd.jio();
    }

    public String Uo() {
        return this.Zd.uZU();
    }

    public int UtC() {
        return this.Zd.YeO();
    }

    public int WDI() {
        return this.Zd.seu();
    }

    public double Wd() {
        return this.Zd.du();
    }

    public int XDO() {
        return this.Zd.xPu();
    }

    public String XN() {
        return this.Zd.QXx();
    }

    public String XS() {
        return this.Zd.YG();
    }

    public long XiW() {
        return this.Zd.vn();
    }

    public String YB() {
        if (this.EW == 1) {
            return this.NP;
        }
        return "";
    }

    public int Yx() {
        return this.Zd.Ig();
    }

    public int Zd() {
        return (int) this.Zd.Mw();
    }

    public boolean Zw() {
        return this.Zd.Ws();
    }

    public String bTk() {
        if (this.EW == 0) {
            if (!TextUtils.isEmpty(this.NP)) {
                return this.NP;
            }
            return this.lc.optString(com.bytedance.sdk.component.adexpress.Zd.dZO.lc(com.bytedance.sdk.component.adexpress.Zd.EW()));
        }
        return "";
    }

    public int chG() {
        return this.Zd.aKF();
    }

    public int dZO() {
        String phC = this.Zd.phC();
        if ("left".equals(phC)) {
            return 17;
        }
        if ("center".equals(phC)) {
            return 4;
        }
        if ("right".equals(phC)) {
            return 3;
        }
        return 2;
    }

    public double dms() {
        if (this.EW == 11) {
            try {
                double parseDouble = Double.parseDouble(this.NP);
                if (!com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    return (int) parseDouble;
                }
                return parseDouble;
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public String ds() {
        return this.Zd.rkJ();
    }

    public int du() {
        return this.Zd.HYR();
    }

    public String eUA() {
        return this.Zd.nY();
    }

    public String eZ() {
        return this.Zd.KW();
    }

    public String fH() {
        return this.Zd.vWG();
    }

    public boolean fg() {
        return this.Zd.Qz();
    }

    public int gJT() {
        return this.Zd.Pfm();
    }

    public String jio() {
        return this.Zd.AJB();
    }

    public String kso() {
        return this.Zd.Uo();
    }

    public int ktR() {
        return this.Zd.oIF();
    }

    public int lc() {
        return (int) this.Zd.Jjt();
    }

    public boolean ltG() {
        return this.Zd.dms();
    }

    public int nY() {
        return this.Zd.lc();
    }

    public float oA() {
        return this.Zd.UtC();
    }

    public int oIF() {
        return EW(this.Zd.Ps());
    }

    public boolean oKG() {
        return this.Zd.Ws();
    }

    public int oKp() {
        return this.Zd.xQO();
    }

    public boolean ob() {
        return this.Zd.DF();
    }

    public String phC() {
        return this.Zd.fH();
    }

    public boolean pi() {
        return this.Zd.JWZ();
    }

    public int qcH() {
        return this.Zd.Gx();
    }

    public int rHn() {
        return this.Zd.ktR();
    }

    public String rkJ() {
        return this.Zd.ly();
    }

    public int seu() {
        int dZO = dZO();
        if (dZO == 4) {
            return 17;
        }
        if (dZO == 3) {
            return 8388613;
        }
        return 8388611;
    }

    public double sq() {
        return this.Zd.WDI();
    }

    public int uZU() {
        return this.Zd.chG();
    }

    public boolean vWG() {
        return this.Zd.yh();
    }

    public int vx() {
        return this.Zd.VS();
    }

    public int xW() {
        return this.Zd.Zd();
    }

    public boolean yh() {
        return this.Zd.Xlf();
    }

    public String ypP() {
        return this.bTk;
    }

    public static float[] NP(String str) {
        String[] split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(RequestTimeModel.DELIMITER);
        if (split != null && split.length == 4) {
            return new float[]{Float.parseFloat(split[0]), Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3])};
        }
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    public void EW(float f) {
        this.Zd.EW(f);
    }

    public static int EW(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (str.equals("transparent")) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(RequestTimeModel.DELIMITER)) != null) {
            try {
                if (split.length == 4) {
                    return (((int) ((Float.parseFloat(split[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(split[0])) << 16) | (((int) Float.parseFloat(split[1])) << 8) | ((int) Float.parseFloat(split[2]));
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public boolean EW(int i) {
        oA oAVar = this.oA;
        if (oAVar == null) {
            return false;
        }
        if (i == 1) {
            this.Zd = oAVar.oIF();
        } else {
            this.Zd = oAVar.oA();
        }
        return this.Zd != null;
    }
}
