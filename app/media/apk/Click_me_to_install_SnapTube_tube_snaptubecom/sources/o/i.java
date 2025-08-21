package o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PostProcessor;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.os.Build;
import coil.transform.PixelOpacity;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes.dex */
public abstract class i {

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PixelOpacity.valuesCustom().length];
            iArr[PixelOpacity.UNCHANGED.ordinal()] = 1;
            iArr[PixelOpacity.TRANSLUCENT.ordinal()] = 2;
            iArr[PixelOpacity.OPAQUE.ordinal()] = 3;
            a = iArr;
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends Animatable2.AnimationCallback {
        public final /* synthetic */ tu2 a;
        public final /* synthetic */ tu2 b;

        public b(tu2 tu2Var, tu2 tu2Var2) {
            this.a = tu2Var;
            this.b = tu2Var2;
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            tu2 tu2Var = this.b;
            if (tu2Var != null) {
                tu2Var.invoke();
            }
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            tu2 tu2Var = this.a;
            if (tu2Var != null) {
                tu2Var.invoke();
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends ei {
        public final /* synthetic */ tu2 a;
        public final /* synthetic */ tu2 b;

        public c(tu2 tu2Var, tu2 tu2Var2) {
            this.a = tu2Var;
            this.b = tu2Var2;
        }

        @Override // o.ei
        public void a(Drawable drawable) {
            tu2 tu2Var = this.b;
            if (tu2Var != null) {
                tu2Var.invoke();
            }
        }

        @Override // o.ei
        public void b(Drawable drawable) {
            tu2 tu2Var = this.a;
            if (tu2Var != null) {
                tu2Var.invoke();
            }
        }
    }

    public static final Animatable2.AnimationCallback b(tu2 tu2Var, tu2 tu2Var2) {
        return g.a(new b(tu2Var, tu2Var2));
    }

    public static final ei c(tu2 tu2Var, tu2 tu2Var2) {
        return new c(tu2Var, tu2Var2);
    }

    public static final PostProcessor d(final yi yiVar) {
        cr3.f(yiVar, "<this>");
        return new PostProcessor() { // from class: o.h
            @Override // android.graphics.PostProcessor
            public final int onPostProcess(Canvas canvas) {
                int e;
                e = i.e(yi.this, canvas);
                return e;
            }
        };
    }

    public static final int e(yi yiVar, Canvas canvas) {
        cr3.f(yiVar, "$this_asPostProcessor");
        cr3.f(canvas, "canvas");
        return f(yiVar.transform(canvas));
    }

    public static final int f(PixelOpacity pixelOpacity) {
        cr3.f(pixelOpacity, "<this>");
        int i = a.a[pixelOpacity.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return -1;
                }
                throw new NoWhenBranchMatchedException();
            }
            return -3;
        }
        return 0;
    }

    public static final boolean g(Bitmap.Config config) {
        Bitmap.Config config2;
        cr3.f(config, "<this>");
        if (Build.VERSION.SDK_INT >= 26) {
            config2 = Bitmap.Config.HARDWARE;
            if (config == config2) {
                return true;
            }
        }
        return false;
    }
}
