package com.bytedance.sdk.openadsdk.core.Wd.NP;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.Wd.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.seu.fH;
import com.bytedance.sdk.openadsdk.utils.AJB;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import o.d05;
import o.ui9;
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class bTk extends com.bytedance.sdk.openadsdk.core.oA.lc implements ui9.a, rkJ.EW, lc.EW {
    protected ImageView AJB;
    private boolean DF;
    protected final UtC EW;
    public NP Jjt;
    private final boolean KW;
    private long MP;
    private long MsH;
    private final Context Mw;
    protected ui9 NP;
    private ViewGroup PS;
    private boolean PVN;
    private ui9.d Uo;
    private boolean UtC;
    private final String WDI;
    boolean Wd;
    private boolean XiW;
    protected boolean YB;
    protected boolean Zd;
    public oIF bTk;
    protected ImageView dZO;
    protected int dms;
    private boolean du;
    private boolean fH;
    private String fg;
    private View jio;
    private boolean kso;
    private final ViewTreeObserver.OnScrollChangedListener ktR;
    protected FrameLayout lc;
    private final Handler nY;
    public boolean oA;
    protected RelativeLayout oIF;
    private final AtomicBoolean pi;
    private final Runnable qcH;
    private String rHn;
    private boolean rkJ;
    protected ImageView seu;
    private final AtomicBoolean uZU;
    private ViewTreeObserver.OnGlobalLayoutListener vWG;
    private boolean xW;
    protected String ypP;
    private static final Integer phC = 0;
    private static final Integer Ps = 1;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(View view, int i);
    }

    /* loaded from: classes.dex */
    public interface NP {
        void EW(boolean z, long j, long j2, long j3, boolean z2);
    }

    public bTk(@NonNull Context context, @NonNull UtC utC, boolean z, oIF oif) {
        this(context, utC, z, "embeded_ad", false, false, oif);
    }

    private boolean DF() {
        return this.du;
    }

    private boolean KW() {
        if (2 == PS.Zd().NP(this.EW.KO())) {
            return true;
        }
        return false;
    }

    private void MP() {
        jio.oA(this.seu);
        jio.oA(this.oIF);
    }

    private void MsH() {
        if (this.NP != null && !DF()) {
            boolean z = false;
            if (!fH() || com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_is_update_flag", false)) {
                long dZO = this.NP.dZO() + this.NP.bTk();
                long dZO2 = this.NP.dZO();
                long j = 0;
                if (fH()) {
                    z = com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_native_video_complete", false);
                    j = com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_current_play_position", 0L);
                    dZO = com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_total_play_duration", this.NP.dZO() + this.NP.bTk());
                    dZO2 = com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_duration", this.NP.dZO());
                    com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
                    this.NP.lc(z);
                    this.NP.EW(j);
                    this.NP.NP(dZO);
                    this.NP.lc(dZO2);
                }
                ypP.EW("MultiProcess", "onResumeFeedNativeVideoControllerData-isComplete=" + z + ",position=" + j + ",totalPlayDuration=" + dZO + ",duration=" + dZO2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void PS() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.nY;
        if (handler != null && elapsedRealtime - this.MP > 500) {
            this.MP = elapsedRealtime;
            handler.sendEmptyMessageDelayed(1, 500L);
        }
    }

    private void PVN() {
        this.nY.removeMessages(1);
        Wd.lc().removeCallbacks(this.qcH);
    }

    private void Ps() {
        if (!this.uZU.get()) {
            this.uZU.set(true);
            ui9 ui9Var = this.NP;
            if (ui9Var != null) {
                ui9Var.EW(true, 3);
            }
        }
        this.pi.set(false);
    }

    private void UtC() {
        this.NP = new lc(this.Mw, this.lc, this.EW, this.ypP, !DF(), this.rkJ, this.XiW, this.bTk);
        du();
        if (this.vWG == null) {
            this.vWG = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    bTk btk;
                    ui9 ui9Var;
                    if (bTk.this.PS != null && bTk.this.PS.getViewTreeObserver() != null && (ui9Var = (btk = bTk.this).NP) != null) {
                        ((lc) ui9Var).EW(btk.PS.getWidth(), bTk.this.PS.getHeight());
                        bTk.this.PS.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        bTk.this.vWG = null;
                    }
                }
            };
            this.PS.getViewTreeObserver().addOnGlobalLayoutListener(this.vWG);
        }
    }

    private void XiW() {
        if (!DF() && fH()) {
            Boolean bool = Boolean.FALSE;
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
        }
    }

    private void Zd() {
        EW(0L, 0);
        this.Uo = null;
    }

    private void du() {
        ui9 ui9Var = this.NP;
        if (ui9Var == null) {
            return;
        }
        ui9Var.Zd(this.UtC);
        ((lc) this.NP).EW((lc.EW) this);
        this.NP.EW(this);
    }

    private boolean fH() {
        UtC utC = this.EW;
        if (utC == null) {
            return false;
        }
        return utC.zFT();
    }

    private void fg() {
        ui9 ui9Var = this.NP;
        if (ui9Var == null) {
            UtC();
        } else if ((ui9Var instanceof lc) && !DF()) {
            ((lc) this.NP).UtC();
        }
        if (this.NP != null && this.uZU.get()) {
            this.uZU.set(false);
            NP();
            if (dZO()) {
                jio.EW((View) this.oIF, 8);
                ImageView imageView = this.seu;
                if (imageView != null) {
                    jio.EW((View) imageView, 8);
                }
                UtC utC = this.EW;
                if (utC != null && utC.kso() != null) {
                    com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW2 = UtC.EW(CacheDirFactory.getICacheDir(this.EW.eg()).lc(), this.EW);
                    EW2.NP(this.EW.QK());
                    EW2.EW(this.PS.getWidth());
                    EW2.NP(this.PS.getHeight());
                    EW2.lc(this.EW.yh());
                    EW2.EW(0L);
                    EW2.EW(seu());
                    EW(EW2);
                    this.NP.EW(EW2);
                    this.NP.lc(false);
                    return;
                }
                ypP.EW("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
            } else if (this.NP.Jjt()) {
                this.NP.Jjt();
                NP(true);
            } else {
                oIF();
                jio.EW((View) this.oIF, 0);
            }
        }
    }

    private boolean nY() {
        if (5 == PS.Zd().NP(this.EW.KO())) {
            return true;
        }
        return false;
    }

    private void oA() {
        addView(EW(this.Mw));
        UtC();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                bTk.this.PS();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                bTk.this.PS();
            }
        });
    }

    private void phC() {
        this.Jjt = null;
        if ((this.NP instanceof lc) && !DF()) {
            ((lc) this.NP).MP();
        }
        AJB();
        EW(false);
        Ps();
    }

    private void rHn() {
        this.DF = YB();
        MP.EW(this.qcH);
    }

    private boolean rkJ() {
        if (DF() || !fH()) {
            return false;
        }
        boolean EW2 = com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
        if (!com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_is_from_detail_page", false) && !EW2) {
            return false;
        }
        return true;
    }

    public void AJB() {
        d05 dms;
        ui9 ui9Var = this.NP;
        if (ui9Var != null && (dms = ui9Var.dms()) != null) {
            dms.EW();
            View lc = dms.lc();
            if (lc != null) {
                lc.setVisibility(8);
                if (lc.getParent() != null) {
                    ((ViewGroup) lc.getParent()).removeView(lc);
                }
            }
        }
    }

    @Override // o.ui9.a
    public void EW() {
    }

    public void Jjt() {
        UtC utC = this.EW;
        if (utC != null && utC.Pfm() != null) {
            this.EW.Pfm().Jjt();
            this.EW.Pfm().EW().oA(this.MsH);
        }
    }

    @Override // o.ui9.a
    public void NP(long j, int i) {
    }

    public void Wd() {
        if (Jjt.lc(PS.EW()) == 0 || !YB()) {
            return;
        }
        if (this.NP.ypP() != null && this.NP.ypP().oIF()) {
            EW(true, Ps.intValue());
            NP();
            Handler handler = this.nY;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(1, 500L);
            }
        } else if (!dZO() && !this.pi.get()) {
            this.pi.set(true);
            MP();
            UtC utC = this.EW;
            if (utC != null && utC.kso() != null) {
                MP();
                this.EW.kso();
                com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW2 = UtC.EW(CacheDirFactory.getICacheDir(this.EW.eg()).lc(), this.EW);
                EW2.NP(this.EW.QK());
                EW2.EW(this.PS.getWidth());
                EW2.NP(this.PS.getHeight());
                EW2.lc(this.EW.yh());
                EW2.EW(this.MsH);
                EW2.EW(seu());
                EW2.EW(CacheDirFactory.getICacheDir(this.EW.eg()).lc());
                EW(EW2);
                this.NP.EW(EW2);
            }
            Handler handler2 = this.nY;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(1, 500L);
            }
            EW(false);
        }
    }

    public boolean YB() {
        int i;
        if (fH.NP(this.ypP)) {
            i = 1;
        } else {
            i = 5;
        }
        return com.bytedance.sdk.openadsdk.core.MP.EW(this, 50, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.lc.EW
    public void bTk() {
        ui9.d dVar = this.Uo;
        if (dVar != null) {
            dVar.d_();
        }
    }

    public boolean dZO() {
        return this.UtC;
    }

    public void dms() {
        if (getNativeVideoController() != null && (getNativeVideoController() instanceof lc)) {
            lc lcVar = (lc) getNativeVideoController();
            lcVar.EW(lcVar.dms(), this);
        }
    }

    public double getCurrentPlayTime() {
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            return (ui9Var.oA() * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public ui9 getNativeVideoController() {
        return this.NP;
    }

    public void oIF() {
        View view;
        if (this.Mw != null && (view = this.jio) != null && view.getParent() != null && this.EW != null && this.oIF == null) {
            ViewParent parent = this.jio.getParent();
            RelativeLayout NP2 = NP(this.Mw);
            if (parent != null && (parent instanceof ViewGroup)) {
                EW(NP2, (ViewGroup) parent, this.jio);
            }
            this.oIF = NP2;
            if (this.YB) {
                jio.EW((View) this.AJB, 0);
            }
            if (this.EW.kso() != null && this.EW.kso().a() != null) {
                com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.EW.kso().a(), this.EW.kso().C(), this.EW.kso().j(), this.dZO, this.EW);
            }
            ImageView imageView = this.AJB;
            if (imageView != null) {
                imageView.setClickable(true);
                this.AJB.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        bTk.this.lc();
                    }
                });
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        fg();
        getViewTreeObserver().addOnScrollChangedListener(this.ktR);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        phC();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.ktR);
        }
        ViewGroup viewGroup = this.PS;
        if (viewGroup != null && this.vWG != null) {
            ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this.vWG);
                this.vWG = null;
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        fg();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        NP np;
        ui9 ui9Var;
        if (!this.du && (np = this.Jjt) != null && (ui9Var = this.NP) != null) {
            np.EW(ui9Var.Jjt(), this.NP.dZO(), this.NP.seu(), this.NP.oA(), this.UtC);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        phC();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        ui9 ui9Var;
        ui9 ui9Var2;
        ui9 ui9Var3;
        ui9 ui9Var4;
        if (!"open_ad".equals(this.ypP)) {
            this.fH = z;
            super.onWindowFocusChanged(z);
            MsH();
            if (rkJ() && (ui9Var4 = this.NP) != null && ui9Var4.Jjt()) {
                XiW();
                jio.EW((View) this.oIF, 8);
                NP(true);
                Zd();
                return;
            }
            NP();
            if (!DF() && dZO() && (ui9Var2 = this.NP) != null && !ui9Var2.YB()) {
                if (this.nY != null) {
                    if (z && (ui9Var3 = this.NP) != null && !ui9Var3.Jjt()) {
                        this.nY.obtainMessage(1).sendToTarget();
                        return;
                    }
                    PVN();
                    EW(false, phC.intValue());
                    return;
                }
                return;
            } else if (!dZO()) {
                if (!z && (ui9Var = this.NP) != null && ui9Var.ypP() != null && this.NP.ypP().bTk()) {
                    PVN();
                    EW(false, phC.intValue());
                    return;
                } else if (z) {
                    this.nY.obtainMessage(1).sendToTarget();
                    return;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        PVN();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        ui9 ui9Var;
        UtC utC;
        ui9 ui9Var2;
        ui9 ui9Var3;
        boolean z;
        super.onWindowVisibilityChanged(i);
        MsH();
        if (this.kso) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            this.kso = z;
        }
        if (rkJ() && (ui9Var3 = this.NP) != null && ui9Var3.Jjt()) {
            XiW();
            jio.EW((View) this.oIF, 8);
            NP(true);
            Zd();
            return;
        }
        NP();
        if (!DF() && dZO() && (ui9Var = this.NP) != null && !ui9Var.YB() && (utC = this.EW) != null) {
            if (this.PVN && utC.kso() != null) {
                this.EW.kso();
                com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW2 = UtC.EW(CacheDirFactory.getICacheDir(this.EW.eg()).lc(), this.EW);
                EW2.NP(this.EW.QK());
                EW2.EW(this.PS.getWidth());
                EW2.NP(this.PS.getHeight());
                EW2.lc(this.EW.yh());
                EW2.EW(this.MsH);
                EW2.EW(seu());
                EW(EW2);
                this.NP.EW(EW2);
                this.PVN = false;
                jio.EW((View) this.oIF, 8);
            } else {
                ypP.EW("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
            }
            if (i == 0 && this.nY != null && (ui9Var2 = this.NP) != null && !ui9Var2.Jjt()) {
                this.nY.obtainMessage(1).sendToTarget();
            }
        }
    }

    public void setAdCreativeClickListener(EW ew) {
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            ((lc) ui9Var).EW(ew);
        }
    }

    public void setControllerStatusCallBack(NP np) {
        this.Jjt = np;
    }

    public void setIsAutoPlay(boolean z) {
        if (this.xW) {
            return;
        }
        int NP2 = PS.Zd().NP(this.EW.KO());
        if (z && NP2 != 4 && (!Jjt.oA(this.Mw) ? !(!Jjt.bTk(this.Mw) ? Jjt.Zd(this.Mw) : KW() || nY()) : !KW())) {
            z = false;
        }
        this.UtC = z;
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            ui9Var.Zd(z);
        }
        if (!this.UtC) {
            oIF();
            RelativeLayout relativeLayout = this.oIF;
            if (relativeLayout != null) {
                jio.EW((View) relativeLayout, 0);
                UtC utC = this.EW;
                if (utC != null && utC.kso() != null) {
                    com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.EW.kso().a(), this.EW.kso().C(), this.EW.kso().j(), this.dZO, this.EW);
                }
            }
        } else {
            jio.EW((View) this.oIF, 8);
        }
        this.xW = true;
    }

    public void setIsQuiet(boolean z) {
        this.Zd = z;
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            ui9Var.NP(z);
        }
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.YB = z;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            ((lc) ui9Var).EW(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(ui9.d dVar) {
        this.Uo = dVar;
    }

    public void setVideoAdLoadListener(ui9.c cVar) {
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            ui9Var.EW(cVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.fg = str;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.Wd.NP.NP np) {
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            ((lc) ui9Var).EW(np);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            Ps();
        }
    }

    public boolean seu() {
        return this.Zd;
    }

    public boolean ypP() {
        boolean z = false;
        if (Jjt.lc(PS.EW()) == 0) {
            return false;
        }
        if (this.NP.ypP() != null && this.NP.ypP().bTk()) {
            EW(false, phC.intValue());
            Handler handler = this.nY;
            z = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z;
    }

    public bTk(@NonNull Context context, @NonNull UtC utC, String str, boolean z, boolean z2, oIF oif) {
        this(context, utC, false, str, z, z2, oif);
    }

    public void lc() {
        if (ypP()) {
            return;
        }
        Wd();
    }

    public bTk(@NonNull Context context, @NonNull UtC utC, oIF oif) {
        this(context, utC, false, oif);
    }

    public void NP() {
        UtC utC = this.EW;
        if (utC == null) {
            return;
        }
        int KO = utC.KO();
        int NP2 = PS.Zd().NP(KO);
        int lc = Jjt.lc(PS.EW());
        if (NP2 == 1) {
            this.UtC = WDI.Zd(lc);
        } else if (NP2 == 2) {
            this.UtC = WDI.oA(lc) || WDI.Zd(lc) || WDI.bTk(lc);
        } else if (NP2 == 3) {
            this.UtC = false;
        } else if (NP2 == 4) {
            this.Wd = true;
        } else if (NP2 == 5) {
            this.UtC = WDI.Zd(lc) || WDI.bTk(lc);
        }
        if (!this.du) {
            if (!this.oA || !fH.NP(this.ypP)) {
                this.Zd = PS.Zd().lc(String.valueOf(KO));
            }
        } else {
            this.Zd = false;
        }
        if ("open_ad".equals(this.ypP)) {
            this.UtC = true;
            this.Zd = true;
        }
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            ui9Var.Zd(this.UtC);
        }
        this.oA = true;
    }

    public bTk(@NonNull Context context, @NonNull UtC utC, boolean z, String str, boolean z2, boolean z3, oIF oif) {
        super(context);
        this.UtC = true;
        this.Zd = true;
        this.du = false;
        this.oA = false;
        this.fH = true;
        this.rkJ = false;
        this.XiW = true;
        this.YB = true;
        this.ypP = "embeded_ad";
        this.dms = 50;
        this.PVN = true;
        this.KW = false;
        this.nY = new rkJ(Wd.NP().getLooper(), this);
        this.xW = false;
        this.WDI = Build.MODEL;
        this.Wd = false;
        this.uZU = new AtomicBoolean(false);
        this.qcH = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.4
            @Override // java.lang.Runnable
            public void run() {
                bTk btk = bTk.this;
                btk.EW(btk.DF, bTk.phC.intValue());
            }
        };
        this.kso = true;
        this.pi = new AtomicBoolean(false);
        this.ktR = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.6
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                bTk.this.PS();
            }
        };
        try {
            if (utC.zLM()) {
                if (Build.VERSION.SDK_INT >= 23) {
                    this.rHn = CacheDirFactory.getICacheDir(0).NP();
                } else {
                    this.rHn = AJB.EW();
                }
            }
        } catch (Throwable unused) {
        }
        if (oif != null) {
            this.bTk = oif;
        }
        this.ypP = str;
        this.Mw = context;
        this.EW = utC;
        this.du = z;
        setContentDescription("NativeVideoTsView");
        this.rkJ = z2;
        this.XiW = z3;
        NP();
        oA();
    }

    @Override // o.ui9.a
    public void EW(long j, int i) {
        ui9.d dVar = this.Uo;
        if (dVar != null) {
            dVar.i_();
        }
    }

    @Override // o.ui9.a
    public void EW(long j, long j2) {
        ui9.d dVar = this.Uo;
        if (dVar != null) {
            dVar.EW(j, j2);
        }
    }

    private View EW(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.PS = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.lc = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.jio = view;
        return frameLayout;
    }

    private RelativeLayout NP(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.oIF oif = new com.bytedance.sdk.openadsdk.core.oA.oIF(context);
        oif.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        oif.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        zd.setLayoutParams(layoutParams);
        zd.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.dZO = zd;
        com.bytedance.sdk.openadsdk.core.oA.Zd zd2 = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        zd2.setLayoutParams(layoutParams2);
        zd2.setVisibility(8);
        zd2.setBackground(du.lc(context, "tt_new_play_video"));
        this.AJB = zd2;
        oif.addView(zd);
        oif.addView(zd2);
        return oif;
    }

    private void EW(View view, ViewGroup viewGroup, View view2) {
        int indexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }

    public boolean EW(long j, boolean z, boolean z2) {
        boolean z3 = false;
        this.PS.setVisibility(0);
        this.MsH = j;
        if (DF()) {
            this.NP.EW(false);
            UtC utC = this.EW;
            if (utC != null && utC.kso() != null) {
                com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW2 = UtC.EW(CacheDirFactory.getICacheDir(this.EW.eg()).lc(), this.EW);
                EW2.NP(this.EW.QK());
                EW2.EW(this.PS.getWidth());
                EW2.NP(this.PS.getHeight());
                EW2.lc(this.EW.yh());
                EW2.EW(j);
                EW2.EW(seu());
                EW(EW2);
                if (z2) {
                    this.NP.NP(EW2);
                    return true;
                }
                z3 = this.NP.EW(EW2);
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (((i > 0 && !z && !z2) || (i > 0 && z)) && this.NP != null) {
                Jjt.EW ew = new Jjt.EW();
                ew.EW(this.NP.oA());
                ew.lc(this.NP.dZO());
                ew.NP(this.NP.bTk());
                com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.NP(this.NP.dms(), ew);
            }
            return z3;
        }
        return true;
    }

    public void NP(boolean z) {
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            ui9Var.lc(z);
            d05 dms = this.NP.dms();
            if (dms != null) {
                dms.NP();
                View lc = dms.lc();
                if (lc != null) {
                    if (lc.getParent() != null) {
                        ((ViewGroup) lc.getParent()).removeView(lc);
                    }
                    lc.setVisibility(0);
                    addView(lc);
                    dms.EW(this.EW, new WeakReference(this.Mw), false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        if (message.what == 1) {
            rHn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(boolean z, int i) {
        if (this.EW == null || this.NP == null) {
            return;
        }
        boolean rkJ = rkJ();
        XiW();
        if (rkJ && this.NP.Jjt()) {
            this.NP.Jjt();
            NP(true);
            Zd();
        } else if (z && this.fH && !this.NP.Jjt() && !this.NP.YB()) {
            if (this.NP.ypP() != null && this.NP.ypP().oIF()) {
                if (this.UtC || i == 1) {
                    ui9 ui9Var = this.NP;
                    if (ui9Var != null) {
                        setIsQuiet(ui9Var.Wd());
                    }
                    if ("ALP-AL00".equals(this.WDI)) {
                        this.NP.NP();
                    } else {
                        if (!seu.NP().Jjt()) {
                            rkJ = true;
                        }
                        ((lc) this.NP).dZO(rkJ);
                    }
                    EW(false);
                    ui9.d dVar = this.Uo;
                    if (dVar != null) {
                        dVar.h_();
                    }
                }
            } else if (this.UtC && this.NP.ypP() == null) {
                if (!this.uZU.get()) {
                    this.uZU.set(true);
                }
                this.pi.set(false);
                fg();
            }
        } else if (this.NP.ypP() == null || !this.NP.ypP().bTk()) {
        } else {
            this.NP.EW();
            EW(true);
            ui9.d dVar2 = this.Uo;
            if (dVar2 != null) {
                dVar2.g_();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.lc.EW
    public void EW(int i) {
        NP();
    }

    public void EW(boolean z) {
        if (this.seu == null) {
            this.seu = new ImageView(getContext());
            if (seu.NP().Mw() != null) {
                this.seu.setImageBitmap(seu.NP().Mw());
            } else {
                this.seu.setImageResource(du.Zd(PS.EW(), "tt_new_play_video"));
            }
            this.seu.setScaleType(ImageView.ScaleType.FIT_XY);
            int lc = jio.lc(getContext(), this.dms);
            int lc2 = jio.lc(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(lc, lc);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = lc2;
            layoutParams.bottomMargin = lc2;
            this.PS.addView(this.seu, layoutParams);
            this.seu.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    bTk.this.Wd();
                }
            });
        }
        if (z) {
            this.seu.setVisibility(0);
        } else {
            this.seu.setVisibility(8);
        }
    }

    public com.bytedance.sdk.openadsdk.core.dms.bTk EW(List<Pair<View, FriendlyObstructionPurpose>> list) {
        ui9 ui9Var = this.NP;
        if (ui9Var instanceof lc) {
            return ((lc) ui9Var).EW(this, list);
        }
        return null;
    }

    private void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        try {
            if (this.EW.zLM()) {
                lcVar.EW(this.rHn);
            }
        } catch (Throwable unused) {
        }
    }
}
