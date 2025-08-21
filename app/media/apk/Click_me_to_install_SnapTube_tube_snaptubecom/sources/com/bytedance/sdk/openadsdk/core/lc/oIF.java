package com.bytedance.sdk.openadsdk.core.lc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Wd.NP.bTk;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.Wd;
import com.bytedance.sdk.openadsdk.core.seu.PS;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ypP;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import o.ui9;
/* loaded from: classes.dex */
public class oIF extends com.bytedance.sdk.openadsdk.core.seu.EW implements ui9.c, ui9.d {
    public boolean EW;
    private com.bytedance.sdk.openadsdk.core.Wd.NP.bTk Jjt;
    private ImageView Mw;
    private String PS;
    private long UtC;
    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk Wd;
    private du dms;
    private PAGBannerAdWrapperListener du;

    /* loaded from: classes.dex */
    public static class EW {
        public FrameLayout EW;
        public ypP NP;
        public com.bytedance.sdk.openadsdk.core.oA.Zd Zd;
        public com.bytedance.sdk.openadsdk.core.oA.Zd bTk;
        public com.bytedance.sdk.openadsdk.core.oA.Zd lc;
        public PAGLogoView oA;

        private EW() {
        }
    }

    public oIF(@NonNull Context context) {
        super(context);
        this.EW = true;
        this.NP = context;
    }

    @Override // o.ui9.d
    public void d_() {
    }

    @Override // o.ui9.d
    public void g_() {
    }

    public long getVideoProgress() {
        return this.UtC;
    }

    @Override // o.ui9.d
    public void h_() {
    }

    @Override // o.ui9.d
    public void i_() {
        ImageView imageView = this.Mw;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.du = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.PS = str;
    }

    private EW NP(PS ps) {
        EW ew = new EW();
        ew.EW = new FrameLayout(this.NP);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        ew.EW.setLayoutParams(layoutParams);
        ew.NP = new ypP(this.NP);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        ew.NP.setLayoutParams(layoutParams2);
        ew.EW.addView(ew.NP);
        int lc = jio.lc(this.NP, 28.0f);
        int lc2 = jio.lc(this.NP, 12.0f);
        int lc3 = jio.lc(this.NP, 2.25f);
        int lc4 = jio.lc(this.NP, 5.0f);
        if (ps != null && ps.EW == 1) {
            lc = lc2;
        }
        if (ps == null || ps.EW != 1) {
            lc3 = lc4;
        }
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(getContext());
        ew.lc = zd;
        zd.setPadding(lc3, lc3, lc3, lc3);
        ew.lc.setBackground(com.bytedance.sdk.openadsdk.core.widget.Zd.EW());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(lc, lc);
        layoutParams3.setMargins(lc4, lc4, lc4, lc4);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd2 = ew.lc;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        zd2.setScaleType(scaleType);
        ew.lc.setImageDrawable(com.bytedance.sdk.component.utils.du.lc(getContext(), "tt_reward_full_mute"));
        ew.lc.setLayoutParams(layoutParams3);
        ew.EW.addView(ew.lc);
        if (ps != null && ps.EW == 1) {
            ew.Zd = com.bytedance.sdk.openadsdk.core.widget.oIF.EW(getContext());
        } else {
            ew.Zd = com.bytedance.sdk.openadsdk.core.widget.oIF.NP(getContext());
        }
        ew.Zd.setId(520093697);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388613;
        layoutParams4.setMargins(lc4, lc4, lc4, lc4);
        ew.Zd.setLayoutParams(layoutParams4);
        ew.EW.addView(ew.Zd);
        ew.oA = new PAGLogoView(this.NP);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 8388691;
        layoutParams5.setMargins(lc4, lc4, lc4, lc4);
        ew.oA.setLayoutParams(layoutParams5);
        ew.EW.addView(ew.oA);
        ew.bTk = new com.bytedance.sdk.openadsdk.core.oA.Zd(this.NP);
        int lc5 = jio.lc(this.NP, 11.0f);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(lc5, lc5);
        layoutParams6.gravity = 8388693;
        layoutParams6.rightMargin = lc4;
        layoutParams6.bottomMargin = lc4;
        ew.bTk.setVisibility(8);
        ew.bTk.setScaleType(scaleType);
        ew.bTk.setLayoutParams(layoutParams6);
        ew.EW.addView(ew.bTk);
        return ew;
    }

