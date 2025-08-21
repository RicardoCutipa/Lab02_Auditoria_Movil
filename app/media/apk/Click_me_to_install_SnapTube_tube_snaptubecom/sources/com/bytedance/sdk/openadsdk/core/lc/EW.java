package com.bytedance.sdk.openadsdk.core.lc;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.k;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Wd.NP.bTk;
import com.bytedance.sdk.openadsdk.core.model.Jjt;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.Wd;
import com.bytedance.sdk.openadsdk.core.seu.PS;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.core.widget.Mw;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.dms;
import com.bytedance.sdk.openadsdk.core.widget.ypP;
import com.bytedance.sdk.openadsdk.utils.dZO;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.List;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.core.seu.EW {
    public static PS[] EW = {new PS(1, 6.4f, 320, 50), new PS(4, 1.2f, 300, k.e.DEFAULT_SWIPE_ANIMATION_DURATION)};
    private String Jjt;
    private PAGBannerAdWrapperListener Mw;
    private du Wd;
    private C0160EW dms;

    public EW(@NonNull Context context) {
        super(context);
        this.NP = context;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.Mw = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.Jjt = str;
    }

    private void NP() {
        PS EW2 = EW(this.Wd.getExpectExpressWidth(), this.Wd.getExpectExpressHeight());
        if (this.Wd.getExpectExpressWidth() > 0 && this.Wd.getExpectExpressHeight() > 0) {
            this.oIF = jio.lc(this.NP, this.Wd.getExpectExpressWidth());
            this.dZO = jio.lc(this.NP, this.Wd.getExpectExpressHeight());
        } else {
            int lc = jio.lc(this.NP);
            this.oIF = lc;
            this.dZO = Float.valueOf(lc / EW2.NP).intValue();
        }
        int i = this.oIF;
        if (i > 0 && i > jio.lc(this.NP)) {
            float lc2 = jio.lc(this.NP) / this.oIF;
            this.oIF = jio.lc(this.NP);
            this.dZO = Float.valueOf(this.dZO * lc2).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.oIF, this.dZO);
        }
        layoutParams.width = this.oIF;
        layoutParams.height = this.dZO;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        UtC utC = this.lc;
        if (utC != null) {
            int Gx = utC.Gx();
            if (Gx != 1010 && Gx != 1011 && Gx != 1012) {
                EW(EW2);
            } else {
                Zd();
            }
        }
    }

    private void Zd() {
        C0160EW bTk = bTk();
        this.dms = bTk;
        View view = bTk.bTk;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.EW.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.EW(((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).NP, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).lc, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).bTk);
                }
            });
        }
        dms dmsVar = this.dms.EW;
        if (dmsVar != null) {
            List<Jjt> FEW = this.lc.FEW();
            if (FEW != null && !FEW.isEmpty()) {
                com.bytedance.sdk.openadsdk.PS.lc.EW().EW(FEW.get(0), dmsVar, this.lc);
            }
            EW((View) dmsVar, true);
            dmsVar.setTag(520093762, Boolean.TRUE);
        }
    }

    private C0160EW bTk() {
        int lc = jio.lc(this.NP, 8.0f);
        dms dmsVar = new dms(this.NP);
        dmsVar.setId(520093736);
        dmsVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(dmsVar, layoutParams);
        View pAGLogoView = new PAGLogoView(this.NP);
        pAGLogoView.setId(520093739);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(lc, lc, 0, 0);
        layoutParams2.gravity = 8388659;
        pAGLogoView.setLayoutParams(layoutParams2);
        addView(pAGLogoView);
        return new C0160EW(pAGLogoView, dmsVar);
    }

    private C0160EW dZO() {
        int lc = jio.lc(this.NP, 8.0f);
        int lc2 = jio.lc(this.NP, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.NP);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(lc, lc, lc, lc2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.NP);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        com.bytedance.sdk.openadsdk.core.widget.PS ps = new com.bytedance.sdk.openadsdk.core.widget.PS(this.NP);
        ps.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(jio.lc(this.NP, 52.0f), jio.lc(this.NP, 52.0f));
        ps.setScaleType(ImageView.ScaleType.FIT_XY);
        ps.setLayoutParams(layoutParams3);
        linearLayout.addView(ps);
        LinearLayout linearLayout2 = new LinearLayout(this.NP);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = lc;
        layoutParams4.rightMargin = lc;
        layoutParams4.setMarginStart(lc);
        layoutParams4.setMarginEnd(lc);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.NP);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        Mw mw = new Mw(this.NP);
        mw.setId(520093735);
        linearLayout2.addView(mw, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.NP);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(jio.lc(this.NP, 76.0f), jio.lc(this.NP, 36.0f));
        textView2.setBackground(dZO.EW(this.NP, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(com.bytedance.sdk.component.utils.du.EW(this.NP, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams6);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.NP);
        frameLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams7.addRule(2, linearLayout.getId());
        layoutParams7.bottomMargin = lc2;
        frameLayout.setLayoutParams(layoutParams7);
        relativeLayout.addView(frameLayout);
        dms dmsVar = new dms(this.NP);
        dmsVar.setId(520093736);
        dmsVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams8.gravity = 17;
        frameLayout.addView(dmsVar, layoutParams8);
        View pAGLogoView = new PAGLogoView(this.NP);
        pAGLogoView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(10);
        layoutParams9.addRule(9);
        layoutParams9.setMargins(lc, lc, 0, 0);
        pAGLogoView.setLayoutParams(layoutParams9);
        relativeLayout.addView(pAGLogoView);
        return new C0160EW(ps, pAGLogoView, textView2, textView, dmsVar, mw, frameLayout);
    }

    private void lc() {
        float lc = (this.dZO * 1.0f) / jio.lc(this.NP, 50.0f);
        int i = this.oIF;
        if ((this.dZO * 1.0f) / i > 0.21875f) {
            lc = (i * 1.0f) / jio.lc(this.NP, 320.0f);
        }
        C0160EW oIF = oIF();
        this.dms = oIF;
        ImageView imageView = oIF.lc;
        TextView textView = oIF.NP;
        Mw mw = oIF.Zd;
        TextView textView2 = oIF.oIF;
        textView.setTextSize(2, jio.NP(this.NP, textView.getTextSize()) * lc);
        textView2.setTextSize(2, jio.NP(this.NP, textView2.getTextSize()) * lc);
        View view = this.dms.bTk;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.EW.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.EW(((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).NP, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).lc, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).bTk);
                }
            });
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (jio.lc(this.NP, 38.0f) * lc);
            layoutParams.height = (int) (jio.lc(this.NP, 38.0f) * lc);
        }
        if (this.lc.vx() != null && !TextUtils.isEmpty(this.lc.vx().EW())) {
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.lc.vx().EW(), this.lc.vx().NP(), this.lc.vx().lc(), imageView, this.lc);
        }
        textView.setText(this.lc.OfG());
        if (!TextUtils.isEmpty(this.lc.sq())) {
            textView2.setText(this.lc.sq());
        } else {
            textView2.setVisibility(8);
        }
        jio.EW((TextView) null, mw, this.lc);
        EW((View) imageView, true);
        imageView.setTag(520093762, Boolean.TRUE);
        EW((View) this, true);
        EW((View) textView2, true);
    }

    private void oA() {
        TextView textView;
        UtC utC = this.lc;
        if (utC != null) {
            int Gx = utC.Gx();
            float lc = (this.dZO * 1.0f) / jio.lc(this.NP, 250.0f);
            if (this.lc.kso() == null) {
                C0160EW dZO = dZO();
                this.dms = dZO;
                dms dmsVar = dZO.EW;
                ImageView imageView = dZO.lc;
                TextView textView2 = dZO.NP;
                TextView textView3 = dZO.oIF;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) (jio.lc(this.NP, 45.0f) * lc);
                    layoutParams.height = (int) (jio.lc(this.NP, 45.0f) * lc);
                }
                textView2.setTextSize(2, jio.NP(this.NP, textView2.getTextSize()) * lc);
                textView3.setTextSize(2, jio.NP(this.NP, textView3.getTextSize()) * lc);
                View view = this.dms.bTk;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.EW.3
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            TTWebsiteActivity.EW(((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).NP, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).lc, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).bTk);
                        }
                    });
                }
                if (Gx == 33) {
                    dmsVar.setRatio(1.0f);
                } else {
                    dmsVar.setRatio(1.91f);
                }
                List<Jjt> FEW = this.lc.FEW();
                if (FEW != null && !FEW.isEmpty()) {
                    com.bytedance.sdk.openadsdk.PS.lc.EW().EW(FEW.get(0), dmsVar, this.lc);
                    com.bytedance.sdk.openadsdk.PS.lc.EW().EW(FEW.get(0).EW(), this.dms.oA);
                }
                if (this.lc.vx() == null || TextUtils.isEmpty(this.lc.vx().EW())) {
                    textView = textView2;
                } else {
                    textView = textView2;
                    com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.lc.vx().EW(), this.lc.vx().NP(), this.lc.vx().lc(), imageView, this.lc);
                }
                textView.setText(this.lc.OfG());
                if (!TextUtils.isEmpty(this.lc.sq())) {
                    textView3.setText(this.lc.sq());
                } else {
                    textView3.setVisibility(8);
                }
                jio.EW((TextView) null, this.dms.Zd, this.lc);
                EW((View) dmsVar, true);
                dmsVar.setTag(520093762, Boolean.TRUE);
                EW((View) this, true);
                EW((View) textView3, true);
                return;
            }
            C0160EW seu = seu();
            this.dms = seu;
            TextView textView4 = seu.NP;
            TextView textView5 = seu.oIF;
            ypP ypp = seu.dZO;
            textView4.setTextSize(2, jio.NP(this.NP, textView4.getTextSize()) * lc);
            textView5.setTextSize(2, jio.NP(this.NP, textView5.getTextSize()) * lc);
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.lc.kso().a(), this.dms.oA);
            View view2 = this.dms.bTk;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.EW.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        TTWebsiteActivity.EW(((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).NP, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).lc, ((com.bytedance.sdk.openadsdk.core.seu.EW) EW.this).bTk);
                    }
                });
            }
            if (Gx == 15) {
                ypp.setRatio(0.5625f);
            } else if (Gx == 5) {
                ypp.setRatio(1.7777778f);
            } else {
                ypp.setRatio(1.0f);
            }
            ypp.removeAllViews();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            com.bytedance.sdk.openadsdk.core.Wd.NP.bTk videoView = getVideoView();
            if (videoView != null) {
                du duVar = this.Wd;
                if (duVar instanceof com.bytedance.sdk.openadsdk.core.seu.UtC) {
                    videoView.setVideoAdInteractionListener((com.bytedance.sdk.openadsdk.core.seu.UtC) duVar);
                }
                ypp.addView(videoView, layoutParams2);
                videoView.setAdCreativeClickListener(new bTk.EW() { // from class: com.bytedance.sdk.openadsdk.core.lc.EW.5
                    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.EW
                    public void EW(View view3, int i) {
                        if (EW.this.Mw != null) {
                            EW.this.Mw.onAdClicked();
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.core.seu.dZO clickCreativeListener = this.Wd.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.EW(videoView.getNativeVideoController());
                }
            }
            if (this.lc.vx() != null && !TextUtils.isEmpty(this.lc.vx().EW())) {
                com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.lc.vx().EW(), this.lc.vx().NP(), this.lc.vx().lc(), this.dms.lc, this.lc);
            }
            textView4.setText(this.lc.OfG());
            jio.EW((TextView) null, this.dms.Zd, this.lc);
            if (!TextUtils.isEmpty(this.lc.sq())) {
                textView5.setText(this.lc.sq());
            } else {
                textView5.setVisibility(8);
            }
            EW((View) videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, Boolean.TRUE);
            }
            EW((View) this, true);
            EW((View) textView5, true);
            EW(ypp);
        }
    }

    private C0160EW oIF() {
        int lc = jio.lc(this.NP, 38.0f);
        int lc2 = (int) (jio.lc(this.NP, 25.0f) / 5.0d);
        int lc3 = jio.lc(this.NP, 10.0f);
        int lc4 = jio.lc(this.NP, 2.0f);
        int lc5 = jio.lc(this.NP, 6.0f);
        int lc6 = jio.lc(this.NP, 8.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.NP);
        addView(relativeLayout, -1, -1);
        com.bytedance.sdk.openadsdk.core.widget.PS ps = new com.bytedance.sdk.openadsdk.core.widget.PS(this.NP);
        ps.setId(520093738);
        TextView textView = new TextView(this.NP);
        textView.setId(520093730);
        Mw mw = new Mw(this.NP);
        mw.setId(520093735);
        View pAGLogoView = new PAGLogoView(this.NP);
        pAGLogoView.setId(520093739);
        TextView textView2 = new TextView(this.NP);
        textView2.setId(520093703);
        C0160EW c0160ew = new C0160EW(ps, textView, mw, pAGLogoView, textView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(lc, lc);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.setMarginStart(lc5);
        layoutParams.setMargins(lc5, 0, 0, 0);
        ps.setLayoutParams(layoutParams);
        ps.setBackgroundColor(-1);
        ps.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(ps);
        LinearLayout linearLayout = new LinearLayout(this.NP);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, textView2.getId());
        layoutParams2.addRule(17, ps.getId());
        layoutParams2.setMarginStart(lc6);
        layoutParams2.setMarginEnd(lc6);
        layoutParams2.addRule(0, textView2.getId());
        layoutParams2.addRule(1, ps.getId());
        layoutParams2.setMargins(lc6, 0, lc6, 0);
        relativeLayout.addView(linearLayout, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        textView.setTextDirection(5);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = lc4;
        mw.setLayoutParams(layoutParams4);
        linearLayout.addView(mw);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        pAGLogoView.setLayoutParams(layoutParams5);
        relativeLayout.addView(pAGLogoView);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(lc5);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = lc5;
        textView2.setBackground(dZO.EW(this.NP, 12));
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        textView2.setPadding(lc3, lc2, lc3, lc2);
        textView2.setText(com.bytedance.sdk.component.utils.du.EW(this.NP, "tt_video_download_apk"));
        textView2.setTextColor(Color.parseColor("#f0f0f0"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView2);
        return c0160ew;
    }

    private C0160EW seu() {
        int lc = jio.lc(this.NP, 8.0f);
        int lc2 = jio.lc(this.NP, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.NP);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(lc, lc, lc, lc2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.NP);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        com.bytedance.sdk.openadsdk.core.widget.PS ps = new com.bytedance.sdk.openadsdk.core.widget.PS(this.NP);
        ps.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(jio.lc(this.NP, 52.0f), jio.lc(this.NP, 52.0f));
        ps.setScaleType(ImageView.ScaleType.FIT_XY);
        ps.setLayoutParams(layoutParams3);
        linearLayout.addView(ps);
        LinearLayout linearLayout2 = new LinearLayout(this.NP);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = lc;
        layoutParams4.rightMargin = lc;
        layoutParams4.setMarginStart(lc);
        layoutParams4.setMarginEnd(lc);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.NP);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        Mw mw = new Mw(this.NP);
        mw.setId(520093735);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = jio.lc(this.NP, 4.0f);
        linearLayout2.addView(mw, layoutParams6);
        TextView textView2 = new TextView(this.NP);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(jio.lc(this.NP, 76.0f), jio.lc(this.NP, 36.0f));
        textView2.setBackground(dZO.EW(this.NP, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(com.bytedance.sdk.component.utils.du.EW(this.NP, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams7);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.NP);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, linearLayout.getId());
        layoutParams8.bottomMargin = lc2;
        frameLayout.setLayoutParams(layoutParams8);
        relativeLayout.addView(frameLayout);
        ypP ypp = new ypP(this.NP);
        ypp.setId(520093736);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams9.gravity = 17;
        ypp.setLayoutParams(layoutParams9);
        frameLayout.addView(ypp);
        View pAGLogoView = new PAGLogoView(this.NP);
        pAGLogoView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(10);
        layoutParams10.addRule(9);
        layoutParams10.setMargins(lc, lc, 0, 0);
        pAGLogoView.setLayoutParams(layoutParams10);
        relativeLayout.addView(pAGLogoView);
        return new C0160EW(ps, pAGLogoView, textView2, textView, ypp, mw, frameLayout);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.EW
    public void EW(View view, int i, Wd wd) {
        du duVar = this.Wd;
        if (duVar != null) {
            duVar.EW(view, i, wd);
        }
    }

    public void EW(UtC utC, du duVar, com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk btk) {
        setBackgroundColor(-1);
        this.lc = utC;
        this.Wd = duVar;
        this.bTk = "banner_ad";
        duVar.addView(this, new ViewGroup.LayoutParams(-2, -2));
        NP();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.lc.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0160EW {
        public dms EW;
        public TextView NP;
        Mw Zd;
        View bTk;
        private ypP dZO;
        ImageView lc;
        FrameLayout oA;
        TextView oIF;

        public C0160EW(ImageView imageView, TextView textView, Mw mw, View view, TextView textView2) {
            this.lc = imageView;
            this.NP = textView;
            this.Zd = mw;
            this.bTk = view;
            this.oIF = textView2;
        }

        public C0160EW(ImageView imageView, View view, TextView textView, TextView textView2, dms dmsVar, Mw mw, FrameLayout frameLayout) {
            this.lc = imageView;
            this.bTk = view;
            this.oIF = textView;
            this.NP = textView2;
            this.EW = dmsVar;
            this.Zd = mw;
            this.oA = frameLayout;
        }

        public C0160EW(ImageView imageView, View view, TextView textView, TextView textView2, ypP ypp, Mw mw, FrameLayout frameLayout) {
            this.lc = imageView;
            this.bTk = view;
            this.oIF = textView;
            this.NP = textView2;
            this.dZO = ypp;
            this.Zd = mw;
            this.oA = frameLayout;
        }

        public C0160EW(View view, dms dmsVar) {
            this.bTk = view;
            this.EW = dmsVar;
        }
    }

    private void EW(PS ps) {
        if (ps.EW == 1) {
            lc();
        } else {
            oA();
        }
    }

    public static PS EW(int i, int i2) {
        try {
            return ((double) i2) >= Math.floor((((double) i) * 450.0d) / 600.0d) ? EW[1] : EW[0];
        } catch (Throwable unused) {
            return EW[0];
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.EW
    public void EW() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.oA;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.lc.lc lcVar = this.Zd;
        if (lcVar != null) {
            lcVar.EW();
        } else {
            TTDelegateActivity.EW(this.lc, this.Jjt);
        }
    }
}
