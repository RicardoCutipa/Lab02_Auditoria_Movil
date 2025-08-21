package com.snaptube.mixed_list.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.DyAppCompatTextView;
import com.snaptube.mixed_list.R$styleable;
/* loaded from: classes3.dex */
public class ReadMoreTextView extends DyAppCompatTextView implements Runnable {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public String f;
    public CharSequence g;
    public boolean h;
    public final ClickableSpan i;

    /* loaded from: classes3.dex */
    public class a extends ClickableSpan {
        public a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ReadMoreTextView readMoreTextView = ReadMoreTextView.this;
            readMoreTextView.e = !readMoreTextView.e;
            ReadMoreTextView readMoreTextView2 = ReadMoreTextView.this;
            readMoreTextView2.setText(readMoreTextView2.g);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(ReadMoreTextView.this.a);
        }
    }

    /* loaded from: classes3.dex */
    public static class b extends LinkMovementMethod {
        public static b a;

        public static b a() {
            if (a == null) {
                a = new b();
            }
            return a;
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0 && action != 1) {
                return Touch.onTouchEvent(textView, spannable, motionEvent);
            }
            int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
            int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = x + textView.getScrollX();
            int scrollY = y + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            Object[] objArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (objArr.length != 0) {
                if (action == 1) {
                    objArr[0].onClick(textView);
                } else {
                    Selection.setSelection(spannable, spannable.getSpanStart(objArr[0]), spannable.getSpanEnd(objArr[0]));
                }
                if (textView instanceof ReadMoreTextView) {
                    ((ReadMoreTextView) textView).h = true;
                }
                return true;
            }
            Selection.removeSelection(spannable);
            Touch.onTouchEvent(textView, spannable, motionEvent);
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public static final class c extends SpannableStringBuilder {
        public c() {
        }
    }

    public ReadMoreTextView(Context context) {
        this(context, null);
    }

    public CharSequence getRealText() {
        return super.getText();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public CharSequence getText() {
        return this.g;
    }

    public final void j() {
        if (!this.e) {
            return;
        }
        int i = this.b;
        if (i != 0) {
            if (i == 1) {
                l();
                return;
            }
            return;
        }
        k();
    }

    public final void k() {
        if (TextUtils.isEmpty(this.g) || this.g.length() <= this.d) {
            return;
        }
        c cVar = new c();
        cVar.append(this.g.subSequence(0, this.d));
        cVar.append((CharSequence) this.f);
        ClickableSpan clickableSpan = this.i;
        int i = this.d;
        cVar.setSpan(clickableSpan, i, this.f.length() + i, 17);
        setText(cVar);
        post(this);
    }

    public final void l() {
        Layout layout = getLayout();
        if (layout == null || layout.getLineCount() <= this.c) {
            return;
        }
        c cVar = new c();
        int lineStart = layout.getLineStart(this.c);
        int length = lineStart - this.f.length();
        cVar.append(this.g.subSequence(0, lineStart - this.f.length()));
        cVar.append((CharSequence) this.f);
        cVar.setSpan(this.i, length, this.f.length() + length, 17);
        setText(cVar);
        post(this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        j();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.h = false;
        super.onTouchEvent(motionEvent);
        return this.h;
    }

    @Override // java.lang.Runnable
    public void run() {
        requestLayout();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        if (charSequence instanceof c) {
            return;
        }
        this.g = charSequence;
    }

    public ReadMoreTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ReadMoreTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        String str;
        this.i = new a();
        this.e = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ReadMoreTextView, i, 0);
        try {
            this.f = obtainStyledAttributes.getString(R$styleable.ReadMoreTextView_trimExpandedText);
            this.a = obtainStyledAttributes.getColor(R$styleable.ReadMoreTextView_clickableTextColor, -16776961);
            this.b = obtainStyledAttributes.getInteger(R$styleable.ReadMoreTextView_trimMode, 0);
            this.c = obtainStyledAttributes.getInteger(R$styleable.ReadMoreTextView_trimLines, Integer.MAX_VALUE);
            this.d = obtainStyledAttributes.getInteger(R$styleable.ReadMoreTextView_trimLength, Integer.MAX_VALUE);
            obtainStyledAttributes.recycle();
            if (TextUtils.isEmpty(this.f)) {
                str = "";
            } else {
                str = "..." + this.f;
            }
            this.f = str;
            this.f = str.toLowerCase();
            setMovementMethod(b.a());
            setFocusable(false);
            setLongClickable(false);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