    private void oA() {
        PS EW2 = com.bytedance.sdk.openadsdk.core.lc.EW.EW(this.dms.getExpectExpressWidth(), this.dms.getExpectExpressHeight());
        if (this.dms.getExpectExpressWidth() > 0 && this.dms.getExpectExpressHeight() > 0) {
            this.oIF = jio.lc(this.NP, this.dms.getExpectExpressWidth());
            this.dZO = jio.lc(this.NP, this.dms.getExpectExpressHeight());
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
        EW(EW2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.seu.EW
    public void EW(View view, int i, Wd wd) {
        du duVar = this.dms;
        if (duVar != null) {
            duVar.EW(view, i, wd);
            com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Jjt;
            if (btk == null || !(btk.getNativeVideoController() instanceof com.bytedance.sdk.openadsdk.core.Wd.NP.lc)) {
                return;
            }
            ((com.bytedance.sdk.openadsdk.core.Wd.NP.lc) this.Jjt.getNativeVideoController()).xW();
        }
    }

    public void EW(UtC utC, du duVar, com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk btk) {
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.lc = utC;
        this.dms = duVar;
        this.Wd = btk;
        this.bTk = "banner_ad";
        duVar.addView(this, new ViewGroup.LayoutParams(-2, -2));
        oA();
    }

    private void EW(PS ps) {
        View view;
        UtC utC = this.lc;
        if (utC != null) {
            int Gx = utC.Gx();
            EW NP = NP(ps);
            if (NP == null || (view = NP.EW) == null) {
                return;
            }
            addView(view);
            com.bytedance.sdk.openadsdk.core.oA.Zd zd = NP.Zd;
            PAGLogoView pAGLogoView = NP.oA;
            com.bytedance.sdk.openadsdk.core.oA.Zd zd2 = NP.bTk;
            if (zd2 != null && this.lc.dZO()) {
                jio.EW((View) zd2, 0);
                com.bytedance.sdk.openadsdk.PS.lc.EW().EW((int) jio.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), 11.0f, true), zd2, this.lc);
            }
            this.Mw = NP.lc;
            com.bytedance.sdk.openadsdk.core.Wd.NP.bTk videoView = getVideoView();
            if (videoView instanceof com.bytedance.sdk.openadsdk.core.Wd.NP.bTk) {
                this.Jjt = videoView;
                videoView.setVideoAdLoadListener(this);
                this.Jjt.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(zd, FriendlyObstructionPurpose.CLOSE_AD));
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                arrayList.add(new Pair(zd2, friendlyObstructionPurpose));
                arrayList.add(new Pair(this.Mw, FriendlyObstructionPurpose.VIDEO_CONTROLS));
                this.Jjt.EW(arrayList);
                this.Jjt.setAdCreativeClickListener(new bTk.EW() { // from class: com.bytedance.sdk.openadsdk.core.lc.oIF.1
                    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.EW
                    public void EW(View view2, int i) {
                        if (oIF.this.du != null) {
                            oIF.this.du.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.oIF.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.EW(((com.bytedance.sdk.openadsdk.core.seu.EW) oIF.this).NP, ((com.bytedance.sdk.openadsdk.core.seu.EW) oIF.this).lc, ((com.bytedance.sdk.openadsdk.core.seu.EW) oIF.this).bTk);
                    }
                });
            }
            if (zd != null) {
                zd.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.oIF.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        oIF.this.EW();
                    }
                });
                du duVar = this.dms;
                if (duVar != null) {
                    if (duVar.getClickListener() != null) {
                        this.dms.getClickListener().NP(zd);
                    }
                    if (this.dms.getClickCreativeListener() != null) {
                        this.dms.getClickCreativeListener().NP(zd);
                    }
                }
            }
            ImageView imageView = this.Mw;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.oIF.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Drawable lc;
                        if (oIF.this.Jjt != null) {
                            boolean z = !oIF.this.Jjt.seu();
                            oIF oif = oIF.this;
                            if (z) {
                                lc = com.bytedance.sdk.component.utils.du.lc(oif.getContext(), "tt_reward_full_mute");
                            } else {
                                lc = com.bytedance.sdk.component.utils.du.lc(oif.getContext(), "tt_reward_full_unmute");
                            }
                            oIF.this.Jjt.setIsQuiet(z);
                            oIF.this.Mw.setImageDrawable(lc);
                            if (((com.bytedance.sdk.openadsdk.core.seu.EW) oIF.this).lc != null && ((com.bytedance.sdk.openadsdk.core.seu.EW) oIF.this).lc.Pfm() != null && ((com.bytedance.sdk.openadsdk.core.seu.EW) oIF.this).lc.Pfm().EW() != null) {
                                if (z) {
                                    ((com.bytedance.sdk.openadsdk.core.seu.EW) oIF.this).lc.Pfm().EW().dZO(oIF.this.UtC);
                                } else {
                                    ((com.bytedance.sdk.openadsdk.core.seu.EW) oIF.this).lc.Pfm().EW().seu(oIF.this.UtC);
                                }
                            }
                        }
                    }
                });
            }
            ypP ypp = NP.NP;
            UtC utC2 = this.lc;
            if (utC2 != null && utC2.Pfm() != null && ypp != null) {
                int ypP = this.lc.Pfm().ypP();
                float dms = this.lc.Pfm().dms();
                if (ypP > 0 && dms > 0.0f) {
                    ypp.setRatio(ypP / dms);
                } else if (Gx == 15) {
                    ypp.setRatio(0.5625f);
                } else if (Gx == 5) {
                    ypp.setRatio(1.7777778f);
                } else {
                    ypp.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && ypp != null) {
                ypp.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            EW((View) videoView, true);
            EW((View) this, true);
            EW(ypp);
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
            TTDelegateActivity.EW(this.lc, this.PS);
        }
    }

    @Override // o.ui9.c
    public void EW(int i, int i2) {
        ImageView imageView = this.Mw;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // o.ui9.d
    public void EW(long j, long j2) {
        this.UtC = j;
    }
}
