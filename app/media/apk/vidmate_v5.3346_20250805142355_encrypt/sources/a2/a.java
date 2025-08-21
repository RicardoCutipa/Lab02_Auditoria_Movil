package a2;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.List;
import java.util.Set;
/* compiled from: AbstractComponentContainer.java */
/* loaded from: classes.dex */
public abstract class a implements e {
    @Override // a2.e
    public Object a(Class cls) {
        l2.a b6 = b(cls);
        if (b6 == null) {
            return null;
        }
        return b6.get();
    }

    @Override // a2.e
    public Set e() {
        return (Set) c().get();
    }

    public Object g() {
        d4.d dVar = new d4.d();
        p(dVar);
        if (dVar.getCount() != 0) {
            try {
                dVar.await();
            } catch (InterruptedException e) {
                dVar.f1155d = true;
                x3.b bVar = dVar.f1154c;
                if (bVar != null) {
                    bVar.g();
                }
                throw k4.c.a(e);
            }
        }
        Throwable th = dVar.f1153b;
        if (th == null) {
            return dVar.f1152a;
        }
        throw k4.c.a(th);
    }

    public abstract List h(String str, List list);

    public m.d i(Context context, String str, Bundle bundle) {
        return m.d.g(context, str, bundle);
    }

    public abstract void j();

    public abstract void k();

    public abstract View l(int i6);

    public abstract boolean m();

    public abstract void n(Throwable th);

    public abstract void o(Thread thread, Throwable th);

    public void p(v3.j jVar) {
        if (jVar != null) {
            try {
                q(jVar);
                return;
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                c1.a.o(th);
                NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                nullPointerException.initCause(th);
                throw nullPointerException;
            }
        }
        throw new NullPointerException("observer is null");
    }

    public abstract void q(v3.j jVar);

    public abstract int r(CharSequence charSequence, byte[] bArr, int i6, int i7);

    public abstract int s(byte[] bArr, int i6, int i7);

    public abstract String t(byte[] bArr, int i6, int i7);

    public abstract void u(Throwable th, Throwable th2);

    public abstract void v(byte[] bArr, int i6, int i7);
}
