package o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import coil.size.Scale;
import coil.transform.PixelOpacity;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class tv4 extends Drawable implements Animatable {
    public static final a x = new a(null);
    public final Movie a;
    public final ma0 b;
    public final Bitmap.Config c;
    public final Scale d;
    public final Paint e;
    public final List f;
    public final Rect g;
    public final Rect h;
    public Canvas i;
    public Bitmap j;
    public float k;
    public float l;
    public float m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f660o;
    public long p;
    public long q;
    public int r;
    public int s;
    public yi t;
    public Picture u;
    public PixelOpacity v;
    public boolean w;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public tv4(Movie movie, ma0 ma0Var, Bitmap.Config config, Scale scale) {
        cr3.f(movie, "movie");
        cr3.f(ma0Var, "pool");
        cr3.f(config, "config");
        cr3.f(scale, "scale");
        this.a = movie;
        this.b = ma0Var;
        this.c = config;
        this.d = scale;
        this.e = new Paint(3);
        this.f = new ArrayList();
        this.g = new Rect();
        this.h = new Rect();
        this.k = 1.0f;
        this.l = 1.0f;
        this.r = -1;
        this.v = PixelOpacity.UNCHANGED;
        if (!i.g(config)) {
            return;
        }
        throw new IllegalArgumentException("Bitmap config must not be hardware.".toString());
    }

    public final void a(Canvas canvas) {
        Canvas canvas2 = this.i;
        Bitmap bitmap = this.j;
        if (canvas2 != null && bitmap != null) {
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
            int save = canvas2.save();
            try {
                float f = this.k;
                canvas2.scale(f, f);
                this.a.draw(canvas2, 0.0f, 0.0f, this.e);
                Picture picture = this.u;
                if (picture != null) {
                    picture.draw(canvas2);
                }
                canvas2.restoreToCount(save);
                int save2 = canvas.save();
                try {
                    canvas.translate(this.m, this.n);
                    float f2 = this.l;
                    canvas.scale(f2, f2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.e);
                } finally {
                    canvas.restoreToCount(save2);
                }
            } catch (Throwable th) {
                canvas2.restoreToCount(save);
                throw th;
            }
        }
    }

    public final Rect b(Canvas canvas) {
        Rect rect = this.h;
        rect.set(0, 0, canvas.getWidth(), canvas.getHeight());
        return rect;
    }

    public void c(ei eiVar) {
        cr3.f(eiVar, "callback");
        this.f.add(eiVar);
    }

    public final void d(yi yiVar) {
        this.t = yiVar;
        if (yiVar != null && this.a.width() > 0 && this.a.height() > 0) {
            Picture picture = new Picture();
            Canvas beginRecording = picture.beginRecording(this.a.width(), this.a.height());
            cr3.e(beginRecording, "picture.beginRecording(movie.width(), movie.height())");
            this.v = yiVar.transform(beginRecording);
            picture.endRecording();
            this.u = picture;
            this.w = true;
        } else {
            this.u = null;
            this.v = PixelOpacity.UNCHANGED;
            this.w = false;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        cr3.f(canvas, "canvas");
        boolean g = g();
        if (this.w) {
            f(b(canvas));
            int save = canvas.save();
            try {
                float f = 1 / this.k;
                canvas.scale(f, f);
                a(canvas);
            } finally {
                canvas.restoreToCount(save);
            }
        } else {
            Rect bounds = getBounds();
            cr3.e(bounds, "bounds");
            f(bounds);
            a(canvas);
        }
        if (this.f660o && g) {
            invalidateSelf();
        } else {
            stop();
        }
    }

    public final void e(int i) {
        boolean z;
        if (i >= -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.r = i;
            return;
        }
        throw new IllegalArgumentException(cr3.o("Invalid repeatCount: ", Integer.valueOf(i)).toString());
    }

    public final void f(Rect rect) {
        if (cr3.a(this.g, rect)) {
            return;
        }
        this.g.set(rect);
        int width = rect.width();
        int height = rect.height();
        int width2 = this.a.width();
        int height2 = this.a.height();
        if (width2 > 0 && height2 > 0) {
            je1 je1Var = je1.a;
            double d = je1.d(width2, height2, width, height, this.d);
            if (!this.w) {
                d = tb6.e(d, 1.0d);
            }
            float f = (float) d;
            this.k = f;
            int i = (int) (width2 * f);
            int i2 = (int) (f * height2);
            Bitmap bitmap = this.b.get(i, i2, this.c);
            Bitmap bitmap2 = this.j;
            if (bitmap2 != null) {
                this.b.b(bitmap2);
            }
            this.j = bitmap;
            this.i = new Canvas(bitmap);
            if (this.w) {
                this.l = 1.0f;
                this.m = 0.0f;
                this.n = 0.0f;
                return;
            }
            float d2 = (float) je1.d(i, i2, width, height, this.d);
            this.l = d2;
            float f2 = width - (i * d2);
            float f3 = 2;
            this.m = rect.left + (f2 / f3);
            this.n = rect.top + ((height - (d2 * i2)) / f3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g() {
        boolean z;
        int duration = this.a.duration();
        int i = 0;
        if (duration == 0) {
            z = 0;
        } else {
            if (this.f660o) {
                this.q = SystemClock.uptimeMillis();
            }
            int i2 = (int) (this.q - this.p);
            int i3 = i2 / duration;
            this.s = i3;
            int i4 = this.r;
            i = (i4 == -1 || i3 <= i4) ? 1 : 1;
            if (i != 0) {
                duration = i2 - (i3 * duration);
            }
            int i5 = i;
            i = duration;
            z = i5;
        }
        this.a.setTime(i);
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.a.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        PixelOpacity pixelOpacity;
        if (this.e.getAlpha() == 255 && ((pixelOpacity = this.v) == PixelOpacity.OPAQUE || (pixelOpacity == PixelOpacity.UNCHANGED && this.a.isOpaque()))) {
            return -1;
        }
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f660o;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        boolean z = false;
        if (i >= 0 && i <= 255) {
            z = true;
        }
        if (z) {
            this.e.setAlpha(i);
            return;
        }
        throw new IllegalArgumentException(cr3.o("Invalid alpha: ", Integer.valueOf(i)).toString());
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.e.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f660o) {
            return;
        }
        this.f660o = true;
        int i = 0;
        this.s = 0;
        this.p = SystemClock.uptimeMillis();
        List list = this.f;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                ((ei) list.get(i)).b(this);
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (!this.f660o) {
            return;
        }
        int i = 0;
        this.f660o = false;
        List list = this.f;
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i2 = i + 1;
            ((ei) list.get(i)).a(this);
            if (i2 <= size) {
                i = i2;
            } else {
                return;
            }
        }
    }
}
