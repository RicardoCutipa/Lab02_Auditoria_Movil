package rx.subjects;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import o.ds7;
import o.nr7;
import o.qd5;
import o.u4;
import o.v3;
import o.w3;
import rx.c;
import rx.internal.operators.NotificationLite;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class SubjectSubscriptionManager<T> extends AtomicReference<b> implements c.a {
    private static final long serialVersionUID = 6035251036011671568L;
    boolean active;
    volatile Object latest;
    w3 onAdded;
    w3 onStart;
    w3 onTerminated;

    /* loaded from: classes5.dex */
    public class a implements v3 {
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // o.v3
        public void call() {
            SubjectSubscriptionManager.this.remove(this.a);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public static final c[] c;
        public static final b d;
        public static final b e;
        public final boolean a;
        public final c[] b;

        static {
            c[] cVarArr = new c[0];
            c = cVarArr;
            d = new b(true, cVarArr);
            e = new b(false, cVarArr);
        }

        public b(boolean z, c[] cVarArr) {
            this.a = z;
            this.b = cVarArr;
        }

        public b a(c cVar) {
            c[] cVarArr = this.b;
            int length = cVarArr.length;
            c[] cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
            return new b(this.a, cVarArr2);
        }

        public b b(c cVar) {
            c[] cVarArr = this.b;
            int length = cVarArr.length;
            if (length == 1 && cVarArr[0] == cVar) {
                return e;
            }
            if (length == 0) {
                return this;
            }
            int i = length - 1;
            c[] cVarArr2 = new c[i];
            int i2 = 0;
            for (c cVar2 : cVarArr) {
                if (cVar2 != cVar) {
                    if (i2 == i) {
                        return this;
                    }
                    cVarArr2[i2] = cVar2;
                    i2++;
                }
            }
            if (i2 == 0) {
                return e;
            }
            if (i2 < i) {
                c[] cVarArr3 = new c[i2];
                System.arraycopy(cVarArr2, 0, cVarArr3, 0, i2);
                cVarArr2 = cVarArr3;
            }
            return new b(this.a, cVarArr2);
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements qd5 {
        public final nr7 a;
        public boolean b = true;
        public boolean c;
        public List d;
        public boolean e;

        public c(nr7 nr7Var) {
            this.a = nr7Var;
        }

        public void a(Object obj) {
            if (obj != null) {
                NotificationLite.a(this.a, obj);
            }
        }

        public void b(Object obj) {
            synchronized (this) {
                if (this.b && !this.c) {
                    boolean z = false;
                    this.b = false;
                    if (obj != null) {
                        z = true;
                    }
                    this.c = z;
                    if (obj != null) {
                        c(null, obj);
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0038  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void c(java.util.List r5, java.lang.Object r6) {
            /*
                r4 = this;
                r0 = 1
                r1 = 1
            L2:
                r2 = 0
                if (r5 == 0) goto L1a
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L17
            L9:
                boolean r3 = r5.hasNext()     // Catch: java.lang.Throwable -> L17
                if (r3 == 0) goto L1a
                java.lang.Object r3 = r5.next()     // Catch: java.lang.Throwable -> L17
                r4.a(r3)     // Catch: java.lang.Throwable -> L17
                goto L9
            L17:
                r5 = move-exception
                r0 = 0
                goto L36
            L1a:
                if (r1 == 0) goto L20
                r4.a(r6)     // Catch: java.lang.Throwable -> L17
                r1 = 0
            L20:
                monitor-enter(r4)     // Catch: java.lang.Throwable -> L17
                java.util.List r5 = r4.d     // Catch: java.lang.Throwable -> L2e
                r3 = 0
                r4.d = r3     // Catch: java.lang.Throwable -> L2e
                if (r5 != 0) goto L31
                r4.c = r2     // Catch: java.lang.Throwable -> L2e
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L2c
                return
            L2c:
                r5 = move-exception
                goto L33
            L2e:
                r5 = move-exception
                r0 = 0
                goto L33
            L31:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L2e
                goto L2
            L33:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L2c
                throw r5     // Catch: java.lang.Throwable -> L35
            L35:
                r5 = move-exception
            L36:
                if (r0 != 0) goto L40
                monitor-enter(r4)
                r4.c = r2     // Catch: java.lang.Throwable -> L3d
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3d
                goto L40
            L3d:
                r5 = move-exception
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3d
                throw r5
            L40:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.subjects.SubjectSubscriptionManager.c.c(java.util.List, java.lang.Object):void");
        }

        public void d(Object obj) {
            if (!this.e) {
                synchronized (this) {
                    try {
                        this.b = false;
                        if (this.c) {
                            if (this.d == null) {
                                this.d = new ArrayList();
                            }
                            this.d.add(obj);
                            return;
                        }
                        this.e = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            NotificationLite.a(this.a, obj);
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.onNext(obj);
        }
    }

    public SubjectSubscriptionManager() {
        super(b.e);
        this.active = true;
        this.onStart = u4.a();
        this.onAdded = u4.a();
        this.onTerminated = u4.a();
    }

    public boolean add(c cVar) {
        b bVar;
        do {
            bVar = get();
            if (bVar.a) {
                this.onTerminated.call(cVar);
                return false;
            }
        } while (!compareAndSet(bVar, bVar.a(cVar)));
        this.onAdded.call(cVar);
        return true;
    }

    public void addUnsubscriber(nr7 nr7Var, c cVar) {
        nr7Var.add(ds7.a(new a(cVar)));
    }

    public Object getLatest() {
        return this.latest;
    }

    public c[] next(Object obj) {
        setLatest(obj);
        return get().b;
    }

    public c[] observers() {
        return get().b;
    }

    public void remove(c cVar) {
        b bVar;
        b b2;
        do {
            bVar = get();
            if (bVar.a || (b2 = bVar.b(cVar)) == bVar) {
                return;
            }
        } while (!compareAndSet(bVar, b2));
    }

    public void setLatest(Object obj) {
        this.latest = obj;
    }

    public c[] terminate(Object obj) {
        setLatest(obj);
        this.active = false;
        if (get().a) {
            return b.c;
        }
        return getAndSet(b.d).b;
    }

    @Override // o.w3
    public void call(nr7 nr7Var) {
        c cVar = new c(nr7Var);
        addUnsubscriber(nr7Var, cVar);
        this.onStart.call(cVar);
        if (!nr7Var.isUnsubscribed() && add(cVar) && nr7Var.isUnsubscribed()) {
            remove(cVar);
        }
    }
}
