package com.bytedance.sdk.openadsdk.core.seu;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.Wd.NP.bTk;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.jio;
import o.ui9;
/* loaded from: classes.dex */
public class UtC extends du implements ui9.c, ui9.d {
    private long DF;
    int EW;
    private Jjt KW;
    private long MP;
    boolean NP;
    int Zd;
    boolean bTk;
    boolean lc;
    private com.bytedance.sdk.openadsdk.multipro.NP.EW nY;
    boolean oA;
    int oIF;
    private com.bytedance.sdk.openadsdk.EW.NP.lc xW;

    public UtC(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.UtC utC, AdSlot adSlot, String str) {
        super(context, utC, adSlot, str, false, true);
        this.EW = 1;
        this.NP = false;
        this.lc = true;
        this.oA = true;
        this.bTk = true;
        this.oIF = -1;
        oIF();
    }

    private void Mw() {
        boolean z;
        try {
            this.nY = new com.bytedance.sdk.openadsdk.multipro.NP.EW();
            Jjt jjt = new Jjt(this.dZO, this.YB, this.seu, this.rkJ);
            this.KW = jjt;
            jjt.setShouldCheckNetChange(false);
            this.KW.setControllerStatusCallBack(new bTk.NP() { // from class: com.bytedance.sdk.openadsdk.core.seu.UtC.1
                @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.NP
                public void EW(boolean z2, long j, long j2, long j3, boolean z3) {
                    UtC.this.nY.EW = z2;
                    UtC.this.nY.oA = j;
                    UtC.this.nY.bTk = j2;
                    UtC.this.nY.oIF = j3;
                    UtC.this.nY.Zd = z3;
                }
            });
            this.KW.setVideoAdLoadListener(this);
            this.KW.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.seu)) {
                Jjt jjt2 = this.KW;
                if (this.NP) {
                    z = this.AJB.isAutoPlay();
                } else {
                    z = this.lc;
                }
                jjt2.setIsAutoPlay(z);
            } else if ("open_ad".equals(this.seu)) {
                this.KW.setIsAutoPlay(true);
            } else {
                this.KW.setIsAutoPlay(this.lc);
            }
            if ("open_ad".equals(this.seu)) {
                this.KW.setIsQuiet(true);
            } else {
                boolean lc = com.bytedance.sdk.openadsdk.core.PS.Zd().lc(String.valueOf(this.Zd));
                this.Ps = lc;
                this.KW.setIsQuiet(lc);
            }
            this.KW.Zd();
        } catch (Exception unused) {
            this.KW = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc(@NonNull com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        int i;
        double bTk = wd.bTk();
        double oIF = wd.oIF();
        double dZO = wd.dZO();
        double seu = wd.seu();
        if ((dZO != 0.0d && seu != 0.0d) || (i = this.oIF) == 7 || i == 10) {
            int lc = jio.lc(this.dZO, (float) bTk);
            int lc2 = jio.lc(this.dZO, (float) oIF);
            int lc3 = jio.lc(this.dZO, (float) dZO);
            int lc4 = jio.lc(this.dZO, (float) seu);
            float min = Math.min(Math.min(jio.lc(this.dZO, wd.ypP()), jio.lc(this.dZO, wd.dms())), Math.min(jio.lc(this.dZO, wd.Wd()), jio.lc(this.dZO, wd.Jjt())));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.ypP.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(lc3, lc4);
            }
            layoutParams.width = lc3;
            layoutParams.height = lc4;
            layoutParams.topMargin = lc2;
            layoutParams.leftMargin = lc;
            layoutParams.setMarginStart(lc);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
            this.ypP.setLayoutParams(layoutParams);
            this.ypP.removeAllViews();
            if (this.KW != null) {
                int i2 = this.oIF;
                if ((i2 == 7 || i2 == 10) && (wd instanceof com.bytedance.sdk.openadsdk.core.ypP.Zd.NP)) {
                    FrameLayout Mw = ((com.bytedance.sdk.openadsdk.core.ypP.Zd.NP) wd).Mw();
                    if (Mw != null) {
                        Mw.removeAllViews();
                        Mw.addView(this.KW, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else if (wd.EW() != null) {
                    if (this.bTk) {
                        wd.EW().setTag(com.bytedance.sdk.component.adexpress.dynamic.EW.bTk, 1);
                        ((FrameLayout) wd.EW()).removeAllViews();
                        ((FrameLayout) wd.EW()).addView(this.KW, new FrameLayout.LayoutParams(-1, -1));
                        this.bTk = false;
                    }
                } else {
                    this.ypP.addView(this.KW);
                }
                jio.NP(this.ypP, min);
                this.KW.EW(0L, true, false);
                Zd(this.Zd);
                if (!com.bytedance.sdk.component.utils.Jjt.Zd(this.dZO) && !this.lc && this.oA) {
                    this.KW.oA();
                }
                if (TextUtils.equals("embeded_ad", this.seu)) {
                    return;
                }
                setShowAdInteractionView(false);
            }
        }
    }

    private void setShowAdInteractionView(boolean z) {
        Jjt jjt = this.KW;
        if (jjt != null) {
            jjt.setShowAdInteractionView(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void NP() {
    }

    public void Zd(int i) {
        int NP = com.bytedance.sdk.openadsdk.core.PS.Zd().NP(i);
        if (3 == NP) {
            this.NP = false;
            this.lc = false;
        } else if (4 == NP) {
            this.NP = true;
        } else {
            int lc = com.bytedance.sdk.component.utils.Jjt.lc(com.bytedance.sdk.openadsdk.core.PS.EW());
            if (1 == NP) {
                this.NP = false;
                this.lc = WDI.Zd(lc);
            } else if (2 == NP) {
                if (WDI.oA(lc) || WDI.Zd(lc) || WDI.bTk(lc)) {
                    this.NP = false;
                    this.lc = true;
                }
            } else if (5 == NP && (WDI.Zd(lc) || WDI.bTk(lc))) {
                this.NP = false;
                this.lc = true;
            }
        }
        if (this.lc) {
            return;
        }
        this.EW = 3;
    }

    @Override // o.ui9.d
    public void d_() {
        this.oA = false;
        this.EW = 2;
        com.bytedance.sdk.openadsdk.EW.NP.lc lcVar = this.xW;
        if (lcVar != null) {
            lcVar.EW(null);
        }
    }

    @Override // o.ui9.d
    public void g_() {
        this.oA = false;
        this.dms = true;
        this.EW = 3;
        com.bytedance.sdk.openadsdk.EW.NP.lc lcVar = this.xW;
        if (lcVar != null) {
            lcVar.NP(null);
        }
    }

    public Jjt getExpressVideoView() {
        return this.KW;
    }

    public com.bytedance.sdk.openadsdk.EW.NP.lc getVideoAdListener() {
        return this.xW;
    }

    @Nullable
    public ui9 getVideoController() {
        Jjt jjt = this.KW;
        if (jjt != null) {
            return jjt.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.multipro.NP.EW getVideoModel() {
        return this.nY;
    }

    @Override // o.ui9.d
    public void h_() {
        this.oA = false;
        this.dms = false;
        this.EW = 2;
    }

    @Override // o.ui9.d
    public void i_() {
        this.oA = false;
        this.EW = 5;
        com.bytedance.sdk.component.adexpress.NP.NP np = this.PVN;
        if (np != null && np.NP() != null) {
            this.PVN.NP().onvideoComplate();
        }
        com.bytedance.sdk.openadsdk.EW.NP.lc lcVar = this.xW;
        if (lcVar != null) {
            lcVar.lc(null);
        }
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd instanceof com.bytedance.sdk.openadsdk.core.ypP.Zd.lc) {
            ((com.bytedance.sdk.openadsdk.core.ypP.Zd.lc) zd).onvideoComplate();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void oA() {
    }

    public void oIF() {
        int i;
        this.ypP = new FrameLayout(this.dZO);
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.YB;
        if (utC != null) {
            i = utC.KO();
        } else {
            i = 0;
        }
        this.Zd = i;
        Zd(i);
        Mw();
        addView(this.ypP, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.EW.NP.lc lcVar) {
        this.xW = lcVar;
    }

    private void NP(final com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        if (wd == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.UtC.2
            @Override // java.lang.Runnable
            public void run() {
                UtC.this.lc(wd);
            }
        });
    }

    private void NP(long j, long j2) {
        int abs = (int) Math.abs(this.UtC - j);
        int i = this.UtC;
        if (i < 0 || abs > 500 || i > j2 || abs >= 500 || this.fg.contains(this.du)) {
            return;
        }
        if (this.UtC > j) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.UtC.3
                @Override // java.lang.Runnable
                public void run() {
                    UtC.this.KW.setCanInterruptVideoPlay(true);
                    UtC.this.KW.performClick();
                    UtC utC = UtC.this;
                    utC.NP(utC.UtC, utC.du);
                }
            }, abs);
        } else {
            this.KW.setCanInterruptVideoPlay(true);
            this.KW.performClick();
            NP(this.UtC, this.du);
        }
        this.fg.add(this.du);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.component.adexpress.NP.Jjt
    public void EW(com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd, com.bytedance.sdk.component.adexpress.NP.Wd wd) {
        this.MsH = zd;
        this.oIF = zd.lc();
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd2 = this.MsH;
        if ((zd2 instanceof fH) && ((fH) zd2).Mw() != null) {
            ((fH) this.MsH).Mw().EW((Wd) this);
        }
        if (wd != null && wd.lc()) {
            NP(wd);
        }
        super.EW(zd, wd);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW(boolean z) {
        Jjt jjt = this.KW;
        if (jjt != null) {
            jjt.setIsQuiet(z);
            setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW(int i) {
        Jjt jjt = this.KW;
        if (jjt == null) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
        } else if (i == 1) {
            jjt.EW(0L, true, false);
        } else if (i == 2 || i == 3) {
            jjt.setCanInterruptVideoPlay(true);
            this.KW.performClick();
        } else if (i == 4) {
            jjt.getNativeVideoController().Zd();
        } else if (i != 5) {
        } else {
            jjt.EW(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public int Zd() {
        Jjt jjt;
        if (this.EW == 3 && (jjt = this.KW) != null) {
            jjt.Zd();
        }
        Jjt jjt2 = this.KW;
        if (jjt2 == null || !jjt2.getNativeVideoController().Mw()) {
            return this.EW;
        }
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.component.adexpress.NP.dZO
    public void EW(View view, int i, com.bytedance.sdk.component.adexpress.lc lcVar) {
        if (i == -1 || lcVar == null) {
            return;
        }
        if (i == 11) {
            try {
                Jjt jjt = this.KW;
                if (jjt != null) {
                    jjt.setCanInterruptVideoPlay(true);
                    this.KW.performClick();
                    if (this.dms) {
                        this.KW.findViewById(com.bytedance.sdk.openadsdk.utils.dms.av).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.EW(view, i, lcVar);
    }

    @Override // o.ui9.d
    public void EW(long j, long j2) {
        this.oA = false;
        int i = this.EW;
        if (i != 5 && i != 3 && j > this.DF) {
            this.EW = 2;
        }
        this.DF = j;
        this.MP = j2;
        com.bytedance.sdk.component.adexpress.NP.NP np = this.PVN;
        if (np != null && np.NP() != null) {
            this.PVN.NP().setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        com.bytedance.sdk.component.adexpress.NP.Zd<? extends View> zd = this.MsH;
        if (zd instanceof com.bytedance.sdk.openadsdk.core.ypP.Zd.lc) {
            ((com.bytedance.sdk.openadsdk.core.ypP.Zd.lc) zd).setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        NP(j, j2);
    }

    @Override // o.ui9.c
    public void EW(int i, int i2) {
        this.DF = this.MP;
        this.EW = 4;
        com.bytedance.sdk.openadsdk.EW.NP.lc lcVar = this.xW;
        if (lcVar != null) {
            lcVar.EW(i, i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public void EW(int i, String str) {
        this.UtC = i;
        this.du = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.du, com.bytedance.sdk.openadsdk.core.seu.Wd
    public long lc() {
        return this.DF;
    }
}
