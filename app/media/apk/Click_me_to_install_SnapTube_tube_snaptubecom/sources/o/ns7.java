package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.text.CaptionStyleCompat;
import com.google.android.exoplayer2.text.Cue;
/* loaded from: classes2.dex */
public final class ns7 {
    public float A;
    public float B;
    public int C;
    public int D;
    public int E;
    public int F;
    public StaticLayout G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public Rect L;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final TextPaint f;
    public final Paint g;
    public final Paint h;
    public CharSequence i;
    public Layout.Alignment j;
    public Bitmap k;
    public float l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public float f612o;
    public int p;
    public float q;
    public float r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public float z;

    public ns7(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.a = round;
        this.b = round;
        this.c = round;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2 && (charSequence == null || !charSequence.equals(charSequence2))) {
            return false;
        }
        return true;
    }

    public void b(Cue cue, boolean z, boolean z2, CaptionStyleCompat captionStyleCompat, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        boolean z3;
        int i5;
        if (cue.c == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (TextUtils.isEmpty(cue.a)) {
                return;
            }
            if (cue.k && z) {
                i5 = cue.l;
            } else {
                i5 = captionStyleCompat.c;
            }
        } else {
            i5 = ViewCompat.MEASURED_STATE_MASK;
        }
        if (a(this.i, cue.a) && ni8.e(this.j, cue.b) && this.k == cue.c && this.l == cue.d && this.m == cue.e && ni8.e(Integer.valueOf(this.n), Integer.valueOf(cue.f)) && this.f612o == cue.g && ni8.e(Integer.valueOf(this.p), Integer.valueOf(cue.h)) && this.q == cue.i && this.r == cue.j && this.s == z && this.t == z2 && this.u == captionStyleCompat.a && this.v == captionStyleCompat.b && this.w == i5 && this.y == captionStyleCompat.d && this.x == captionStyleCompat.e && ni8.e(this.f.getTypeface(), captionStyleCompat.f) && this.z == f && this.A == f2 && this.B == f3 && this.C == i && this.D == i2 && this.E == i3 && this.F == i4) {
            d(canvas, z3);
            return;
        }
        this.i = cue.a;
        this.j = cue.b;
        this.k = cue.c;
        this.l = cue.d;
        this.m = cue.e;
        this.n = cue.f;
        this.f612o = cue.g;
        this.p = cue.h;
        this.q = cue.i;
        this.r = cue.j;
        this.s = z;
        this.t = z2;
        this.u = captionStyleCompat.a;
        this.v = captionStyleCompat.b;
        this.w = i5;
        this.y = captionStyleCompat.d;
        this.x = captionStyleCompat.e;
        this.f.setTypeface(captionStyleCompat.f);
        this.z = f;
        this.A = f2;
        this.B = f3;
        this.C = i;
        this.D = i2;
        this.E = i3;
        this.F = i4;
        if (z3) {
            ju.e(this.i);
            g();
        } else {
            ju.e(this.k);
            f();
        }
        d(canvas, z3);
    }

    public final void c(Canvas canvas) {
        canvas.drawBitmap(this.k, (Rect) null, this.L, this.h);
    }

    public final void d(Canvas canvas, boolean z) {
        if (z) {
            e(canvas);
            return;
        }
        ju.e(this.L);
        ju.e(this.k);
        c(canvas);
    }

    public final void e(Canvas canvas) {
        int i;
        StaticLayout staticLayout = this.G;
        StaticLayout staticLayout2 = this.H;
        if (staticLayout != null && staticLayout2 != null) {
            int save = canvas.save();
            canvas.translate(this.I, this.J);
            if (Color.alpha(this.w) > 0) {
                this.g.setColor(this.w);
                canvas.drawRect(-this.K, 0.0f, staticLayout.getWidth() + this.K, staticLayout.getHeight(), this.g);
            }
            int i2 = this.y;
            boolean z = true;
            if (i2 == 1) {
                this.f.setStrokeJoin(Paint.Join.ROUND);
                this.f.setStrokeWidth(this.a);
                this.f.setColor(this.x);
                this.f.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout2.draw(canvas);
            } else if (i2 == 2) {
                TextPaint textPaint = this.f;
                float f = this.b;
                float f2 = this.c;
                textPaint.setShadowLayer(f, f2, f2, this.x);
            } else if (i2 == 3 || i2 == 4) {
                if (i2 != 3) {
                    z = false;
                }
                int i3 = -1;
                if (z) {
                    i = -1;
                } else {
                    i = this.x;
                }
                if (z) {
                    i3 = this.x;
                }
                float f3 = this.b / 2.0f;
                this.f.setColor(this.u);
                this.f.setStyle(Paint.Style.FILL);
                float f4 = -f3;
                this.f.setShadowLayer(this.b, f4, f4, i);
                staticLayout2.draw(canvas);
                this.f.setShadowLayer(this.b, f3, f3, i3);
            }
            this.f.setColor(this.u);
            this.f.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(save);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            r7 = this;
            android.graphics.Bitmap r0 = r7.k
            int r1 = r7.E
            int r2 = r7.C
            int r1 = r1 - r2
            int r3 = r7.F
            int r4 = r7.D
            int r3 = r3 - r4
            float r2 = (float) r2
            float r1 = (float) r1
            float r5 = r7.f612o
            float r5 = r5 * r1
            float r2 = r2 + r5
            float r4 = (float) r4
            float r3 = (float) r3
            float r5 = r7.l
            float r5 = r5 * r3
            float r4 = r4 + r5
            float r5 = r7.q
            float r1 = r1 * r5
            int r1 = java.lang.Math.round(r1)
            float r5 = r7.r
            r6 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 == 0) goto L32
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
            goto L44
        L32:
            float r3 = (float) r1
            int r5 = r0.getHeight()
            float r5 = (float) r5
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r3 = r3 * r5
            int r0 = java.lang.Math.round(r3)
        L44:
            int r3 = r7.p
            r5 = 1
            r6 = 2
            if (r3 != r6) goto L4d
            float r3 = (float) r1
        L4b:
            float r2 = r2 - r3
            goto L53
        L4d:
            if (r3 != r5) goto L53
            int r3 = r1 / 2
            float r3 = (float) r3
            goto L4b
        L53:
            int r2 = java.lang.Math.round(r2)
            int r3 = r7.n
            if (r3 != r6) goto L5e
            float r3 = (float) r0
        L5c:
            float r4 = r4 - r3
            goto L64
        L5e:
            if (r3 != r5) goto L64
            int r3 = r0 / 2
            float r3 = (float) r3
            goto L5c
        L64:
            int r3 = java.lang.Math.round(r4)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r1 = r1 + r2
            int r0 = r0 + r3
            r4.<init>(r2, r3, r1, r0)
            r7.L = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ns7.f():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012c A[LOOP:1: B:42:0x012a->B:43:0x012c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ns7.g():void");
    }
}
