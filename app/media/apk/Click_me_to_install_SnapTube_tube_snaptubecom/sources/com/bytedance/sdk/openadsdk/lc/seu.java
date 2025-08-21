package com.bytedance.sdk.openadsdk.lc;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.lc.AJB;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.List;
/* loaded from: classes.dex */
public class seu extends com.bytedance.sdk.openadsdk.core.oA.lc implements AJB.EW, AJB.NP, AJB.Zd, AJB.lc {
    private com.bytedance.sdk.openadsdk.core.oA.Zd AJB;
    bTk EW;
    private int NP;
    private FilterWord Wd;
    private com.bytedance.sdk.openadsdk.core.oA.dZO YB;
    private final AJB Zd;
    private TextView bTk;
    private View dZO;
    private int dms;
    private int lc;
    private com.bytedance.sdk.openadsdk.core.oA.dZO oA;
    private YB oIF;
    private View seu;
    private int ypP;

    public seu(Context context, AJB ajb) {
        this(context, ajb, null);
    }

    private com.bytedance.sdk.openadsdk.core.oA.dZO NP(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = Zd() ? this.NP : jio.lc(context, 12.0f);
        layoutParams.gravity = 80;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.lc);
        int rgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(rgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(this.lc);
        gradientDrawable2.setColor(rgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        int i = this.lc;
        dzo.setPadding(0, i, 0, i);
        dzo.setGravity(17);
        dzo.setBackground(stateListDrawable);
        dzo.setTextColor(-1);
        dzo.setTextSize(16.0f);
        dzo.setText(du.EW(context, "tt_suggestion_commit"));
        dzo.setEnabled(false);
        dzo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.lc.seu.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                seu.this.Zd.Zd();
            }
        });
        dzo.setLayoutParams(layoutParams);
        return dzo;
    }

    private boolean Zd() {
        if (this.ypP == 0) {
            lc();
        }
        return this.ypP < this.dms;
    }

    private void lc() {
        if (this.ypP > 0) {
            return;
        }
        this.ypP = jio.lc(getContext());
        int Zd = jio.Zd(getContext());
        this.dms = Zd;
        this.Zd.EW(this.ypP, Zd);
    }

    @Override // com.bytedance.sdk.openadsdk.core.oA.lc, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams != null) {
            if (this.ypP == 0) {
                lc();
            }
            layoutParams.width = Math.min(this.ypP, this.dms) - (jio.lc(getContext(), 16.0f) * 2);
        }
    }

    public seu(Context context, AJB ajb, List<FilterWord> list) {
        super(context);
        this.Zd = ajb;
        ajb.EW((AJB.lc) this);
        ajb.EW((AJB.NP) this);
        ajb.EW((AJB.Zd) this);
        ajb.EW((AJB.EW) this);
        lc();
        EW(context);
        if (list == null || list.isEmpty()) {
            return;
        }
        NP(list);
    }

    private void EW(Context context) {
        this.lc = jio.lc(context, 8.0f);
        this.NP = jio.lc(context, 20.0f);
        int lc = jio.lc(context, 56.0f);
        int lc2 = jio.lc(context, 30.0f);
        int lc3 = jio.lc(context, 12.0f);
        if (Zd()) {
            lc3 = this.NP;
        }
        if (!Zd()) {
            lc = lc2;
        }
        View view = new View(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, jio.lc(getContext(), 98.0f));
        view.setBackground(du.lc(context, "tt_ad_bg_header_gradient"));
        addView(view, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.lc);
        gradientDrawable.setColor(-1);
        setBackground(gradientDrawable);
        setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        int lc4 = jio.lc(context, 24.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(lc4, lc4);
        layoutParams3.setMargins(0, lc3, lc3, 0);
        layoutParams3.gravity = 8388661;
        zd.setImageDrawable(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_titlebar_close_seletor"));
        addView(zd, layoutParams3);
        zd.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.lc.seu.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                seu.this.Zd.oA();
            }
        });
        com.bytedance.sdk.openadsdk.core.oA.Zd zd2 = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        this.AJB = zd2;
        zd2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.lc.seu.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                seu.this.NP();
            }
        });
        this.AJB.setVisibility(8);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(lc4, lc4);
        layoutParams4.setMargins(lc3, lc3, 0, 0);
        layoutParams4.gravity = 8388659;
        Drawable EW = com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_leftbackicon_selector");
        EW.setAutoMirrored(true);
        this.AJB.setImageDrawable(EW);
        addView(this.AJB, layoutParams4);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(lc3, lc, lc3, lc3);
        oAVar.setOrientation(1);
        addView(oAVar, layoutParams5);
        View lc5 = lc(context);
        this.dZO = lc5;
        oAVar.addView(lc5);
        View Zd = Zd(context);
        this.seu = Zd;
        oAVar.addView(Zd);
        com.bytedance.sdk.openadsdk.core.oA.dZO NP = NP(context);
        this.oA = NP;
        oAVar.addView(NP);
    }

    private View Zd(Context context) {
        int lc;
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setOrientation(1);
        if (!Zd()) {
            lc = jio.lc(context, 200.0f);
        } else {
            lc = jio.lc(context, 358.0f);
        }
        oAVar.setLayoutParams(new LinearLayout.LayoutParams(-1, lc));
        TextView textView = new TextView(context);
        textView.setText(du.EW(context, "tt_select_reason"));
        textView.setTextSize(Zd() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = jio.lc(context, Zd() ? 24.0f : 4.0f);
        oAVar.addView(textView, layoutParams);
        bTk btk = new bTk(context, this.Zd);
        this.EW = btk;
        oAVar.addView(btk);
        if (dms.YeO().Yx()) {
            com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
            this.YB = dzo;
            dzo.setId(com.bytedance.sdk.openadsdk.utils.dms.Opr);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = Zd() ? this.NP : jio.lc(context, 6.0f);
            layoutParams2.gravity = 17;
            this.YB.setLayoutParams(layoutParams2);
            this.YB.setFocusable(false);
            this.YB.setHint(du.EW(context, "tt_add_bad_reason"));
            this.YB.setHintTextColor(Color.parseColor("#57000000"));
            this.YB.setTextColor(Color.rgb(22, 24, 35));
            this.YB.setTextSize(15.0f);
            this.YB.setGravity(8388615);
            this.YB.setVisibility(0);
            this.YB.setPadding(0, jio.lc(context, 15.0f), 0, jio.lc(context, 14.0f));
            this.YB.setEllipsize(TextUtils.TruncateAt.END);
            this.YB.setSingleLine();
            this.YB.setMaxLines(1);
            this.YB.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.lc.seu.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    seu.this.Zd.bTk();
                }
            });
            oAVar.addView(this.YB, layoutParams2);
            oAVar.addView(new YB(context, Color.argb(128, 0, 0, 0)));
        }
        oAVar.setVisibility(8);
        return oAVar;
    }

    private View lc(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        oAVar.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setText(du.EW(context, "tt_like_this_ad"));
        textView.setTextSize(Zd() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        oAVar.addView(textView, layoutParams);
        TextView textView2 = new TextView(context);
        textView2.setText(du.EW(context, "tt_feel_hint"));
        textView2.setTextSize(Zd() ? 14 : 10);
        textView2.setAlpha(0.5f);
        textView2.setTextColor(Color.parseColor("#161823"));
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        if (Zd()) {
            layoutParams2.topMargin = jio.lc(context, 4.0f);
        }
        oAVar.addView(textView2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int lc = jio.lc(context, 16.0f);
        int lc2 = jio.lc(context, 12.0f);
        int lc3 = jio.lc(context, 8.0f);
        if (Zd()) {
            layoutParams3.topMargin = lc;
            layoutParams3.bottomMargin = lc;
        } else {
            layoutParams3.topMargin = lc2;
            layoutParams3.bottomMargin = lc3;
        }
        oAVar.addView(oAVar2, layoutParams3);
        oAVar2.addView(new oA(context, 1, this.Zd));
        oA oAVar3 = new oA(context, 2, this.Zd);
        ViewGroup.LayoutParams layoutParams4 = oAVar3.getLayoutParams();
        boolean z = layoutParams4 instanceof LinearLayout.LayoutParams;
        LinearLayout.LayoutParams layoutParams5 = layoutParams4;
        if (!z) {
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
            layoutParams6.weight = 1.0f;
            layoutParams5 = layoutParams6;
        }
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams7.leftMargin = lc;
        layoutParams7.rightMargin = lc;
        oAVar2.addView(oAVar3, layoutParams5);
        oAVar2.addView(new oA(context, 3, this.Zd));
        YB yb = new YB(context);
        this.oIF = yb;
        oAVar.addView(yb);
        this.bTk = new TextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        if (!Zd()) {
            lc = lc3;
        }
        layoutParams8.topMargin = lc;
        this.bTk.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.bTk.setPadding(lc2, lc3, lc2, lc3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(lc3);
        gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
        this.bTk.setBackground(gradientDrawable);
        this.bTk.setText(du.EW(context, "tt_report_this_ad"));
        this.bTk.setTextSize(Zd() ? 14 : 12);
        Drawable lc4 = du.lc(context, "tt_report_ad_arrow");
        lc4.setBounds(0, 0, lc2, lc2);
        this.bTk.setCompoundDrawables(null, null, lc4, null);
        this.bTk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.lc.seu.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                seu.this.EW();
            }
        });
        oAVar.addView(this.bTk, layoutParams8);
        return oAVar;
    }

    private void NP(List<FilterWord> list) {
        this.EW.EW(list);
    }

    public void NP() {
        View view = this.seu;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.dZO;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = this.AJB;
        if (zd != null) {
            zd.setVisibility(8);
        }
        AJB ajb = this.Zd;
        if (ajb != null) {
            FilterWord filterWord = this.Wd;
            if (filterWord != null) {
                ajb.EW(filterWord);
            } else {
                ajb.EW(AJB.EW);
            }
            this.Zd.lc(null);
        }
    }

    public void EW() {
        View view = this.seu;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.dZO;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = this.AJB;
        if (zd != null) {
            zd.setVisibility(0);
        }
        AJB ajb = this.Zd;
        if (ajb == null || !ajb.lc()) {
            return;
        }
        this.Wd = this.Zd.NP();
    }

    @Override // com.bytedance.sdk.openadsdk.lc.AJB.lc
    public void EW(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.oA != null && TextUtils.isEmpty(this.Zd.oIF())) {
            this.oA.setEnabled(!AJB.EW.equals(filterWord));
        }
        if (oA.EW.equals(filterWord) || oA.NP.equals(filterWord)) {
            this.bTk.setVisibility(8);
            this.oIF.setVisibility(8);
        }
        if (oA.lc.equals(filterWord) || AJB.EW.equals(filterWord)) {
            this.bTk.setVisibility(0);
            this.oIF.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.lc.AJB.NP
    public void EW(int i) {
        if (AJB.lc == i) {
            this.Wd = null;
            NP();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.lc.AJB.Zd
    public void EW(String str) {
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo;
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo2 = this.YB;
        if (dzo2 != null) {
            dzo2.setText(str);
        }
        if (TextUtils.isEmpty(str)) {
            AJB ajb = this.Zd;
            if (ajb == null || (dzo = this.oA) == null) {
                return;
            }
            dzo.setEnabled(ajb.lc());
            return;
        }
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo3 = this.oA;
        if (dzo3 != null) {
            dzo3.setEnabled(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.lc.AJB.EW
    public void EW(List<FilterWord> list) {
        NP(list);
    }
}
