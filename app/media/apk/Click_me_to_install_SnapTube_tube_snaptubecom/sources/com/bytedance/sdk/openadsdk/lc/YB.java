package com.bytedance.sdk.openadsdk.lc;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class YB extends View {
    private final int EW;

    public YB(Context context) {
        this(context, Color.parseColor("#25000000"));
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), this.EW);
    }

    public YB(Context context, int i) {
        super(context);
        setBackgroundColor(i);
        this.EW = jio.lc(getContext(), 0.66f);
    }
}
