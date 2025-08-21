package com.lwj.widget.viewpagerindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
/* loaded from: classes2.dex */
public class ViewPagerIndicator extends View {
    public Path a;
    public Paint b;
    public Paint c;
    public int d;
    public float e;
    public float f;
    public float g;
    public int h;
    public int i;
    public int j;
    public int k;
    public float l;
    public int m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f268o;
    public boolean p;
    public boolean q;
    public int r;

    /* loaded from: classes2.dex */
    public class a implements ViewPager.i {
        public int a = -1;
        public final /* synthetic */ ViewPager b;

        public a(ViewPager viewPager) {
            this.b = viewPager;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrolled(int i, float f, int i2) {
            if (!ViewPagerIndicator.this.q) {
                return;
            }
            int i3 = 0;
            if (ViewPagerIndicator.this.h() && ViewPagerIndicator.this.d > 0) {
                int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i4 == 0 && i2 == 0) ? ViewPagerIndicator.this.j(i) : ViewPagerIndicator.this.j(i + 1);
                if (i4 > 0) {
                    f = 1.0f - f;
                }
                if (i2 > 0) {
                    i2 = this.b.getWidth() - i2;
                }
                if (i < 0) {
                    i = 0;
                }
            }
            boolean z = ViewPagerIndicator.this.f268o;
            int i5 = this.a;
            int i6 = i2 / 10;
            if (i5 / 10 > i6) {
                z = false;
            } else if (i5 / 10 < i6) {
                z = true;
            }
            if (ViewPagerIndicator.this.d > 0 && !ViewPagerIndicator.this.p) {
                ViewPagerIndicator viewPagerIndicator = ViewPagerIndicator.this;
                viewPagerIndicator.i(f, i % viewPagerIndicator.d, z);
            } else if (ViewPagerIndicator.this.d > 0 && ViewPagerIndicator.this.p) {
                if (i == 0) {
                    i3 = ViewPagerIndicator.this.d - 1;
                } else if (i != ViewPagerIndicator.this.d + 1) {
                    i3 = i - 1;
                }
                ViewPagerIndicator.this.i(f, i3, z);
            }
            this.a = i2;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            int i2;
            if (ViewPagerIndicator.this.q) {
                return;
            }
            int f = ViewPagerIndicator.this.f(i);
            if (ViewPagerIndicator.this.d > 0 && !ViewPagerIndicator.this.p) {
                ViewPagerIndicator viewPagerIndicator = ViewPagerIndicator.this;
                viewPagerIndicator.i(0.0f, f % viewPagerIndicator.d, false);
            } else if (ViewPagerIndicator.this.d > 0 && ViewPagerIndicator.this.p) {
                if (f == 0) {
                    i2 = ViewPagerIndicator.this.d - 1;
                } else if (f == ViewPagerIndicator.this.d + 1) {
                    i2 = 0;
                } else {
                    i2 = f - 1;
                }
                ViewPagerIndicator.this.i(0.0f, i2, false);
            }
        }
    }

