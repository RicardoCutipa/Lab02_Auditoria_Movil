package com.snaptube.ads.nativead;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import o.jk1;
import o.xh3;
/* loaded from: classes3.dex */
public class AdNoAnimFadeImageView extends AdImageView implements xh3 {
    public int a;
    public boolean b;

    /* loaded from: classes3.dex */
    public interface a {
    }

    public AdNoAnimFadeImageView(Context context) {
        this(context, null);
    }

    private void c(Context context) {
        int b = jk1.b(context, 32);
        this.a = b;
        setFadingEdgeLength(b);
        setVerticalFadingEdgeEnabled(true);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return this.a;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        return this.a;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        return this.a;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (this.b) {
            return this.a;
        }
        return 0.0f;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
    }

    public void setEnableTopFadingEdge(boolean z) {
        this.b = z;
        postInvalidate();
    }

    public void setOnImageViewInvalidate(a aVar) {
    }

    public AdNoAnimFadeImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        this.b = true;
        c(context);
    }
}
