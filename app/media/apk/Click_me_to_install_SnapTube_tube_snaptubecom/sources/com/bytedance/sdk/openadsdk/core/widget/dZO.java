package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class dZO extends com.bytedance.sdk.openadsdk.core.oA.oIF {
    private PS EW;
    private com.bytedance.sdk.openadsdk.core.oA.dZO NP;
    private com.bytedance.sdk.openadsdk.core.oA.dZO Zd;
    private boolean bTk;
    private seu lc;
    private com.bytedance.sdk.openadsdk.core.oA.Zd oA;
    private boolean oIF;

    public dZO(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (EW()) {
            NP();
        }
    }

    public boolean EW() {
        return true;
    }

    public void NP() {
        if (this.bTk) {
            return;
        }
        this.bTk = true;
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        PS ps = new PS(context);
        this.EW = ps;
        ps.setId(520093745);
        int lc = jio.lc(context, 64.0f);
        this.EW.setLayoutParams(new RelativeLayout.LayoutParams(lc, lc));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.NP = dzo;
        dzo.setId(520093746);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(jio.lc(context, 219.0f), -2);
        layoutParams2.topMargin = jio.lc(context, 16.0f);
        this.NP.setLayoutParams(layoutParams2);
        this.NP.setEllipsize(TextUtils.TruncateAt.END);
        this.NP.setGravity(17);
        this.NP.setMaxWidth(jio.lc(context, 150.0f));
        this.NP.setMaxLines(2);
        this.NP.setTextColor(-1);
        this.NP.setTextSize(1, 16.0f);
        seu seuVar = new seu(context);
        this.lc = seuVar;
        seuVar.setId(520093748);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(jio.lc(context, 219.0f), jio.lc(context, 6.0f));
        layoutParams3.topMargin = jio.lc(context, 24.0f);
        this.lc.setLayoutParams(layoutParams3);
        this.Zd = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(jio.lc(context, 138.0f), jio.lc(context, 42.0f));
        layoutParams4.topMargin = jio.lc(context, 48.0f);
        this.Zd.setLayoutParams(layoutParams4);
        this.Zd.setTextColor(-1);
        this.Zd.setTextSize(16.0f);
        this.Zd.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(2, -1);
        gradientDrawable.setCornerRadius(layoutParams4.height / 2);
        this.Zd.setBackground(gradientDrawable);
        linearLayout.addView(this.EW);
        linearLayout.addView(this.NP);
        linearLayout.addView(this.lc);
        linearLayout.addView(this.Zd);
        EW(context);
        addView(linearLayout);
        addView(this.oA);
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.oA.dZO getDownloadButton() {
        return this.Zd;
    }

    @Nullable
    public seu getLoadingProgressBar() {
        return this.lc;
    }

    public void setProgress(int i) {
        seu seuVar = this.lc;
        if (seuVar != null) {
            seuVar.setProgress(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(final com.bytedance.sdk.openadsdk.core.model.UtC r9, int r10) {
        /*
            r8 = this;
            boolean r0 = r8.bTk
            if (r0 == 0) goto Le0
            if (r9 == 0) goto Le0
            boolean r0 = r8.oIF
            if (r0 == 0) goto Lc
            goto Le0
        Lc:
            r0 = 1
            r8.oIF = r0
            boolean r1 = r9.oKp()
            r2 = 8
            if (r1 != 0) goto L4b
            com.bytedance.sdk.openadsdk.core.model.Jjt r3 = r9.vx()
            if (r3 == 0) goto L4b
            com.bytedance.sdk.openadsdk.core.model.Jjt r3 = r9.vx()
            java.lang.String r3 = r3.EW()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L4b
            com.bytedance.sdk.openadsdk.core.model.Jjt r3 = r9.vx()     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.component.oA.AJB r3 = com.bytedance.sdk.openadsdk.seu.Zd.EW(r3)     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.openadsdk.seu.NP r4 = new com.bytedance.sdk.openadsdk.seu.NP     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.openadsdk.core.model.Jjt r5 = r9.vx()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r5 = r5.EW()     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.openadsdk.utils.XiW r6 = new com.bytedance.sdk.openadsdk.utils.XiW     // Catch: java.lang.Throwable -> L4b
            com.bytedance.sdk.openadsdk.core.widget.PS r7 = r8.EW     // Catch: java.lang.Throwable -> L4b
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L4b
            r4.<init>(r9, r5, r6)     // Catch: java.lang.Throwable -> L4b
            r3.EW(r4)     // Catch: java.lang.Throwable -> L4b
            goto L50
        L4b:
            com.bytedance.sdk.openadsdk.core.widget.PS r3 = r8.EW
            r3.setVisibility(r2)
        L50:
            if (r1 == 0) goto L5a
            com.bytedance.sdk.openadsdk.core.oA.dZO r1 = r8.NP
            java.lang.String r2 = "Loading"
            r1.setText(r2)
            goto L73
        L5a:
            java.lang.String r1 = r9.OfG()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L6e
            com.bytedance.sdk.openadsdk.core.oA.dZO r1 = r8.NP
            java.lang.String r2 = r9.OfG()
            r1.setText(r2)
            goto L73
        L6e:
            com.bytedance.sdk.openadsdk.core.oA.dZO r1 = r8.NP
            r1.setVisibility(r2)
        L73:
            com.bytedance.sdk.openadsdk.core.oA.dZO r1 = r8.Zd
            if (r1 == 0) goto L7e
            java.lang.String r2 = r9.sq()
            r1.setText(r2)
        L7e:
            com.bytedance.sdk.openadsdk.core.oA.Zd r1 = r8.oA
            if (r1 == 0) goto Le0
            com.bytedance.sdk.openadsdk.core.widget.dZO$1 r2 = new com.bytedance.sdk.openadsdk.core.widget.dZO$1
            r2.<init>()
            r1.setOnClickListener(r2)
            com.bytedance.sdk.openadsdk.core.oA.Zd r9 = r8.oA
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            r1 = 1103101952(0x41c00000, float:24.0)
            if (r10 != r0) goto Lb9
            android.content.Context r10 = r8.getContext()
            r0 = 1115684864(0x42800000, float:64.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.jio.lc(r10, r0)
            r9.width = r10
            android.content.Context r10 = r8.getContext()
            int r10 = com.bytedance.sdk.openadsdk.utils.jio.lc(r10, r1)
            r9.height = r10
            android.content.Context r10 = r8.getContext()
            r0 = 1114636288(0x42700000, float:60.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.jio.lc(r10, r0)
            r9.bottomMargin = r10
            goto Ldb
        Lb9:
            android.content.Context r10 = r8.getContext()
            r0 = 1109655552(0x42240000, float:41.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.jio.lc(r10, r0)
            r9.width = r10
            android.content.Context r10 = r8.getContext()
            r0 = 1097859072(0x41700000, float:15.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.jio.lc(r10, r0)
            r9.height = r10
            android.content.Context r10 = r8.getContext()
            int r10 = com.bytedance.sdk.openadsdk.utils.jio.lc(r10, r1)
            r9.bottomMargin = r10
        Ldb:
            com.bytedance.sdk.openadsdk.core.oA.Zd r10 = r8.oA
            r10.setLayoutParams(r9)
        Le0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.widget.dZO.EW(com.bytedance.sdk.openadsdk.core.model.UtC, int):void");
    }

    public void EW(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        this.oA = zd;
        zd.setImageDrawable(com.bytedance.sdk.component.utils.du.lc(context, "tt_ad_logo_big"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(jio.lc(context, 64.0f), jio.lc(context, 24.0f));
        layoutParams.bottomMargin = jio.lc(context, 60.0f);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.oA.setLayoutParams(layoutParams);
    }
}
