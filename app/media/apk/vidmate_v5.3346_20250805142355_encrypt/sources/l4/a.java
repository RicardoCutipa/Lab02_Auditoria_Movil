package l4;

import java.util.concurrent.atomic.AtomicReference;
import v3.h;
import x3.b;
import y3.c;
/* compiled from: DisposableObserver.java */
/* loaded from: classes.dex */
public abstract class a<T> implements h<T>, b {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference<b> f2254a = new AtomicReference<>();

    @Override // v3.h
    public final void c(b bVar) {
        boolean z5;
        AtomicReference<b> atomicReference = this.f2254a;
        Class<?> cls = getClass();
        if (bVar != null) {
            while (true) {
                if (atomicReference.compareAndSet(null, bVar)) {
                    z5 = true;
                    break;
                } else if (atomicReference.get() != null) {
                    z5 = false;
                    break;
                }
            }
            if (!z5) {
                bVar.g();
                if (atomicReference.get() != a4.b.f138a) {
                    String name = cls.getName();
                    m4.a.b(new c("It is not allowed to subscribe with a(n) " + name + " multiple times. Please create a fresh instance of " + name + " and subscribe that to the target source instead."));
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("next is null");
    }

    @Override // x3.b
    public final void g() {
        a4.b.f(this.f2254a);
    }
}
