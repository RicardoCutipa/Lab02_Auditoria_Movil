package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bTk.du;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Jjt implements oIF<com.bytedance.sdk.component.adexpress.bTk.du> {
    private com.bytedance.sdk.component.adexpress.bTk.du EW;
    private Context NP;
    private com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF Zd;
    private int bTk;
    private int dZO;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA lc;
    private String oA;
    private int oIF;
    private JSONObject seu;

    public Jjt(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif, String str, int i, int i2, int i3, JSONObject jSONObject) {
        this.NP = context;
        this.lc = oAVar;
        this.Zd = oif;
        this.oA = str;
        this.bTk = i;
        this.oIF = i2;
        this.dZO = i3;
        this.seu = jSONObject;
        oA();
    }

    private void oA() {
        final com.bytedance.sdk.component.adexpress.dynamic.bTk.EW dynamicClickListener = this.lc.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 1);
        } catch (Throwable unused) {
        }
        if ("16".equals(this.oA)) {
            Context context = this.NP;
            com.bytedance.sdk.component.adexpress.bTk.du duVar = new com.bytedance.sdk.component.adexpress.bTk.du(context, com.bytedance.sdk.component.adexpress.lc.EW.dZO(context), this.bTk, this.oIF, this.dZO, this.seu);
            this.EW = duVar;
            if (duVar.getShakeLayout() != null) {
                this.EW.getShakeLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
        } else {
            Context context2 = this.NP;
            this.EW = new com.bytedance.sdk.component.adexpress.bTk.du(context2, com.bytedance.sdk.component.adexpress.lc.EW.oIF(context2), this.bTk, this.oIF, this.dZO, this.seu);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.EW.setGravity(17);
        layoutParams.gravity = 17;
        this.EW.setLayoutParams(layoutParams);
        this.EW.setTranslationY(com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.NP, this.Zd.gJT()));
        this.EW.setShakeText(this.Zd.eZ());
        this.EW.setClipChildren(false);
        this.EW.setOnShakeViewListener(new du.EW() { // from class: com.bytedance.sdk.component.adexpress.dynamic.lc.Jjt.1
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
    public com.bytedance.sdk.component.adexpress.bTk.du lc() {
        return this.EW;
    }
}
