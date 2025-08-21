package com.bytedance.sdk.openadsdk.mediation.lc;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.bTk;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc implements Comparable<lc> {
    private double AJB;
    private boolean DF;
    protected bTk EW;
    private long FEW;
    private String Jd;
    private boolean KW;
    private int MP;
    private boolean MsH;
    private String Mw;
    private View OfG;
    private int PS;
    private String Ps;
    private int Uo;
    private int UtC;
    private PAGMBaseAd WDI;
    private String XDO;
    private double YB;
    private double Zd;
    private boolean Zw;
    private int bTk;
    private String dZO;
    private String du;
    private volatile boolean eZ;
    private String fg;
    private String kso;
    private String ltG;
    private boolean nY;
    private double oA;
    private boolean oIF;
    private String oKp;
    private String phC;
    private int pi;
    private String qcH;
    private int rHn;
    private String seu;
    private int uZU;
    private int vWG;
    private String vx;
    private String xW;
    private List<String> lc = new ArrayList();
    private int ypP = 1;
    private int dms = 1;
    private int Wd = 1;
    private int Jjt = 1;
    private volatile boolean fH = false;
    private volatile boolean rkJ = false;
    private volatile boolean XiW = false;
    private volatile boolean PVN = false;
    private final AtomicBoolean jio = new AtomicBoolean(false);
    private String ktR = "1";
    private double Yx = 1.0d;
    private Map<String, Object> ob = new HashMap();
    private Map<String, Object> eUA = new HashMap();
    private final long NP = SystemClock.elapsedRealtime();

    public lc(PAGMBaseAd pAGMBaseAd) {
        this.WDI = pAGMBaseAd;
    }

    public boolean AJB() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.isAdnPreload();
        }
        return false;
    }

    public boolean AVU() {
        return false;
    }

    public double DF() {
        if (Uo()) {
            if (MP() < 0.0d) {
                return 0.0d;
            }
            return MP();
        }
        return this.Zd;
    }

    public String Dz() {
        if (this.DF) {
            return "undefined";
        }
        int i = this.uZU;
        if (i == 0) {
            return "publisher_defined";
        }
        if (i != 1 && i != 2) {
            return "undefined";
        }
        return "exact";
    }

    public PAGMBaseAd EW() {
        return this.WDI;
    }

    public String FEW() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return ((PAGMNativeAd) pAGMBaseAd).getTitle();
        }
        return "";
    }

    public View Gx() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return ((PAGMNativeAd) pAGMBaseAd).getMediaView();
        }
        return null;
    }

    public String Jd() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return ((PAGMNativeAd) pAGMBaseAd).getAdDescription();
        }
        return "";
    }

    public boolean Jjt() {
        return this.eZ;
    }

    public String KW() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.getSubAdnName();
        }
        return "";
    }

    public double MP() {
        return this.AJB;
    }

    public double MsH() {
        if (Uo()) {
            if (MP() < 0.0d) {
                return 0.0d;
            }
            return MP();
        } else if (qcH()) {
            PAGMBaseAd pAGMBaseAd = this.WDI;
            if (pAGMBaseAd != null) {
                this.oA = pAGMBaseAd.getClientBiddingCpm();
            }
            double d = this.oA;
            if (d != 0.0d) {
                return d * Double.valueOf(this.ktR).doubleValue() * this.Yx;
            }
            return this.Zd * Double.valueOf(this.ktR).doubleValue() * this.Yx;
        } else {
            if (kso()) {
                return this.Zd * Double.valueOf(this.ktR).doubleValue() * this.Yx;
            }
            return this.Zd;
        }
    }

    public final long Mw() {
        return this.FEW;
    }

    public boolean NP() {
        if (this.fH) {
            return true;
        }
        this.fH = true;
        return false;
    }

    public String OfG() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.getReqId();
        }
        return null;
    }

    public Map<String, Object> PS() {
        return this.eUA;
    }

    public String PVN() {
        return this.seu;
    }

    public boolean Ps() {
        return this.oIF;
    }

    public void QK() {
        try {
            PAGMBaseAd pAGMBaseAd = this.WDI;
            if (pAGMBaseAd != null) {
                ((PAGMNativeAd) pAGMBaseAd).unregisterView();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA(PAGUserInfoForSegment.TAG, "unregisterView", th.getMessage());
        }
    }

    public boolean Uo() {
        if (this.uZU == 2) {
            return true;
        }
        return false;
    }

    public String UtC() {
        return this.ktR;
    }

    public String WDI() {
        if (Uo()) {
            if (MP() < 0.0d) {
                return "-1";
            }
            return String.valueOf(MP());
        }
        return String.valueOf(MsH());
    }

    public String Wd() {
        return this.Jd;
    }

    public int XDO() {
        return this.vWG;
    }

    public void XN() {
        this.EW = null;
    }

    public boolean XS() {
        return this.MsH;
    }

    public String XiW() {
        return this.dZO;
    }

    public int YB() {
        return this.UtC;
    }

    public int Yx() {
        return this.uZU;
    }

    public boolean Zd() {
        if (this.XiW) {
            return true;
        }
        this.XiW = true;
        return false;
    }

    public String Zw() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return ((PAGMNativeAd) pAGMBaseAd).getActionText();
        }
        return "";
    }

    public String bTk() {
        return this.phC;
    }

    public boolean chG() {
        return this.KW;
    }

    public String dZO() {
        return this.du;
    }

    public String dms() {
        return this.ltG;
    }

    public String ds() {
        return this.xW;
    }

    public String du() {
        return this.XDO;
    }

    @Deprecated
    public View eUA() {
        PAGMBaseAd pAGMBaseAd;
        if (this.OfG == null && (pAGMBaseAd = this.WDI) != null) {
            this.OfG = ((PAGMNativeAd) pAGMBaseAd).getAdLogoView();
        }
        View view = this.OfG;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.OfG);
            }
        }
        return this.OfG;
    }

    public int eZ() {
        return this.bTk;
    }

    public int fH() {
        return this.pi;
    }

    public String fg() {
        return this.vx;
    }

    public boolean gJT() {
        return false;
    }

    public String jio() {
        if (Uo()) {
            if (xW() < 0.0d) {
                return "-1";
            }
            return String.valueOf(xW());
        }
        return String.valueOf(MsH());
    }

    public boolean kso() {
        if (this.uZU == 3) {
            return true;
        }
        return false;
    }

    public boolean ktR() {
        if (this.uZU == 100) {
            return true;
        }
        return false;
    }

    public boolean lc() {
        if (this.rkJ) {
            return true;
        }
        this.rkJ = true;
        return false;
    }

    public PAGMBaseAd.AdIsReadyStatus ltG() {
        try {
            PAGMBaseAd pAGMBaseAd = this.WDI;
            if (pAGMBaseAd != null) {
                return pAGMBaseAd.isReadyStatus();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA(PAGUserInfoForSegment.TAG, "isReadyStatus", th.getMessage());
        }
        return PAGMBaseAd.AdIsReadyStatus.ADN_NO_READY_API;
    }

    public JSONObject nY() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.getAdnEventExtra();
        }
        return null;
    }

    public int oA() {
        return this.rHn;
    }

    public String oIF() {
        return this.Ps;
    }

    public String oKG() {
        return String.valueOf(this.MP);
    }

    public int oKp() {
        return this.Uo;
    }

    public View ob() {
        return null;
    }

    public String phC() {
        return this.oKp;
    }

    public boolean pi() {
        if (this.uZU == 0) {
            return true;
        }
        return false;
    }

    public boolean qcH() {
        if (this.uZU == 1) {
            return true;
        }
        return false;
    }

    public int rHn() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd == null || !((PAGMNativeAd) pAGMBaseAd).isVideo()) {
            return 1;
        }
        return 5;
    }

    public String rkJ() {
        return this.kso;
    }

    public String seu() {
        return this.fg;
    }

    public boolean sq() {
        return this.Zw;
    }

    public boolean uZU() {
        if (this.uZU == 1 && !this.nY && this.DF) {
            return true;
        }
        return false;
    }

    public boolean vWG() {
        int i = this.uZU;
        if (i == 0 || i == 100 || (i == 1 && !this.nY)) {
            return true;
        }
        return false;
    }

    public String vx() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return ((PAGMNativeAd) pAGMBaseAd).getIconUrl();
        }
        return "";
    }

    public double xW() {
        return this.YB;
    }

    public Map<String, Object> yh() {
        PAGMBaseAd pAGMBaseAd = this.WDI;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.getMediaExtraInfo();
        }
        return new HashMap();
    }

    public int ypP() {
        return this.PS;
    }

    public void EW(int i) {
        this.rHn = i;
    }

    public void Jjt(String str) {
        this.kso = str;
    }

    public final boolean Mw(String str) {
        PAGMBaseAd.AdIsReadyStatus ltG = ltG();
        return ltG == PAGMBaseAd.AdIsReadyStatus.ADN_NO_READY_API ? !com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().EW(str, this) : ltG == PAGMBaseAd.AdIsReadyStatus.AD_IS_READY;
    }

    public void PS(String str) {
        this.xW = str;
    }

    public void Wd(String str) {
        this.qcH = str;
    }

    public void YB(String str) {
        this.XDO = str;
    }

    public int bTk(String str) {
        if (TextUtils.equals(str, this.Mw)) {
            return this.Wd;
        }
        return this.ypP;
    }

    public void dZO(String str) {
        this.ltG = str;
    }

    public void dms(String str) {
        this.oKp = str;
    }

    public void oA(String str) {
        this.Mw = str;
    }

    public int oIF(String str) {
        if (TextUtils.equals(str, this.Mw)) {
            return this.Jjt;
        }
        return this.dms;
    }

    public void seu(String str) {
        this.ktR = str;
    }

    public void ypP(String str) {
        this.vx = str;
    }

    public void AJB(String str) {
        try {
            double parseDouble = Double.parseDouble(str);
            this.Yx = parseDouble;
            if (parseDouble <= 0.0d) {
                this.Yx = 1.0d;
            }
        } catch (Throwable unused) {
            this.Yx = 1.0d;
        }
    }

    public void EW(String str) {
        this.phC = str;
    }

    public void NP(String str) {
        this.Ps = str;
    }

    public void YB(int i) {
        this.Uo = i;
    }

    public void Zd(String str) {
        this.fg = str;
    }

    public void dZO(int i) {
        this.pi = i;
    }

    public void dms(int i) {
        this.MP = i;
    }

    public void lc(String str) {
        this.du = str;
    }

    public void oA(int i) {
        this.Jjt = i;
    }

    public void seu(int i) {
        this.bTk = i;
    }

    public void ypP(int i) {
        this.vWG = i;
    }

    public void EW(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.ob.put(str, obj);
    }

    public void NP(int i) {
        this.UtC = i;
    }

    public void Zd(int i) {
        this.Wd = i;
    }

    public void lc(int i) {
        this.PS = i;
    }

    public void oA(boolean z) {
        this.nY = z;
    }

    public void NP(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.eUA.put(str, obj);
    }

    public void Zd(boolean z) {
        this.KW = z;
    }

    public void bTk(int i) {
        this.ypP = i;
    }

    public void lc(double d) {
        this.YB = d;
    }

    public void oIF(int i) {
        this.dms = i;
    }

    public void AJB(int i) {
        this.uZU = i;
    }

    public void EW(boolean z) {
        this.eZ = z;
    }

    public void bTk(boolean z) {
        this.DF = z;
    }

    public void lc(boolean z) {
        this.MsH = z;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, boolean z, boolean z2, boolean z3) {
        if (this.jio.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this, lcVar, SystemClock.elapsedRealtime() - this.NP, z, z2, z3);
    }

    public void NP(double d) {
        this.AJB = d;
    }

    public void NP(boolean z) {
        this.Zw = z;
    }

    public final void EW(long j) {
        if (this.FEW == 0) {
            this.FEW = j;
        }
    }

    public void EW(double d) {
        this.Zd = d;
    }

    public void EW(@NonNull PAGMViewBinder pAGMViewBinder, @NonNull List<View> list) {
        try {
            PAGMBaseAd pAGMBaseAd = this.WDI;
            if (pAGMBaseAd != null) {
                ((PAGMNativeAd) pAGMBaseAd).registerViewForInteraction(pAGMViewBinder, list);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA(PAGUserInfoForSegment.TAG, "registerViewForInteraction", th.getMessage());
        }
    }

    public void EW(@NonNull Context context, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, PAGMViewBinder pAGMViewBinder) {
        if (list3 != null) {
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            list2.addAll(list3);
        }
        EW(pAGMViewBinder, list);
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(lc lcVar) {
        if (lcVar != null && this.vWG <= lcVar.XDO()) {
            if (this.vWG < lcVar.XDO()) {
                return -1;
            }
            if (this.Uo > lcVar.oKp()) {
                return 1;
            }
            return this.Uo < lcVar.oKp() ? -1 : 0;
        }
        return 1;
    }
}
