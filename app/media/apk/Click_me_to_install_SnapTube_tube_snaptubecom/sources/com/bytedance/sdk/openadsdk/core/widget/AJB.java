package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class AJB extends FrameLayout {
    private com.bytedance.sdk.openadsdk.core.NP.EW AJB;
    private boolean EW;
    private PS NP;
    private Mw Zd;
    private PAGLogoView bTk;
    private com.bytedance.sdk.openadsdk.core.model.UtC dZO;
    private TextView lc;
    private TextView oA;
    private com.bytedance.sdk.openadsdk.core.oA.dZO oIF;
    private String seu;

    public AJB(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.dms.sZ);
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.NP.EW ew) {
        this.AJB = ew;
        TextView textView = this.oA;
        if (textView != null) {
            textView.setOnClickListener(ew);
            this.oA.setOnTouchListener(this.AJB);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            EW();
        }
    }

    private void NP() {
        FrameLayout.LayoutParams layoutParams;
        Context context = getContext();
        boolean z = this.dZO.Prr() == 1;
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
        this.NP = ps;
        ps.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(jio.lc(context, 80.0f), jio.lc(context, 80.0f));
        layoutParams2.bottomMargin = jio.lc(context, 12.0f);
        oAVar.addView(this.NP, layoutParams2);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.lc = dzo;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dzo.setEllipsize(truncateAt);
        this.lc.setGravity(17);
        this.lc.setMaxLines(2);
        this.lc.setMaxWidth(jio.lc(context, 180.0f));
        this.lc.setTextColor(-1);
        this.lc.setTextSize(2, 24.0f);
        oAVar.addView(this.lc, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo2 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.oIF = dzo2;
        dzo2.setEllipsize(truncateAt);
        this.oIF.setGravity(17);
        this.oIF.setMaxLines(2);
        this.oIF.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.oIF.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = jio.lc(context, 8.0f);
        oAVar.addView(this.oIF, layoutParams3);
        this.Zd = new Mw(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, jio.lc(context, 16.0f));
        layoutParams4.topMargin = jio.lc(context, 12.0f);
        this.Zd.setVisibility(8);
        oAVar.addView(this.Zd, layoutParams4);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo3 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.oA = dzo3;
        dzo3.setId(520093707);
        this.oA.setGravity(17);
        this.oA.setText(com.bytedance.sdk.component.utils.du.EW(context, "tt_video_download_apk"));
        this.oA.setTextColor(-1);
        this.oA.setTextSize(2, 16.0f);
        this.oA.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, jio.lc(context, 44.0f));
        layoutParams5.topMargin = jio.lc(context, 54.0f);
        oAVar.addView(this.oA, layoutParams5);
        this.bTk = new PAGLogoView(context);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, jio.lc(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = jio.lc(context, 18.0f);
        if (z) {
            layoutParams6.bottomMargin = jio.lc(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = jio.lc(context, 24.0f);
        }
        addView(this.bTk, layoutParams6);
    }

    public void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, String str, com.bytedance.sdk.openadsdk.core.NP.EW ew) {
        this.dZO = utC;
        this.seu = str;
        this.AJB = ew;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void EW() {
        if (this.EW) {
            return;
        }
        this.EW = true;
        NP();
        this.oA.setOnClickListener(this.AJB);
        this.oA.setOnTouchListener(this.AJB);
        String sq = this.dZO.sq();
        if (!TextUtils.isEmpty(sq)) {
            this.oA.setText(sq);
        }
        if (this.NP != null && this.dZO.vx() != null && !TextUtils.isEmpty(this.dZO.vx().EW())) {
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.dZO.vx(), this.NP, this.dZO);
        }
        Mw mw = this.Zd;
        if (mw != null) {
            jio.EW((TextView) null, mw, this.dZO);
            if (this.dZO.XN() != null) {
                this.Zd.setVisibility(0);
            }
        }
        if (this.lc != null) {
            if (this.dZO.XN() != null && !TextUtils.isEmpty(this.dZO.XN().NP())) {
                this.lc.setText(this.dZO.XN().NP());
            } else if (!TextUtils.isEmpty(this.dZO.pi())) {
                this.lc.setText(this.dZO.pi());
            } else {
                this.lc.setVisibility(8);
            }
        }
        if (this.oIF != null) {
            String OfG = this.dZO.OfG();
            if (!TextUtils.isEmpty(OfG)) {
                this.oIF.setText(OfG);
            } else {
                this.oIF.setVisibility(8);
            }
        }
        this.bTk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.AJB.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.EW(AJB.this.getContext(), AJB.this.dZO, AJB.this.seu);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
