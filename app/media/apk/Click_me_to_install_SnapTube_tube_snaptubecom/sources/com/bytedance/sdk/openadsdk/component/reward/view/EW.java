package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.Jjt;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.Wd;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.List;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.core.seu.EW {
    private float EW;
    private int Jjt;
    private int Mw;
    private View PS;
    private View UtC;
    private int Wd;
    private boolean dms;
    private FrameLayout du;
    private com.bytedance.sdk.openadsdk.core.NP.oA fg;

    public EW(@NonNull Context context, String str) {
        super(context, str);
        this.Mw = 1;
        this.NP = context;
    }

    private void AJB() {
        com.bytedance.sdk.openadsdk.dms.dZO dzo = new com.bytedance.sdk.openadsdk.dms.dZO(this.NP);
        this.PS = dzo;
        NP(dzo);
        Zd();
    }

    private void YB() {
        View oAVar = new com.bytedance.sdk.openadsdk.dms.oA(this.NP);
        this.PS = oAVar;
        NP(oAVar);
        this.du = (FrameLayout) this.PS.findViewById(dms.Pfm);
        ImageView imageView = (ImageView) this.PS.findViewById(dms.TgP);
        TextView textView = (TextView) this.PS.findViewById(dms.tKy);
        View findViewById = this.PS.findViewById(520093739);
        EW(this.du, imageView);
        textView.setText(getDescription());
        lc(this.du);
        lc(imageView);
        lc(textView);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.EW.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.EW(((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).NP, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).lc, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).bTk);
                } catch (Throwable th) {
                    ypP.EW("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void dZO() {
        com.bytedance.sdk.openadsdk.dms.Zd zd = new com.bytedance.sdk.openadsdk.dms.Zd(this.NP);
        this.PS = zd;
        NP(zd);
        Zd();
    }

    private void dms() {
        com.bytedance.sdk.openadsdk.dms.seu seuVar = new com.bytedance.sdk.openadsdk.dms.seu(this.NP);
        this.PS = seuVar;
        NP(seuVar);
        Zd();
        bTk();
    }

    private float getHeightDp() {
        return jio.Zd(this.NP, jio.seu(this.NP));
    }

    private float getWidthDp() {
        return jio.Zd(this.NP, jio.AJB(this.NP));
    }

    private void oIF() {
        com.bytedance.sdk.openadsdk.dms.NP np = new com.bytedance.sdk.openadsdk.dms.NP(this.NP);
        this.PS = np;
        NP(np);
        Zd();
        bTk();
    }

    private void seu() {
        com.bytedance.sdk.openadsdk.dms.bTk btk = new com.bytedance.sdk.openadsdk.dms.bTk(this.NP);
        this.PS = btk;
        NP(btk);
        Zd();
        bTk();
    }

    private void ypP() {
        com.bytedance.sdk.openadsdk.dms.oIF oif = new com.bytedance.sdk.openadsdk.dms.oIF(this.NP);
        this.PS = oif;
        NP(oif);
        Zd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.EW
    public void EW(View view, int i, Wd wd) {
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    public FrameLayout getVideoContainer() {
        return this.du;
    }

    public void setDownloadListener(com.bytedance.sdk.openadsdk.core.NP.oA oAVar) {
        this.fg = oAVar;
    }

    public void setIsMute(boolean z) {
        this.dms = z;
        View view = this.UtC;
        if (view != null && (view instanceof com.bytedance.sdk.openadsdk.core.Wd.NP.bTk)) {
            ((com.bytedance.sdk.openadsdk.core.Wd.NP.bTk) view).setIsQuiet(z);
        }
    }

    private void NP() {
        this.oIF = jio.lc(this.NP, this.Wd);
        this.dZO = jio.lc(this.NP, this.Jjt);
        int i = (int) (this.EW * 1000.0f);
        if (this.Mw == 1) {
            if (i == 666) {
                oA();
            } else if (i == 1000) {
                lc();
            } else if (i == 1500) {
                YB();
            } else if (i != 1777) {
                EW(0.562f);
                ypP();
            } else {
                dms();
            }
        } else if (i == 562) {
            seu();
        } else if (i == 666) {
            oIF();
        } else if (i == 1000) {
            lc();
        } else if (i != 1500) {
            EW(1.777f);
            AJB();
        } else {
            dZO();
        }
    }

    private void Zd() {
        this.du = (FrameLayout) this.PS.findViewById(dms.Pfm);
        ImageView imageView = (ImageView) this.PS.findViewById(dms.ZdT);
        PS ps = (PS) this.PS.findViewById(dms.Xlf);
        TextView textView = (TextView) this.PS.findViewById(dms.xPu);
        TextView textView2 = (TextView) this.PS.findViewById(dms.Do);
        View findViewById = this.PS.findViewById(520093739);
        if (!TextUtils.isEmpty(this.lc.sq())) {
            textView2.setText(this.lc.sq());
        }
        EW(this.du, imageView);
        if (this.lc.vx() != null && !TextUtils.isEmpty(this.lc.vx().EW())) {
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.lc.vx().EW(), this.lc.vx().NP(), this.lc.vx().lc(), ps, this.lc);
        }
        textView.setText(getTitle());
        lc(this.du);
        lc(imageView);
        lc(ps);
        lc(textView);
        lc(textView2);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.EW.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.EW(((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).NP, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).lc, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).bTk);
                } catch (Throwable th) {
                    ypP.EW("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void bTk() {
        TextView textView = (TextView) this.PS.findViewById(dms.Ws);
        if (textView != null) {
            textView.setText(getDescription());
            lc(textView);
        }
    }

    private void lc() {
        com.bytedance.sdk.openadsdk.dms.EW ew = new com.bytedance.sdk.openadsdk.dms.EW(this.NP);
        this.PS = ew;
        NP(ew);
        Zd();
        bTk();
    }

    private void oA() {
        com.bytedance.sdk.openadsdk.dms.lc lcVar = new com.bytedance.sdk.openadsdk.dms.lc(this.NP);
        this.PS = lcVar;
        NP(lcVar);
        Zd();
        bTk();
    }

    public void EW(UtC utC, float f, int i, int i2, int i3) {
        this.EW = f;
        this.Mw = i;
        this.lc = utC;
        this.bTk = "fullscreen_interstitial_ad";
        this.Wd = i2;
        this.Jjt = i3;
        EW(this.seu);
        NP();
    }

    private void lc(View view) {
        if (view == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.NP.NP np = this.fg;
        if (np == null) {
            Context context = this.NP;
            UtC utC = this.lc;
            String str = this.bTk;
            np = new com.bytedance.sdk.openadsdk.core.NP.EW(context, utC, str, WDI.EW(str));
            np.EW(EW(this.lc, this.NP));
        }
        view.setOnTouchListener(np);
        view.setOnClickListener(np);
    }

    private void EW(FrameLayout frameLayout, ImageView imageView) {
        UtC utC = this.lc;
        if (utC == null) {
            return;
        }
        boolean oA = UtC.oA(utC);
        if (this.lc.kso() != null && oA) {
            jio.EW((View) imageView, 8);
            jio.EW((View) frameLayout, 0);
            return;
        }
        EW(imageView);
        jio.EW((View) imageView, 0);
        jio.EW((View) frameLayout, 8);
    }

    private void NP(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    private void EW(ImageView imageView) {
        List<Jjt> FEW;
        Jjt jjt;
        UtC utC = this.lc;
        if (utC == null || (FEW = utC.FEW()) == null || FEW.size() <= 0 || (jjt = FEW.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.seu.Zd.EW(jjt).lc(2).EW(com.bytedance.sdk.openadsdk.seu.lc.EW(this.lc, jjt.EW(), imageView));
    }

    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk EW(UtC utC, Context context) {
        if (utC != null && utC.ktR() == 4) {
            return new com.bytedance.sdk.openadsdk.UtC.EW.EW.Zd(context, utC, this.bTk);
        }
        return null;
    }

    private void EW(float f) {
        float min;
        float max;
        int max2;
        int i;
        int i2;
        float heightDp = getHeightDp();
        float widthDp = getWidthDp();
        if (this.Mw == 2) {
            min = Math.max(heightDp, widthDp);
            max = Math.min(heightDp, widthDp);
        } else {
            min = Math.min(heightDp, widthDp);
            max = Math.max(heightDp, widthDp);
        }
        if (this.Mw != 2 && jio.lc((Activity) this.NP)) {
            max -= jio.Zd(this.NP, jio.EW());
        }
        int i3 = 20;
        if (this.Mw != 2) {
            if (f != 0.0f && f != 100.0f) {
                i2 = (int) Math.max((max - (((min - 20.0f) - 20.0f) / f)) / 2.0f, 0.0f);
                i3 = i2;
                max2 = 20;
                i = 20;
            }
            i3 = 0;
            i2 = 0;
            max2 = 0;
            i = 0;
        } else {
            if (f != 0.0f && f != 100.0f) {
                max2 = (int) Math.max((min - (((max - 20.0f) - 20.0f) * f)) / 2.0f, 0.0f);
                i = max2;
                i2 = 20;
            }
            i3 = 0;
            i2 = 0;
            max2 = 0;
            i = 0;
        }
        int lc = jio.lc(this.NP, i3);
        int lc2 = jio.lc(this.NP, i2);
        ((Activity) this.NP).getWindow().getDecorView().setPadding(jio.lc(this.NP, max2), lc, jio.lc(this.NP, i), lc2);
    }
}
