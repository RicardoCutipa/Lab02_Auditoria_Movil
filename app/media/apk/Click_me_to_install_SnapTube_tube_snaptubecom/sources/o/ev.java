package o;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class ev extends yh5 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(ev.class, Object.class, "_consensus");
    @NotNull
    private volatile /* synthetic */ Object _consensus = dv.a;

    @Override // o.yh5
    public final Object c(Object obj) {
        Object obj2 = this._consensus;
        if (obj2 == dv.a) {
            obj2 = e(i(obj));
        }
        d(obj, obj2);
        return obj2;
    }

    public abstract void d(Object obj, Object obj2);

    public final Object e(Object obj) {
        Object obj2 = this._consensus;
        Object obj3 = dv.a;
        if (obj2 != obj3) {
            return obj2;
        }
        if (i1.a(a, this, obj3, obj)) {
            return obj;
        }
        return this._consensus;
    }

    public final Object f() {
        return this._consensus;
    }

    public long g() {
        return 0L;
    }

    public final boolean h() {
        if (this._consensus != dv.a) {
            return true;
        }
        return false;
    }

    public abstract Object i(Object obj);

    @Override // o.yh5
    public ev a() {
        return this;
    }
}
