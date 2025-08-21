package androidx.slidingpanelayout.widget;

import android.app.Activity;
import java.util.Iterator;
import java.util.concurrent.Executor;
import o.cr3;
import o.d61;
import o.it3;
import o.r29;
import o.s62;
import o.v39;
import o.wn1;
import o.wo2;
import o.zd0;
/* loaded from: classes.dex */
public final class FoldingFeatureObserver {
    public final r29 a;
    public final Executor b;
    public it3 c;
    public a d;

    /* loaded from: classes.dex */
    public interface a {
        void a(wo2 wo2Var);
    }

    public FoldingFeatureObserver(r29 r29Var, Executor executor) {
        cr3.f(r29Var, "windowInfoTracker");
        cr3.f(executor, "executor");
        this.a = r29Var;
        this.b = executor;
    }

    public final wo2 d(v39 v39Var) {
        Object obj;
        Iterator it2 = v39Var.a().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((wn1) obj) instanceof wo2) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        if (!(obj instanceof wo2)) {
            return null;
        }
        return (wo2) obj;
    }

    public final void e(Activity activity) {
        it3 d;
        cr3.f(activity, "activity");
        it3 it3Var = this.c;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        d = zd0.d(d61.a(s62.a(this.b)), null, null, new FoldingFeatureObserver$registerLayoutStateChangeCallback$1(this, activity, null), 3, null);
        this.c = d;
    }

    public final void f(a aVar) {
        cr3.f(aVar, "onFoldingFeatureChangeListener");
        this.d = aVar;
    }

    public final void g() {
        it3 it3Var = this.c;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
    }
}
