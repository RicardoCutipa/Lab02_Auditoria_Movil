package com.phoenix.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
/* loaded from: classes3.dex */
public class AdjustableImageViewV17 extends AppCompatImageView {
    public boolean a;

    public AdjustableImageViewV17(Context context) {
        super(context);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        this.a = z;
        super.setAdjustViewBounds(z);
    }

    public AdjustableImageViewV17(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AdjustableImageViewV17(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
