package androidx.window.layout;

import android.app.Activity;
import o.cr3;
import o.io2;
import o.j29;
import o.mo2;
import o.nf1;
import o.r29;
import o.x39;
/* loaded from: classes.dex */
public final class WindowInfoTrackerImpl implements r29 {
    public static final a d = new a(null);
    public final x39 b;
    public final j29 c;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public WindowInfoTrackerImpl(x39 x39Var, j29 j29Var) {
        cr3.f(x39Var, "windowMetricsCalculator");
        cr3.f(j29Var, "windowBackend");
        this.b = x39Var;
        this.c = j29Var;
    }

    @Override // o.r29
    public io2 a(Activity activity) {
        cr3.f(activity, "activity");
        return mo2.E(new WindowInfoTrackerImpl$windowLayoutInfo$1(this, activity, null));
    }
}
