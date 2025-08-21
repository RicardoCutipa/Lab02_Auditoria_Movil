package o;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
@Deprecated
/* loaded from: classes.dex */
public final class ew6 {
    OverScroller a;

    public ew6(Context context, Interpolator interpolator) {
        OverScroller overScroller;
        if (interpolator != null) {
            overScroller = new OverScroller(context, interpolator);
        } else {
            overScroller = new OverScroller(context);
        }
        this.a = overScroller;
    }

    @Deprecated
    public static ew6 c(Context context) {
        return d(context, null);
    }

    @Deprecated
    public static ew6 d(Context context, Interpolator interpolator) {
        return new ew6(context, interpolator);
    }

    @Deprecated
    public void a() {
        this.a.abortAnimation();
    }

    @Deprecated
    public boolean b() {
        return this.a.computeScrollOffset();
    }

    @Deprecated
    public void e(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Deprecated
    public int f() {
        return this.a.getCurrX();
    }

    @Deprecated
    public int g() {
        return this.a.getCurrY();
    }

    @Deprecated
    public int h() {
        return this.a.getFinalX();
    }

    @Deprecated
    public int i() {
        return this.a.getFinalY();
    }

    @Deprecated
    public boolean j() {
        return this.a.isFinished();
    }

    @Deprecated
    public void k(int i, int i2, int i3, int i4, int i5) {
        this.a.startScroll(i, i2, i3, i4, i5);
    }
}
