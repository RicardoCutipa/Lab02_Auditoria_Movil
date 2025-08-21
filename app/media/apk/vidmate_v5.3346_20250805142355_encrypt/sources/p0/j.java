package p0;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p1.v4;
/* compiled from: CreationContextFactory_Factory.java */
/* loaded from: classes.dex */
public final class j implements u3.b, s1.a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f3413a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3414b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3415c;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3) {
        this.f3413a = obj;
        this.f3414b = obj2;
        this.f3415c = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
        if ((r4.getModifiers() & 1) == 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.reflect.Method a(java.lang.Class r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f3414b
            java.lang.String r0 = (java.lang.String) r0
            r1 = 0
            if (r0 == 0) goto L30
            java.lang.Object r2 = r3.f3415c
            java.lang.Class[] r2 = (java.lang.Class[]) r2
            java.lang.reflect.Method r4 = r4.getMethod(r0, r2)     // Catch: java.lang.NoSuchMethodException -> L1a
            int r0 = r4.getModifiers()     // Catch: java.lang.NoSuchMethodException -> L18
            r0 = r0 & 1
            if (r0 != 0) goto L1c
            goto L1b
        L18:
            goto L1c
        L1a:
        L1b:
            r4 = r1
        L1c:
            if (r4 == 0) goto L2f
            java.lang.Object r0 = r3.f3413a
            java.lang.Class r0 = (java.lang.Class) r0
            if (r0 == 0) goto L2f
            java.lang.Class r2 = r4.getReturnType()
            boolean r0 = r0.isAssignableFrom(r2)
            if (r0 != 0) goto L2f
            goto L30
        L2f:
            r1 = r4
        L30:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.j.a(java.lang.Class):java.lang.reflect.Method");
    }

    public final Object b(Object obj, Object... objArr) {
        Method a6 = a(obj.getClass());
        if (a6 != null) {
            try {
                return a6.invoke(obj, objArr);
            } catch (IllegalAccessException e) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + a6);
                assertionError.initCause(e);
                throw assertionError;
            }
        }
        StringBuilder c6 = c.b.c("Method ");
        c6.append((String) this.f3414b);
        c6.append(" not supported for object ");
        c6.append(obj);
        throw new AssertionError(c6.toString());
    }

    public final void c(Object obj, Object... objArr) {
        try {
            Method a6 = a(obj.getClass());
            if (a6 != null) {
                try {
                    a6.invoke(obj, objArr);
                } catch (IllegalAccessException unused) {
                }
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    @Override // p4.a
    public final Object get() {
        return new i((Context) ((p4.a) this.f3413a).get(), (u0.a) ((p4.a) this.f3414b).get(), (u0.a) ((p4.a) this.f3415c).get());
    }

    @Override // s1.a
    public final Object then(s1.h hVar) {
        boolean z5;
        t2.a aVar = (t2.a) this.f3413a;
        s1.h hVar2 = (s1.h) this.f3414b;
        s1.h hVar3 = (s1.h) this.f3415c;
        if (hVar2.n() && hVar2.j() != null) {
            u2.d dVar = (u2.d) hVar2.j();
            if (hVar3.n()) {
                u2.d dVar2 = (u2.d) hVar3.j();
                if (dVar2 != null && dVar.f4517c.equals(dVar2.f4517c)) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (!z5) {
                    return s1.k.e(Boolean.FALSE);
                }
            }
            u2.c cVar = aVar.f4441d;
            return s1.k.c(cVar.f4510a, new v4(2, cVar, dVar)).o(cVar.f4510a, new u2.a(cVar, dVar)).f(aVar.f4439b, new a2.b(14, aVar));
        }
        return s1.k.e(Boolean.FALSE);
    }
}
