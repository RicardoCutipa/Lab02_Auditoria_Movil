package com.phoenix.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.widget.DyAppCompatTextView;
import com.snaptube.premium.base.ui.R$color;
/* loaded from: classes3.dex */
public class BadgeTabView extends DyAppCompatTextView {
    public Paint a;
    public int b;
    public int c;
    public int d;
    public boolean e;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ Drawable a;
        public final /* synthetic */ int b;

        public a(Drawable drawable, int i) {
            this.a = drawable;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Drawable drawable = this.a;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.a.getMinimumHeight());
                BadgeTabView.this.setCompoundDrawablePadding(this.b);
                float width = ((BadgeTabView.this.getWidth() - this.b) - this.a.getIntrinsicWidth()) - BadgeTabView.this.getPaint().measureText(BadgeTabView.this.getText().toString());
                BadgeTabView.this.setPadding(0, 0, (int) width, 0);
                BadgeTabView.this.setTranslationX(width / 2.0f);
            }
            BadgeTabView.this.setCompoundDrawables(null, null, this.a, null);
        }
    }

    public BadgeTabView(Context context) {
        this(context, null);
    }

    private int getTextWidth() {
        CharSequence text = getText();
        if (TextUtils.isEmpty(text)) {
            return 0;
        }
        Rect rect = new Rect();
        getPaint().getTextBounds(text.toString(), 0, text.length(), rect);
        return rect.width();
    }

    public final void d(Canvas canvas) {
        int measuredWidth;
        int i;
        if (!this.e) {
            return;
        }
        int textWidth = getTextWidth();
        int lineHeight = getLineHeight();
        if (getMeasuredWidth() <= textWidth || (measuredWidth = (getMeasuredWidth() - textWidth) / 2) < this.c * 2) {
            return;
        }
        int i2 = this.b;
        if (measuredWidth <= i2 * 2) {
            i2 = measuredWidth / 2;
            i = 0;
        } else {
            int i3 = this.d;
            if (measuredWidth <= (i2 * 2) + i3) {
                i = measuredWidth - (i2 * 2);
            } else {
                i = i3;
            }
        }
        canvas.drawCircle((getMeasuredWidth() / 2) + (textWidth / 2) + i + i2, (getMeasuredHeight() / 2) - (lineHeight / 2), i2, this.a);
    }

    public boolean f() {
        return this.e;
    }

    public void g(boolean z) {
        this.e = z;
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    public void setIcon(Drawable drawable, @Px int i) {
        post(new a(drawable, i));
    }

    public BadgeTabView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BadgeTabView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setLines(1);
        setGravity(17);
        this.e = false;
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setColor(getResources().getColor(R$color.icon_tab_badge_color));
        this.a.setStyle(Paint.Style.FILL);
        this.b = (int) TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
        this.c = (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics());
        this.d = (int) TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
    }
}
