package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bTk.rHn;
/* loaded from: classes.dex */
public class PS<E extends rHn> implements oIF<E> {
    protected rHn EW;
    protected Context NP;
    protected com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF Zd;
    protected com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA lc;
    protected int oA;

    public PS(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif, int i) {
        this.oA = i;
        this.NP = context;
        this.lc = oAVar;
        this.Zd = oif;
        Zd();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void EW() {
        this.EW.EW();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void NP() {
        this.EW.NP();
    }

    public void Zd() {
        this.EW = new rHn(this.NP, this.Zd.kso());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.NP, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.NP, 100 - this.oA);
        this.EW.setLayoutParams(layoutParams);
        try {
            this.EW.setGuideText(this.Zd.eZ());
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    /* renamed from: oA */
    public E lc() {
        return (E) this.EW;
    }

    public PS(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        this(context, oAVar, oif, 0);
    }
}
