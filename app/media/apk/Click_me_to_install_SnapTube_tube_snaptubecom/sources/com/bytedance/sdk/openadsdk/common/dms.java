package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.EW.bTk;
/* loaded from: classes.dex */
public class dms {
    private final com.bytedance.sdk.openadsdk.core.model.UtC EW;
    private RelativeLayout NP;
    private com.bytedance.sdk.component.seu.Zd Zd;
    private final String bTk;
    private Mw dZO;
    private final Context lc;
    private ImageView oA;
    private UtC oIF;

    public dms(Context context, com.bytedance.sdk.openadsdk.core.model.UtC utC, String str) {
        this.lc = context;
        this.EW = utC;
        this.bTk = str;
        bTk();
    }

    private static RelativeLayout EW(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new seu(context));
        com.bytedance.sdk.component.seu.Zd zd = new com.bytedance.sdk.component.seu.Zd(context);
        zd.setId(com.bytedance.sdk.openadsdk.utils.dms.Yx);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, com.bytedance.sdk.openadsdk.utils.dms.QK);
        relativeLayout.addView(zd, layoutParams);
        dZO dzo = new dZO(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dzo.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView(dzo, layoutParams2);
        return relativeLayout;
    }

    private void bTk() {
        RelativeLayout EW = EW(this.lc);
        this.NP = EW;
        this.Zd = (com.bytedance.sdk.component.seu.Zd) EW.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Yx);
        UtC utC = new UtC(this.lc, (RelativeLayout) this.NP.findViewById(com.bytedance.sdk.openadsdk.utils.dms.QK), this.EW);
        this.oIF = utC;
        this.oA = utC.lc();
        this.dZO = new Mw(this.lc, (LinearLayout) this.NP.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Gx), this.Zd, this.EW, this.bTk);
    }

    public void NP() {
        UtC utC = this.oIF;
        if (utC != null) {
            utC.NP();
        }
        Mw mw = this.dZO;
        if (mw != null) {
            mw.NP();
        }
    }

    public com.bytedance.sdk.component.seu.Zd Zd() {
        return this.Zd;
    }

    public ImageView lc() {
        return this.oA;
    }

    public View oA() {
        return this.NP;
    }

    public void EW() {
        UtC utC = this.oIF;
        if (utC != null) {
            utC.EW();
        }
        Mw mw = this.dZO;
        if (mw != null) {
            mw.EW();
        }
    }

    public void EW(WebView webView, int i, bTk.EW ew) {
        UtC utC = this.oIF;
        if (utC != null) {
            utC.EW(i);
        }
        Mw mw = this.dZO;
        if (mw != null) {
            mw.EW(webView, ew);
        }
    }
}
