package com.bytedance.sdk.openadsdk.core.Wd.NP;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.EW.EW.EW.bTk.a;
import com.bytedance.sdk.component.oA.Mw;
import com.bytedance.sdk.component.oA.YB;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.NP.EW;
import com.bytedance.sdk.openadsdk.core.NP.NP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd.NP.bTk;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.core.widget.UtC;
import com.bytedance.sdk.openadsdk.core.widget.du;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.dZO;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.lang.ref.WeakReference;
import net.pubnative.library.request.PubnativeAsset;
import o.d05;
import o.e05;
import o.g02;
import o.h02;
import o.ui9;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA implements d05, h02, rkJ.EW, EW.InterfaceC0146EW, UtC.EW, du.NP {
    View AJB;
    ui9 DF;
    protected final int EW;
    TextView Jjt;
    boolean KW;
    com.bytedance.sdk.openadsdk.core.NP.EW MP;
    EW MsH;
    TextView Mw;
    protected final int NP;
    int PS;
    du PVN;
    boolean Ps;
    private long Uo;
    int UtC;
    boolean WDI;
    TextView Wd;
    Context XiW;
    ImageView YB;
    a Zd;
    View bTk;
    ImageView dZO;
    com.bytedance.sdk.openadsdk.core.widget.EW dms;
    int du;
    int fH;
    int fg;
    private bTk.EW jio;
    ViewGroup lc;
    com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk nY;
    ImageView oA;
    View oIF;
    boolean phC;
    int rHn;
    com.bytedance.sdk.openadsdk.core.model.UtC rkJ;
    View seu;
    private final String vWG;
    com.bytedance.sdk.openadsdk.core.NP.EW xW;
    View ypP;

    public oA(Context context, ViewGroup viewGroup, boolean z, int i, com.bytedance.sdk.openadsdk.core.model.UtC utC, ui9 ui9Var, boolean z2) {
        this.EW = 228;
        this.NP = 160;
        this.phC = true;
        this.KW = true;
        this.WDI = true;
        this.vWG = Build.MODEL;
        if (this instanceof Zd) {
            return;
        }
        this.XiW = PS.EW().getApplicationContext();
        Zd(z2);
        this.lc = viewGroup;
        this.phC = z;
        this.fH = i;
        this.DF = ui9Var;
        this.rkJ = utC;
        Zd(8);
        EW(context, this.lc);
        Zd();
        ypP();
    }

    private boolean rkJ() {
        boolean z;
        if (!com.bytedance.sdk.openadsdk.core.ypP.lc.EW(this.rkJ.rkJ()) ? this.rkJ.Uo() == null : this.rkJ.uZU() == null) {
            z = true;
        } else {
            z = false;
        }
        if (!com.bytedance.sdk.openadsdk.core.model.UtC.oA(this.rkJ) || !z || this.rkJ.fH() != 1) {
            return false;
        }
        return true;
    }

    public boolean AJB() {
        return false;
    }

    public void EW(int i) {
    }

    public void Jjt() {
        du duVar = this.PVN;
        if (duVar != null) {
            duVar.EW(false);
        }
    }

    public boolean Mw() {
        if (this.MsH == null) {
            ypP.EW("NewLiveViewLayout", "callback is null");
            return false;
        }
        return true;
    }

    public void NP(@Nullable ViewGroup viewGroup) {
    }

    public void PS() {
        jio.bTk(this.bTk);
        jio.bTk(this.oIF);
        if (this.oA.getVisibility() == 0) {
            jio.EW((View) this.oA, 8);
        }
    }

    public boolean Ps() {
        return this.Ps;
    }

    @TargetApi(14)
    public void UtC() {
        jio.EW((View) this.lc, 0);
        a aVar = this.Zd;
        if (aVar != null) {
            jio.EW(aVar.getView(), 0);
        }
    }

    public void Wd() {
        if (this.MsH != null && this.PVN == null) {
            du duVar = new du();
            this.PVN = duVar;
            duVar.EW(this.XiW, this.lc);
            this.PVN.EW(this.MsH, this);
        }
    }

    public void YB() {
        EW(true, false);
    }

    public void Zd() {
        this.Zd.a(this);
        this.oA.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.oA.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (oA.this.Mw()) {
                    TextView textView = oA.this.Mw;
                    if (textView != null && textView.getVisibility() == 0) {
                        return;
                    }
                    oA oAVar = oA.this;
                    oAVar.MsH.EW(oAVar, view);
                }
            }
        });
    }

    public void bTk() {
    }

    public void dZO() {
        jio.oA(this.bTk);
    }

    public a dms() {
        return this.Zd;
    }

    public void du() {
        try {
            jio.EW(this.AJB, 8);
            jio.EW((View) this.YB, 8);
            jio.EW(this.ypP, 8);
            jio.EW((View) this.dms, 8);
            jio.EW((View) this.Wd, 8);
            jio.EW((View) this.Jjt, 8);
            jio.EW((View) this.Mw, 8);
        } catch (Exception unused) {
        }
    }

    public boolean fH() {
        if ((this.fH & 4) == 4 && !this.phC) {
            return false;
        }
        return true;
    }

    public void fg() {
        ImageView imageView = this.YB;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.EW ew = this.dms;
        if (ew != null) {
            ew.setImageBitmap(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.NP.EW.InterfaceC0146EW
    public long getVideoProgress() {
        if (this.Uo <= 0) {
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.rkJ;
            if (utC != null && utC.kso() != null) {
                this.Uo = (long) (this.rkJ.kso().u() * 1000.0d);
            }
            ui9 ui9Var = this.DF;
            if (ui9Var != null) {
                this.Uo = ui9Var.dZO();
            }
        }
        return this.Uo;
    }

    public void lc(boolean z) {
    }

    public void oA() {
    }

    public void oIF() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC;
        jio.bTk(this.bTk);
        jio.bTk(this.oIF);
        if (this.dZO != null && (utC = this.rkJ) != null && utC.kso() != null && this.rkJ.kso().a() != null) {
            jio.bTk(this.dZO);
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.rkJ.kso().a(), this.rkJ.kso().C(), this.rkJ.kso().j(), this.dZO, this.rkJ);
        }
        if (this.oA.getVisibility() == 0) {
            jio.EW((View) this.oA, 8);
        }
    }

    public boolean phC() {
        return this.phC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.UtC.EW
    public boolean rHn() {
        du duVar = this.PVN;
        if (duVar != null && duVar.EW()) {
            return true;
        }
        return false;
    }

    public void seu() {
        Zd(8);
        if (fH()) {
            this.Zd.setVisibility(8);
        }
        ImageView imageView = this.dZO;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        Zd(8);
        jio.EW(this.AJB, 8);
        jio.EW((View) this.YB, 8);
        jio.EW(this.ypP, 8);
        jio.EW((View) this.dms, 8);
        jio.EW((View) this.Wd, 8);
        jio.EW((View) this.Jjt, 8);
        du duVar = this.PVN;
        if (duVar != null) {
            duVar.EW(true);
        }
    }

    public void ypP() {
        String str;
        String str2;
        int i;
        com.bytedance.sdk.openadsdk.core.NP.EW ew;
        if (this.KW) {
            str = "embeded_ad";
        } else {
            str = "embeded_ad_landingpage";
        }
        if (this.rkJ.oO()) {
            str2 = "rewarded_video";
            i = 7;
        } else if (this.rkJ.uF()) {
            str2 = "fullscreen_interstitial_ad";
            i = 5;
        } else if (this.rkJ.QPg()) {
            str2 = "banner_ad";
            i = 2;
        } else {
            str2 = str;
            i = 1;
        }
        if (this.rkJ.ktR() == 4) {
            this.nY = oIF.EW(this.XiW, this.rkJ, str2);
        }
        com.bytedance.sdk.openadsdk.core.NP.EW ew2 = new com.bytedance.sdk.openadsdk.core.NP.EW(this.XiW, this.rkJ, str2, i);
        this.MP = ew2;
        ew2.EW(this);
        this.MP.NP(true);
        if (this.KW) {
            this.MP.EW(true);
        } else {
            this.MP.EW(false);
            this.MP.lc(true);
        }
        this.MP.EW(this.DF);
        this.MP.Zd(true);
        this.MP.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.oA.1
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view, int i2) {
                if (oA.this.jio != null) {
                    oA.this.jio.EW(view, i2);
                }
            }
        });
        com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk btk = this.nY;
        if (btk != null && (ew = this.MP) != null) {
            ew.EW(btk);
        }
        if (rkJ()) {
            com.bytedance.sdk.openadsdk.core.NP.EW ew3 = new com.bytedance.sdk.openadsdk.core.NP.EW(this.XiW, this.rkJ, str2, i) { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.oA.2
                @Override // com.bytedance.sdk.openadsdk.core.NP.EW
                public boolean NP() {
                    boolean z;
                    du duVar = oA.this.PVN;
                    if (duVar != null) {
                        z = duVar.EW();
                    } else {
                        z = false;
                    }
                    oA.this.oA.getVisibility();
                    if (!z && oA.this.oA.getVisibility() != 0) {
                        return false;
                    }
                    return true;
                }

                @Override // com.bytedance.sdk.openadsdk.core.NP.EW
                public boolean lc() {
                    View view = oA.this.AJB;
                    if (view == null || view.getVisibility() != 0) {
                        View view2 = oA.this.ypP;
                        if (view2 == null || view2.getVisibility() != 0) {
                            com.bytedance.sdk.openadsdk.core.widget.EW ew4 = oA.this.dms;
                            if (ew4 == null || ew4.getVisibility() != 0) {
                                TextView textView = oA.this.Wd;
                                if (textView != null && textView.getVisibility() == 0) {
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
            };
            this.xW = ew3;
            ew3.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.oA.3
                @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
                public void EW(View view, int i2) {
                    if (oA.this.jio != null) {
                        oA.this.jio.EW(view, i2);
                    }
                }
            });
            this.xW.NP(true);
            this.xW.EW(this.KW);
            this.xW.EW(this.DF);
            this.xW.Zd(true);
            com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk btk2 = this.nY;
            if (btk2 != null) {
                this.xW.EW(btk2);
            }
            this.xW.EW(this);
        }
    }

    private void bTk(int i) {
        jio.EW(this.ypP, i);
    }

    private int oA(int i) {
        if (this.du <= 0 || this.fg <= 0) {
            return 0;
        }
        int lc = jio.lc(this.XiW, 228.0f);
        int lc2 = jio.lc(this.XiW, 160.0f);
        int i2 = (int) (this.fg * ((i * 1.0f) / this.du));
        return i2 > lc ? lc : i2 < lc2 ? lc2 : i2;
    }

    public void EW(long j) {
    }

    public void NP(boolean z) {
    }

    public void lc(int i) {
        jio.EW((View) this.lc, 0);
        a aVar = this.Zd;
        if (aVar != null) {
            aVar.setVisibility(i);
        }
    }

    public void EW(long j, long j2) {
    }

    public boolean NP(int i) {
        return false;
    }

    public void Zd(boolean z) {
        this.KW = z;
        if (z) {
            com.bytedance.sdk.openadsdk.core.NP.EW ew = this.MP;
            if (ew != null) {
                ew.EW(true);
            }
            com.bytedance.sdk.openadsdk.core.NP.EW ew2 = this.xW;
            if (ew2 != null) {
                ew2.EW(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.NP.EW ew3 = this.MP;
        if (ew3 != null) {
            ew3.EW(false);
        }
        com.bytedance.sdk.openadsdk.core.NP.EW ew4 = this.xW;
        if (ew4 != null) {
            ew4.EW(false);
        }
    }

    public void EW(Message message) {
    }

    public void NP(boolean z, boolean z2) {
        ImageView imageView = this.oA;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(dZO.EW(this.XiW, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(dZO.EW(this.XiW, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void EW(View view, boolean z) {
    }

    public void lc(int i, int i2) {
        this.du = i;
        this.fg = i2;
    }

    public void EW(@Nullable ViewGroup viewGroup) {
    }

    public void EW(String str) {
    }

    public void NP(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.lc.getLayoutParams();
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.lc.setLayoutParams(layoutParams);
    }

    public void lc(@Nullable ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.lc.getParent() == null) {
            viewGroup.addView(this.lc);
        }
        Zd(0);
    }

    @Override // o.d05
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void EW(Object obj, WeakReference weakReference, boolean z) {
        EW((com.bytedance.sdk.openadsdk.core.model.UtC) obj, (WeakReference<Context>) weakReference, z);
    }

    @Override // o.d05
    public View lc() {
        return this.lc;
    }

    public void EW(bTk.EW ew) {
        this.jio = ew;
    }

    @Override // o.d05
    public void NP() {
        jio.oA(this.bTk);
        jio.oA(this.oIF);
        ImageView imageView = this.dZO;
        if (imageView != null) {
            jio.oA(imageView);
        }
    }

    public void EW(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.NP.EW ew = this.MP;
        if (ew != null) {
            ew.EW(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.NP.EW ew2 = this.xW;
        if (ew2 != null) {
            ew2.EW(pAGNativeAd);
        }
    }

    public void Zd(int i) {
        this.rHn = i;
        jio.EW((View) this.lc, i);
    }

    @Override // o.h02
    public void NP(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.Zd.getHolder()) {
            return;
        }
        this.Ps = false;
        if (Mw()) {
            this.MsH.NP(this, surfaceHolder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19, types: [com.bykv.vk.openvk.EW.EW.EW.bTk.Zd] */
    public void EW(Context context, View view) {
        com.bykv.vk.openvk.EW.EW.EW.bTk.lc lcVar;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.rkJ;
        if ((utC == null || ((!utC.VPP() && !this.rkJ.QPg()) || dms.YeO().Pfm())) && view != null) {
            view.setKeepScreenOn(true);
        }
        ui9 ui9Var = this.DF;
        if (ui9Var != null && ui9Var.PS()) {
            lcVar = new com.bykv.vk.openvk.EW.EW.EW.bTk.Zd(this.XiW);
        } else {
            lcVar = new com.bykv.vk.openvk.EW.EW.EW.bTk.lc(this.XiW);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(lcVar, 0, layoutParams);
        }
        jio.EW((View) lcVar, 8);
        this.Zd = lcVar;
        this.oA = (ImageView) view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.av);
        this.bTk = view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Qz);
        this.oIF = view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.ke);
        this.dZO = (ImageView) view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.HYR);
        this.seu = view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Me);
    }

    public oA(Context context, ViewGroup viewGroup, boolean z, int i, com.bytedance.sdk.openadsdk.core.model.UtC utC, ui9 ui9Var) {
        this(context, viewGroup, z, i, utC, ui9Var, true);
    }

    public void EW(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.seu) == null || view2.getParent() == null || this.AJB != null) {
            return;
        }
        this.AJB = this.seu;
        this.YB = (ImageView) view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.YeO);
        this.ypP = view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Ig);
        this.dms = (com.bytedance.sdk.openadsdk.core.widget.EW) view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.qcH);
        this.Wd = (TextView) view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.kso);
        this.Jjt = (TextView) view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.pi);
        this.Mw = (TextView) view.findViewById(com.bytedance.sdk.openadsdk.utils.dms.ktR);
    }

    public boolean EW(int i, e05 e05Var, boolean z) {
        du duVar = this.PVN;
        return duVar == null || duVar.EW(i, e05Var, z);
    }

    public void EW(g02 g02Var) {
        if (g02Var instanceof EW) {
            this.MsH = (EW) g02Var;
            Wd();
        }
    }

    public void EW(int i, int i2) {
        if (i == -1) {
            i = jio.lc(this.XiW);
        }
        if (i <= 0) {
            return;
        }
        this.PS = i;
        if (!phC() && !AJB() && (this.fH & 8) != 8) {
            this.UtC = oA(i);
        } else {
            this.UtC = i2;
        }
        NP(this.PS, this.UtC);
    }

    @Override // o.d05
    public void EW() {
        EW(false, this.phC);
        du();
    }

    @Override // o.d05
    public void EW(boolean z) {
        this.WDI = z;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void EW(final com.bytedance.sdk.openadsdk.core.model.UtC utC, WeakReference<Context> weakReference, boolean z) {
        String str;
        com.bytedance.sdk.openadsdk.core.model.UtC utC2;
        com.bytedance.sdk.openadsdk.core.model.UtC utC3;
        if (utC == null) {
            return;
        }
        EW(false, this.phC);
        EW(this.lc, PS.EW());
        View view = this.AJB;
        if (view != null) {
            jio.EW(view, 0);
        }
        ImageView imageView = this.YB;
        if (imageView != null) {
            jio.EW((View) imageView, 0);
        }
        jio.EW(this.ypP, 0);
        if (this.YB != null && (utC3 = this.rkJ) != null && utC3.kso() != null && this.rkJ.kso().a() != null) {
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.rkJ.kso().a(), this.rkJ.kso().C(), this.rkJ.kso().j(), this.YB, utC);
        }
        if (!TextUtils.isEmpty(utC.pi())) {
            str = utC.pi();
        } else if (!TextUtils.isEmpty(utC.OfG())) {
            str = utC.OfG();
        } else if (!TextUtils.isEmpty(utC.AVU())) {
            str = utC.AVU();
        } else {
            str = "";
        }
        if (this.dms != null && (utC2 = this.rkJ) != null && utC2.vx() != null && this.rkJ.vx().EW() != null) {
            jio.EW((View) this.dms, 0);
            jio.EW((View) this.Wd, 4);
            com.bytedance.sdk.openadsdk.core.model.UtC utC4 = this.rkJ;
            if (utC4 != null && utC4.ZdT()) {
                com.bytedance.sdk.openadsdk.seu.Zd.EW(this.rkJ.vx()).lc(2).EW(new com.bytedance.sdk.openadsdk.seu.NP(utC, this.rkJ.vx().EW(), new Mw<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.oA.5
                    @Override // com.bytedance.sdk.component.oA.Mw
                    public void EW(YB<Bitmap> yb) {
                        if (yb == null || yb.NP() == null) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.widget.EW ew = oA.this.dms;
                        if (ew != null) {
                            ew.setImageBitmap(yb.NP());
                        }
                        com.bytedance.sdk.openadsdk.Zd.lc.NP(oA.this.rkJ, oA.this.rkJ != null ? WDI.lc(utC.Kps()) : null, "load_vast_icon_success", (JSONObject) null);
                    }

                    @Override // com.bytedance.sdk.component.oA.Mw
                    public void EW(int i, String str2, @Nullable Throwable th) {
                        oA.this.EW(i, str2, utC);
                    }
                }));
                if (this.rkJ.Pfm() != null && this.rkJ.Pfm().NP() != null) {
                    this.rkJ.Pfm().NP().NP(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.rkJ.vx(), this.dms, utC);
            }
            com.bytedance.sdk.openadsdk.core.model.UtC utC5 = this.rkJ;
            if (utC5 != null && utC5.ZdT()) {
                try {
                    this.dms.setTag(570425345, "VAST_ICON");
                } catch (Throwable unused) {
                }
            }
            com.bytedance.sdk.openadsdk.core.model.UtC utC6 = this.rkJ;
            if (utC6 != null && utC6.Pfm() != null && this.rkJ.Pfm().NP() != null) {
                final com.bytedance.sdk.openadsdk.core.dms.NP NP = this.rkJ.Pfm().NP();
                com.bytedance.sdk.openadsdk.core.widget.EW ew = this.dms;
                if (ew != null) {
                    ew.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.oA.6
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.openadsdk.core.dms.NP np;
                            com.bytedance.sdk.openadsdk.core.widget.EW ew2 = oA.this.dms;
                            if (ew2 != null && ew2.isShown() && (np = NP) != null) {
                                np.NP(oA.this.getVideoProgress());
                            }
                        }
                    });
                }
            }
            if (rkJ()) {
                this.dms.setOnClickListener(this.xW);
                this.dms.setOnTouchListener(this.xW);
            } else {
                this.dms.setOnClickListener(this.MP);
                this.dms.setOnTouchListener(this.MP);
            }
        } else if (!TextUtils.isEmpty(str)) {
            jio.EW((View) this.dms, 4);
            jio.EW((View) this.Wd, 0);
            TextView textView = this.Wd;
            if (textView != null) {
                textView.setText(str.substring(0, 1));
                if (rkJ()) {
                    this.Wd.setOnClickListener(this.xW);
                    this.Wd.setOnTouchListener(this.xW);
                } else {
                    this.Wd.setOnClickListener(this.MP);
                    this.Wd.setOnTouchListener(this.MP);
                }
            }
        }
        if (this.Jjt != null && !TextUtils.isEmpty(str)) {
            this.Jjt.setText(str);
            this.Jjt.setTag(570425345, "VAST_TITLE");
        }
        jio.EW((View) this.Jjt, 0);
        jio.EW((View) this.Mw, 0);
        String sq = utC.sq();
        if (TextUtils.isEmpty(sq)) {
            int ktR = utC.ktR();
            if (ktR != 2 && ktR != 3) {
                if (ktR == 4) {
                    sq = com.bytedance.sdk.component.utils.du.EW(this.XiW, "tt_video_download_apk");
                } else if (ktR == 5) {
                    sq = com.bytedance.sdk.component.utils.du.EW(this.XiW, "tt_video_dial_phone");
                } else if (ktR != 8) {
                    sq = com.bytedance.sdk.component.utils.du.EW(this.XiW, "tt_video_mobile_go_detail");
                }
            }
            sq = com.bytedance.sdk.component.utils.du.EW(this.XiW, "tt_video_mobile_go_detail");
        }
        TextView textView2 = this.Mw;
        if (textView2 != null) {
            textView2.setText(sq);
            this.Mw.setOnClickListener(this.MP);
            this.Mw.setOnTouchListener(this.MP);
        }
        if (this.WDI) {
            return;
        }
        bTk(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final int i, final String str, final com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        com.bytedance.sdk.openadsdk.Zd.lc.EW(new com.bytedance.sdk.component.dZO.dZO("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.oA.7
            @Override // java.lang.Runnable
            public void run() {
                String str2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put(PubnativeAsset.DESCRIPTION, i + ":" + str);
                    jSONObject.put("url", oA.this.rkJ.vx().EW());
                } catch (Throwable unused) {
                }
                if (oA.this.rkJ != null) {
                    str2 = WDI.lc(utC.Kps());
                } else {
                    str2 = null;
                }
                com.bytedance.sdk.openadsdk.Zd.lc.NP(oA.this.rkJ, str2, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // o.h02
    public void EW(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.Zd.getHolder()) {
            return;
        }
        this.Ps = true;
        if (Mw()) {
            this.MsH.EW(this, surfaceHolder);
        }
    }

    @Override // o.h02
    public void EW(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder != this.Zd.getHolder()) {
            return;
        }
        Mw();
    }

    @Override // o.h02
    public void EW(SurfaceTexture surfaceTexture, int i, int i2) {
        this.Ps = true;
        if (Mw()) {
            this.MsH.EW(this, surfaceTexture);
        }
    }

    @Override // o.h02
    public boolean EW(SurfaceTexture surfaceTexture) {
        this.Ps = false;
        if (Mw()) {
            this.MsH.NP(this, surfaceTexture);
            return true;
        }
        return true;
    }

    public void EW(boolean z, boolean z2, boolean z3) {
        jio.EW((View) this.oA, (!z || this.bTk.getVisibility() == 0) ? 8 : 0);
    }

    public void EW(boolean z, boolean z2) {
        jio.EW((View) this.oA, 8);
    }

    @Override // o.d05
    public void EW(Drawable drawable) {
        ViewGroup viewGroup = this.lc;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
