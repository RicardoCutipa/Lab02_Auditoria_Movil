package o;

import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import coil.ImageLoader;
import coil.memory.BaseRequestDelegate;
import coil.memory.InvalidatableTargetDelegate;
import coil.memory.PoolableTargetDelegate;
import coil.memory.RequestDelegate;
import coil.memory.ViewTargetRequestDelegate;
import com.vungle.ads.internal.ui.AdActivity;
/* loaded from: classes.dex */
public final class bj1 {
    public final ImageLoader a;
    public final pa0 b;

    public bj1(ImageLoader imageLoader, pa0 pa0Var, hb4 hb4Var) {
        cr3.f(imageLoader, "imageLoader");
        cr3.f(pa0Var, "referenceCounter");
        this.a = imageLoader;
        this.b = pa0Var;
    }

    public final RequestDelegate a(dk3 dk3Var, cx7 cx7Var, it3 it3Var) {
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(cx7Var, "targetDelegate");
        cr3.f(it3Var, "job");
        Lifecycle w = dk3Var.w();
        zw7 I = dk3Var.I();
        if (I instanceof nu8) {
            ViewTargetRequestDelegate viewTargetRequestDelegate = new ViewTargetRequestDelegate(this.a, dk3Var, cx7Var, it3Var);
            w.a(viewTargetRequestDelegate);
            if (I instanceof i24) {
                i24 i24Var = (i24) I;
                w.d(i24Var);
                w.a(i24Var);
            }
            nu8 nu8Var = (nu8) I;
            f.g(nu8Var.getView()).c(viewTargetRequestDelegate);
            if (!ViewCompat.isAttachedToWindow(nu8Var.getView())) {
                f.g(nu8Var.getView()).onViewDetachedFromWindow(nu8Var.getView());
                return viewTargetRequestDelegate;
            }
            return viewTargetRequestDelegate;
        }
        BaseRequestDelegate baseRequestDelegate = new BaseRequestDelegate(w, it3Var);
        w.a(baseRequestDelegate);
        return baseRequestDelegate;
    }

    public final cx7 b(zw7 zw7Var, int i, y42 y42Var) {
        cx7 invalidatableTargetDelegate;
        cr3.f(y42Var, "eventListener");
        if (i != 0) {
            if (i == 1) {
                if (zw7Var == null) {
                    return new er3(this.b);
                }
                invalidatableTargetDelegate = new InvalidatableTargetDelegate(zw7Var, this.b, y42Var, null);
            } else {
                throw new IllegalStateException("Invalid type.".toString());
            }
        } else if (zw7Var == null) {
            return a32.a;
        } else {
            if (zw7Var instanceof f06) {
                invalidatableTargetDelegate = new PoolableTargetDelegate((f06) zw7Var, this.b, y42Var, null);
            } else {
                invalidatableTargetDelegate = new InvalidatableTargetDelegate(zw7Var, this.b, y42Var, null);
            }
        }
        return invalidatableTargetDelegate;
    }
}
