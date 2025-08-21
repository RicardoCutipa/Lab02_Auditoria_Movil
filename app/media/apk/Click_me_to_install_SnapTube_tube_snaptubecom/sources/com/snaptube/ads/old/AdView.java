package com.snaptube.ads.old;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import o.pb;
/* loaded from: classes3.dex */
public class AdView extends FrameLayout {
    public String a;
    public int b;

    public AdView(Context context) {
        super(context);
    }

    public void a() {
        b();
    }

    public void b() {
        removeAllViews();
    }

    public String getAdPos() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    public void setAdPos(String str) {
        this.a = str;
    }

    public void setStyleId(int i) {
        this.b = i;
    }

    public AdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setAdRenderer(pb pbVar) {
    }
}
