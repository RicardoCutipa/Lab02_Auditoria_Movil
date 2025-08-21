package com.snaptube.premium.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.snaptube.premium.R;
import o.en3;
/* loaded from: classes4.dex */
public class InsFormatItemView extends FrameLayout {
    public int a;
    public int b;
    public final en3 c;

    public InsFormatItemView(Context context) {
        this(context, null);
    }

    public void setItemSize(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c.d.setLayoutParams(new FrameLayout.LayoutParams(this.a, this.b));
    }

    public void setSelect(boolean z) {
        int i;
        View view = this.c.e;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        this.c.b.setVisibility(0);
        if (z) {
            this.c.b.setImageResource(R.drawable.ic_checked_with_red_background);
        } else {
            this.c.b.setImageResource(R.drawable.ic_check_no_shape);
        }
    }

    public InsFormatItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InsFormatItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = en3.b(LayoutInflater.from(context), this);
    }
}
