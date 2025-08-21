package o;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class w84 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(w84.class, Object.class, "_cur");
    @NotNull
    private volatile /* synthetic */ Object _cur;

    public w84(boolean z) {
        this._cur = new x84(8, z);
    }

    public final boolean a(Object obj) {
        while (true) {
            x84 x84Var = (x84) this._cur;
            int a2 = x84Var.a(obj);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 == 2) {
                    return false;
                }
            } else {
                i1.a(a, this, x84Var, x84Var.i());
            }
        }
    }

    public final void b() {
        while (true) {
            x84 x84Var = (x84) this._cur;
            if (x84Var.d()) {
                return;
            }
            i1.a(a, this, x84Var, x84Var.i());
        }
    }

    public final int c() {
        return ((x84) this._cur).f();
    }

    public final Object d() {
        while (true) {
            x84 x84Var = (x84) this._cur;
            Object j = x84Var.j();
            if (j != x84.h) {
                return j;
            }
            i1.a(a, this, x84Var, x84Var.i());
        }
    }
}
