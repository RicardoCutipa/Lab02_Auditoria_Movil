package o;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import coil.size.Precision;
import coil.size.ViewSizeResolver;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
/* loaded from: classes.dex */
public abstract class k {

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Precision.values().length];
            iArr[Precision.EXACT.ordinal()] = 1;
            iArr[Precision.INEXACT.ordinal()] = 2;
            iArr[Precision.AUTOMATIC.ordinal()] = 3;
            a = iArr;
        }
    }

    public static final vg2 a(dk3 dk3Var, Object obj) {
        cr3.f(dk3Var, "<this>");
        cr3.f(obj, "data");
        Pair u = dk3Var.u();
        if (u == null) {
            return null;
        }
        vg2 vg2Var = (vg2) u.component1();
        if (((Class) u.component2()).isAssignableFrom(obj.getClass())) {
            return vg2Var;
        }
        throw new IllegalStateException((((Object) vg2Var.getClass().getName()) + " cannot handle data with type " + ((Object) obj.getClass().getName()) + '.').toString());
    }

    public static final boolean b(dk3 dk3Var) {
        cr3.f(dk3Var, "<this>");
        int i = a.a[dk3Var.E().ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            if (i == 3) {
                if ((dk3Var.I() instanceof nu8) && (((nu8) dk3Var.I()).getView() instanceof ImageView) && (dk3Var.H() instanceof ViewSizeResolver) && ((ViewSizeResolver) dk3Var.H()).getView() == ((nu8) dk3Var.I()).getView()) {
                    return true;
                }
                if (dk3Var.p().k() != null || !(dk3Var.H() instanceof bo1)) {
                    return false;
                }
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        return true;
    }

    public static final Drawable c(dk3 dk3Var, Drawable drawable, Integer num, Drawable drawable2) {
        cr3.f(dk3Var, "<this>");
        if (drawable == null) {
            if (num != null) {
                if (num.intValue() == 0) {
                    return null;
                }
                return d.a(dk3Var.l(), num.intValue());
            }
            return drawable2;
        }
        return drawable;
    }
}
