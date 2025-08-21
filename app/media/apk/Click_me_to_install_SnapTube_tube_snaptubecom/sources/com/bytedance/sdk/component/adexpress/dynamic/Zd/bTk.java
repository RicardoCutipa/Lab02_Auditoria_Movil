package com.bytedance.sdk.component.adexpress.dynamic.Zd;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk {
    private float AJB;
    private boolean AVU;
    private String BNu;
    private long Bp = -1;
    private String DF;
    private boolean Do;
    private boolean Dz;
    private float EW;
    private boolean FEW;
    private int Fs;
    private String Gx;
    private int HYR;
    private int Ig;
    private boolean JWZ;
    private boolean Jd;
    private String Jjt;
    private double KW;
    private String Kps;
    private String MP;
    private JSONObject Me;
    private double MsH;
    private String Mw;
    private float NP;
    private int OfG;
    private String PS;
    private int PVN;
    private int Pfm;
    private int Prr;
    private String Ps;
    private int QK;
    private int QXx;
    private int Qz;
    private int TTc;
    private String TgP;
    private int Uo;
    private String UtC;
    private int VS;
    private String WDI;
    private String Wd;
    private JSONObject Ws;
    private boolean XDO;
    private int XN;
    private int XS;
    private int XiW;
    private boolean Xlf;
    private double YB;
    private int YG;
    private int YeO;
    private boolean Yx;
    private float Zd;
    private JSONObject ZdT;
    private String Zw;
    private boolean aKF;
    private String av;
    private float bTk;
    private int bfb;
    private String chG;
    private float dZO;
    private String dms;
    private int ds;
    private String du;
    private JSONObject eUA;
    private boolean eZ;
    private boolean eg;
    private String fH;
    private List<EW> fYV;
    private String fg;
    private int gJT;
    private boolean jio;
    private int ke;
    private int kso;
    private int ktR;
    private float lc;
    private boolean ltG;
    private String ly;
    private String nY;
    private int nv;
    private boolean oA;
    private float oIF;
    private int oKG;
    private int oKp;
    private String ob;
    private String phC;
    private double pi;
    private int qcH;
    private String rHn;
    private boolean rkJ;
    private int sZ;
    private float seu;
    private int sq;
    private boolean tKy;
    private int uZU;
    private int vWG;
    private String vn;
    private int vx;
    private double xPu;
    private int xQO;
    private boolean xS;
    private String xW;
    private String yf;
    private int yh;
    private double ypP;

    public static bTk EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        bTk btk = new bTk();
        btk.NP(jSONObject.optString("adType", "embeded"));
        btk.Jjt(jSONObject.optString("clickArea", "creative"));
        btk.Mw(jSONObject.optString("clickTigger", "click"));
        btk.lc(jSONObject.optString(TtmlNode.ATTR_TTS_FONT_FAMILY, "PingFangSC"));
        btk.Zd(jSONObject.optString(TtmlNode.ATTR_TTS_TEXT_ALIGN, "left"));
        btk.oA(jSONObject.optString(TtmlNode.ATTR_TTS_COLOR, "#999999"));
        btk.bTk(jSONObject.optString("bgColor", "transparent"));
        btk.oIF(jSONObject.optString("bgImgUrl", ""));
        btk.PVN(jSONObject.optString("bgImgData", ""));
        btk.dZO(jSONObject.optString("borderColor", "#000000"));
        btk.seu(jSONObject.optString("borderStyle", "solid"));
        btk.AJB(jSONObject.optString("heightMode", "auto"));
        btk.YB(jSONObject.optString("widthMode", "fixed"));
        btk.ypP(jSONObject.optString("interactText", ""));
        btk.lc(jSONObject.optBoolean("isShowBgControl", false));
        btk.dms(jSONObject.optString("interactBgColor", ""));
        JSONObject optJSONObject = jSONObject.optJSONObject("interactPosition");
        if (optJSONObject != null) {
            btk.oIF(optJSONObject.optInt("translateY", 0));
            btk.dZO(optJSONObject.optInt("translateX", 0));
            btk.Zd(optJSONObject.optDouble("scaleX", 0.0d));
            btk.oA(optJSONObject.optDouble("scaleY", 0.0d));
        }
        btk.Wd(jSONObject.optString("interactType", ""));
        btk.oA(jSONObject.optInt("interactSlideDirection", -1));
        btk.PS(jSONObject.optString("justifyHorizontal", "space-around"));
        btk.UtC(jSONObject.optString("justifyVertical", "flex-start"));
        btk.NP(jSONObject.optDouble("timingStart"));
        btk.lc(jSONObject.optDouble("timingEnd"));
        btk.Zd((float) jSONObject.optDouble("width", 0.0d));
        btk.lc((float) jSONObject.optDouble("height", 0.0d));
        btk.EW((float) jSONObject.optDouble("borderRadius", 0.0d));
        btk.NP((float) jSONObject.optDouble("borderSize", 0.0d));
        btk.NP(jSONObject.optBoolean("interactValidate", false));
        btk.seu((float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, 0.0d));
        btk.oA((float) jSONObject.optDouble("paddingBottom", 0.0d));
        btk.bTk((float) jSONObject.optDouble("paddingLeft", 0.0d));
        btk.oIF((float) jSONObject.optDouble("paddingRight", 0.0d));
        btk.dZO((float) jSONObject.optDouble("paddingTop", 0.0d));
        btk.Zd(jSONObject.optBoolean("lineFeed", false));
        btk.seu(jSONObject.optInt("lineCount", 0));
        btk.bTk(jSONObject.optDouble("lineHeight", 1.2d));
        btk.Wd(jSONObject.optInt("letterSpacing", 0));
        btk.oA(jSONObject.optBoolean("isDataFixed", false));
        btk.Jjt(jSONObject.optInt(TtmlNode.ATTR_TTS_FONT_WEIGHT));
        btk.bTk(jSONObject.optBoolean("lineLimit"));
        btk.Mw(jSONObject.optInt("position"));
        btk.du(jSONObject.optString("align"));
        btk.oIF(jSONObject.optBoolean("useLeft"));
        btk.dZO(jSONObject.optBoolean("useRight"));
        btk.seu(jSONObject.optBoolean("useTop"));
        btk.AJB(jSONObject.optBoolean("useBottom"));
        btk.fg(jSONObject.optString("data"));
        btk.NP(jSONObject.optJSONObject("i18n"));
        btk.ypP(jSONObject.optInt("marginLeft"));
        btk.dms(jSONObject.optInt("marginRight"));
        btk.AJB(jSONObject.optInt("marginTop"));
        btk.YB(jSONObject.optInt("marginBottom"));
        btk.PS(jSONObject.optInt("tagMaxCount"));
        btk.YB(jSONObject.optBoolean("allowTextFlow"));
        btk.UtC(jSONObject.optInt("textFlowType"));
        btk.du(jSONObject.optInt("textFlowDuration"));
        btk.fg(jSONObject.optInt("left"));
        btk.phC(jSONObject.optInt("right"));
        btk.Ps(jSONObject.optInt(VerticalAlignment.TOP));
        btk.rHn(jSONObject.optInt(VerticalAlignment.BOTTOM));
        btk.phC(jSONObject.optString("alignItems", "flex-start"));
        btk.Ps(jSONObject.optString("direction", ""));
        btk.EW(jSONObject.optBoolean("loop", false));
        btk.fH(jSONObject.optInt("zIndex"));
        btk.KW(jSONObject.optInt("interactVisibleTime"));
        btk.rkJ(jSONObject.optInt("interactHiddenTime"));
        btk.dms(jSONObject.optBoolean("interactEnableMask"));
        btk.Wd(jSONObject.optBoolean("interactWontHide"));
        btk.EW(jSONObject.optString("bgGradient"));
        btk.DF(jSONObject.optInt("areaType"));
        btk.MP(jSONObject.optInt("interactSlideThreshold", 0));
        btk.jio(jSONObject.optInt("interactBottomDistance", com.bytedance.sdk.component.adexpress.Zd.NP() ? 0 : 120));
        btk.UtC(jSONObject.optBoolean("openPlayableLandingPage", false));
        btk.lc(jSONObject.optJSONObject("video"));
        btk.Zd(jSONObject.optJSONObject(AppearanceType.IMAGE));
        btk.xW(jSONObject.optInt("borderShadowExtent"));
        btk.Jjt(jSONObject.optBoolean("bgGauseBlur"));
        btk.WDI(jSONObject.optInt("bgGauseBlurRadius"));
        btk.Mw(jSONObject.optBoolean("showTimeProgress", false));
        btk.PS(jSONObject.optBoolean("showPlayButton", false));
        btk.EW(jSONObject.optDouble("bgColorCg", 0.0d));
        btk.bTk(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        btk.NP(jSONObject.optInt("borderTopLeftRadius", 0));
        btk.EW(jSONObject.optInt("borderTopRightRadius", 0));
        btk.Zd(jSONObject.optInt("borderBottomLeftRadius", 0));
        btk.lc(jSONObject.optInt("borderBottomRightRadius", 0));
        btk.oA(jSONObject.optJSONObject("interactI18n"));
        btk.fH(jSONObject.optString("imageObjectFit"));
        btk.rkJ(jSONObject.optString("interactTitle"));
        btk.nY(jSONObject.optInt("interactTextPositionTop"));
        btk.rHn(jSONObject.optString("imageLottieTosPath"));
        btk.ypP(jSONObject.optBoolean("animationsLoop"));
        btk.XiW(jSONObject.optInt("lottieAppNameMaxLength"));
        btk.MsH(jSONObject.optInt("lottieAdDescMaxLength"));
        btk.PVN(jSONObject.optInt("lottieAdTitleMaxLength"));
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("animations");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                    EW ew = new EW();
                    ew.lc(jSONObject2.optString("animationType"));
                    ew.EW(jSONObject2.optDouble("animationDuration"));
                    ew.NP(jSONObject2.optDouble("animationScaleX"));
                    ew.lc(jSONObject2.optDouble("animationScaleY"));
                    ew.Zd(jSONObject2.optString("animationTimeFunction"));
                    ew.Zd(jSONObject2.optDouble("animationDelay"));
                    ew.bTk(jSONObject2.optInt("animationIterationCount"));
                    ew.oA(jSONObject2.optString("animationDirection"));
                    ew.oA(jSONObject2.optDouble("animationInterval"));
                    ew.EW(jSONObject2.optInt("animationBorderWidth"));
                    ew.EW(jSONObject2.optLong("key"));
                    ew.NP(jSONObject2.optInt("animationEffectWidth"));
                    ew.lc(jSONObject2.optInt("animationSwing", 1));
                    ew.Zd(jSONObject2.optInt("animationTranslateX"));
                    ew.oA(jSONObject2.optInt("animationTranslateY"));
                    ew.NP(jSONObject2.optString("animationRippleBackgroundColor"));
                    ew.EW(jSONObject2.optString("animationScaleDirection"));
                    ew.oIF(jSONObject2.optInt("animationFadeStart"));
                    ew.dZO(jSONObject2.optInt("animationFadeEnd"));
                    ew.bTk(jSONObject2.optString("animationFillMode"));
                    ew.seu(jSONObject2.optInt("animationBounceHeight"));
                    if (btk.du() > 0.0d) {
                        ew.Zd(ew.Wd() + btk.du());
                    }
                    arrayList.add(ew);
                }
                btk.EW(arrayList);
            }
            if (jSONObject.has("triggerSlideMinDistance")) {
                btk.XiW(jSONObject.optString("triggerSlideDirection", MBridgeConstans.ENDCARD_URL_TYPE_PL));
                btk.EW(jSONObject.optLong("triggerSlideMinDistance", 0L));
            }
        } catch (Exception unused) {
        }
        return btk;
    }

    private void PVN(String str) {
        this.BNu = str;
    }

    public String AJB() {
        return this.Kps;
    }

    public boolean AVU() {
        return this.FEW;
    }

    public boolean DF() {
        return this.rkJ;
    }

    public int Do() {
        return this.QXx;
    }

    public int Dz() {
        return this.gJT;
    }

    public boolean FEW() {
        return this.Yx;
    }

    public int Fs() {
        return this.yh;
    }

    public int Gx() {
        return this.sq;
    }

    public int HYR() {
        return this.YG;
    }

    public int Ig() {
        return this.sZ;
    }

    public boolean JWZ() {
        return this.xS;
    }

    public int Jd() {
        return this.oKp;
    }

    public float Jjt() {
        return this.oIF;
    }

    public String KW() {
        return this.rHn;
    }

    public int MP() {
        return this.XiW;
    }

    public int Me() {
        return this.Prr;
    }

    public String MsH() {
        return this.Ps;
    }

    public float Mw() {
        return this.dZO;
    }

    public int NP() {
        return this.YeO;
    }

    public boolean OfG() {
        return this.eZ;
    }

    public float PS() {
        return this.seu;
    }

    public int Pfm() {
        return this.xQO;
    }

    public String Prr() {
        return this.chG;
    }

    public String Ps() {
        return this.Mw;
    }

    public boolean QK() {
        return this.ltG;
    }

    public String QXx() {
        return this.ly;
    }

    public boolean Qz() {
        return this.Xlf;
    }

    public int TTc() {
        return this.bfb;
    }

    public List<EW> TgP() {
        return this.fYV;
    }

    public String Uo() {
        return this.nY;
    }

    public float UtC() {
        return this.AJB;
    }

    public int VS() {
        return this.ds;
    }

    public double WDI() {
        return this.MsH;
    }

    public float Wd() {
        return this.bTk;
    }

    public boolean Ws() {
        return this.tKy;
    }

    public int XDO() {
        return this.qcH;
    }

    public JSONObject XN() {
        return this.eUA;
    }

    public int XS() {
        return this.OfG;
    }

    public String XiW() {
        return this.du;
    }

    public boolean Xlf() {
        return this.eg;
    }

    public float YB() {
        return this.EW;
    }

    public String YG() {
        return this.yf;
    }

    public int YeO() {
        return this.VS;
    }

    public int Yx() {
        return this.vWG;
    }

    public int Zd() {
        return this.HYR;
    }

    public String ZdT() {
        return this.av;
    }

    public double Zw() {
        return this.pi;
    }

    public int aKF() {
        return this.nv;
    }

    public boolean av() {
        return this.aKF;
    }

    public JSONObject bTk() {
        return this.Me;
    }

    public void bfb() {
        EW(this, this.ZdT);
    }

    public int chG() {
        return this.QK;
    }

    public double dZO() {
        return this.xPu;
    }

    public boolean dms() {
        return this.oA;
    }

    public int ds() {
        return this.XS;
    }

    public double du() {
        return this.YB;
    }

    public String eUA() {
        return this.Zw;
    }

    public int eZ() {
        return this.ktR;
    }

    public JSONObject eg() {
        return this.ZdT;
    }

    public String fH() {
        return this.UtC;
    }

    public String fYV() {
        return this.Gx;
    }

    public double fg() {
        return this.ypP;
    }

    public String gJT() {
        return this.ob;
    }

    public double jio() {
        return this.KW;
    }

    public boolean ke() {
        return this.Do;
    }

    public String kso() {
        return this.WDI;
    }

    public int ktR() {
        return this.Uo;
    }

    public int lc() {
        return this.Qz;
    }

    public boolean ltG() {
        return this.XDO;
    }

    public String ly() {
        return this.vn;
    }

    public String nY() {
        return this.fH;
    }

    public void nv() {
        EW(this, this.Ws);
    }

    public int oA() {
        return this.ke;
    }

    public int oIF() {
        return this.Pfm;
    }

    public int oKG() {
        return this.XN;
    }

    public int oKp() {
        return this.uZU;
    }

    public int ob() {
        return this.vx;
    }

    public String phC() {
        return this.Jjt;
    }

    public boolean pi() {
        return this.jio;
    }

    public String qcH() {
        return this.xW;
    }

    public String rHn() {
        return this.PS;
    }

    public String rkJ() {
        return this.BNu;
    }

    public int sZ() {
        return this.oKG;
    }

    public int seu() {
        return this.Ig;
    }

    public boolean sq() {
        return this.Jd;
    }

    public int tKy() {
        List<EW> list = this.fYV;
        if (list != null) {
            for (EW ew : list) {
                if ("translate".equals(ew.seu()) && ew.oIF() < 0) {
                    return -ew.oIF();
                }
            }
            return 0;
        }
        return 0;
    }

    public String uZU() {
        return this.MP;
    }

    public String vWG() {
        return this.DF;
    }

    public long vn() {
        return this.Bp;
    }

    public int vx() {
        return this.kso;
    }

    public int xPu() {
        return this.Fs;
    }

    public int xQO() {
        return this.TTc;
    }

    public String xS() {
        return this.TgP;
    }

    public int xW() {
        return this.PVN;
    }

    public boolean yf() {
        return this.JWZ;
    }

    public boolean yh() {
        return this.AVU;
    }

    public float ypP() {
        return this.NP;
    }

    public void AJB(String str) {
        this.phC = str;
    }

    public void DF(int i) {
        this.Prr = i;
    }

    public void Jjt(String str) {
        this.DF = str;
    }

    public void KW(int i) {
        this.Fs = i;
    }

    public void MP(int i) {
        this.sZ = i;
    }

    public void MsH(int i) {
        this.bfb = i;
    }

    public void Mw(String str) {
        this.MP = str;
    }

    public void NP(int i) {
        this.Qz = i;
    }

    public void PS(String str) {
        this.xW = str;
    }

    public String PVN() {
        return this.phC;
    }

    public void Ps(int i) {
        this.XS = i;
    }

    public void UtC(String str) {
        this.WDI = str;
    }

    public void WDI(int i) {
        this.YG = i;
    }

    public void Wd(String str) {
        this.nY = str;
    }

    public void XiW(int i) {
        this.QXx = i;
    }

    public void YB(String str) {
        this.Ps = str;
    }

    public void Zd(int i) {
        this.ke = i;
    }

    public void bTk(int i) {
        this.Ig = i;
    }

    public void dZO(float f) {
        this.seu = f;
    }

    public void dms(String str) {
        this.fH = str;
    }

    public void du(String str) {
        this.Zw = str;
    }

    public void fH(int i) {
        this.oKG = i;
    }

    public void fg(String str) {
        this.ob = str;
    }

    public void jio(int i) {
        this.TTc = i;
    }

    public void lc(int i) {
        this.HYR = i;
    }

    public void nY(int i) {
        this.xQO = i;
    }

    public void oA(int i) {
        this.Pfm = i;
    }

    public void oIF(float f) {
        this.dZO = f;
    }

    public void phC(int i) {
        this.XN = i;
    }

    public void rHn(int i) {
        this.yh = i;
    }

    public void rkJ(int i) {
        this.ds = i;
    }

    public void seu(float f) {
        this.AJB = f;
    }

    public void xW(int i) {
        this.VS = i;
    }

    public void ypP(String str) {
        this.rHn = str;
    }

    public void AJB(int i) {
        this.vWG = i;
    }

    public void Jjt(int i) {
        this.oKp = i;
    }

    public void Mw(int i) {
        this.vx = i;
    }

    public void NP(float f) {
        this.NP = f;
    }

    public void PS(int i) {
        this.OfG = i;
    }

    public void PVN(int i) {
        this.nv = i;
    }

    public void Ps(String str) {
        this.chG = str;
    }

    public void UtC(int i) {
        this.sq = i;
    }

    public void Wd(int i) {
        this.ktR = i;
    }

    public void XiW(String str) {
        this.vn = str;
    }

    public void YB(int i) {
        this.uZU = i;
    }

    public void Zd(float f) {
        this.Zd = f;
    }

    public void bTk(float f) {
        this.oIF = f;
    }

    public void dZO(String str) {
        this.du = str;
    }

    public void dms(int i) {
        this.kso = i;
    }

    public void du(int i) {
        this.QK = i;
    }

    public void fH(String str) {
        this.av = str;
    }

    public void fg(int i) {
        this.gJT = i;
    }

    public void lc(float f) {
        this.lc = f;
    }

    public void oA(float f) {
        this.bTk = f;
    }

    public void oIF(String str) {
        this.UtC = str;
    }

    public void phC(String str) {
        this.Gx = str;
    }

    public void rHn(String str) {
        this.yf = str;
    }

    public void rkJ(String str) {
        this.ly = str;
    }

    public void seu(String str) {
        this.fg = str;
    }

    public void ypP(int i) {
        this.qcH = i;
    }

    public void AJB(boolean z) {
        this.ltG = z;
    }

    public void Jjt(boolean z) {
        this.Xlf = z;
    }

    public void Mw(boolean z) {
        this.Do = z;
    }

    public void NP(boolean z) {
        this.oA = z;
    }

    public void PS(boolean z) {
        this.aKF = z;
    }

    public void UtC(boolean z) {
        this.JWZ = z;
    }

    public void Wd(boolean z) {
        this.tKy = z;
    }

    public void YB(boolean z) {
        this.AVU = z;
    }

    public void Zd(String str) {
        this.Jjt = str;
    }

    public void bTk(String str) {
        this.PS = str;
    }

    public void dZO(int i) {
        this.PVN = i;
    }

    public void dms(boolean z) {
        this.xS = z;
    }

    public void lc(double d) {
        this.ypP = d;
    }

    public void oA(String str) {
        this.Mw = str;
    }

    public void oIF(int i) {
        this.XiW = i;
    }

    public void seu(int i) {
        this.Uo = i;
    }

    public void ypP(boolean z) {
        this.eg = z;
    }

    public void NP(double d) {
        this.YB = d;
    }

    public void Zd(double d) {
        this.MsH = d;
    }

    public void bTk(double d) {
        this.pi = d;
    }

    public void dZO(boolean z) {
        this.FEW = z;
    }

    public void lc(String str) {
        this.Wd = str;
    }

    public void oA(double d) {
        this.KW = d;
    }

    public void oIF(boolean z) {
        this.eZ = z;
    }

    public void seu(boolean z) {
        this.Jd = z;
    }

    public void NP(String str) {
        this.dms = str;
    }

    public void Zd(boolean z) {
        this.jio = z;
    }

    public void bTk(boolean z) {
        this.XDO = z;
    }

    public void lc(boolean z) {
        this.rkJ = z;
    }

    public void oA(boolean z) {
        this.Yx = z;
    }

    public void NP(JSONObject jSONObject) {
        this.eUA = jSONObject;
    }

    public void Zd(JSONObject jSONObject) {
        this.ZdT = jSONObject;
    }

    public void lc(JSONObject jSONObject) {
        this.Ws = jSONObject;
    }

    public void oA(JSONObject jSONObject) {
        this.Me = jSONObject;
    }

    public boolean EW() {
        return this.Dz;
    }

    public void EW(boolean z) {
        this.Dz = z;
    }

    public void EW(int i) {
        this.YeO = i;
    }

    public void EW(double d) {
        this.xPu = d;
    }

    public void EW(String str) {
        this.Kps = str;
    }

    public void EW(float f) {
        this.EW = f;
    }

    public void EW(List<EW> list) {
        this.fYV = list;
    }

    public void EW(long j) {
        this.Bp = j;
    }

    private void EW(bTk btk, JSONObject jSONObject) {
        if (btk == null || jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            next.hashCode();
            char c = 65535;
            switch (next.hashCode()) {
                case -2067713583:
                    if (next.equals("isShowBgControl")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1965619659:
                    if (next.equals("clickArea")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1912831834:
                    if (next.equals("triggerSlideDirection")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1885934767:
                    if (next.equals("bgImgUrl")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1822062213:
                    if (next.equals("lineCount")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1821293778:
                    if (next.equals("openPlayableLandingPage")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1813937113:
                    if (next.equals("lineLimit")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1578250488:
                    if (next.equals("interactBgColor")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1501175880:
                    if (next.equals("paddingLeft")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -1422965251:
                    if (next.equals("adType")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -1383228885:
                    if (next.equals(VerticalAlignment.BOTTOM)) {
                        c = '\n';
                        break;
                    }
                    break;
                case -1224696685:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        c = 11;
                        break;
                    }
                    break;
                case -1221029593:
                    if (next.equals("height")) {
                        c = '\f';
                        break;
                    }
                    break;
                case -1065511464:
                    if (next.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        c = '\r';
                        break;
                    }
                    break;
                case -1063257157:
                    if (next.equals("alignItems")) {
                        c = 14;
                        break;
                    }
                    break;
                case -1046708884:
                    if (next.equals("interactValidate")) {
                        c = 15;
                        break;
                    }
                    break;
                case -1044792121:
                    if (next.equals("marginTop")) {
                        c = 16;
                        break;
                    }
                    break;
                case -1019884910:
                    if (next.equals("useBottom")) {
                        c = 17;
                        break;
                    }
                    break;
                case -1005195314:
                    if (next.equals("triggerSlideMinDistance")) {
                        c = 18;
                        break;
                    }
                    break;
                case -962590849:
                    if (next.equals("direction")) {
                        c = 19;
                        break;
                    }
                    break;
                case -912366651:
                    if (next.equals("tagMaxCount")) {
                        c = 20;
                        break;
                    }
                    break;
                case -848877971:
                    if (next.equals("interactHiddenTime")) {
                        c = 21;
                        break;
                    }
                    break;
                case -836058546:
                    if (next.equals("useTop")) {
                        c = 22;
                        break;
                    }
                    break;
                case -734428249:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        c = 23;
                        break;
                    }
                    break;
                case -731417480:
                    if (next.equals("zIndex")) {
                        c = 24;
                        break;
                    }
                    break;
                case -709393864:
                    if (next.equals("timingStart")) {
                        c = 25;
                        break;
                    }
                    break;
                case -515807685:
                    if (next.equals("lineHeight")) {
                        c = 26;
                        break;
                    }
                    break;
                case -321658193:
                    if (next.equals("textFlowDuration")) {
                        c = 27;
                        break;
                    }
                    break;
                case -295409451:
                    if (next.equals("useRight")) {
                        c = 28;
                        break;
                    }
                    break;
                case -289173127:
                    if (next.equals("marginBottom")) {
                        c = 29;
                        break;
                    }
                    break;
                case -204859874:
                    if (next.equals("bgColor")) {
                        c = 30;
                        break;
                    }
                    break;
                case -148259282:
                    if (next.equals("useLeft")) {
                        c = 31;
                        break;
                    }
                    break;
                case -51738487:
                    if (next.equals("widthMode")) {
                        c = ' ';
                        break;
                    }
                    break;
                case 115029:
                    if (next.equals(VerticalAlignment.TOP)) {
                        c = '!';
                        break;
                    }
                    break;
                case 3076010:
                    if (next.equals("data")) {
                        c = '\"';
                        break;
                    }
                    break;
                case 3317767:
                    if (next.equals("left")) {
                        c = '#';
                        break;
                    }
                    break;
                case 3327652:
                    if (next.equals("loop")) {
                        c = '$';
                        break;
                    }
                    break;
                case 90130308:
                    if (next.equals("paddingTop")) {
                        c = '%';
                        break;
                    }
                    break;
                case 92903173:
                    if (next.equals("align")) {
                        c = '&';
                        break;
                    }
                    break;
                case 94842723:
                    if (next.equals(TtmlNode.ATTR_TTS_COLOR)) {
                        c = '\'';
                        break;
                    }
                    break;
                case 108511772:
                    if (next.equals("right")) {
                        c = '(';
                        break;
                    }
                    break;
                case 113126854:
                    if (next.equals("width")) {
                        c = ')';
                        break;
                    }
                    break;
                case 164611121:
                    if (next.equals("timingEnd")) {
                        c = '*';
                        break;
                    }
                    break;
                case 202355100:
                    if (next.equals("paddingBottom")) {
                        c = '+';
                        break;
                    }
                    break;
                case 247204452:
                    if (next.equals("allowTextFlow")) {
                        c = ',';
                        break;
                    }
                    break;
                case 302841174:
                    if (next.equals("interactWontHide")) {
                        c = '-';
                        break;
                    }
                    break;
                case 365601008:
                    if (next.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        c = '.';
                        break;
                    }
                    break;
                case 428975654:
                    if (next.equals("justifyVertical")) {
                        c = '/';
                        break;
                    }
                    break;
                case 439444041:
                    if (next.equals("interactVisibleTime")) {
                        c = '0';
                        break;
                    }
                    break;
                case 713848971:
                    if (next.equals("paddingRight")) {
                        c = '1';
                        break;
                    }
                    break;
                case 722830999:
                    if (next.equals("borderColor")) {
                        c = '2';
                        break;
                    }
                    break;
                case 737768677:
                    if (next.equals("borderStyle")) {
                        c = '3';
                        break;
                    }
                    break;
                case 747804969:
                    if (next.equals("position")) {
                        c = '4';
                        break;
                    }
                    break;
                case 791643104:
                    if (next.equals("isDataFixed")) {
                        c = '5';
                        break;
                    }
                    break;
                case 975087886:
                    if (next.equals("marginRight")) {
                        c = '6';
                        break;
                    }
                    break;
                case 1110826708:
                    if (next.equals("justifyHorizontal")) {
                        c = '7';
                        break;
                    }
                    break;
                case 1122368895:
                    if (next.equals("interactPosition")) {
                        c = '8';
                        break;
                    }
                    break;
                case 1188229042:
                    if (next.equals("lineFeed")) {
                        c = '9';
                        break;
                    }
                    break;
                case 1332036739:
                    if (next.equals("interactText")) {
                        c = ':';
                        break;
                    }
                    break;
                case 1332055696:
                    if (next.equals("interactType")) {
                        c = ';';
                        break;
                    }
                    break;
                case 1349188574:
                    if (next.equals("borderRadius")) {
                        c = '<';
                        break;
                    }
                    break;
                case 1360828714:
                    if (next.equals("clickTigger")) {
                        c = '=';
                        break;
                    }
                    break;
                case 1490178922:
                    if (next.equals("heightMode")) {
                        c = '>';
                        break;
                    }
                    break;
                case 1761274325:
                    if (next.equals("textFlowType")) {
                        c = '?';
                        break;
                    }
                    break;
                case 1824903757:
                    if (next.equals("borderSize")) {
                        c = '@';
                        break;
                    }
                    break;
                case 1970934485:
                    if (next.equals("marginLeft")) {
                        c = 'A';
                        break;
                    }
                    break;
                case 2111078717:
                    if (next.equals("letterSpacing")) {
                        c = 'B';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    btk.lc(jSONObject.optBoolean(next, false));
                    break;
                case 1:
                    btk.Jjt(jSONObject.optString(next));
                    break;
                case 2:
                    btk.XiW(jSONObject.optString(next));
                    break;
                case 3:
                    btk.oIF(jSONObject.optString(next));
                    break;
                case 4:
                    btk.seu(jSONObject.optInt(next));
                    break;
                case 5:
                    btk.UtC(jSONObject.optBoolean(next));
                    break;
                case 6:
                    btk.bTk(jSONObject.optBoolean(next));
                    break;
                case 7:
                    btk.dms(jSONObject.optString(next));
                    break;
                case '\b':
                    btk.bTk((float) jSONObject.optDouble(next));
                    break;
                case '\t':
                    btk.NP(jSONObject.optString(next));
                    break;
                case '\n':
                    btk.rHn(jSONObject.optInt(next));
                    break;
                case 11:
                    btk.lc(jSONObject.optString(next));
                    break;
                case '\f':
                    btk.lc((float) jSONObject.optDouble(next));
                    break;
                case '\r':
                    btk.Zd(jSONObject.optString(next));
                    break;
                case 14:
                    btk.phC(jSONObject.optString(next));
                    break;
                case 15:
                    btk.NP(jSONObject.optBoolean(next));
                    break;
                case 16:
                    btk.AJB(jSONObject.optInt(next));
                    break;
                case 17:
                    btk.AJB(jSONObject.optBoolean(next));
                    break;
                case 18:
                    btk.EW(jSONObject.optLong(next));
                    break;
                case 19:
                    btk.Ps(jSONObject.optString(next));
                    break;
                case 20:
                    btk.PS(jSONObject.optInt(next));
                    break;
                case 21:
                    btk.rkJ(jSONObject.optInt(next));
                    break;
                case 22:
                    btk.seu(jSONObject.optBoolean(next));
                    break;
                case 23:
                    btk.Jjt(jSONObject.optInt(next));
                    break;
                case 24:
                    btk.fH(jSONObject.optInt(next));
                    break;
                case 25:
                    btk.NP(jSONObject.optDouble(next));
                    break;
                case 26:
                    btk.bTk(jSONObject.optDouble(next));
                    break;
                case 27:
                    btk.du(jSONObject.optInt(next));
                    break;
                case 28:
                    btk.dZO(jSONObject.optBoolean(next));
                    break;
                case 29:
                    btk.YB(jSONObject.optInt(next));
                    break;
                case 30:
                    btk.bTk(jSONObject.optString(next));
                    break;
                case 31:
                    btk.oIF(jSONObject.optBoolean(next));
                    break;
                case ' ':
                    btk.YB(jSONObject.optString(next));
                    break;
                case '!':
                    btk.Ps(jSONObject.optInt(next));
                    break;
                case '\"':
                    btk.fg(jSONObject.optString(next));
                    break;
                case '#':
                    btk.fg(jSONObject.optInt(next));
                    break;
                case '$':
                    btk.EW(jSONObject.optBoolean(next));
                    break;
                case '%':
                    btk.dZO((float) jSONObject.optDouble(next));
                    break;
                case '&':
                    btk.du(jSONObject.optString(next));
                    break;
                case '\'':
                    btk.oA(jSONObject.optString(next));
                    break;
                case '(':
                    btk.phC(jSONObject.optInt(next));
                    break;
                case ')':
                    btk.Zd((float) jSONObject.optDouble(next));
                    break;
                case '*':
                    btk.lc(jSONObject.optDouble(next));
                    break;
                case '+':
                    btk.oA((float) jSONObject.optDouble(next));
                    break;
                case ',':
                    btk.YB(jSONObject.optBoolean(next));
                    break;
                case '-':
                    btk.Wd(jSONObject.optBoolean(next));
                    break;
                case '.':
                    btk.seu((float) jSONObject.optDouble(next));
                    break;
                case '/':
                    btk.UtC(jSONObject.optString(next));
                    break;
                case '0':
                    btk.KW(jSONObject.optInt(next));
                    break;
                case '1':
                    btk.oIF((float) jSONObject.optDouble(next));
                    break;
                case '2':
                    btk.dZO(jSONObject.optString(next));
                    break;
                case '3':
                    btk.seu(jSONObject.optString(next));
                    break;
                case '4':
                    btk.Mw(jSONObject.optInt(next));
                    break;
                case '5':
                    btk.oA(jSONObject.optBoolean(next));
                    break;
                case '6':
                    btk.dms(jSONObject.optInt(next));
                    break;
                case '7':
                    btk.PS(jSONObject.optString(next));
                    break;
                case '8':
                    JSONObject optJSONObject = jSONObject.optJSONObject(next);
                    if (optJSONObject == null) {
                        break;
                    } else {
                        btk.oIF(optJSONObject.optInt("translateY", 0));
                        btk.dZO(optJSONObject.optInt("translateX", 0));
                        btk.Zd(optJSONObject.optDouble("scaleX", 0.0d));
                        btk.oA(optJSONObject.optDouble("scaleY", 0.0d));
                        break;
                    }
                case '9':
                    btk.Zd(jSONObject.optBoolean(next));
                    break;
                case ':':
                    btk.ypP(jSONObject.optString(next));
                    break;
                case ';':
                    btk.Wd(jSONObject.optString(next));
                    break;
                case '<':
                    btk.EW((float) jSONObject.optDouble(next));
                    break;
                case '=':
                    btk.Mw(jSONObject.optString(next));
                    break;
                case '>':
                    btk.AJB(jSONObject.optString(next));
                    break;
                case '?':
                    btk.UtC(jSONObject.optInt(next));
                    break;
                case '@':
                    btk.NP((float) jSONObject.optDouble(next));
                    break;
                case 'A':
                    btk.ypP(jSONObject.optInt(next));
                    break;
                case 'B':
                    btk.Wd(jSONObject.optInt(next));
                    break;
            }
        }
    }
}
