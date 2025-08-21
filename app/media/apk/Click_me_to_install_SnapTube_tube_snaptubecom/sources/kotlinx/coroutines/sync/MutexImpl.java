package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import o.dd8;
import o.dr3;
import o.e22;
import o.ev;
import o.go1;
import o.i1;
import o.iz4;
import o.jh0;
import o.jz4;
import o.lh0;
import o.t84;
import o.vt7;
import o.vu2;
import o.yh5;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class MutexImpl implements iz4 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "_state");
    @NotNull
    volatile /* synthetic */ Object _state;

    /* loaded from: classes5.dex */
    public final class LockCont extends a {
        public final jh0 g;

        public LockCont(Object obj, jh0 jh0Var) {
            super(obj);
            this.g = jh0Var;
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.a
        public void R() {
            this.g.G(lh0.a);
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.a
        public boolean T() {
            if (!S()) {
                return false;
            }
            jh0 jh0Var = this.g;
            dd8 dd8Var = dd8.a;
            final MutexImpl mutexImpl = MutexImpl.this;
            if (jh0Var.m(dd8Var, null, new vu2() { // from class: kotlinx.coroutines.sync.MutexImpl$LockCont$tryResumeLockWaiter$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull Throwable th) {
                    MutexImpl.this.b(this.d);
                }
            }) == null) {
                return false;
            }
            return true;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "LockCont[" + this.d + ", " + this.g + "] for " + MutexImpl.this;
        }
    }

    /* loaded from: classes5.dex */
    public abstract class a extends LockFreeLinkedListNode implements go1 {
        public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(a.class, "isTaken");
        public final Object d;
        @NotNull
        private volatile /* synthetic */ int isTaken = 0;

        public a(Object obj) {
            this.d = obj;
        }

        public abstract void R();

        public final boolean S() {
            return f.compareAndSet(this, 0, 1);
        }

        public abstract boolean T();

        @Override // o.go1
        public final void dispose() {
            M();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends t84 {
        @JvmField
        @NotNull
        public volatile Object owner;

        public b(Object obj) {
            this.owner = obj;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "LockedQueue[" + this.owner + ']';
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends ev {
        public final b b;

        public c(b bVar) {
            this.b = bVar;
        }

        @Override // o.ev
        /* renamed from: j */
        public void d(MutexImpl mutexImpl, Object obj) {
            Object obj2;
            if (obj == null) {
                obj2 = jz4.f;
            } else {
                obj2 = this.b;
            }
            i1.a(MutexImpl.a, mutexImpl, this, obj2);
        }

        @Override // o.ev
        /* renamed from: k */
        public Object i(MutexImpl mutexImpl) {
            vt7 vt7Var;
            if (!this.b.R()) {
                vt7Var = jz4.b;
                return vt7Var;
            }
            return null;
        }
    }

    public MutexImpl(boolean z) {
        this._state = z ? jz4.e : jz4.f;
    }

    @Override // o.iz4
    public Object a(Object obj, Continuation continuation) {
        if (d(obj)) {
            return dd8.a;
        }
        Object c2 = c(obj, continuation);
        if (c2 == dr3.f()) {
            return c2;
        }
        return dd8.a;
    }

    @Override // o.iz4
    public void b(Object obj) {
        e22 e22Var;
        vt7 vt7Var;
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof e22) {
                if (obj == null) {
                    Object obj3 = ((e22) obj2).a;
                    vt7Var = jz4.d;
                    if (obj3 == vt7Var) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else {
                    e22 e22Var2 = (e22) obj2;
                    if (e22Var2.a != obj) {
                        throw new IllegalStateException(("Mutex is locked by " + e22Var2.a + " but expected " + obj).toString());
                    }
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
                e22Var = jz4.f;
                if (i1.a(atomicReferenceFieldUpdater, this, obj2, e22Var)) {
                    return;
                }
            } else if (obj2 instanceof yh5) {
                ((yh5) obj2).c(this);
            } else if (obj2 instanceof b) {
                if (obj != null) {
                    b bVar = (b) obj2;
                    if (bVar.owner != obj) {
                        throw new IllegalStateException(("Mutex is locked by " + bVar.owner + " but expected " + obj).toString());
                    }
                }
                b bVar2 = (b) obj2;
                LockFreeLinkedListNode N = bVar2.N();
                if (N == null) {
                    c cVar = new c(bVar2);
                    if (i1.a(a, this, obj2, cVar) && cVar.c(this) == null) {
                        return;
                    }
                } else {
                    a aVar = (a) N;
                    if (aVar.T()) {
                        Object obj4 = aVar.d;
                        if (obj4 == null) {
                            obj4 = jz4.c;
                        }
                        bVar2.owner = obj4;
                        aVar.R();
                        return;
                    }
                }
            } else {
                throw new IllegalStateException(("Illegal state " + obj2).toString());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
        o.mh0.c(r0, r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(final java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.d(r8)
            o.kh0 r0 = o.mh0.b(r0)
            kotlinx.coroutines.sync.MutexImpl$LockCont r1 = new kotlinx.coroutines.sync.MutexImpl$LockCont
            r1.<init>(r7, r0)
        Ld:
            java.lang.Object r2 = r6._state
            boolean r3 = r2 instanceof o.e22
            if (r3 == 0) goto L4a
            r3 = r2
            o.e22 r3 = (o.e22) r3
            java.lang.Object r4 = r3.a
            o.vt7 r5 = o.jz4.f()
            if (r4 == r5) goto L2b
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = kotlinx.coroutines.sync.MutexImpl.a
            kotlinx.coroutines.sync.MutexImpl$b r5 = new kotlinx.coroutines.sync.MutexImpl$b
            java.lang.Object r3 = r3.a
            r5.<init>(r3)
            o.i1.a(r4, r6, r2, r5)
            goto Ld
        L2b:
            if (r7 != 0) goto L32
            o.e22 r3 = o.jz4.c()
            goto L37
        L32:
            o.e22 r3 = new o.e22
            r3.<init>(r7)
        L37:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = kotlinx.coroutines.sync.MutexImpl.a
            boolean r2 = o.i1.a(r4, r6, r2, r3)
            if (r2 == 0) goto Ld
            o.dd8 r1 = o.dd8.a
            kotlinx.coroutines.sync.MutexImpl$lockSuspend$2$1$1 r2 = new kotlinx.coroutines.sync.MutexImpl$lockSuspend$2$1$1
            r2.<init>()
            r0.D(r1, r2)
            goto L6c
        L4a:
            boolean r3 = r2 instanceof kotlinx.coroutines.sync.MutexImpl.b
            if (r3 == 0) goto L9e
            r3 = r2
            kotlinx.coroutines.sync.MutexImpl$b r3 = (kotlinx.coroutines.sync.MutexImpl.b) r3
            java.lang.Object r4 = r3.owner
            if (r4 == r7) goto L83
            r3.w(r1)
            java.lang.Object r3 = r6._state
            if (r3 == r2) goto L69
            boolean r2 = r1.S()
            if (r2 != 0) goto L63
            goto L69
        L63:
            kotlinx.coroutines.sync.MutexImpl$LockCont r1 = new kotlinx.coroutines.sync.MutexImpl$LockCont
            r1.<init>(r7, r0)
            goto Ld
        L69:
            o.mh0.c(r0, r1)
        L6c:
            java.lang.Object r7 = r0.u()
            java.lang.Object r0 = o.dr3.f()
            if (r7 != r0) goto L79
            o.be1.c(r8)
        L79:
            java.lang.Object r8 = o.dr3.f()
            if (r7 != r8) goto L80
            return r7
        L80:
            o.dd8 r7 = o.dd8.a
            return r7
        L83:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "Already locked by "
            r8.append(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L9e:
            boolean r3 = r2 instanceof o.yh5
            if (r3 == 0) goto La9
            o.yh5 r2 = (o.yh5) r2
            r2.c(r6)
            goto Ld
        La9:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "Illegal state "
            r8.append(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexImpl.c(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean d(Object obj) {
        vt7 vt7Var;
        e22 e22Var;
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof e22) {
                Object obj3 = ((e22) obj2).a;
                vt7Var = jz4.d;
                if (obj3 != vt7Var) {
                    return false;
                }
                if (obj == null) {
                    e22Var = jz4.e;
                } else {
                    e22Var = new e22(obj);
                }
                if (i1.a(a, this, obj2, e22Var)) {
                    return true;
                }
            } else if (obj2 instanceof b) {
                if (((b) obj2).owner != obj) {
                    return false;
                }
                throw new IllegalStateException(("Already locked by " + obj).toString());
            } else if (obj2 instanceof yh5) {
                ((yh5) obj2).c(this);
            } else {
                throw new IllegalStateException(("Illegal state " + obj2).toString());
            }
        }
    }

    public String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof e22) {
                return "Mutex[" + ((e22) obj).a + ']';
            } else if (obj instanceof yh5) {
                ((yh5) obj).c(this);
            } else if (obj instanceof b) {
                return "Mutex[" + ((b) obj).owner + ']';
            } else {
                throw new IllegalStateException(("Illegal state " + obj).toString());
            }
        }
    }
}
