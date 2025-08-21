package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bTk.PVN;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class du implements oIF<PVN> {
    private PVN EW;
    private Context NP;
    private com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF Zd;
    private com.bytedance.sdk.component.adexpress.dynamic.Zd.AJB bTk;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA lc;
    private String oA;

    public du(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif, String str, com.bytedance.sdk.component.adexpress.dynamic.Zd.AJB ajb) {
        this.NP = context;
        this.lc = oAVar;
        this.Zd = oif;
        this.oA = str;
        this.bTk = ajb;
        oA();
    }

    private void oA() {
        int oKp = this.Zd.oKp();
        final com.bytedance.sdk.component.adexpress.dynamic.bTk.EW dynamicClickListener = this.lc.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 2);
        } catch (Throwable unused) {
        }
        if ("18".equals(this.oA)) {
            Context context = this.NP;
            PVN pvn = new PVN(context, com.bytedance.sdk.component.adexpress.lc.EW.seu(context), this.bTk);
            this.EW = pvn;
            if (pvn.getWriggleLayout() != null) {
                this.EW.getWriggleLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
            if (this.EW.getTopTextView() != null) {
                if (TextUtils.isEmpty(this.Zd.XN())) {
                    this.EW.getTopTextView().setText(com.bytedance.sdk.component.utils.du.NP(this.NP, "tt_splash_wriggle_top_text_style_17"));
                } else {
                    this.EW.getTopTextView().setText(this.Zd.XN());
                }
            }
        } else {
            Context context2 = this.NP;
            this.EW = new PVN(context2, com.bytedance.sdk.component.adexpress.lc.EW.seu(context2), this.bTk);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.EW.setTranslationY(-((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.NP, oKp)));
        this.EW.setLayoutParams(layoutParams);
        this.EW.setShakeText(this.Zd.eZ());
        this.EW.setClipChildren(false);
        final View wriggleProgressIv = this.EW.getWriggleProgressIv();
        this.EW.setOnShakeViewListener(new PVN.EW() { // from class: com.bytedance.sdk.component.adexpress.dynamic.lc.du.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void EW() {
        this.EW.EW();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void NP() {
        this.EW.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    /* renamed from: Zd */
    public PVN lc() {
        return this.EW;
    }
}
