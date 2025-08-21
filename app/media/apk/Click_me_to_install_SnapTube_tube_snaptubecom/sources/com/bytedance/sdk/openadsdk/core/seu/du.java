package com.bytedance.sdk.openadsdk.core.seu;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.NP.AJB;
import com.bytedance.sdk.component.adexpress.NP.dms;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.MP;
import com.bytedance.sdk.openadsdk.core.NP.EW;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.lc.Zd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.xW;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class du extends com.bytedance.sdk.openadsdk.core.oA.lc implements com.bytedance.sdk.component.adexpress.NP.Jjt, com.bytedance.sdk.component.adexpress.NP.dZO, com.bytedance.sdk.component.adexpress.dynamic.Zd, EW.InterfaceC0146EW, Wd {
    public static int phC = 500;
    protected AdSlot AJB;
    private final SparseArray<lc.EW> AVU;
    private float DF;
    private boolean EW;
    private com.bytedance.sdk.component.adexpress.NP.bTk FEW;
    private com.bytedance.sdk.openadsdk.core.ypP.NP.oA Jd;
    protected com.bytedance.sdk.component.adexpress.NP.lc Jjt;
    private String KW;
    private com.bytedance.sdk.openadsdk.Zd.Zd.oA MP;
    public com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> MsH;
    protected boolean Mw;
    private int NP;
    private int OfG;
    boolean PS;
    protected com.bytedance.sdk.component.adexpress.NP.NP PVN;
    public boolean Ps;
    private float QK;
    private boolean Uo;
    protected int UtC;
    private String WDI;
    protected boolean Wd;
    private fH XDO;
    private float XN;
    private long XS;
    long XiW;
    protected com.bytedance.sdk.openadsdk.core.model.UtC YB;
    private final Runnable Yx;
    private TTDislikeDialogAbstract Zd;
    private List<com.bytedance.sdk.component.adexpress.NP.AJB> Zw;
    private dZO bTk;
    protected final Context dZO;
    protected boolean dms;
    protected String du;
    private com.bytedance.sdk.component.adexpress.NP.dms eUA;
    private com.bytedance.sdk.component.adexpress.NP.Mw eZ;
    boolean fH;
    protected HashSet<String> fg;
    private float gJT;
    private Zd.EW jio;
    private final ViewTreeObserver.OnScrollChangedListener kso;
    private final Runnable ktR;
    private com.bytedance.sdk.openadsdk.lc.lc lc;
    private com.bytedance.sdk.openadsdk.core.ypP.Zd.lc ltG;
    private float nY;
    private PAGExpressAdWrapperListener oA;
    private seu oIF;
    private ThemeStatusBroadcastReceiver oKp;
    private com.bytedance.sdk.component.adexpress.NP.seu ob;
    private final Runnable pi;
    private lc qcH;
    int rHn;
    public com.bytedance.sdk.openadsdk.Zd.oIF rkJ;
    protected String seu;
    private float sq;
    private final AtomicBoolean uZU;
    private phC vWG;
    private AJB.EW vx;
    private String xW;
    private com.bytedance.sdk.openadsdk.core.lc.oIF yh;
    public FrameLayout ypP;

    public du(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.UtC utC, AdSlot adSlot, String str) {
        super(context);
        this.EW = true;
        this.NP = 0;
        this.seu = "embeded_ad";
        this.KW = null;
        this.Wd = false;
        this.Mw = false;
        this.PS = true;
        this.UtC = -1;
        this.xW = "";
        this.Ps = false;
        this.Uo = true;
        this.rHn = -1;
        this.rkJ = new com.bytedance.sdk.openadsdk.Zd.oIF();
        this.XiW = 0L;
        this.uZU = new AtomicBoolean(false);
        this.kso = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.seu.du.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                du duVar = du.this;
                if (!duVar.PS) {
                    return;
                }
                duVar.phC();
                du duVar2 = du.this;
                duVar2.removeCallbacks(duVar2.pi);
                du duVar3 = du.this;
                duVar3.postDelayed(duVar3.pi, 500L);
            }
        };
        this.pi = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.du.2
            @Override // java.lang.Runnable
            public void run() {
                if (MP.EW(du.this, 0, 5)) {
                    du duVar = du.this;
                    duVar.oA(duVar.getVisibility());
                    return;
                }
                du.this.oA(8);
            }
        };
        this.ktR = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.du.3
            @Override // java.lang.Runnable
            public void run() {
                du.this.oA(0);
            }
        };
        this.Yx = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.du.4
            @Override // java.lang.Runnable
            public void run() {
                du.this.oA(8);
            }
        };
        this.OfG = 8;
        this.AVU = new SparseArray<>();
        this.sq = -1.0f;
        this.QK = -1.0f;
        this.gJT = -1.0f;
        this.XN = -1.0f;
        this.XS = 0L;
        this.seu = str;
        this.dZO = context;
        this.YB = utC;
        this.AJB = adSlot;
        this.Ps = false;
        bTk();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:1|2|3|(2:5|(22:7|8|9|10|(2:12|(13:14|15|16|(2:22|23)|47|25|(1:27)(1:45)|28|(1:44)|32|(3:40|(1:42)|43)(1:36)|37|38))|50|15|16|(4:18|20|22|23)|47|25|(0)(0)|28|(1:30)|44|32|(1:34)|40|(0)|43|37|38))|54|8|9|10|(0)|50|15|16|(0)|47|25|(0)(0)|28|(0)|44|32|(0)|40|(0)|43|37|38) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
        if (r12.YB.Jr() != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
        r7 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[Catch: Exception -> 0x0057, TRY_LEAVE, TryCatch #1 {Exception -> 0x0057, blocks: (B:11:0x0041, B:13:0x0049), top: B:56:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[Catch: Exception -> 0x0082, TryCatch #2 {Exception -> 0x0082, blocks: (B:18:0x005a, B:20:0x0066, B:22:0x006f, B:24:0x0078), top: B:58:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Mw() {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.seu.du.Mw():void");
    }

    private void PS() {
        if (this.YB.Kps() == 1 && this.YB.ZdT()) {
            com.bytedance.sdk.component.adexpress.NP.bTk btk = new com.bytedance.sdk.component.adexpress.NP.bTk(this.dZO, this.eUA, new fg(this, this.oKp, this.eUA));
            this.FEW = btk;
            this.Zw.add(btk);
            this.vx = new com.bytedance.sdk.component.adexpress.NP.ypP(this.Zw, this.ob);
        } else if (rkJ()) {
            UtC();
        } else {
            try {
                du();
                fH fHVar = new fH(this.dZO, this.eUA, this.oKp, this.MP, this.YB);
                this.XDO = fHVar;
                com.bytedance.sdk.component.adexpress.NP.Mw mw = new com.bytedance.sdk.component.adexpress.NP.Mw(this.dZO, this.eUA, fHVar, this);
                this.eZ = mw;
                this.Zw.add(mw);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("NativeExpressView", "NativeExpressView dynamicRender fail", e);
            }
            com.bytedance.sdk.component.adexpress.NP.bTk btk2 = new com.bytedance.sdk.component.adexpress.NP.bTk(this.dZO, this.eUA, new fg(this, this.oKp, this.eUA));
            this.FEW = btk2;
            this.Zw.add(btk2);
            this.vx = new com.bytedance.sdk.component.adexpress.NP.ypP(this.Zw, this.ob);
        }
    }

    private boolean Ps() {
        return com.bytedance.sdk.openadsdk.core.model.UtC.oA(this.YB);
    }

    private void UtC() {
        this.NP = this.YB.rkJ();
        try {
            du();
            fg();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        boolean z = true;
        if (this.YB.XiW() != 1) {
            z = false;
        }
        this.EW = z;
        if (z) {
            com.bytedance.sdk.component.adexpress.NP.bTk btk = new com.bytedance.sdk.component.adexpress.NP.bTk(this.dZO, this.eUA, new fg(this, this.oKp, this.eUA));
            this.FEW = btk;
            this.Zw.add(btk);
        }
        Objects.toString(this.Zw);
        this.vx = new com.bytedance.sdk.component.adexpress.NP.ypP(this.Zw, this.ob);
    }

    private void du() {
        if (!com.bytedance.sdk.openadsdk.core.Wd.oA()) {
            ypP.EW();
        }
    }

    private void fH() {
        List<com.bytedance.sdk.component.adexpress.NP.AJB> list = this.Zw;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.NP.AJB> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    private void fg() {
        com.bytedance.sdk.openadsdk.core.bTk.EW.EW ew = new com.bytedance.sdk.openadsdk.core.bTk.EW.EW();
        int i = this.NP;
        if (i != 3) {
            if (i != 7) {
                if (i != 10) {
                    fH fHVar = new fH(this.dZO, this.eUA, this.oKp, this.MP, this.YB);
                    this.XDO = fHVar;
                    com.bytedance.sdk.component.adexpress.NP.Mw mw = new com.bytedance.sdk.component.adexpress.NP.Mw(this.dZO, this.eUA, fHVar, this);
                    this.eZ = mw;
                    this.Zw.add(mw);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.ypP.NP.oA oAVar = new com.bytedance.sdk.openadsdk.core.ypP.NP.oA(this.dZO, new com.bytedance.sdk.openadsdk.core.ypP.Zd.oA(this.dZO, this.YB, this.Ps, (com.bytedance.sdk.openadsdk.core.ypP.Zd.EW) this.eUA, this), this, this.eUA);
                this.Jd = oAVar;
                this.Zw.add(oAVar);
                return;
            }
            com.bytedance.sdk.openadsdk.core.ypP.Zd.lc lcVar = new com.bytedance.sdk.openadsdk.core.ypP.Zd.lc(this.dZO, this.YB, this.Ps, (com.bytedance.sdk.openadsdk.core.ypP.Zd.EW) this.eUA, this);
            this.ltG = lcVar;
            com.bytedance.sdk.openadsdk.core.ypP.NP.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.ypP.NP.oA(this.dZO, lcVar, this, this.eUA);
            this.Jd = oAVar2;
            this.Zw.add(oAVar2);
            return;
        }
        com.bytedance.sdk.component.adexpress.dynamic.oA.oIF oif = new com.bytedance.sdk.component.adexpress.dynamic.oA.oIF();
        Context applicationContext = this.dZO.getApplicationContext();
        com.bytedance.sdk.component.adexpress.NP.dms dmsVar = this.eUA;
        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.oKp;
        boolean z = this.Ps;
        com.bytedance.sdk.component.adexpress.NP.NP np = new com.bytedance.sdk.component.adexpress.NP.NP(applicationContext, dmsVar, themeStatusBroadcastReceiver, z, oif, this, ew, new bTk(this.dZO, themeStatusBroadcastReceiver, z, oif, dmsVar, ew));
        this.PVN = np;
        this.Zw.add(np);
    }

    private int getAdSlotType() {
        String str = this.seu;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c = 0;
                    break;
                }
                break;
            case -1364000502:
                if (str.equals("rewarded_video")) {
                    c = 1;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c = 2;
                    break;
                }
                break;
            case -764631662:
                if (str.equals("fullscreen_interstitial_ad")) {
                    c = 3;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 7;
            case 2:
                return 3;
            case 3:
                return 8;
            case 4:
                return 2;
            default:
                return 5;
        }
    }

    private void oIF() {
        UtC.EW Uo = this.YB.Uo();
        if (TextUtils.equals(this.seu, "embeded_ad") && Uo != null) {
            String ypP = Uo.ypP();
            if (!TextUtils.isEmpty(ypP)) {
                try {
                    JSONObject jSONObject = new JSONObject(ypP);
                    int optInt = jSONObject.optInt("width");
                    int optInt2 = jSONObject.optInt("height");
                    if (optInt != 0 && optInt2 != 0) {
                        this.DF = optInt2;
                        this.nY = optInt;
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void phC() {
        if (this.uZU.get()) {
            this.rkJ.EW(System.currentTimeMillis(), MP.EW(this));
        }
    }

    private void rHn() {
        List<com.bytedance.sdk.component.adexpress.NP.AJB> list = this.Zw;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.NP.AJB> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    private boolean rkJ() {
        if (!TextUtils.equals(this.seu, "fullscreen_interstitial_ad") && !TextUtils.equals(this.seu, "rewarded_video") && !TextUtils.equals("open_ad", this.seu) && !fH.NP(this.seu) && !TextUtils.equals(this.seu, "embeded_ad")) {
            return false;
        }
        return true;
    }

    public void AJB() {
        fH fHVar = this.XDO;
        if (fHVar != null && fHVar.oA() != null) {
            this.XDO.bTk();
        }
    }

    public void EW() {
    }

    public boolean Jjt() {
        return this.uZU.get();
    }

    public void NP() {
    }

    public void Wd() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.YB;
        if (utC != null && utC.Pfm() != null && this.YB.Pfm().EW() != null) {
            this.YB.Pfm().EW().oA(getVideoProgress());
        }
    }

    public void YB() {
        try {
            lc lcVar = this.qcH;
            if (lcVar != null) {
                lcVar.NP();
            }
            Wd();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<com.bytedance.sdk.component.adexpress.NP.AJB> list = this.Zw;
            if (list != null) {
                for (com.bytedance.sdk.component.adexpress.NP.AJB ajb : list) {
                    ajb.EW();
                }
            }
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(this.YB);
            this.lc = null;
            this.Zd = null;
            this.AJB = null;
            this.YB = null;
            this.oA = null;
            this.bTk = null;
            this.Jjt = null;
            this.oIF = null;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("NativeExpressView", "detach error", th);
        }
    }

    public int Zd() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Jjt
    public void a_(int i) {
        com.bytedance.sdk.component.adexpress.NP.seu seuVar = this.ob;
        if (seuVar != null) {
            if (!this.EW) {
                seuVar.dZO();
            }
            this.ob.seu();
            ((dms) this.ob).YB();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.oA;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.dZO.EW(i), i);
        }
        phC phc = this.vWG;
        if (phc != null) {
            phc.EW(this.YB, this.seu);
        }
    }

    public void bTk() {
        this.fg = new HashSet<>();
        this.oKp = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.AJB;
        if (adSlot != null) {
            this.nY = adSlot.getExpressViewAcceptedWidth();
            this.DF = this.AJB.getExpressViewAcceptedHeight();
            oIF();
            this.KW = this.AJB.getCodeId();
            if (TextUtils.equals(this.seu, "fullscreen_interstitial_ad")) {
                this.rHn = com.bytedance.sdk.openadsdk.core.PS.Zd().du(this.KW);
            } else if (TextUtils.equals(this.seu, "rewarded_video")) {
                this.rHn = com.bytedance.sdk.openadsdk.core.PS.Zd().AJB(this.KW);
            } else if (TextUtils.equals(this.seu, "open_ad")) {
                int Ps = com.bytedance.sdk.openadsdk.core.PS.Zd().Ps(this.KW);
                this.rHn = Ps;
                if (Ps < 0) {
                    this.rHn = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.YB.TgP()) {
            this.qcH = new lc(this.dZO, this, this.YB, this.seu);
            return;
        }
        Mw();
        this.Zw = new ArrayList();
        PS();
        com.bytedance.sdk.component.adexpress.NP.Mw mw = this.eZ;
        if (mw != null) {
            this.XDO = (fH) mw.NP();
        }
        DF jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.bTk(this.seu);
        }
    }

    public void dZO() {
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd instanceof fH) {
            if (zd == null) {
                return;
            }
            ((fH) zd).dZO();
        }
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.YB;
        if (utC != null && utC.Pfm() != null && this.YB.Pfm().EW() != null) {
            this.YB.Pfm().EW().EW(0L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        dZO dzo = this.bTk;
        if (dzo != null) {
            dzo.NP(motionEvent.getDeviceId());
            this.bTk.EW(motionEvent.getSource());
            this.bTk.lc(motionEvent.getToolType(0));
        }
        seu seuVar = this.oIF;
        if (seuVar != null) {
            seuVar.NP(motionEvent.getDeviceId());
            this.oIF.EW(motionEvent.getSource());
            this.oIF.lc(motionEvent.getToolType(0));
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        i = -1;
                    } else {
                        i = 4;
                    }
                } else {
                    this.gJT += Math.abs(motionEvent.getX() - this.sq);
                    this.XN += Math.abs(motionEvent.getY() - this.QK);
                    this.sq = motionEvent.getX();
                    this.QK = motionEvent.getY();
                    if (System.currentTimeMillis() - this.XS > 200 && (this.gJT > 8.0f || this.XN > 8.0f)) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                }
            } else {
                i = 3;
            }
        } else {
            this.sq = motionEvent.getRawX();
            this.QK = motionEvent.getRawY();
            this.XS = System.currentTimeMillis();
            i = 0;
        }
        SparseArray<lc.EW> sparseArray = this.AVU;
        if (sparseArray != null) {
            sparseArray.put(motionEvent.getActionMasked(), new lc.EW(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean dms() {
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd != null && (zd instanceof fg)) {
            return true;
        }
        return false;
    }

    public com.bytedance.sdk.openadsdk.Zd.oIF getAdShowTime() {
        return this.rkJ;
    }

    public lc getBrandBannerController() {
        return this.qcH;
    }

    public dZO getClickCreativeListener() {
        return this.bTk;
    }

    public seu getClickListener() {
        return this.oIF;
    }

    public String getClosedListenerKey() {
        return this.WDI;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd != null) {
            return zd.lc();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.DF).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.nY).intValue();
    }

    public DF getJsObject() {
        fH fHVar = this.XDO;
        if (fHVar != null) {
            return fHVar.Mw();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        AJB Jjt;
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if ((zd instanceof fH) && (Jjt = ((fH) zd).Jjt()) != null) {
            return Jjt.EW();
        }
        return 0;
    }

    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.core.PS.Zd().XiW();
    }

    public String getUgenTemplateErrorReason() {
        return this.xW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.NP.EW.InterfaceC0146EW
    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.lc.oIF oif = this.yh;
        if (oif != null) {
            return oif.getVideoProgress();
        }
        return 0L;
    }

    public com.bytedance.sdk.component.seu.Zd getWebView() {
        fH fHVar = this.XDO;
        if (fHVar == null) {
            return null;
        }
        return fHVar.EW();
    }

    public long lc() {
        return 0L;
    }

    public void oA() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        phC();
        rHn();
        com.bytedance.sdk.component.utils.ypP.EW("webviewpool", "onAttachedToWindow+++");
        getViewTreeObserver().addOnScrollChangedListener(this.kso);
        com.bytedance.sdk.openadsdk.core.seu.NP().EW(this.WDI, this.jio);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.kso);
        com.bytedance.sdk.openadsdk.core.seu.NP().bTk(this.WDI);
        fH();
        com.bytedance.sdk.component.utils.ypP.EW("webviewpool", "onDetachedFromWindow===");
        EW(8, true, true);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.bytedance.sdk.component.utils.ypP.EW("webviewpool", "onFinishTemporaryDetach+++");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        phC();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.bytedance.sdk.component.utils.ypP.EW("webviewpool", "onStartTemporaryDetach===");
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        int i;
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                i = getVisibility();
            } else {
                i = 8;
            }
            onWindowVisibilityChanged(i);
        }
        phC();
        if (z) {
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(this.YB, 4);
        } else {
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(this.YB, 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        EW(i, true, false);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void onvideoComplate() {
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.NP.lc lcVar) {
        this.Jjt = lcVar;
        com.bytedance.sdk.component.adexpress.NP.bTk btk = this.FEW;
        if (btk != null) {
            btk.EW(lcVar);
        }
    }

    public void setBannerClickClosedListener(Zd.EW ew) {
        this.jio = ew;
    }

    public void setClickCreativeListener(dZO dzo) {
        this.bTk = dzo;
        if (dzo != null) {
            dzo.EW((EW.InterfaceC0146EW) this);
        }
    }

    public void setClickListener(seu seuVar) {
        this.oIF = seuVar;
    }

    public void setClosedListenerKey(String str) {
        this.WDI = str;
        lc lcVar = this.qcH;
        if (lcVar != null) {
            lcVar.EW(str);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.lc.lc lcVar) {
        EW ew;
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd != null && (zd instanceof fg) && (ew = (EW) zd.oA()) != null) {
            ew.setDislikeInner(lcVar);
        }
        lc lcVar2 = this.qcH;
        if (lcVar2 != null) {
            lcVar2.EW(lcVar);
        }
        this.lc = lcVar;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.oA = pAGExpressAdWrapperListener;
        lc lcVar = this.qcH;
        if (lcVar != null) {
            lcVar.EW(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.bTk btk) {
        if (this.XDO != null && getJsObject() != null) {
            getJsObject().EW(btk);
        }
        com.bytedance.sdk.openadsdk.core.ypP.Zd.lc lcVar = this.ltG;
        if (lcVar != null) {
            lcVar.EW(btk);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        EW ew;
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd != null && (zd instanceof fg) && (ew = (EW) zd.oA()) != null) {
            ew.setDislikeOuter(tTDislikeDialogAbstract);
        }
        lc lcVar = this.qcH;
        if (lcVar != null) {
            lcVar.EW(tTDislikeDialogAbstract);
        }
        this.Zd = tTDislikeDialogAbstract;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setSoundMute(boolean z) {
        this.Ps = z;
        com.bytedance.sdk.component.adexpress.NP.NP np = this.PVN;
        if (np != null && np.NP() != null) {
            this.PVN.NP().setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if ((zd instanceof com.bytedance.sdk.openadsdk.core.ypP.Zd.lc) && zd.lc() == 7) {
            ((com.bytedance.sdk.openadsdk.core.ypP.Zd.lc) this.MsH).setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        NP(Integer.parseInt(String.valueOf(charSequence)), i);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setTimeUpdate(int i) {
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.lc.oIF oif) {
        this.yh = oif;
    }

    public void seu() {
        if (this.YB == null) {
            return;
        }
        this.XiW = SystemClock.elapsedRealtime();
        if (this.YB.TgP()) {
            lc lcVar = this.qcH;
            if (lcVar == null) {
                a_(106);
                return;
            }
            lcVar.EW((com.bytedance.sdk.component.adexpress.NP.Jjt) this);
            this.qcH.EW();
            return;
        }
        this.MP.EW();
        AJB.EW ew = this.vx;
        if (ew != null) {
            ew.EW(this);
        }
        try {
            this.vx.EW();
        } catch (Throwable unused) {
        }
    }

    public void ypP() {
        try {
            FrameLayout frameLayout = this.ypP;
            if (frameLayout != null && frameLayout.getParent() != null) {
                removeView(this.ypP);
            }
        } catch (Throwable unused) {
        }
    }

    public void EW(int i) {
    }

    public void NP(int i) {
    }

    public void EW(int i, String str) {
    }

    public oA.EW lc(int i) {
        return new oA.EW(i);
    }

    public void oA(int i) {
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd == null || !(zd instanceof fH)) {
            return;
        }
        ((fH) zd).EW(i);
        this.OfG = i;
    }

    public void EW(dms.EW ew) {
    }

    public void NP(int i, int i2) {
        int i3;
        if (TextUtils.equals(this.seu, "banner_ad")) {
            return;
        }
        int i4 = this.rHn;
        int i5 = ((i2 < i4 || i4 < 0 || !(this.fH || TextUtils.equals(this.seu, "open_ad"))) && !((i == 0 && TextUtils.equals(this.seu, "open_ad")) || Zd() == 5)) ? 0 : 1;
        if (i2 <= this.rHn) {
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.YB;
            if (utC != null && utC.kso() != null) {
                i3 = (int) (Math.min(this.rHn, this.YB.kso().u() * this.YB.kso().n()) - i2);
            } else {
                i3 = this.rHn - i2;
            }
        } else {
            i3 = 0;
        }
        com.bytedance.sdk.component.adexpress.NP.NP np = this.PVN;
        if (np != null && np.NP() != null) {
            this.PVN.NP().setTime(String.valueOf(i), i5, i3, false);
        }
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd instanceof com.bytedance.sdk.openadsdk.core.ypP.Zd.lc) {
            ((com.bytedance.sdk.openadsdk.core.ypP.Zd.lc) zd).setTime(String.valueOf(i), i5, i3, false);
        }
    }

    public void EW(String str, JSONObject jSONObject) {
    }

    public void EW(JSONObject jSONObject) {
    }

    public void EW(boolean z) {
    }

    public boolean EW(com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        return true;
    }

    public void EW(int i, boolean z, boolean z2) {
        this.PS = z;
        removeCallbacks(this.Yx);
        removeCallbacks(this.ktR);
        if (i == 0) {
            if (z2) {
                this.ktR.run();
            } else {
                postDelayed(this.ktR, 50L);
            }
        } else if (z2) {
            this.Yx.run();
        } else {
            postDelayed(this.Yx, 50L);
        }
    }

    public void NP(int i, String str) {
        DF Mw;
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd == null || !(zd instanceof fH) || (Mw = ((fH) zd).Mw()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SiteExtractLog.INFO_TIME, i);
            jSONObject.put("flag", str);
            Mw.EW("onVideoPaused", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void EW(View view, int i, com.bytedance.sdk.component.adexpress.lc lcVar) {
        View view2;
        com.bytedance.sdk.openadsdk.utils.fg.EW("ClickCreativeListener", "trigger Class2 method1", Integer.valueOf(i));
        if (i == -1 || lcVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (com.bytedance.sdk.openadsdk.core.model.rHn.lc(this.YB)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 1);
        }
        com.bytedance.sdk.openadsdk.core.model.Wd wd = (com.bytedance.sdk.openadsdk.core.model.Wd) lcVar;
        dZO dzo = this.bTk;
        if (dzo != null) {
            dzo.Zd(getDynamicShowType());
            this.bTk.EW(hashMap);
        }
        seu seuVar = this.oIF;
        if (seuVar != null) {
            seuVar.Zd(getDynamicShowType());
            this.oIF.EW(hashMap);
        }
        float f = wd.EW;
        float f2 = wd.NP;
        float f3 = wd.lc;
        float f4 = wd.Zd;
        boolean z = wd.Jjt;
        SparseArray<lc.EW> sparseArray = wd.Wd;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.AVU;
        }
        SparseArray<lc.EW> sparseArray2 = sparseArray;
        String str = wd.YB;
        if (view == null) {
            view2 = this;
        } else {
            r7 = view != this ? EW(view) : null;
            view2 = view;
        }
        wd.ypP = i;
        if (r7 != null && wd.dms == null) {
            wd.dms = r7;
        }
        switch (i) {
            case 1:
                FrameLayout frameLayout = this.ypP;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.model.UtC utC = this.YB;
                if (utC == null || utC.UtC() != 1 || z) {
                    seu seuVar2 = this.oIF;
                    if (seuVar2 != null) {
                        seuVar2.EW(wd);
                        this.oIF.EW(str);
                        this.oIF.EW(view2, f, f2, f3, f4, sparseArray2, z);
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.oA;
                    if (pAGExpressAdWrapperListener == null || wd.UtC) {
                        return;
                    }
                    pAGExpressAdWrapperListener.onAdClicked();
                    return;
                }
                return;
            case 2:
                if (wd.Mw > 0) {
                    xW.EW(true);
                }
                dZO dzo2 = this.bTk;
                if (dzo2 != null) {
                    dzo2.EW(wd);
                    this.bTk.EW(str);
                    this.bTk.EW(view2, f, f2, f3, f4, sparseArray2, z);
                }
                PAGExpressAdWrapperListener pAGExpressAdWrapperListener2 = this.oA;
                if (pAGExpressAdWrapperListener2 != null && !wd.UtC) {
                    pAGExpressAdWrapperListener2.onAdClicked();
                }
                xW.EW(false);
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(this.YB, 9);
                return;
            case 3:
                TTDislikeDialogAbstract tTDislikeDialogAbstract = this.Zd;
                if (tTDislikeDialogAbstract != null) {
                    tTDislikeDialogAbstract.show();
                    return;
                }
                com.bytedance.sdk.openadsdk.lc.lc lcVar2 = this.lc;
                if (lcVar2 != null) {
                    lcVar2.EW();
                    return;
                } else {
                    TTDelegateActivity.EW(this.YB, this.WDI);
                    return;
                }
            case 4:
                FrameLayout frameLayout2 = this.ypP;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.model.UtC utC2 = this.YB;
                if (utC2 == null || utC2.UtC() != 1 || z) {
                    WDI.lc(this.YB);
                    if ("embeded_ad".equals(this.seu) && Ps() && !this.dms && WDI.lc(this.YB)) {
                        dZO dzo3 = this.bTk;
                        if (dzo3 != null) {
                            dzo3.EW(wd);
                            this.bTk.EW(str);
                            this.bTk.EW(view2, f, f2, f3, f4, sparseArray2, z);
                        }
                    } else {
                        seu seuVar3 = this.oIF;
                        if (seuVar3 != null) {
                            seuVar3.EW(wd);
                            this.oIF.EW(str);
                            this.oIF.EW(view2, f, f2, f3, f4, sparseArray2, z);
                        }
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener3 = this.oA;
                    if (pAGExpressAdWrapperListener3 == null || wd.UtC) {
                        return;
                    }
                    pAGExpressAdWrapperListener3.onAdClicked();
                    return;
                }
                return;
            case 5:
                EW(!this.Ps);
                return;
            case 6:
                EW();
                return;
            case 7:
                TTWebsiteActivity.EW(this.dZO, this.YB, this.seu);
                return;
            default:
                return;
        }
    }

    public du(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.UtC utC, AdSlot adSlot, String str, boolean z, boolean z2) {
        super(context);
        this.EW = true;
        this.NP = 0;
        this.seu = "embeded_ad";
        this.KW = null;
        this.Wd = false;
        this.Mw = false;
        this.PS = true;
        this.UtC = -1;
        this.xW = "";
        this.Ps = false;
        this.Uo = true;
        this.rHn = -1;
        this.rkJ = new com.bytedance.sdk.openadsdk.Zd.oIF();
        this.XiW = 0L;
        this.uZU = new AtomicBoolean(false);
        this.kso = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.seu.du.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                du duVar = du.this;
                if (!duVar.PS) {
                    return;
                }
                duVar.phC();
                du duVar2 = du.this;
                duVar2.removeCallbacks(duVar2.pi);
                du duVar3 = du.this;
                duVar3.postDelayed(duVar3.pi, 500L);
            }
        };
        this.pi = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.du.2
            @Override // java.lang.Runnable
            public void run() {
                if (MP.EW(du.this, 0, 5)) {
                    du duVar = du.this;
                    duVar.oA(duVar.getVisibility());
                    return;
                }
                du.this.oA(8);
            }
        };
        this.ktR = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.du.3
            @Override // java.lang.Runnable
            public void run() {
                du.this.oA(0);
            }
        };
        this.Yx = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.du.4
            @Override // java.lang.Runnable
            public void run() {
                du.this.oA(8);
            }
        };
        this.OfG = 8;
        this.AVU = new SparseArray<>();
        this.sq = -1.0f;
        this.QK = -1.0f;
        this.gJT = -1.0f;
        this.XN = -1.0f;
        this.XS = 0L;
        this.seu = str;
        this.dZO = context;
        this.YB = utC;
        this.AJB = adSlot;
        this.Ps = z;
        this.Uo = z2;
        bTk();
    }

    public static JSONObject EW(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("left", iArr[0]);
            jSONObject.put(VerticalAlignment.TOP, iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void EW(com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd, com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        com.bytedance.sdk.openadsdk.core.model.UtC utC;
        this.uZU.set(true);
        this.MsH = zd;
        if (this.OfG != getWindowVisibility()) {
            oA(getWindowVisibility());
        }
        zd.lc();
        if (zd.lc() == 3 && (utC = this.YB) != null && utC.Mw() == 1) {
            this.YB.NP(0);
        }
        if (zd.lc() != 1) {
            View oA = zd.oA();
            if (oA.getParent() != null) {
                ((ViewGroup) oA.getParent()).removeView(oA);
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < getChildCount(); i++) {
                arrayList.add(getChildAt(i));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (arrayList.get(i2) instanceof com.bytedance.sdk.component.seu.Zd) {
                    removeView((View) arrayList.get(i2));
                }
            }
            addView(zd.oA());
        }
        com.bytedance.sdk.openadsdk.core.model.UtC utC2 = this.YB;
        if (utC2 != null) {
            com.bytedance.sdk.openadsdk.Wd.lc.EW(utC2.NP(), this.XiW, this.seu, zd.lc());
        }
        com.bytedance.sdk.component.adexpress.NP.seu seuVar = this.ob;
        if (seuVar != null) {
            ((dms) seuVar).YB();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.oA;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderSuccess(this, (float) wd.Zd(), (float) wd.oA());
        }
        if (EW(wd)) {
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(this, this.YB, lc(getDynamicShowType()));
        }
        phC phc = this.vWG;
        if (phc != null) {
            phc.EW(this.YB, this.seu);
        }
    }

    public JSONObject EW(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (this.MsH instanceof fH) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                int renderEngineCacheType = getRenderEngineCacheType();
                if (utC != null) {
                    if (utC.Uo() != null && utC.Uo().Wd()) {
                        jSONObject.put("engine_version", utC.Uo().dms());
                    } else if (utC.uZU() != null) {
                        jSONObject.put("engine_version", "v3");
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
                jSONObject.put("engine_type", renderEngineCacheType);
            } catch (Exception e) {
                e.getMessage();
            }
            return jSONObject;
        }
        return null;
    }
}
