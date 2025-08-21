package x3;

import java.util.ArrayList;
import k4.e;
/* compiled from: CompositeDisposable.java */
/* loaded from: classes.dex */
public final class a implements b, a4.a {

    /* renamed from: a  reason: collision with root package name */
    public e<b> f4681a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f4682b;

    @Override // a4.a
    public final boolean a(b bVar) {
        if (b(bVar)) {
            bVar.g();
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004b A[Catch: all -> 0x004f, DONT_GENERATE, TryCatch #0 {, blocks: (B:8:0x000b, B:10:0x000f, B:12:0x0011, B:14:0x0015, B:29:0x004b, B:17:0x002c, B:19:0x0032, B:20:0x0036, B:23:0x003e, B:25:0x0044, B:31:0x004d), top: B:38:0x000b }] */
    @Override // a4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(x3.b r8) {
        /*
            r7 = this;
            java.lang.String r0 = "disposables is null"
            if (r8 == 0) goto L52
            boolean r0 = r7.f4682b
            r1 = 0
            if (r0 == 0) goto La
            return r1
        La:
            monitor-enter(r7)
            boolean r0 = r7.f4682b     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L11
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4f
            return r1
        L11:
            k4.e<x3.b> r0 = r7.f4681a     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L4d
            T[] r2 = r0.f2178d     // Catch: java.lang.Throwable -> L4f
            int r3 = r0.f2175a     // Catch: java.lang.Throwable -> L4f
            int r4 = r8.hashCode()     // Catch: java.lang.Throwable -> L4f
            r5 = -1640531527(0xffffffff9e3779b9, float:-9.713111E-21)
            int r4 = r4 * r5
            int r5 = r4 >>> 16
            r4 = r4 ^ r5
            r4 = r4 & r3
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L4f
            r6 = 1
            if (r5 != 0) goto L2c
            goto L3c
        L2c:
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L4f
            if (r5 == 0) goto L36
            r0.b(r4, r3, r2)     // Catch: java.lang.Throwable -> L4f
            goto L47
        L36:
            int r4 = r4 + r6
            r4 = r4 & r3
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L4f
            if (r5 != 0) goto L3e
        L3c:
            r8 = 0
            goto L48
        L3e:
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L4f
            if (r5 == 0) goto L36
            r0.b(r4, r3, r2)     // Catch: java.lang.Throwable -> L4f
        L47:
            r8 = 1
        L48:
            if (r8 != 0) goto L4b
            goto L4d
        L4b:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4f
            return r6
        L4d:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4f
            return r1
        L4f:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4f
            throw r8
        L52:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.a.b(x3.b):boolean");
    }

    @Override // a4.a
    public final boolean c(b bVar) {
        if (!this.f4682b) {
            synchronized (this) {
                if (!this.f4682b) {
                    e<b> eVar = this.f4681a;
                    if (eVar == null) {
                        eVar = new e<>();
                        this.f4681a = eVar;
                    }
                    eVar.a(bVar);
                    return true;
                }
            }
        }
        bVar.g();
        return false;
    }

    @Override // x3.b
    public final void g() {
        b[] bVarArr;
        if (this.f4682b) {
            return;
        }
        synchronized (this) {
            if (this.f4682b) {
                return;
            }
            this.f4682b = true;
            e<b> eVar = this.f4681a;
            ArrayList arrayList = null;
            this.f4681a = null;
            if (eVar != null) {
                for (b bVar : eVar.f2178d) {
                    if (bVar instanceof b) {
                        try {
                            bVar.g();
                        } catch (Throwable th) {
                            c1.a.o(th);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(th);
                        }
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() == 1) {
                        throw k4.c.a((Throwable) arrayList.get(0));
                    }
                    throw new y3.a(arrayList);
                }
            }
        }
    }
}
