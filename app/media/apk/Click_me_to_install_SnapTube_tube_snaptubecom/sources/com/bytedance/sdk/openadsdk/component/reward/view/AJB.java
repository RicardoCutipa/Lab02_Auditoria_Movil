package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AJB {
    ImageView AJB;
    public Mw Jjt;
    com.bytedance.sdk.openadsdk.core.oA.bTk Mw;
    final Activity NP;
    private lc Ps;
    private final boolean UtC;
    RelativeLayout YB;
    final UtC Zd;
    FrameLayout bTk;
    View dZO;
    private final String du;
    private int fg;
    protected final com.bytedance.sdk.openadsdk.component.reward.EW.EW lc;
    ImageView oA;
    View oIF;
    private boolean phC;
    PAGLogoView seu;
    com.bytedance.sdk.openadsdk.component.reward.EW.Mw ypP;
    int EW = 3;
    protected int dms = 0;
    protected final AtomicBoolean Wd = new AtomicBoolean(false);
    Runnable PS = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.AJB.2
        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView;
            try {
                UtC utC = AJB.this.Zd;
                if ((utC == null || !utC.PKB()) && (imageView = AJB.this.oA) != null) {
                    int[] iArr = new int[2];
                    imageView.getLocationOnScreen(iArr);
                    AJB.this.lc.WDI.EW(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };

    public AJB(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.lc = ew;
        this.NP = ew.uZU;
        this.Zd = ew.NP;
        this.du = ew.oA;
        this.UtC = ew.Zd;
    }

    private void UtC() {
        RelativeLayout relativeLayout;
        lc lcVar = (lc) this.lc.vWG.findViewById(dms.ypP);
        this.Ps = lcVar;
        lcVar.EW(this.lc);
        this.seu = (PAGLogoView) this.lc.vWG.findViewById(520093757);
        this.AJB = (ImageView) this.lc.vWG.findViewById(dms.bv);
        this.oA = (ImageView) this.lc.vWG.findViewById(520093708);
        this.bTk = (FrameLayout) this.lc.vWG.findViewById(dms.YB);
        this.oIF = this.lc.vWG.findViewById(dms.PS);
        this.dZO = this.lc.vWG.findViewById(dms.VS);
        this.YB = (RelativeLayout) this.lc.vWG.findViewById(dms.PKB);
        com.bytedance.sdk.openadsdk.component.reward.EW.Mw mw = this.ypP;
        if (mw != null && mw.Zd() != null && (relativeLayout = this.YB) != null) {
            relativeLayout.addView(this.ypP.Zd(), new LinearLayout.LayoutParams(-1, -1));
            this.ypP.NP();
        }
    }

    public View AJB() {
        return this.oA;
    }

    public boolean EW() {
        return true;
    }

    public void Jjt() {
        Mw mw = this.Jjt;
        if (mw != null) {
            mw.bTk();
        }
    }

    public void Mw() {
        Mw mw = this.Jjt;
        if (mw != null) {
            mw.oIF();
        }
    }

    public void NP() {
        if (this.phC) {
            return;
        }
        this.phC = true;
        this.fg = this.lc.eZ;
        if (EW()) {
            com.bytedance.sdk.openadsdk.component.reward.EW.Mw mw = new com.bytedance.sdk.openadsdk.component.reward.EW.Mw(this.lc);
            this.ypP = mw;
            mw.EW();
        }
        UtC();
        Activity activity = this.NP;
        UtC utC = this.Zd;
        String str = this.du;
        FrameLayout frameLayout = this.bTk;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
        Mw mw2 = new Mw(activity, utC, str, frameLayout, ew.qcH, ew.vWG);
        this.Jjt = mw2;
        mw2.EW();
    }

    public void PS() {
        com.bytedance.sdk.openadsdk.core.NP.oA oA = this.lc.MsH.oA();
        View view = this.Ps;
        if (view == null) {
            view = this.lc.vWG;
        }
        oA.onClick(view);
    }

    public void Wd() {
        Mw mw = this.Jjt;
        if (mw != null) {
            mw.oA();
        }
        ImageView imageView = this.oA;
        if (imageView != null) {
            imageView.removeCallbacks(this.PS);
        }
    }

    public View YB() {
        return this.Ps;
    }

    public void Zd() {
        jio.EW((View) this.bTk, 8);
        jio.EW(this.oIF, 8);
        jio.EW(this.dZO, 8);
        NP(8);
        jio.EW((View) this.oA, 8);
        jio.EW((View) this.seu, 8);
        jio.EW((View) this.YB, 8);
        jio.EW((View) this.AJB, 8);
    }

    public FrameLayout bTk() {
        return this.bTk;
    }

    public void dZO() {
        lc lcVar = this.Ps;
        if (lcVar == null) {
            return;
        }
        lcVar.EW();
    }

    public void dms() {
        try {
            Activity activity = this.lc.uZU;
            Animation loadAnimation = AnimationUtils.loadAnimation(activity, du.seu(activity, "tt_fade_out"));
            if (loadAnimation != null) {
                loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.AJB.3
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        AJB.this.lc.Uo.ypP();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                this.lc.Uo.EW(loadAnimation);
                return;
            }
            this.lc.Uo.ypP();
        } catch (Throwable unused) {
            this.lc.Uo.ypP();
        }
    }

    public void lc() {
        this.bTk.removeAllViews();
    }

    public void oA() {
        int MP = this.Zd.MP();
        this.EW = MP;
        if (MP == -200) {
            this.EW = PS.Zd().Jjt(String.valueOf(this.Zd.KO()));
        }
        if (this.EW != -1 || EW() || (this.lc.gJT instanceof com.bytedance.sdk.openadsdk.component.reward.NP.lc)) {
            return;
        }
        NP(0);
    }

    public void oIF() {
        if (this.AJB.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.AJB.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.AJB.setLayoutParams(marginLayoutParams);
        }
    }

    public boolean seu() {
        ImageView imageView = this.oA;
        if (imageView == null || imageView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public void ypP() {
        try {
            com.bytedance.sdk.openadsdk.component.reward.EW.Mw mw = this.ypP;
            if (mw != null) {
                mw.lc();
            }
            RelativeLayout relativeLayout = this.YB;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.YB;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    public void lc(int i) {
        jio.EW((View) this.seu, i);
    }

    public void EW(boolean z) {
        int i = 0;
        jio.EW((View) this.seu, rHn.lc(this.Zd) ? 8 : 0);
        jio.EW((View) this.AJB, (this.Zd.ZdT() && this.Zd.dZO()) ? 8 : 8);
        NP(z);
        if (this.UtC) {
            oA();
        }
    }

    public void oA(int i) {
        jio.EW((View) this.oA, i);
        if (i == 0 && !this.lc.AJB.get() && rHn.oIF(this.lc.NP)) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.lc;
            com.bytedance.sdk.openadsdk.Zd.lc.EW(ew.NP, ew.oA, "show_close_button", (JSONObject) null, System.currentTimeMillis() - this.lc.AVU);
        }
    }

    public void EW(int i) {
        if (this.Mw == null) {
            this.Mw = new com.bytedance.sdk.openadsdk.core.oA.bTk(this.lc.uZU);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.Mw.setLayoutParams(layoutParams);
            this.Mw.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.dZO.EW(this.lc.uZU, "tt_video_loading_progress_bar"));
            this.lc.Uo.bTk().addView(this.Mw);
        }
        this.Mw.setVisibility(i);
    }

    public void Zd(int i) {
        int i2 = this.EW;
        if (i2 == -1 || i != i2 || this.Wd.get()) {
            return;
        }
        NP(0);
        this.Wd.set(true);
        dZO();
    }

    public void NP(boolean z) {
        ImageView imageView;
        int EW;
        if (this.fg != 1 && (imageView = this.oA) != null && z) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (EW = EW("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (EW > marginLayoutParams.rightMargin) {
                    marginLayoutParams.rightMargin = EW;
                }
            }
        }
        if (this.lc.gJT instanceof com.bytedance.sdk.openadsdk.component.reward.NP.lc) {
            return;
        }
        NP(0);
    }

    public void EW(int i, int i2) {
        FrameLayout frameLayout;
        if (this.Zd.KW() == 1 && (frameLayout = this.bTk) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int lc = jio.lc((Context) this.NP);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.bTk.getLayoutParams();
            layoutParams.width = lc;
            int i3 = (lc * 9) / 16;
            layoutParams.height = i3;
            this.bTk.setLayoutParams(layoutParams);
            this.dms = (jio.Zd((Context) this.NP) - i3) / 2;
            ypP.EW("TTAD.RFullVideoLayout", "NonContentAreaHeight:" + this.dms);
        }
    }

    public void NP(int i) {
        UtC utC = this.Zd;
        if (utC != null && utC.ZdT() && com.bytedance.sdk.openadsdk.core.model.dms.EW(this.Zd)) {
            jio.EW((View) this.Ps, 8);
        } else {
            jio.EW((View) this.Ps, i);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.core.NP.lc lcVar, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        UtC utC;
        if (this.bTk != null && (utC = this.Zd) != null && utC.nY() != null) {
            if (this.Zd.nY().bTk && !Mw.NP(this.Zd)) {
                EW((View.OnClickListener) lcVar);
                EW(lcVar);
            } else {
                EW(onClickListener);
            }
        }
        UtC utC2 = this.Zd;
        if (utC2 != null && utC2.KW() == 1) {
            if (this.Zd.nY() != null && (view2 = this.oIF) != null) {
                jio.EW(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.oIF.getLayoutParams();
                layoutParams.height = this.dms;
                this.oIF.setLayoutParams(layoutParams);
                if (this.Zd.nY().NP) {
                    this.oIF.setOnClickListener(lcVar);
                    this.oIF.setOnTouchListener(onTouchListener);
                } else {
                    this.oIF.setOnClickListener(onClickListener);
                }
            }
            if (this.Zd.nY() != null && (view = this.dZO) != null) {
                jio.EW(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.dZO.getLayoutParams();
                layoutParams2.height = this.dms;
                this.dZO.setLayoutParams(layoutParams2);
                if (this.Zd.nY().Zd) {
                    this.dZO.setOnClickListener(lcVar);
                    this.dZO.setOnTouchListener(onTouchListener);
                } else {
                    this.dZO.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.seu;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.AJB.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    try {
                        AJB ajb = AJB.this;
                        TTWebsiteActivity.EW(ajb.NP, ajb.Zd, ajb.du);
                    } catch (Throwable th) {
                        ypP.EW("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.AJB;
        if (imageView != null) {
            imageView.setClickable(true);
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW((int) jio.EW(PS.EW(), 14.0f, true), this.AJB, this.lc.NP);
        }
    }

    private int EW(String str) {
        Resources resources = this.NP.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", "android"));
        }
        return 0;
    }

    public void EW(View.OnClickListener onClickListener) {
        jio.EW(this.bTk, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    private void EW(com.bytedance.sdk.openadsdk.core.NP.lc lcVar) {
        jio.EW((View) this.bTk, (View.OnTouchListener) lcVar, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void EW(float f) {
        jio.EW(this.oA, f);
    }

    public void EW(Animation animation) {
        RelativeLayout relativeLayout = this.YB;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }
}
