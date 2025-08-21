package com.snaptube.ads.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import o.ad3;
import o.bd3;
/* loaded from: classes3.dex */
public class ExitInterstitialAdView extends RelativeLayout implements bd3 {
    public int[] a;

    public ExitInterstitialAdView(Context context) {
        super(context);
    }

    @Override // o.bd3
    public /* synthetic */ boolean e() {
        return ad3.a(this);
    }

    @Override // o.bd3
    public int[] getCtaIds() {
        return this.a;
    }

    @Override // o.bd3
    public String getPlacementAlias() {
        return null;
    }

    public void setCtaViewIds(int[] iArr) {
        this.a = iArr;
    }

    @Override // o.bd3
    public boolean t() {
        return true;
    }

    public ExitInterstitialAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ExitInterstitialAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