    public ViewPagerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = -1;
        k(context, attributeSet);
        this.c = new Paint();
        this.b = new Paint();
        this.a = new Path();
    }

    public int f(int i) {
        if (h() && this.d > 0) {
            return j(i);
        }
        return i;
    }

    public final void g() {
        this.b.setStyle(Paint.Style.FILL_AND_STROKE);
        this.b.setColor(this.h);
        this.b.setAntiAlias(true);
        this.b.setStrokeWidth(3.0f);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setColor(this.i);
        this.c.setAntiAlias(true);
        this.c.setStrokeWidth(3.0f);
    }

    public boolean h() {
        if (this.r == -1) {
            if (getResources().getBoolean(R.bool.is_right_to_left)) {
                this.r = 1;
            } else {
                this.r = 0;
            }
        }
        if (this.r != 1) {
            return false;
        }
        return true;
    }

    public void i(float f, int i, boolean z) {
        this.m = i;
        this.n = f;
        this.f268o = z;
        if (this.j == 2) {
            int i2 = this.d;
            if (i == i2 - 1 && !z) {
                this.g = this.l * f;
            }
            if (i == i2 - 1 && z) {
                this.g = f * this.l;
            } else {
                this.g = f * this.l;
            }
        }
        invalidate();
    }

    public final int j(int i) {
        return (this.d - i) - 1;
    }

    public final void k(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ViewPagerIndicator);
        this.h = obtainStyledAttributes.getColor(8, -1);
        this.i = obtainStyledAttributes.getColor(1, -3289651);
        float dimension = obtainStyledAttributes.getDimension(7, 20.0f);
        this.e = dimension;
        this.f = obtainStyledAttributes.getDimension(5, dimension * 2.0f);
        this.l = obtainStyledAttributes.getDimension(2, this.e * 3.0f);
        this.k = obtainStyledAttributes.getInteger(3, 0);
        this.j = obtainStyledAttributes.getInteger(4, 2);
        this.d = obtainStyledAttributes.getInteger(6, 0);
        this.q = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        invalidate();
    }

    public ViewPagerIndicator l(ViewPager viewPager, int i) {
        m(viewPager, i, false);
        return this;
    }

    public ViewPagerIndicator m(ViewPager viewPager, int i, boolean z) {
        this.d = i;
        this.p = z;
        viewPager.addOnPageChangeListener(new a(viewPager));
        return this;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        super.onDraw(canvas);
        if (this.d <= 0) {
            return;
        }
        int width = canvas.getWidth();
        canvas.translate(width / 2, canvas.getHeight() / 2);
        g();
        int i5 = this.k;
        if (i5 != 0) {
            if (i5 == 2) {
                if (this.j == 2) {
                    this.l = width / (this.d + 1);
                } else {
                    this.l = width / this.d;
                }
            }
        } else {
            this.l = this.e * 3.0f;
        }
        if (this.j == 2) {
            int i6 = this.m;
            if (i6 == this.d - 1) {
                float f = (-i) * 0.5f * this.l;
                float f2 = this.e;
                float f3 = f - f2;
                float f4 = (f2 * 2.0f) + f3 + this.g;
                RectF rectF = new RectF(f3, -f2, f4, f2);
                float f5 = this.e;
                canvas.drawRoundRect(rectF, f5, f5, this.c);
                int i7 = this.d;
                float f6 = this.l;
                float f7 = ((-i7) * 0.5f * f6) + (i7 * f6);
                float f8 = this.e;
                float f9 = f7 + f8;
                RectF rectF2 = new RectF(((f9 - (2.0f * f8)) - f6) + this.g, -f8, f9, f8);
                float f10 = this.e;
                canvas.drawRoundRect(rectF2, f10, f10, this.c);
                for (int i8 = 1; i8 < this.d; i8++) {
                    float f11 = this.e;
                    canvas.drawCircle((f4 - f11) + (i8 * this.l), 0.0f, f11, this.c);
                }
                return;
            }
            float f12 = this.l;
            float f13 = ((-i) * 0.5f * f12) + (i6 * f12);
            float f14 = this.e;
            float f15 = f13 - f14;
            RectF rectF3 = new RectF(f15, -f14, (((f14 * 2.0f) + f15) + f12) - this.g, f14);
            float f16 = this.e;
            canvas.drawRoundRect(rectF3, f16, f16, this.c);
            if (this.m < this.d - 1) {
                float f17 = this.l;
                float f18 = ((-i3) * 0.5f * f17) + ((i2 + 2) * f17);
                float f19 = this.e;
                float f20 = f18 + f19;
                RectF rectF4 = new RectF((f20 - (2.0f * f19)) - this.g, -f19, f20, f19);
                float f21 = this.e;
                canvas.drawRoundRect(rectF4, f21, f21, this.c);
            }
            int i9 = this.m + 3;
            while (true) {
                if (i9 > this.d) {
                    break;
                }
                float f22 = this.l;
                canvas.drawCircle(((-i4) * 0.5f * f22) + (i9 * f22), 0.0f, this.e, this.c);
                i9++;
            }
            for (int i10 = this.m - 1; i10 >= 0; i10--) {
                float f23 = this.l;
                canvas.drawCircle(((-this.d) * 0.5f * f23) + (i10 * f23), 0.0f, this.e, this.c);
            }
        }
    }
}
