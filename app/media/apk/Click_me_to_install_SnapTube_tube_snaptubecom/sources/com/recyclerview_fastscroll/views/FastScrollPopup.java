package com.recyclerview_fastscroll.views;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.core.view.ViewCompat;
import o.hj8;
/* loaded from: classes3.dex */
public class FastScrollPopup {
    public FastScrollRecyclerView a;
    public Resources b;
    public int c;
    public int d;
    public String l;
    public Paint m;
    public ObjectAnimator p;
    public boolean q;
    public int r;
    public int s;
    public Path e = new Path();
    public RectF f = new RectF();
    public int h = ViewCompat.MEASURED_STATE_MASK;
    public Rect i = new Rect();
    public Rect j = new Rect();
    public Rect k = new Rect();
    public Rect n = new Rect();

    /* renamed from: o  reason: collision with root package name */
    public float f358o = 1.0f;
    public Paint g = new Paint(1);

    public FastScrollPopup(Resources resources, FastScrollRecyclerView fastScrollRecyclerView) {
        this.b = resources;
        this.a = fastScrollRecyclerView;
        Paint paint = new Paint(1);
        this.m = paint;
        paint.setAlpha(0);
        k(hj8.c(this.b, 32.0f));
        e(hj8.b(this.b, 62.0f));
    }

    public void a(boolean z) {
        float f;
        long j;
        if (this.q != z) {
            this.q = z;
            ObjectAnimator objectAnimator = this.p;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", f);
            this.p = ofFloat;
            if (z) {
                j = 200;
            } else {
                j = 150;
            }
            ofFloat.setDuration(j);
            this.p.start();
        }
    }

    public final float[] b() {
        if (this.s == 1) {
            int i = this.d;
            return new float[]{i, i, i, i, i, i, i, i};
        } else if (hj8.a(this.b)) {
            int i2 = this.d;
            return new float[]{i2, i2, i2, i2, i2, i2, 0.0f, 0.0f};
        } else {
            int i3 = this.d;
            return new float[]{i3, i3, i3, i3, 0.0f, 0.0f, i3, i3};
        }
    }

    public void c(Canvas canvas) {
        float height;
        if (d()) {
            int save = canvas.save();
            Rect rect = this.k;
            canvas.translate(rect.left, rect.top);
            this.j.set(this.k);
            this.j.offsetTo(0, 0);
            this.e.reset();
            this.f.set(this.j);
            float[] b = b();
            if (this.r == 1) {
                Paint.FontMetrics fontMetrics = this.m.getFontMetrics();
                height = ((this.k.height() - fontMetrics.ascent) - fontMetrics.descent) / 2.0f;
            } else {
                height = (this.k.height() + this.n.height()) / 2.0f;
            }
            this.e.addRoundRect(this.f, b, Path.Direction.CW);
            this.g.setAlpha((int) (Color.alpha(this.h) * this.f358o));
            this.m.setAlpha((int) (this.f358o * 255.0f));
            canvas.drawPath(this.e, this.g);
            canvas.drawText(this.l, (this.k.width() - this.n.width()) / 2.0f, height, this.m);
            canvas.restoreToCount(save);
        }
    }

    public boolean d() {
        if (this.f358o > 0.0f && !TextUtils.isEmpty(this.l)) {
            return true;
        }
        return false;
    }

    public void e(int i) {
        this.c = i;
        this.d = i / 2;
        this.a.invalidate(this.k);
    }

    public void f(int i) {
        this.h = i;
        this.g.setColor(i);
        this.a.invalidate(this.k);
    }

    public void g(int i) {
        this.s = i;
    }

    @Keep
    public float getAlpha() {
        return this.f358o;
    }

    public void h(int i) {
        this.r = i;
    }

    public void i(String str) {
        if (!str.equals(this.l)) {
            this.l = str;
            this.m.getTextBounds(str, 0, str.length(), this.n);
            Rect rect = this.n;
            rect.right = (int) (rect.left + this.m.measureText(str));
        }
    }

    public void j(int i) {
        this.m.setColor(i);
        this.a.invalidate(this.k);
    }

    public void k(int i) {
        this.m.setTextSize(i);
        this.a.invalidate(this.k);
    }

    public void l(Typeface typeface) {
        this.m.setTypeface(typeface);
        this.a.invalidate(this.k);
    }

    public Rect m(FastScrollRecyclerView fastScrollRecyclerView, int i) {
        this.i.set(this.k);
        if (d()) {
            int scrollBarWidth = fastScrollRecyclerView.getScrollBarWidth();
            int round = Math.round((this.c - this.n.height()) / 10.0f);
            int i2 = this.c;
            int max = Math.max(i2, this.n.width() + (round * 10));
            if (this.s == 1) {
                this.k.left = (fastScrollRecyclerView.getWidth() - max) / 2;
                Rect rect = this.k;
                rect.right = rect.left + max;
                rect.top = (fastScrollRecyclerView.getHeight() - i2) / 2;
            } else {
                if (hj8.a(this.b)) {
                    this.k.left = fastScrollRecyclerView.getScrollBarWidth() * 2;
                    Rect rect2 = this.k;
                    rect2.right = rect2.left + max;
                } else {
                    this.k.right = fastScrollRecyclerView.getWidth() - (fastScrollRecyclerView.getScrollBarWidth() * 2);
                    Rect rect3 = this.k;
                    rect3.left = rect3.right - max;
                }
                this.k.top = (((fastScrollRecyclerView.getPaddingTop() - fastScrollRecyclerView.getPaddingBottom()) + i) - i2) + (fastScrollRecyclerView.getScrollBarThumbHeight() / 2);
                this.k.top = Math.max(fastScrollRecyclerView.getPaddingTop() + scrollBarWidth, Math.min(this.k.top, ((fastScrollRecyclerView.getPaddingTop() + fastScrollRecyclerView.getHeight()) - scrollBarWidth) - i2));
            }
            Rect rect4 = this.k;
            rect4.bottom = rect4.top + i2;
        } else {
            this.k.setEmpty();
        }
        this.i.union(this.k);
        return this.i;
    }

    @Keep
    public void setAlpha(float f) {
        this.f358o = f;
        this.a.invalidate(this.k);
    }
}
