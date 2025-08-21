package v3;

import f4.n;
import f4.s;
import java.util.concurrent.TimeUnit;
/* compiled from: Observable.java */
/* loaded from: classes.dex */
public abstract class d<T> implements g<T> {
    public static s i(long j6, TimeUnit timeUnit) {
        i iVar = n4.a.f3217a;
        if (timeUnit != null) {
            if (iVar != null) {
                return new s(Math.max(j6, 0L), timeUnit, iVar);
            }
            throw new NullPointerException("scheduler is null");
        }
        throw new NullPointerException("unit is null");
    }

    @Override // v3.g
    public final void d(h<? super T> hVar) {
        if (hVar != null) {
            try {
                h(hVar);
                return;
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                c1.a.o(th);
                m4.a.b(th);
                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                nullPointerException.initCause(th);
                throw nullPointerException;
            }
        }
        throw new NullPointerException("observer is null");
    }

    public final n f(i iVar) {
        int i6 = a.f4548a;
        if (iVar != null) {
            b4.b.c(i6, "bufferSize");
            return new n(this, iVar, i6);
        }
        throw new NullPointerException("scheduler is null");
    }

    public final void g(z3.c cVar) {
        d(new d4.f(cVar, b4.a.f331d));
    }

    public abstract void h(h<? super T> hVar);
}
