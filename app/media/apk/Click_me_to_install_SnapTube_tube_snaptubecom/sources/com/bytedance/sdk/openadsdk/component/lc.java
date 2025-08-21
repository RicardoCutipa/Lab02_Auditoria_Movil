package com.bytedance.sdk.openadsdk.component;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.bTk;
import com.bytedance.sdk.openadsdk.component.seu.oA;
import com.bytedance.sdk.openadsdk.core.NP.NP;
import com.bytedance.sdk.openadsdk.core.model.Jjt;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.oA.dZO;
import com.bytedance.sdk.openadsdk.core.widget.Mw;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.Wd;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    protected com.bytedance.sdk.openadsdk.core.oA.Zd AJB;
    protected final Activity EW;
    private dZO Jjt;
    private ImageView Mw;
    protected final UtC NP;
    private PS PS;
    private View PVN;
    @NonNull
    private final com.bytedance.sdk.openadsdk.component.seu.dZO Ps = new com.bytedance.sdk.openadsdk.component.seu.dZO();
    private dZO UtC;
    private PAGLogoView Wd;
    private Mw XiW;
    protected final com.bytedance.sdk.openadsdk.component.dZO.EW YB;
    protected final FrameLayout Zd;
    protected final int bTk;
    protected FrameLayout dZO;
    private ImageView dms;
    private dZO du;
    private dZO fH;
    private float fg;
    protected final boolean lc;
    protected final com.bytedance.sdk.openadsdk.component.EW oA;
    protected int oIF;
    private float phC;
    private com.bytedance.sdk.openadsdk.component.dZO.lc rHn;
    private com.bytedance.sdk.openadsdk.core.oA.Zd rkJ;
    protected View seu;
    private RelativeLayout ypP;

    /* loaded from: classes.dex */
    public class EW implements bTk.Zd {
        WeakReference<Activity> EW;

        public EW(Activity activity) {
            this.EW = new WeakReference<>(activity);
        }

        @Override // com.bytedance.sdk.openadsdk.component.bTk.Zd
        public void EW(Bitmap bitmap) {
            if (this.EW.get() != null && !this.EW.get().isFinishing()) {
                lc.this.EW(bitmap);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements Wd.EW {
        private final WeakReference<lc> EW;

        public NP(lc lcVar) {
            this.EW = new WeakReference<>(lcVar);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.Wd.EW
        public void EW() {
        }

        @Override // com.bytedance.sdk.openadsdk.utils.Wd.EW
        public void EW(com.bytedance.sdk.openadsdk.PS.EW.NP np) {
            lc lcVar;
            if (!np.Zd() || (lcVar = this.EW.get()) == null) {
                return;
            }
            lcVar.EW(np);
            if (np.NP() != null) {
                lcVar.EW(np.EW());
            }
        }
    }

    public lc(Activity activity, UtC utC, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.EW ew, int i, boolean z, com.bytedance.sdk.openadsdk.component.dZO.EW ew2) {
        this.EW = activity;
        this.NP = utC;
        this.Zd = frameLayout;
        this.oIF = i;
        this.lc = z;
        this.oA = ew;
        this.bTk = utC.KO();
        this.YB = ew2;
    }

    private void AJB() {
        String oIF;
        Jjt jjt = this.NP.FEW().get(0);
        if (TextUtils.isEmpty(jjt.oIF())) {
            oIF = com.bytedance.sdk.component.utils.oA.EW(jjt.EW());
        } else {
            oIF = jjt.oIF();
        }
        Wd.EW(new com.bytedance.sdk.openadsdk.PS.EW(jjt.EW(), jjt.oIF()), jjt.NP(), jjt.lc(), new NP(this), com.bytedance.sdk.openadsdk.component.oIF.EW.NP(oIF).getParent(), 25);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void dZO() {
        /*
            r9 = this;
            com.bytedance.sdk.openadsdk.component.seu.dZO r0 = r9.Ps
            r0.EW()
            com.bytedance.sdk.openadsdk.core.oA.dZO r0 = r9.Jjt
            com.bytedance.sdk.openadsdk.core.model.UtC r1 = r9.NP
            java.lang.String r1 = r1.sq()
            r0.setText(r1)
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r9.NP
            boolean r0 = r0.nt()
            if (r0 == 0) goto L1c
            r9.seu()
            return
        L1c:
            boolean r0 = r9.lc
            r1 = 8
            r2 = 0
            if (r0 == 0) goto L4b
            r9.NP(r2)
            r9.EW(r1)
            android.widget.FrameLayout r0 = r9.dZO
            boolean r0 = r9.EW(r0)
            if (r0 == 0) goto L37
            com.bytedance.sdk.openadsdk.component.EW r0 = r9.oA
            r0.lc()
            goto L3c
        L37:
            com.bytedance.sdk.openadsdk.component.EW r0 = r9.oA
            r0.Zd()
        L3c:
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r9.NP
            com.bytedance.sdk.openadsdk.component.lc$EW r3 = new com.bytedance.sdk.openadsdk.component.lc$EW
            android.app.Activity r4 = r9.EW
            r3.<init>(r4)
            r4 = 25
            com.bytedance.sdk.openadsdk.component.bTk.EW(r0, r3, r4)
            goto L59
        L4b:
            r9.NP(r1)
            r9.EW(r2)
            r9.AJB()
            com.bytedance.sdk.openadsdk.component.EW r0 = r9.oA
            r0.lc()
        L59:
            com.bytedance.sdk.openadsdk.core.oA.dZO r0 = r9.fH
            r3 = 1
            if (r0 == 0) goto L8f
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r9.NP
            java.lang.String r0 = r0.pi()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L77
            com.bytedance.sdk.openadsdk.core.oA.dZO r0 = r9.fH
            com.bytedance.sdk.openadsdk.core.model.UtC r4 = r9.NP
            java.lang.String r4 = r4.pi()
            r0.setText(r4)
        L75:
            r0 = 1
            goto L90
        L77:
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r9.NP
            com.bytedance.sdk.openadsdk.core.model.lc r0 = r0.XN()
            if (r0 == 0) goto L8f
            com.bytedance.sdk.openadsdk.core.oA.dZO r0 = r9.fH
            com.bytedance.sdk.openadsdk.core.model.UtC r4 = r9.NP
            com.bytedance.sdk.openadsdk.core.model.lc r4 = r4.XN()
            java.lang.String r4 = r4.NP()
            r0.setText(r4)
            goto L75
        L8f:
            r0 = 0
        L90:
            com.bytedance.sdk.openadsdk.core.oA.Zd r4 = r9.rkJ
            if (r4 == 0) goto La5
            com.bytedance.sdk.openadsdk.PS.lc r4 = com.bytedance.sdk.openadsdk.PS.lc.EW()
            com.bytedance.sdk.openadsdk.core.model.UtC r5 = r9.NP
            com.bytedance.sdk.openadsdk.core.model.Jjt r5 = r5.vx()
            com.bytedance.sdk.openadsdk.core.oA.Zd r6 = r9.rkJ
            com.bytedance.sdk.openadsdk.core.model.UtC r7 = r9.NP
            r4.EW(r5, r6, r7)
        La5:
            com.bytedance.sdk.openadsdk.core.widget.Mw r4 = r9.XiW
            if (r4 == 0) goto Lcc
            r5 = 0
            com.bytedance.sdk.openadsdk.core.model.UtC r6 = r9.NP
            com.bytedance.sdk.openadsdk.utils.jio.EW(r5, r4, r6)
            com.bytedance.sdk.openadsdk.core.model.UtC r4 = r9.NP
            com.bytedance.sdk.openadsdk.core.model.lc r4 = r4.XN()
            if (r4 == 0) goto Lc7
            com.bytedance.sdk.openadsdk.core.model.UtC r4 = r9.NP
            com.bytedance.sdk.openadsdk.core.model.lc r4 = r4.XN()
            double r4 = r4.Zd()
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto Lcd
        Lc7:
            com.bytedance.sdk.openadsdk.core.widget.Mw r3 = r9.XiW
            r3.setVisibility(r1)
        Lcc:
            r3 = r0
        Lcd:
            android.view.View r0 = r9.PVN
            if (r0 == 0) goto Ld7
            if (r3 == 0) goto Ld4
            r1 = 0
        Ld4:
            r0.setVisibility(r1)
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.lc.dZO():void");
    }

    private void seu() {
        if (this.UtC != null) {
            if (this.NP.XN() != null && !TextUtils.isEmpty(this.NP.XN().NP())) {
                this.UtC.setText(this.NP.XN().NP());
            } else if (!TextUtils.isEmpty(this.NP.pi())) {
                this.UtC.setText(this.NP.pi());
            } else {
                this.UtC.setVisibility(8);
            }
        }
        if (this.du != null) {
            if (!TextUtils.isEmpty(this.NP.OfG())) {
                this.du.setText(this.NP.OfG());
            } else {
                this.du.setVisibility(8);
            }
        }
        if (this.PS != null && this.NP.vx() != null && !TextUtils.isEmpty(this.NP.vx().EW())) {
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.NP.vx().EW(), this.NP.vx().NP(), this.NP.vx().lc(), this.PS, this.NP);
        }
        this.oA.lc();
    }

    public JSONObject EW(JSONObject jSONObject) {
        return null;
    }

    public void NP() {
        if (!this.NP.TgP()) {
            dZO();
        } else {
            this.oA.lc();
        }
    }

    public int Zd() {
        return -1;
    }

    public void bTk() {
        this.seu.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.lc.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.EW ew = lc.this.oA;
                if (ew != null) {
                    ew.NP(view);
                }
            }
        });
        this.AJB.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.lc.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.EW ew = lc.this.oA;
                if (ew != null) {
                    ew.EW(view);
                }
            }
        });
    }

    public void lc() {
        com.bytedance.sdk.openadsdk.component.dZO.lc lcVar = this.rHn;
        if (lcVar != null) {
            lcVar.YB();
        }
    }

    public void oA() {
    }

    public com.bytedance.sdk.openadsdk.component.dZO.lc oIF() {
        return this.rHn;
    }

    public void EW(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.component.seu.lc zd = new com.bytedance.sdk.openadsdk.component.seu.Zd(this.EW);
        int dms = this.NP.dms();
        if (dms == 5) {
            zd = new com.bytedance.sdk.openadsdk.component.seu.bTk(this.EW);
        } else if (dms == 4) {
            zd = new com.bytedance.sdk.openadsdk.component.seu.oA(this.EW, this.NP);
        }
        this.ypP = zd;
        viewGroup.addView(zd);
        this.Mw = zd.getBackImage();
        this.dZO = zd.getVideoContainer();
        this.dms = zd.getImageView();
        this.Jjt = zd.getClickButton();
        this.Wd = zd.getAdLogo();
        this.fH = zd.getAdTitleTextView();
        this.rkJ = zd.getAdIconView();
        this.XiW = zd.getScoreBar();
        this.PVN = zd.getOverlayLayout();
        if (this.NP.nt()) {
            this.PS = zd.getIconOnlyView();
            this.UtC = zd.getTitle();
            this.du = zd.getContent();
        }
        if (zd.getDspAdChoice() != null) {
            zd.getDspAdChoice().EW(14, this.NP);
        }
        if (!this.NP.TgP()) {
            this.Ps.EW(zd, this.NP, this.phC, this.fg, this.lc);
        }
        this.seu = zd.getTopDisLike();
        this.AJB = zd.getTopSkip();
        if (zd instanceof com.bytedance.sdk.openadsdk.component.seu.oA) {
            ((com.bytedance.sdk.openadsdk.component.seu.oA) zd).setRenderListener(new oA.EW() { // from class: com.bytedance.sdk.openadsdk.component.lc.1
                @Override // com.bytedance.sdk.openadsdk.component.seu.oA.EW
                public void EW(View view, int i) {
                    lc.this.oA.oA();
                }
            });
        }
    }

    private void NP(int i) {
        jio.EW((View) this.dZO, i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void EW() {
        this.Wd.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.lc.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    lc lcVar = lc.this;
                    TTWebsiteActivity.EW(lcVar.EW, lcVar.NP, "open_ad");
                } catch (Throwable th) {
                    ypP.EW("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        bTk();
        if (this.NP.TgP()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.EW.EW EW2 = com.bytedance.sdk.openadsdk.component.EW.NP.EW(this.NP, this.EW, this.YB);
        EW2.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.component.lc.3
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view, int i) {
                lc.this.oA.oA();
            }
        });
        EW2.EW(this.rHn);
        if (this.NP.ypP() == 1) {
            this.ypP.setOnClickListener(EW2);
            this.ypP.setOnTouchListener(EW2);
        }
        this.Jjt.setOnClickListener(EW2);
        this.Jjt.setOnTouchListener(EW2);
    }

    public boolean EW(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.dZO.lc lcVar = new com.bytedance.sdk.openadsdk.component.dZO.lc(this.EW);
        this.rHn = lcVar;
        return lcVar.EW(frameLayout, this.oA, this.NP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                this.Mw.setImageDrawable(new BitmapDrawable(com.bytedance.sdk.openadsdk.core.PS.EW().getResources(), bitmap));
            } catch (Throwable unused) {
                ypP.EW("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
            }
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.PS.EW.NP np) {
        if (np.NP() != null) {
            this.dms.setImageBitmap(np.NP());
        } else if (this.NP.FEW() == null || this.NP.FEW().get(0) == null) {
        } else {
            Drawable EW2 = Wd.EW(np.lc(), this.NP.FEW().get(0).NP());
            this.dms.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.dms.setImageDrawable(EW2);
        }
    }

    public void EW(int i) {
        jio.EW((View) this.dms, i);
    }

    public void EW(float f, float f2) {
        this.phC = f;
        this.fg = f2;
    }

    public void EW(int i, int i2, boolean z) {
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = this.AJB;
        if (zd == null) {
            return;
        }
        int i3 = z ? 0 : 8;
        if (zd.getVisibility() != i3) {
            this.AJB.setVisibility(i3);
        }
    }
}
