package com.google.android.material.circularreveal;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.circularreveal.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.cj4;
/* loaded from: classes2.dex */
public class CircularRevealHelper {
    public static final int j = 2;
    public final a a;
    public final View b;
    public final Path c;
    public final Paint d;
    public final Paint e;
    public b.e f;
    public Drawable g;
    public boolean h;
    public boolean i;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Strategy {
    }

    /* loaded from: classes2.dex */
    public interface a {
        void f(Canvas canvas);

        boolean g();
    }

    public CircularRevealHelper(a aVar) {
        this.a = aVar;
        View view = (View) aVar;
        this.b = view;
        view.setWillNotDraw(false);
        this.c = new Path();
        this.d = new Paint(7);
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(0);
    }

    public void a() {
        if (j == 0) {
            this.h = true;
            this.i = false;
            this.b.buildDrawingCache();
            Bitmap drawingCache = this.b.getDrawingCache();
            if (drawingCache == null && this.b.getWidth() != 0 && this.b.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.b.getWidth(), this.b.getHeight(), Bitmap.Config.ARGB_8888);
                this.b.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.d;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.h = false;
            this.i = true;
        }
    }

    public void b() {
        if (j == 0) {
            this.i = false;
            this.b.destroyDrawingCache();
            this.d.setShader(null);
            this.b.invalidate();
        }
    }

    public void c(Canvas canvas) {
        if (n()) {
            int i = j;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        this.a.f(canvas);
                        if (p()) {
                            canvas.drawRect(0.0f, 0.0f, this.b.getWidth(), this.b.getHeight(), this.e);
                        }
                    } else {
                        throw new IllegalStateException("Unsupported strategy " + i);
                    }
                } else {
                    int save = canvas.save();
                    canvas.clipPath(this.c);
                    this.a.f(canvas);
                    if (p()) {
                        canvas.drawRect(0.0f, 0.0f, this.b.getWidth(), this.b.getHeight(), this.e);
                    }
                    canvas.restoreToCount(save);
                }
            } else {
                b.e eVar = this.f;
                canvas.drawCircle(eVar.a, eVar.b, eVar.c, this.d);
                if (p()) {
                    b.e eVar2 = this.f;
                    canvas.drawCircle(eVar2.a, eVar2.b, eVar2.c, this.e);
                }
            }
        } else {
            this.a.f(canvas);
            if (p()) {
                canvas.drawRect(0.0f, 0.0f, this.b.getWidth(), this.b.getHeight(), this.e);
            }
        }
        d(canvas);
    }

    public final void d(Canvas canvas) {
        if (o()) {
            Rect bounds = this.g.getBounds();
            float width = this.f.a - (bounds.width() / 2.0f);
            float height = this.f.b - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.g.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    public Drawable e() {
        return this.g;
    }

    public int f() {
        return this.e.getColor();
    }

    public final float g(b.e eVar) {
        return cj4.b(eVar.a, eVar.b, 0.0f, 0.0f, this.b.getWidth(), this.b.getHeight());
    }

    public b.e h() {
        b.e eVar = this.f;
        if (eVar == null) {
            return null;
        }
        b.e eVar2 = new b.e(eVar);
        if (eVar2.a()) {
            eVar2.c = g(eVar2);
        }
        return eVar2;
    }

    public final void i() {
        if (j == 1) {
            this.c.rewind();
            b.e eVar = this.f;
            if (eVar != null) {
                this.c.addCircle(eVar.a, eVar.b, eVar.c, Path.Direction.CW);
            }
        }
        this.b.invalidate();
    }

    public boolean j() {
        if (this.a.g() && !n()) {
            return true;
        }
        return false;
    }

    public void k(Drawable drawable) {
        this.g = drawable;
        this.b.invalidate();
    }

    public void l(int i) {
        this.e.setColor(i);
        this.b.invalidate();
    }

    public void m(b.e eVar) {
        if (eVar == null) {
            this.f = null;
        } else {
            b.e eVar2 = this.f;
            if (eVar2 == null) {
                this.f = new b.e(eVar);
            } else {
                eVar2.c(eVar);
            }
            if (cj4.c(eVar.c, g(eVar), 1.0E-4f)) {
                this.f.c = Float.MAX_VALUE;
            }
        }
        i();
    }

    public final boolean n() {
        boolean z;
        b.e eVar = this.f;
        if (eVar != null && !eVar.a()) {
            z = false;
        } else {
            z = true;
        }
        if (j == 0) {
            if (z || !this.i) {
                return false;
            }
            return true;
        }
        return !z;
    }

    public final boolean o() {
        if (!this.h && this.g != null && this.f != null) {
            return true;
        }
        return false;
    }

    public final boolean p() {
        if (!this.h && Color.alpha(this.e.getColor()) != 0) {
            return true;
        }
        return false;
    }
}
