package rx.internal.operators;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import o.f24;
import o.jn6;
import o.nr7;
import o.qr7;
import o.su2;
import o.tl7;
import o.x46;
import o.xm6;
import o.zz;
import rx.c;
import rx.exceptions.CompositeException;
/* loaded from: classes5.dex */
public final class OnSubscribeCombineLatest implements c.a {
    public final c[] a;
    public final Iterable b;
    public final su2 c;
    public final int d;
    public final boolean e;

    /* loaded from: classes5.dex */
    public static final class LatestCoordinator<T, R> extends AtomicInteger implements x46, qr7 {
        static final Object MISSING = new Object();
        private static final long serialVersionUID = 8567835998786448817L;
        int active;
        final nr7 actual;
        final int bufferSize;
        volatile boolean cancelled;
        final su2 combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final AtomicReference<Throwable> error;
        final Object[] latest;
        final tl7 queue;
        final AtomicLong requested;
        final a[] subscribers;

        public LatestCoordinator(nr7 nr7Var, su2 su2Var, int i, int i2, boolean z) {
            this.actual = nr7Var;
            this.combiner = su2Var;
            this.bufferSize = i2;
            this.delayError = z;
            Object[] objArr = new Object[i];
            this.latest = objArr;
            Arrays.fill(objArr, MISSING);
            this.subscribers = new a[i];
            this.queue = new tl7(i2);
            this.requested = new AtomicLong();
            this.error = new AtomicReference<>();
        }

