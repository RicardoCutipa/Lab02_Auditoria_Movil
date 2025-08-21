package o;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class l01 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(l01.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(l01.class, Object.class, "_prev");
    @NotNull
    private volatile /* synthetic */ Object _next = null;
    @NotNull
    private volatile /* synthetic */ Object _prev;

    public l01(l01 l01Var) {
        this._prev = l01Var;
    }

    public final void b() {
        b.lazySet(this, null);
    }

    public final l01 c() {
        l01 f = f();
        while (f != null && f.g()) {
            f = (l01) f._prev;
        }
        return f;
    }

    public final l01 d() {
        vt7 vt7Var;
        Object e = e();
        vt7Var = k01.a;
        if (e == vt7Var) {
            return null;
        }
        return (l01) e;
    }

    public final Object e() {
        return this._next;
    }

    public final l01 f() {
        return (l01) this._prev;
    }

    public abstract boolean g();

    public final l01 h() {
        l01 d = d();
        cr3.c(d);
        while (d.g()) {
            d = d.d();
            cr3.c(d);
        }
        return d;
    }

    public final boolean i() {
        if (d() == null) {
            return true;
        }
        return false;
    }

    public final void j() {
        while (true) {
            l01 c = c();
            l01 h = h();
            h._prev = c;
            if (c != null) {
                c._next = h;
            }
            if (!h.g() && (c == null || !c.g())) {
                return;
            }
        }
    }

    public final boolean k(l01 l01Var) {
        return i1.a(a, this, null, l01Var);
    }
}
