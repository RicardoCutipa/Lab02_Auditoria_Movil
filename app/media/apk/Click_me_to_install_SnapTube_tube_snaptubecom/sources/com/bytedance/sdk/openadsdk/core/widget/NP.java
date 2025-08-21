package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class NP extends Dialog {
    private String AJB;
    public EW EW;
    private com.bytedance.sdk.openadsdk.core.oA.Zd NP;
    private boolean Wd;
    private String YB;
    private com.bytedance.sdk.openadsdk.core.oA.dZO Zd;
    private com.bytedance.sdk.openadsdk.core.oA.EW bTk;
    private final Context dZO;
    private int dms;
    private com.bytedance.sdk.openadsdk.core.oA.dZO lc;
    private com.bytedance.sdk.openadsdk.core.oA.EW oA;
    private View oIF;
    private String seu;
    private String ypP;

    /* loaded from: classes.dex */
    public interface EW {
        void EW();

        void NP();
    }

    public NP(Context context) {
        super(context, com.bytedance.sdk.component.utils.du.bTk(context, "tt_custom_dialog"));
        this.dms = -1;
        this.Wd = false;
        this.dZO = context;
    }

    private void EW() {
        this.bTk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.NP.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EW ew = NP.this.EW;
                if (ew != null) {
                    ew.EW();
                }
            }
        });
        this.oA.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.NP.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EW ew = NP.this.EW;
                if (ew != null) {
                    ew.NP();
                }
            }
        });
    }

    private void NP() {
        if (!TextUtils.isEmpty(this.AJB)) {
            this.lc.setText(this.AJB);
            this.lc.setVisibility(0);
        } else {
            this.lc.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.seu)) {
            this.Zd.setText(this.seu);
        }
        if (!TextUtils.isEmpty(this.YB)) {
            this.bTk.setText(this.YB);
        } else {
            this.bTk.setText(com.bytedance.sdk.component.utils.du.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), "tt_postive_txt"));
        }
        if (!TextUtils.isEmpty(this.ypP)) {
            this.oA.setText(this.ypP);
        } else {
            this.oA.setText(com.bytedance.sdk.component.utils.du.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), "tt_negtive_txt"));
        }
        int i = this.dms;
        if (i != -1) {
            this.NP.setImageResource(i);
            this.NP.setVisibility(0);
        } else {
            this.NP.setVisibility(8);
        }
        if (this.Wd) {
            this.oIF.setVisibility(8);
            this.oA.setVisibility(8);
            return;
        }
        this.oA.setVisibility(0);
        this.oIF.setVisibility(0);
    }

    public NP lc(String str) {
        this.ypP = str;
        return this;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(EW(this.dZO));
        setCanceledOnTouchOutside(false);
        NP();
        EW();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        NP();
    }

    private View EW(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.oIF oif = new com.bytedance.sdk.openadsdk.core.oA.oIF(context);
        oif.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        oAVar.setMinimumWidth(EW(260.0f));
        oAVar.setPadding(0, EW(32.0f), 0, 0);
        oAVar.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_custom_dialog_bg"));
        oAVar.setOrientation(1);
        oAVar.setLayoutParams(layoutParams);
        this.lc = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = EW(16.0f);
        layoutParams2.rightMargin = EW(16.0f);
        layoutParams2.bottomMargin = EW(16.0f);
        this.lc.setGravity(17);
        this.lc.setVisibility(0);
        this.lc.setTextColor(Color.parseColor("#333333"));
        this.lc.setTextSize(18.0f);
        this.lc.setLayoutParams(layoutParams2);
        this.NP = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = EW(16.0f);
        layoutParams3.rightMargin = EW(16.0f);
        layoutParams3.bottomMargin = EW(10.0f);
        this.NP.setMaxHeight(EW(150.0f));
        this.NP.setMaxWidth(EW(150.0f));
        this.NP.setVisibility(0);
        this.NP.setLayoutParams(layoutParams3);
        this.Zd = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = EW(20.0f);
        layoutParams4.rightMargin = EW(20.0f);
        this.Zd.setGravity(17);
        this.Zd.setLineSpacing(EW(3.0f), 1.2f);
        this.Zd.setTextSize(18.0f);
        this.Zd.setTextColor(Color.parseColor("#000000"));
        this.Zd.setLayoutParams(layoutParams4);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.topMargin = EW(32.0f);
        view.setBackgroundColor(Color.parseColor("#E4E4E4"));
        view.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        oAVar2.setOrientation(0);
        oAVar2.setLayoutParams(layoutParams6);
        com.bytedance.sdk.openadsdk.core.oA.EW ew = new com.bytedance.sdk.openadsdk.core.oA.EW(context);
        this.oA = ew;
        ew.setId(520093718);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.leftMargin = EW(10.0f);
        layoutParams7.weight = 1.0f;
        this.oA.setPadding(0, EW(16.0f), 0, EW(16.0f));
        this.oA.setBackground(null);
        this.oA.setGravity(17);
        this.oA.setSingleLine(true);
        this.oA.setTextColor(Color.parseColor("#999999"));
        this.oA.setTextSize(16.0f);
        this.oA.setLayoutParams(layoutParams7);
        this.oIF = new View(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(1, -1);
        this.oIF.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.oIF.setLayoutParams(layoutParams8);
        this.bTk = new com.bytedance.sdk.openadsdk.core.oA.EW(context);
        this.oA.setId(520093719);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2);
        layoutParams9.rightMargin = EW(10.0f);
        layoutParams9.weight = 1.0f;
        this.bTk.setPadding(0, EW(16.0f), 0, EW(16.0f));
        this.bTk.setBackground(null);
        this.bTk.setGravity(17);
        this.bTk.setSingleLine(true);
        this.bTk.setTextColor(Color.parseColor("#38ADFF"));
        this.bTk.setTextSize(16.0f);
        this.bTk.setLayoutParams(layoutParams9);
        oif.addView(oAVar);
        oAVar.addView(this.lc);
        oAVar.addView(this.NP);
        oAVar.addView(this.Zd);
        oAVar.addView(view);
        oAVar.addView(oAVar2);
        oAVar2.addView(this.oA);
        oAVar2.addView(this.oIF);
        oAVar2.addView(this.bTk);
        return oif;
    }

    public NP NP(String str) {
        this.YB = str;
        return this;
    }

    private int EW(float f) {
        return jio.lc(getContext(), f);
    }

    public NP EW(EW ew) {
        this.EW = ew;
        return this;
    }

    public NP EW(String str) {
        this.seu = str;
        return this;
    }
}