        public void cancel(Queue<?> queue) {
            queue.clear();
            for (a aVar : this.subscribers) {
                aVar.unsubscribe();
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, nr7 nr7Var, Queue<?> queue, boolean z3) {
            if (this.cancelled) {
                cancel(queue);
                return true;
            } else if (z) {
                if (z3) {
                    if (z2) {
                        Throwable th = this.error.get();
                        if (th != null) {
                            nr7Var.onError(th);
                        } else {
                            nr7Var.onCompleted();
                        }
                        return true;
                    }
                    return false;
                }
                Throwable th2 = this.error.get();
                if (th2 != null) {
                    cancel(queue);
                    nr7Var.onError(th2);
                    return true;
                } else if (z2) {
                    nr7Var.onCompleted();
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }

        public void combine(Object obj, int i) {
            boolean z;
            a aVar = this.subscribers[i];
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    int length = objArr.length;
                    Object obj2 = objArr[i];
                    int i2 = this.active;
                    Object obj3 = MISSING;
                    if (obj2 == obj3) {
                        i2++;
                        this.active = i2;
                    }
                    int i3 = this.complete;
                    if (obj == null) {
                        i3++;
                        this.complete = i3;
                    } else {
                        objArr[i] = NotificationLite.e(obj);
                    }
                    if (i2 == length) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i3 != length && (obj != null || obj2 != obj3)) {
                        if (obj != null && z) {
                            this.queue.l(aVar, this.latest.clone());
                        } else if (obj == null && this.error.get() != null && (obj2 == obj3 || !this.delayError)) {
                            this.done = true;
                        }
                    }
                    this.done = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z && obj != null) {
                aVar.c(1L);
            } else {
                drain();
            }
        }

        public void drain() {
            long j;
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            tl7 tl7Var = this.queue;
            nr7 nr7Var = this.actual;
            boolean z2 = this.delayError;
            AtomicLong atomicLong = this.requested;
            int i = 1;
            while (!checkTerminated(this.done, tl7Var.isEmpty(), nr7Var, tl7Var, z2)) {
                long j2 = atomicLong.get();
                long j3 = 0;
                while (true) {
                    if (j3 != j2) {
                        boolean z3 = this.done;
                        a aVar = (a) tl7Var.peek();
                        if (aVar == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        long j4 = j3;
                        if (checkTerminated(z3, z, nr7Var, tl7Var, z2)) {
                            return;
                        }
                        if (z) {
                            j = j4;
                            break;
                        }
                        tl7Var.poll();
                        Object[] objArr = (Object[]) tl7Var.poll();
                        if (objArr == null) {
                            this.cancelled = true;
                            cancel(tl7Var);
                            nr7Var.onError(new IllegalStateException("Broken queue?! Sender received but not the array."));
                            return;
                        }
                        try {
                            nr7Var.onNext(this.combiner.call(objArr));
                            aVar.c(1L);
                            j3 = j4 + 1;
                        } catch (Throwable th) {
                            this.cancelled = true;
                            cancel(tl7Var);
                            nr7Var.onError(th);
                            return;
                        }
                    } else {
                        j = j3;
                        break;
                    }
                }
                if (j != 0 && j2 != Long.MAX_VALUE) {
                    zz.i(atomicLong, j);
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.cancelled;
        }

        public void onError(Throwable th) {
            Throwable th2;
            Throwable th3;
            AtomicReference<Throwable> atomicReference = this.error;
            do {
                th2 = atomicReference.get();
                if (th2 != null) {
                    if (th2 instanceof CompositeException) {
                        ArrayList arrayList = new ArrayList(((CompositeException) th2).getExceptions());
                        arrayList.add(th);
                        th3 = new CompositeException(arrayList);
                    } else {
                        th3 = new CompositeException(Arrays.asList(th2, th));
                    }
                } else {
                    th3 = th;
                }
            } while (!f24.a(atomicReference, th2, th3));
        }

        @Override // o.x46
        public void request(long j) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i >= 0) {
                if (i != 0) {
                    zz.b(this.requested, j);
                    drain();
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("n >= required but it was " + j);
        }

        public void subscribe(c<? extends T>[] cVarArr) {
            a[] aVarArr = this.subscribers;
            int length = aVarArr.length;
            for (int i = 0; i < length; i++) {
                aVarArr[i] = new a(this, i);
            }
            lazySet(0);
            this.actual.add(this);
            this.actual.setProducer(this);
            for (int i2 = 0; i2 < length && !this.cancelled; i2++) {
                cVarArr[i2].v0(aVarArr[i2]);
            }
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (!this.cancelled) {
                this.cancelled = true;
                if (getAndIncrement() == 0) {
                    cancel(this.queue);
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends nr7 {
        public final LatestCoordinator a;
        public final int b;
        public boolean c;

        public a(LatestCoordinator latestCoordinator, int i) {
            this.a = latestCoordinator;
            this.b = i;
            request(latestCoordinator.bufferSize);
        }

        public void c(long j) {
            request(j);
        }

        @Override // o.qd5
        public void onCompleted() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.combine(null, this.b);
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (this.c) {
                xm6.j(th);
                return;
            }
            this.a.onError(th);
            this.c = true;
            this.a.combine(null, this.b);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (this.c) {
                return;
            }
            this.a.combine(NotificationLite.h(obj), this.b);
        }
    }

    public OnSubscribeCombineLatest(Iterable iterable, su2 su2Var) {
        this(null, iterable, su2Var, jn6.d, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    @Override // o.w3
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void call(o.nr7 r9) {
        /*
            r8 = this;
            rx.c[] r0 = r8.a
            if (r0 != 0) goto L46
            java.lang.Iterable r0 = r8.b
            boolean r1 = r0 instanceof java.util.List
            if (r1 == 0) goto L1b
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            rx.c[] r1 = new rx.c[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            rx.c[] r0 = (rx.c[]) r0
            int r1 = r0.length
        L19:
            r4 = r1
            goto L48
        L1b:
            r1 = 8
            rx.c[] r1 = new rx.c[r1]
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
            r3 = 0
        L25:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L43
            java.lang.Object r4 = r0.next()
            rx.c r4 = (rx.c) r4
            int r5 = r1.length
            if (r3 != r5) goto L3d
            int r5 = r3 >> 2
            int r5 = r5 + r3
            rx.c[] r5 = new rx.c[r5]
            java.lang.System.arraycopy(r1, r2, r5, r2, r3)
            r1 = r5
        L3d:
            int r5 = r3 + 1
            r1[r3] = r4
            r3 = r5
            goto L25
        L43:
            r0 = r1
            r4 = r3
            goto L48
        L46:
            int r1 = r0.length
            goto L19
        L48:
            if (r4 != 0) goto L4e
            r9.onCompleted()
            return
        L4e:
            rx.internal.operators.OnSubscribeCombineLatest$LatestCoordinator r7 = new rx.internal.operators.OnSubscribeCombineLatest$LatestCoordinator
            o.su2 r3 = r8.c
            int r5 = r8.d
            boolean r6 = r8.e
            r1 = r7
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r7.subscribe(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OnSubscribeCombineLatest.call(o.nr7):void");
    }

    public OnSubscribeCombineLatest(c[] cVarArr, Iterable iterable, su2 su2Var, int i, boolean z) {
        this.a = cVarArr;
        this.b = iterable;
        this.c = su2Var;
        this.d = i;
        this.e = z;
    }
}
