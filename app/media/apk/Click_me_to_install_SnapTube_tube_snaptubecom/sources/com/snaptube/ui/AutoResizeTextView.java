package com.snaptube.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
/* loaded from: classes4.dex */
public class AutoResizeTextView extends DrawableCompatTextView {
    public int f;
    public float g;
    public float h;

    public AutoResizeTextView(Context context) {
        this(context, null);
    }

    private void g(AttributeSet attributeSet, int i) {
        setLines(1);
        setSingleLine(true);
        this.g = getTextSize();
        this.h = 1.0f;
    }

    public final void h(CharSequence charSequence) {
        String charSequence2 = charSequence.toString();
        if (!TextUtils.isEmpty(charSequence2) && this.f > 0) {
            TextPaint textPaint = new TextPaint(getPaint());
            textPaint.setTextSize(this.g);
            float f = this.g;
            for (float measureText = textPaint.measureText(charSequence2); f > this.h && measureText > this.f; measureText = textPaint.measureText(charSequence2)) {
                f -= 1.0f;
                textPaint.setTextSize(f);
            }
            setTextSize(0, f);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f = (i - getPaddingLeft()) - getPaddingRight();
        Drawable[] compoundDrawables = getCompoundDrawables();
        if (compoundDrawables[0] != null) {
            this.f = (this.f - getCompoundDrawablePadding()) - compoundDrawables[0].getIntrinsicWidth();
        }
        if (compoundDrawables[2] != null) {
            this.f = (this.f - getCompoundDrawablePadding()) - compoundDrawables[2].getIntrinsicWidth();
        }
        h(getText());
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        h(charSequence);
    }

    public AutoResizeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AutoResizeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        g(attributeSet, i);
    }
}
