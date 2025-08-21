package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.R$styleable;
import o.x38;
/* loaded from: classes2.dex */
public class TabItem extends View {
    public final CharSequence a;
    public final Drawable b;
    public final int c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        x38 u = x38.u(context, attributeSet, R$styleable.TabItem);
        this.a = u.p(R$styleable.TabItem_android_text);
        this.b = u.g(R$styleable.TabItem_android_icon);
        this.c = u.n(R$styleable.TabItem_android_layout, 0);
        u.w();
    }
}
