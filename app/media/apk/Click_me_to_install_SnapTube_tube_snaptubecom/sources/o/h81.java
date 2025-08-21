package o;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import coil.size.Scale;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class h81 extends Drawable implements Drawable.Callback, Animatable {
    public static final a m = new a(null);
    public final Scale a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final List e;
    public final int f;
    public final int g;
    public Drawable h;
    public final Drawable i;
    public long j;
    public int k;
    public int l;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public h81(Drawable drawable, Drawable drawable2, Scale scale, int i, boolean z, boolean z2) {
        Integer valueOf;
        Integer valueOf2;
        Integer valueOf3;
        Integer valueOf4;
        Drawable mutate;
        boolean z3;
        cr3.f(scale, "scale");
        this.a = scale;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = new ArrayList();
        if (drawable == null) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(drawable.getIntrinsicWidth());
        }
        if (drawable2 == null) {
            valueOf2 = null;
        } else {
            valueOf2 = Integer.valueOf(drawable2.getIntrinsicWidth());
        }
        this.f = a(valueOf, valueOf2);
        if (drawable == null) {
            valueOf3 = null;
        } else {
            valueOf3 = Integer.valueOf(drawable.getIntrinsicHeight());
        }
        if (drawable2 == null) {
            valueOf4 = null;
        } else {
            valueOf4 = Integer.valueOf(drawable2.getIntrinsicHeight());
        }
        this.g = a(valueOf3, valueOf4);
        if (drawable == null) {
            mutate = null;
        } else {
            mutate = drawable.mutate();
        }
        this.h = mutate;
        Drawable mutate2 = drawable2 != null ? drawable2.mutate() : null;
        this.i = mutate2;
        this.k = 255;
        if (i > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            Drawable drawable3 = this.h;
            if (drawable3 != null) {
                drawable3.setCallback(this);
            }
            if (mutate2 != null) {
                mutate2.setCallback(this);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("durationMillis must be > 0.".toString());
    }

    public final int a(Integer num, Integer num2) {
        int intValue;
        int i = -1;
        if (!this.d) {
            if (num != null && num.intValue() == -1) {
                return -1;
            }
            if (num2 != null && num2.intValue() == -1) {
                return -1;
            }
        }
        if (num == null) {
            intValue = -1;
        } else {
            intValue = num.intValue();
        }
        if (num2 != null) {
            i = num2.intValue();
        }
        return Math.max(intValue, i);
    }

    public final void b() {
        this.l = 2;
        this.h = null;
        List list = this.e;
        int size = list.size() - 1;
        if (size >= 0) {
            int i = 0;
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

    public void c(ei eiVar) {
        cr3.f(eiVar, "callback");
        this.e.add(eiVar);
    }

    public boolean d(ei eiVar) {
        cr3.f(eiVar, "callback");
        return this.e.remove(eiVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        int save;
        Drawable drawable;
        cr3.f(canvas, "canvas");
        int i = this.l;
        if (i == 0) {
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                drawable2.setAlpha(this.k);
                save = canvas.save();
                try {
                    drawable2.draw(canvas);
                } finally {
                }
            }
        } else if (i == 2) {
            Drawable drawable3 = this.i;
            if (drawable3 != null) {
                drawable3.setAlpha(this.k);
                save = canvas.save();
                try {
                    drawable3.draw(canvas);
                } finally {
                }
            }
        } else {
            double uptimeMillis = (SystemClock.uptimeMillis() - this.j) / this.b;
            double i2 = tb6.i(uptimeMillis, 0.0d, 1.0d);
            int i3 = this.k;
            int i4 = (int) (i2 * i3);
            if (this.c) {
                i3 -= i4;
            }
            if (uptimeMillis >= 1.0d) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (drawable = this.h) != null) {
                drawable.setAlpha(i3);
                save = canvas.save();
                try {
                    drawable.draw(canvas);
                } finally {
                }
            }
            Drawable drawable4 = this.i;
            if (drawable4 != null) {
                drawable4.setAlpha(i4);
                save = canvas.save();
                try {
                    drawable4.draw(canvas);
                } finally {
                }
            }
            if (z) {
                b();
            } else {
                invalidateSelf();
            }
        }
    }

    public final void e(Drawable drawable, Rect rect) {
        cr3.f(drawable, "drawable");
        cr3.f(rect, "targetBounds");
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            int width = rect.width();
            int height = rect.height();
            double d = je1.d(intrinsicWidth, intrinsicHeight, width, height, this.a);
            double d2 = 2;
            int a2 = bj4.a((width - (intrinsicWidth * d)) / d2);
            int a3 = bj4.a((height - (d * intrinsicHeight)) / d2);
            drawable.setBounds(rect.left + a2, rect.top + a3, rect.right - a2, rect.bottom - a3);
            return;
        }
        drawable.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.k;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        ColorFilter colorFilter;
        Drawable drawable;
        int i = this.l;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 || (drawable = this.i) == null) {
                    return null;
                }
                return drawable.getColorFilter();
            }
            Drawable drawable2 = this.i;
            if (drawable2 == null) {
                colorFilter = null;
            } else {
                colorFilter = drawable2.getColorFilter();
            }
            if (colorFilter == null) {
                Drawable drawable3 = this.h;
                if (drawable3 == null) {
                    return null;
                }
                return drawable3.getColorFilter();
            }
            return colorFilter;
        }
        Drawable drawable4 = this.h;
        if (drawable4 == null) {
            return null;
        }
        return drawable4.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.h;
        Drawable drawable2 = this.i;
        int i = this.l;
        if (i == 0) {
            if (drawable == null) {
                return -2;
            }
            return drawable.getOpacity();
        } else if (i == 2) {
            if (drawable2 == null) {
                return -2;
            }
            return drawable2.getOpacity();
        } else if (drawable != null && drawable2 != null) {
            return Drawable.resolveOpacity(drawable.getOpacity(), drawable2.getOpacity());
        } else {
            if (drawable != null) {
                return drawable.getOpacity();
            }
            if (drawable2 == null) {
                return -2;
            }
            return drawable2.getOpacity();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        cr3.f(drawable, "who");
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        if (this.l == 1) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        cr3.f(rect, "bounds");
        Drawable drawable = this.h;
        if (drawable != null) {
            e(drawable, rect);
        }
        Drawable drawable2 = this.i;
        if (drawable2 != null) {
            e(drawable2, rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean level;
        boolean level2;
        Drawable drawable = this.h;
        if (drawable == null) {
            level = false;
        } else {
            level = drawable.setLevel(i);
        }
        Drawable drawable2 = this.i;
        if (drawable2 == null) {
            level2 = false;
        } else {
            level2 = drawable2.setLevel(i);
        }
        if (!level && !level2) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean state;
        boolean state2;
        cr3.f(iArr, RemoteConfigConstants$ResponseFieldKey.STATE);
        Drawable drawable = this.h;
        if (drawable == null) {
            state = false;
        } else {
            state = drawable.setState(iArr);
        }
        Drawable drawable2 = this.i;
        if (drawable2 == null) {
            state2 = false;
        } else {
            state2 = drawable2.setState(iArr);
        }
        if (!state && !state2) {
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        cr3.f(drawable, "who");
        cr3.f(runnable, "what");
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        boolean z = false;
        if (i >= 0 && i <= 255) {
            z = true;
        }
        if (z) {
            this.k = i;
            return;
        }
        throw new IllegalArgumentException(cr3.o("Invalid alpha: ", Integer.valueOf(i)).toString());
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        Drawable drawable2 = this.i;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setTint(i);
        }
        Drawable drawable2 = this.i;
        if (drawable2 != null) {
            drawable2.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintBlendMode(BlendMode blendMode) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setTintBlendMode(blendMode);
        }
        Drawable drawable2 = this.i;
        if (drawable2 != null) {
            drawable2.setTintBlendMode(blendMode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
        Drawable drawable2 = this.i;
        if (drawable2 != null) {
            drawable2.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setTintMode(mode);
        }
        Drawable drawable2 = this.i;
        if (drawable2 != null) {
            drawable2.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Animatable animatable;
        Drawable drawable = this.h;
        Animatable animatable2 = null;
        if (drawable instanceof Animatable) {
            animatable = (Animatable) drawable;
        } else {
            animatable = null;
        }
        if (animatable != null) {
            animatable.start();
        }
        Drawable drawable2 = this.i;
        if (drawable2 instanceof Animatable) {
            animatable2 = (Animatable) drawable2;
        }
        if (animatable2 != null) {
            animatable2.start();
        }
        if (this.l != 0) {
            return;
        }
        this.l = 1;
        this.j = SystemClock.uptimeMillis();
        List list = this.e;
        int size = list.size() - 1;
        if (size >= 0) {
            int i = 0;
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
        Animatable animatable;
        Drawable drawable = this.h;
        Animatable animatable2 = null;
        if (drawable instanceof Animatable) {
            animatable = (Animatable) drawable;
        } else {
            animatable = null;
        }
        if (animatable != null) {
            animatable.stop();
        }
        Drawable drawable2 = this.i;
        if (drawable2 instanceof Animatable) {
            animatable2 = (Animatable) drawable2;
        }
        if (animatable2 != null) {
            animatable2.stop();
        }
        if (this.l != 2) {
            b();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        cr3.f(drawable, "who");
        cr3.f(runnable, "what");
        unscheduleSelf(runnable);
    }
}
