package com.phoenix.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.DyAppCompatTextView;
import androidx.core.view.ViewCompat;
import com.wandoujia.base.R$styleable;
/* loaded from: classes3.dex */
public class BadgeTextView extends DyAppCompatTextView {
    public int a;
    public int b;
    public int c;
    public Paint d;
    public boolean e;

    public BadgeTextView(Context context) {
        super(context);
        this.a = 5;
        this.c = 10;
        this.e = true;
        g(context, null);
    }

    private void g(Context context, AttributeSet attributeSet) {
        this.a = (int) TypedValue.applyDimension(1, this.a, context.getResources().getDisplayMetrics());
        this.c = (int) TypedValue.applyDimension(1, this.c, context.getResources().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BadgeTextView);
            try {
                this.a = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.BadgeTextView_badgeRadius, this.a);
                this.b = obtainStyledAttributes.getColor(R$styleable.BadgeTextView_badgeColor, 0);
                this.e = obtainStyledAttributes.getBoolean(R$styleable.BadgeTextView_showBadge, this.e);
            } catch (Exception unused) {
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
            obtainStyledAttributes.recycle();
        }
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setColor(this.b);
    }

    private boolean h() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    public final void d(Canvas canvas) {
        int paddingLeft;
        if (!this.e) {
            return;
        }
        Layout layout = getLayout();
        if (layout.getLineCount() == 0) {
            return;
        }
        int lineTop = ((layout.getLineTop(0) + layout.getLineBottom(0)) / 2) + getPaddingTop();
        if (h()) {
            paddingLeft = (getWidth() - getPaddingStart()) - this.a;
        } else {
            paddingLeft = getPaddingLeft() + this.a;
        }
        canvas.drawCircle(paddingLeft, lineTop, this.a, this.d);
    }

    public final SpannableString f(String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new LeadingMarginSpan.Standard(this.c, 0), 0, str.length(), 17);
        return spannableString;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    public void setShowBadge(boolean z, String str) {
        this.e = z;
        if (z && str != null) {
            setText(f(str));
        } else {
            setText(str);
        }
    }

    public BadgeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 5;
        this.c = 10;
        this.e = true;
        g(context, attributeSet);
    }

    public BadgeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 5;
        this.c = 10;
        this.e = true;
        g(context, attributeSet);
    }
}
