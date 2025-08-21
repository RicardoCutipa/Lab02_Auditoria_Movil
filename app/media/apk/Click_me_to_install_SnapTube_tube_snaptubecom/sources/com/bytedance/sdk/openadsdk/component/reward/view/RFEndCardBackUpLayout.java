package com.bytedance.sdk.openadsdk.component.reward.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.widget.Mw;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public class RFEndCardBackUpLayout extends com.bytedance.sdk.openadsdk.core.oA.lc {
    private static final String TAG = "TTAD.RFEndCardBackUpL";
    private com.bytedance.sdk.openadsdk.component.reward.EW.EW adContext;
    private PAGLogoView adLogo;
    private PS ivIcon;
    private boolean mInit;
    private Mw rbScore;
    private int shownAdCount;
    private com.bytedance.sdk.openadsdk.core.oA.dZO tvDesc;
    private com.bytedance.sdk.openadsdk.core.oA.dZO tvDownload;
    private TextView tvTitle;

    /* loaded from: classes.dex */
    public static final class EW extends Drawable {
        Path EW = new Path();
        private final Drawable NP;
        private final int lc;

        public EW(Context context) {
            this.NP = du.lc(context, "tt_ad_bg_header_gradient");
            this.lc = jio.lc(context, 8.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.clipPath(this.EW);
            canvas.drawColor(-1);
            this.NP.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int i, int i2, int i3, int i4) {
            super.setBounds(i, i2, i3, i4);
            float f = i3;
            this.NP.setBounds(i, i2, i3, (int) (((1.0f * f) / this.NP.getIntrinsicWidth()) * this.NP.getIntrinsicHeight()));
            this.EW.reset();
            Path path = this.EW;
            RectF rectF = new RectF(0.0f, 0.0f, f, i4);
            int i5 = this.lc;
            path.addRoundRect(rectF, i5, i5, Path.Direction.CCW);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        setVisibility(8);
        setId(dms.sZ);
    }

    private void bindDescData(com.bytedance.sdk.openadsdk.core.oA.dZO dzo, UtC utC) {
        if (dzo == null) {
            return;
        }
        String AVU = utC.AVU();
        if (!TextUtils.isEmpty(AVU)) {
            dzo.setText(AVU);
        }
    }

    private void bindIconData(com.bytedance.sdk.openadsdk.core.oA.Zd zd, UtC utC) {
        if (zd != null && utC.vx() != null && !TextUtils.isEmpty(utC.vx().EW())) {
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(utC.vx(), zd, utC);
        }
    }

    private void bindTitleData(TextView textView, UtC utC, String str) {
        if (textView != null) {
            if (utC.XN() != null && !TextUtils.isEmpty(utC.XN().NP())) {
                textView.setText(utC.XN().NP());
            } else {
                textView.setText(str);
            }
        }
    }

    private void initData(UtC utC, com.bytedance.sdk.openadsdk.core.oA.dZO dzo) {
        setDownloadButtonData(dzo, utC, -1);
        bindIconData(this.ivIcon, utC);
        PS ps = this.ivIcon;
        if (ps != null) {
            ps.setOnClickListener(this.adContext.MsH.oA());
        }
        Mw mw = this.rbScore;
        if (mw != null) {
            jio.EW((TextView) null, mw, utC);
            if (utC.XN() != null) {
                this.rbScore.setVisibility(0);
            }
            this.rbScore.setOnClickListener(this.adContext.MsH.oA());
        }
        if (this.tvTitle != null) {
            if (utC.XN() != null && !TextUtils.isEmpty(utC.XN().NP())) {
                this.tvTitle.setText(utC.XN().NP());
            } else if (!TextUtils.isEmpty(utC.pi())) {
                this.tvTitle.setText(utC.pi());
            } else {
                this.tvTitle.setVisibility(8);
            }
            this.tvTitle.setOnClickListener(this.adContext.MsH.oA());
        }
        if (this.tvDesc != null) {
            String OfG = utC.OfG();
            if (!TextUtils.isEmpty(OfG)) {
                this.tvDesc.setText(OfG);
            } else {
                this.tvDesc.setVisibility(8);
            }
            this.tvDesc.setOnClickListener(this.adContext.MsH.oA());
        }
        this.adLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.EW(RFEndCardBackUpLayout.this.adContext.uZU, RFEndCardBackUpLayout.this.adContext.NP, RFEndCardBackUpLayout.this.adContext.oA);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void initOneSlotMultipleAdsLayout() {
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#C2FFFFFF"));
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(jio.lc(context, 16.0f), 0, jio.lc(context, 16.0f), 0);
        layoutParams.gravity = 17;
        addView(oAVar, layoutParams);
        if (this.adContext.eZ == 2) {
            com.bytedance.sdk.openadsdk.core.oA.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
            oAVar2.setOrientation(0);
            oAVar.addView(oAVar2, new FrameLayout.LayoutParams(-1, -2));
            initOneSlotMultipleAdsLayoutLandscape(oAVar2, this.shownAdCount);
        } else if (this.shownAdCount == 2) {
            initOneSlotMultipleAdsLayoutForTwoAdVertical(oAVar);
        } else {
            initOneSlotMultipleAdsLayoutForThreeAdVertical(oAVar);
        }
        View pAGLogoView = new PAGLogoView(this.adContext.uZU);
        pAGLogoView.setId(520093757);
        oAVar.addView(pAGLogoView);
        pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.EW(RFEndCardBackUpLayout.this.adContext.uZU, RFEndCardBackUpLayout.this.adContext.NP, RFEndCardBackUpLayout.this.adContext.oA);
            }
        });
    }

    private void initOneSlotMultipleAdsLayoutForThreeAdVertical(com.bytedance.sdk.openadsdk.core.oA.oA oAVar) {
        UtC utC = this.adContext.NP;
        if (utC instanceof com.bytedance.sdk.openadsdk.core.model.du) {
            List<UtC> lc = ((com.bytedance.sdk.openadsdk.core.model.du) utC).Ax().lc();
            for (int i = 0; i < lc.size() && i < 3; i++) {
                initSingleCardInThreeCardStyle(oAVar, lc.get(i), i);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutForTwoAdVertical(com.bytedance.sdk.openadsdk.core.oA.oA oAVar) {
        UtC utC = this.adContext.NP;
        if (utC instanceof com.bytedance.sdk.openadsdk.core.model.du) {
            List<UtC> lc = ((com.bytedance.sdk.openadsdk.core.model.du) utC).Ax().lc();
            for (int i = 0; i < lc.size() && i < 2; i++) {
                initSingleCardInTwoCardStyle(oAVar, lc.get(i), i);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutLandscape(com.bytedance.sdk.openadsdk.core.oA.oA oAVar, int i) {
        UtC utC = this.adContext.NP;
        if (utC instanceof com.bytedance.sdk.openadsdk.core.model.du) {
            List<UtC> lc = ((com.bytedance.sdk.openadsdk.core.model.du) utC).Ax().lc();
            for (int i2 = 0; i2 < lc.size() && i2 < i && i2 < 3; i2++) {
                initSingleCardInTwoCardStyleLandscape(oAVar, lc.get(i2), i2, i);
            }
        }
    }

    private void initSingleCardInThreeCardStyle(com.bytedance.sdk.openadsdk.core.oA.oA oAVar, UtC utC, int i) {
        int i2;
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar2.setOrientation(1);
        oAVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        if (i > 0) {
            i2 = jio.lc(context, 12.0f);
        } else {
            i2 = 0;
        }
        layoutParams.setMargins(0, i2, 0, 0);
        oAVar2.setBackground(new EW(context));
        oAVar.addView(oAVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar3 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar3.setOrientation(0);
        oAVar3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = jio.lc(context, 20.0f);
        layoutParams2.leftMargin = jio.lc(context, 17.0f);
        layoutParams2.rightMargin = jio.lc(context, 30.0f);
        oAVar2.addView(oAVar3, layoutParams2);
        PS ps = new PS(context);
        oAVar3.addView(ps, new FrameLayout.LayoutParams(jio.lc(context, 70.0f), jio.lc(context, 63.0f)));
        bindIconData(ps, utC);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar4 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = jio.lc(context, 7.0f);
        oAVar3.addView(oAVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dzo.setEllipsize(truncateAt);
        dzo.setTextSize(18.0f);
        dzo.setTextColor(Color.parseColor("#161823"));
        dzo.setGravity(8388611);
        dzo.setTypeface(null, 1);
        oAVar4.addView(dzo, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(dzo, utC, utC.pi());
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo2 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo2.setSingleLine(true);
        dzo2.setEllipsize(truncateAt);
        dzo2.setTextSize(16.0f);
        dzo2.setTextColor(Color.parseColor("#80161823"));
        oAVar4.addView(dzo2, new FrameLayout.LayoutParams(-1, -2));
        bindDescData(dzo2, utC);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar5 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar5.setOrientation(0);
        oAVar5.setGravity(16);
        oAVar4.addView(oAVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo3 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo3.setTextSize(16.0f);
        dzo3.setTextColor(Color.parseColor("#80161823"));
        oAVar5.addView(dzo3, new ViewGroup.LayoutParams(-2, -2));
        Mw mw = new Mw(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = jio.lc(context, 8.0f);
        oAVar5.addView(mw, layoutParams4);
        jio.EW(dzo3, mw, utC, 18);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo4 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo4.setGravity(17);
        dzo4.setId(520093707);
        dzo4.setText(du.EW(context, "tt_video_download_apk"));
        dzo4.setTextColor(-1);
        dzo4.setTextSize(2, 16.0f);
        dzo4.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, jio.lc(context, 36.0f));
        layoutParams5.setMargins(jio.lc(context, 20.0f), jio.lc(context, 22.0f), jio.lc(context, 20.0f), jio.lc(context, 20.0f));
        oAVar2.addView(dzo4, layoutParams5);
        setDownloadButtonData(dzo4, utC, i);
    }

    private void initSingleCardInTwoCardStyle(com.bytedance.sdk.openadsdk.core.oA.oA oAVar, UtC utC, int i) {
        int i2;
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar2.setOrientation(1);
        oAVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        if (i > 0) {
            i2 = jio.lc(context, 12.0f);
        } else {
            i2 = 0;
        }
        layoutParams.setMargins(0, i2, 0, 0);
        oAVar2.setBackground(new EW(context));
        oAVar.addView(oAVar2, layoutParams);
        PS ps = new PS(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(jio.lc(context, 70.0f), jio.lc(context, 63.0f));
        layoutParams2.setMargins(0, jio.lc(context, 24.0f), 0, jio.lc(context, 12.0f));
        oAVar2.addView(ps, layoutParams2);
        bindIconData(ps, utC);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dzo.setEllipsize(truncateAt);
        dzo.setTextSize(18.0f);
        dzo.setTextColor(Color.parseColor("#161823"));
        dzo.setGravity(17);
        dzo.setTypeface(null, 1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(jio.lc(context, 56.0f), 0, jio.lc(context, 56.0f), 0);
        oAVar2.addView(dzo, layoutParams3);
        bindTitleData(dzo, utC, utC.pi());
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo2 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo2.setSingleLine(true);
        dzo2.setEllipsize(truncateAt);
        dzo2.setTextSize(16.0f);
        dzo2.setTextColor(Color.parseColor("#80161823"));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(jio.lc(context, 56.0f), jio.lc(context, 4.0f), jio.lc(context, 56.0f), 0);
        oAVar2.addView(dzo2, layoutParams4);
        bindDescData(dzo2, utC);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar3 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar3.setOrientation(0);
        oAVar3.setGravity(16);
        oAVar2.addView(oAVar3, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo3 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo3.setTextSize(16.0f);
        dzo3.setTextColor(Color.parseColor("#80161823"));
        oAVar3.addView(dzo3, new ViewGroup.LayoutParams(-2, -2));
        Mw mw = new Mw(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = jio.lc(context, 8.0f);
        oAVar3.addView(mw, layoutParams5);
        jio.EW(dzo3, mw, utC, 18);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo4 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo4.setGravity(17);
        dzo4.setId(520093707);
        dzo4.setText(du.EW(context, "tt_video_download_apk"));
        dzo4.setTextColor(-1);
        dzo4.setTextSize(2, 16.0f);
        dzo4.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, jio.lc(context, 36.0f));
        layoutParams6.setMargins(jio.lc(context, 20.0f), jio.lc(context, 36.0f), jio.lc(context, 20.0f), jio.lc(context, 20.0f));
        oAVar2.addView(dzo4, layoutParams6);
        setDownloadButtonData(dzo4, utC, i);
    }

    private void initSingleCardInTwoCardStyleLandscape(com.bytedance.sdk.openadsdk.core.oA.oA oAVar, UtC utC, int i, int i2) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar2.setOrientation(1);
        oAVar2.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        if (i > 0) {
            layoutParams.setMargins(jio.lc(context, 12.0f), 0, 0, 0);
        }
        oAVar2.setBackground(new EW(context));
        oAVar.addView(oAVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar3 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar3.setOrientation(0);
        oAVar3.setGravity(48);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = jio.lc(context, 20.0f);
        layoutParams2.leftMargin = jio.lc(context, 17.0f);
        layoutParams2.rightMargin = jio.lc(context, 30.0f);
        oAVar2.addView(oAVar3, layoutParams2);
        PS ps = new PS(context);
        oAVar3.addView(ps, new FrameLayout.LayoutParams(jio.lc(context, 44.0f), jio.lc(context, 44.0f)));
        bindIconData(ps, utC);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar4 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = jio.lc(context, 7.0f);
        oAVar3.addView(oAVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dzo.setEllipsize(truncateAt);
        dzo.setTextSize(18.0f);
        dzo.setTextColor(Color.parseColor("#161823"));
        dzo.setGravity(8388611);
        dzo.setTypeface(null, 1);
        oAVar4.addView(dzo, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(dzo, utC, utC.pi());
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar5 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar5.setOrientation(0);
        oAVar5.setGravity(16);
        oAVar4.addView(oAVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo2 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo2.setTextSize(16.0f);
        dzo2.setTextColor(Color.parseColor("#80161823"));
        oAVar5.addView(dzo2, new ViewGroup.LayoutParams(-2, -2));
        Mw mw = new Mw(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = jio.lc(context, 8.0f);
        oAVar5.addView(mw, layoutParams4);
        jio.EW(dzo2, mw, utC, 18);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo3 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        if (i2 == 2) {
            dzo3.setSingleLine(true);
        } else {
            dzo3.setLines(2);
        }
        dzo3.setEllipsize(truncateAt);
        dzo3.setTextSize(16.0f);
        dzo3.setTextColor(Color.parseColor("#80161823"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        int i3 = layoutParams2.leftMargin;
        layoutParams5.rightMargin = i3;
        layoutParams5.leftMargin = i3;
        layoutParams5.topMargin = jio.lc(context, 12.0f);
        oAVar2.addView(dzo3, layoutParams5);
        bindDescData(dzo3, utC);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo4 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo4.setGravity(17);
        dzo4.setId(520093707);
        dzo4.setText(du.EW(context, "tt_video_download_apk"));
        dzo4.setTextColor(-1);
        dzo4.setTextSize(2, 16.0f);
        dzo4.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, jio.lc(context, 36.0f));
        layoutParams6.setMargins(jio.lc(context, 20.0f), jio.lc(context, 22.0f), jio.lc(context, 20.0f), jio.lc(context, 20.0f));
        oAVar2.addView(dzo4, layoutParams6);
        setDownloadButtonData(dzo4, utC, i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initViews() {
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        if (this.adContext.NP.eO() && this.shownAdCount > 1) {
            initOneSlotMultipleAdsLayout();
            return;
        }
        UtC utC = this.adContext.NP;
        if (utC.ZdT()) {
            initViewsForVast();
            return;
        }
        initViewsDefault();
        initData(utC, this.tvDownload);
    }

    private void initViewsDefault() {
        boolean z;
        FrameLayout.LayoutParams layoutParams;
        Context context = getContext();
        if (this.adContext.NP.Prr() == 1) {
            z = true;
        } else {
            z = false;
        }
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setGravity(1);
        oAVar.setOrientation(1);
        if (z) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(jio.lc(context, 327.0f), -2);
        }
        layoutParams.gravity = 17;
        int lc = jio.lc(context, 24.0f);
        layoutParams.rightMargin = lc;
        layoutParams.leftMargin = lc;
        addView(oAVar, layoutParams);
        PS ps = new PS(context);
        this.ivIcon = ps;
        ps.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(jio.lc(context, 80.0f), jio.lc(context, 80.0f));
        layoutParams2.bottomMargin = jio.lc(context, 12.0f);
        oAVar.addView(this.ivIcon, layoutParams2);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.tvTitle = dzo;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dzo.setEllipsize(truncateAt);
        this.tvTitle.setGravity(17);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setMaxWidth(jio.lc(context, 180.0f));
        this.tvTitle.setTextColor(-1);
        this.tvTitle.setTextSize(2, 24.0f);
        oAVar.addView(this.tvTitle, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo2 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.tvDesc = dzo2;
        dzo2.setEllipsize(truncateAt);
        this.tvDesc.setGravity(17);
        this.tvDesc.setMaxLines(2);
        this.tvDesc.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.tvDesc.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = jio.lc(context, 8.0f);
        oAVar.addView(this.tvDesc, layoutParams3);
        this.rbScore = new Mw(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, jio.lc(context, 16.0f));
        layoutParams4.topMargin = jio.lc(context, 12.0f);
        this.rbScore.setVisibility(8);
        oAVar.addView(this.rbScore, layoutParams4);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo3 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.tvDownload = dzo3;
        dzo3.setId(520093707);
        this.tvDownload.setGravity(17);
        this.tvDownload.setText(du.EW(context, "tt_video_download_apk"));
        this.tvDownload.setTextColor(-1);
        this.tvDownload.setTextSize(2, 16.0f);
        this.tvDownload.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, jio.lc(context, 44.0f));
        layoutParams5.topMargin = jio.lc(context, 54.0f);
        oAVar.addView(this.tvDownload, layoutParams5);
        this.adLogo = new PAGLogoView(context);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, jio.lc(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = jio.lc(context, 18.0f);
        if (z) {
            layoutParams6.bottomMargin = jio.lc(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = jio.lc(context, 24.0f);
        }
        addView(this.adLogo, layoutParams6);
    }

    private void initViewsForVast() {
        Context context = getContext();
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        zd.setId(dms.dZO);
        zd.setVisibility(8);
        addView(zd, new FrameLayout.LayoutParams(-1, -1));
        View zd2 = new com.bytedance.sdk.component.seu.Zd(context, true);
        zd2.setVisibility(8);
        zd2.setId(dms.seu);
        addView(zd2, new FrameLayout.LayoutParams(-1, -1));
    }

    private void setDownloadButtonData(com.bytedance.sdk.openadsdk.core.oA.dZO dzo, UtC utC, int i) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.adContext;
        com.bytedance.sdk.openadsdk.core.NP.oA EW2 = ew.MsH.EW(ew, utC);
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = this.adContext;
        EW2.EW(com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(ew2.uZU, utC, ew2.oA));
        if (i != -1) {
            HashMap hashMap = new HashMap();
            hashMap.put("ad_show_order", Integer.valueOf(i + 1));
            EW2.EW(hashMap);
        }
        dzo.setOnClickListener(EW2);
        dzo.setOnTouchListener(EW2);
        CharSequence sq = utC.sq();
        if (!TextUtils.isEmpty(sq)) {
            dzo.setText(sq);
        }
    }

    public void init(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.adContext = ew;
        if (ew.NP.ZdT()) {
            initViews();
        }
    }

    public void setShownAdCount(int i) {
        this.shownAdCount = i;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            initViews();
        }
    }
}
