package rx.internal.operators;

import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import o.bm7;
import o.f16;
import o.jn6;
import o.ll7;
import o.nr7;
import o.sl7;
import o.wd8;
import o.x46;
import o.xz0;
import o.zz;
import rx.c;
import rx.exceptions.CompositeException;
import rx.exceptions.MissingBackpressureException;
import rx.exceptions.OnErrorThrowable;
import rx.internal.util.ScalarSynchronousObservable;
import rx.internal.util.atomic.SpscExactAtomicArrayQueue;
/* loaded from: classes5.dex */
public final class OperatorMerge implements c.b {
    public final boolean a;
    public final int b;

    /* loaded from: classes5.dex */
    public static final class MergeProducer<T> extends AtomicLong implements x46 {
        private static final long serialVersionUID = -1214379189873595503L;
        final d subscriber;

        public MergeProducer(d dVar) {
            this.subscriber = dVar;
        }

        public long produced(int i) {
            return addAndGet(-i);
        }

        @Override // o.x46
        public void request(long j) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                if (get() == Long.MAX_VALUE) {
                    return;
                }
                zz.b(this, j);
                this.subscriber.e();
            } else if (i >= 0) {
            } else {
                throw new IllegalArgumentException("n >= 0 required");
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class a {
        public static final OperatorMerge a = new OperatorMerge(true, Integer.MAX_VALUE);
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public static final OperatorMerge a = new OperatorMerge(false, Integer.MAX_VALUE);
    }

    /* loaded from: classes5.dex */
    public static final class c extends nr7 {
        public static final int f = jn6.d / 4;
        public final d a;
        public final long b;
        public volatile boolean c;
        public volatile jn6 d;
        public int e;

        public c(d dVar, long j) {
            this.a = dVar;
            this.b = j;
        }

        public void c(long j) {
            int i = this.e - ((int) j);
            if (i > f) {
                this.e = i;
                return;
            }
            int i2 = jn6.d;
            this.e = i2;
            int i3 = i2 - i;
            if (i3 > 0) {
                request(i3);
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            this.c = true;
            this.a.e();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.k().offer(th);
            this.c = true;
            this.a.e();
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.s(this, obj);
        }

        @Override // o.nr7
        public void onStart() {
            int i = jn6.d;
            this.e = i;
            request(i);
        }
    }

    /* loaded from: classes5.dex */
    public static final class d extends nr7 {
        public static final c[] r = new c[0];
        public final nr7 a;
        public final boolean b;
        public final int c;
        public MergeProducer d;
        public volatile Queue e;
        public volatile xz0 f;
        public volatile ConcurrentLinkedQueue g;
        public volatile boolean h;
        public boolean i;
        public boolean j;
        public final Object k = new Object();
        public volatile c[] l = r;
        public long m;
        public long n;

        /* renamed from: o  reason: collision with root package name */
        public int f708o;
        public final int p;
        public int q;

        public d(nr7 nr7Var, boolean z, int i) {
            this.a = nr7Var;
            this.b = z;
            this.c = i;
            if (i == Integer.MAX_VALUE) {
                this.p = Integer.MAX_VALUE;
                request(Long.MAX_VALUE);
                return;
            }
            this.p = Math.max(1, i >> 1);
            request(i);
        }

        public void c(c cVar) {
            j().a(cVar);
            synchronized (this.k) {
                c[] cVarArr = this.l;
                int length = cVarArr.length;
                c[] cVarArr2 = new c[length + 1];
                System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
                cVarArr2[length] = cVar;
                this.l = cVarArr2;
            }
        }

        public boolean d() {
            if (this.a.isUnsubscribed()) {
                return true;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = this.g;
            if (!this.b && concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
                try {
                    p();
                    return true;
                } finally {
                    unsubscribe();
                }
            }
            return false;
        }

        public void e() {
            synchronized (this) {
                try {
                    if (this.i) {
                        this.j = true;
                        return;
                    }
                    this.i = true;
                    g();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f() {
            int i = this.q + 1;
            if (i == this.p) {
                this.q = 0;
                q(i);
                return;
            }
            this.q = i;
        }

        public void g() {
            boolean z;
            boolean z2;
            long j;
            int i;
            boolean z3;
            int i2;
            try {
                nr7 nr7Var = this.a;
                while (!d()) {
                    Queue queue = this.e;
                    long j2 = this.d.get();
                    if (j2 == Long.MAX_VALUE) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (queue != null) {
                        int i3 = 0;
                        while (true) {
                            j = j2;
                            int i4 = 0;
                            i = i3;
                            Object obj = null;
                            while (true) {
                                if (j <= 0) {
                                    break;
                                }
                                Object poll = queue.poll();
                                if (d()) {
                                    return;
                                }
                                if (poll == null) {
                                    obj = poll;
                                    break;
                                }
                                try {
                                    nr7Var.onNext(NotificationLite.e(poll));
                                    i++;
                                    i4++;
                                    j--;
                                    obj = poll;
                                }
                            }
                            if (i4 > 0) {
                                if (z2) {
                                    j = Long.MAX_VALUE;
                                } else {
                                    j = this.d.produced(i4);
                                }
                            }
                            if (j == 0 || obj == null) {
                                break;
                            }
                            i3 = i;
                            j2 = j;
                        }
                    } else {
                        j = j2;
                        i = 0;
                    }
                    boolean z4 = this.h;
                    Queue queue2 = this.e;
                    c[] cVarArr = this.l;
                    int length = cVarArr.length;
                    if (z4 && ((queue2 == null || queue2.isEmpty()) && length == 0)) {
                        ConcurrentLinkedQueue concurrentLinkedQueue = this.g;
                        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
                            p();
                            return;
                        }
                        nr7Var.onCompleted();
                        return;
                    }
                    if (length > 0) {
                        boolean z5 = z2;
                        long j3 = this.n;
                        int i5 = this.f708o;
                        if (length <= i5 || cVarArr[i5].b != j3) {
                            if (length <= i5) {
                                i5 = 0;
                            }
                            for (int i6 = 0; i6 < length && cVarArr[i5].b != j3; i6++) {
                                i5++;
                                if (i5 == length) {
                                    i5 = 0;
                                }
                            }
                            this.f708o = i5;
                            this.n = cVarArr[i5].b;
                        }
                        z3 = false;
                        for (int i7 = 0; i7 < length; i7++) {
                            if (d()) {
                                return;
                            }
                            c cVar = cVarArr[i5];
                            Object obj2 = null;
                            do {
                                int i8 = 0;
                                while (j > 0) {
                                    if (d()) {
                                        return;
                                    }
                                    jn6 jn6Var = cVar.d;
                                    if (jn6Var == null || (obj2 = jn6Var.i()) == null) {
                                        break;
                                    }
                                    nr7Var.onNext(NotificationLite.e(obj2));
                                    j--;
                                    i8++;
                                }
                                if (i8 > 0) {
                                    if (!z5) {
                                        j = this.d.produced(i8);
                                    } else {
                                        j = Long.MAX_VALUE;
                                    }
                                    cVar.c(i8);
                                }
                                i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                                if (i2 == 0) {
                                    break;
                                }
                            } while (obj2 != null);
                            boolean z6 = cVar.c;
                            jn6 jn6Var2 = cVar.d;
                            if (z6 && (jn6Var2 == null || jn6Var2.e())) {
                                o(cVar);
                                if (d()) {
                                    return;
                                }
                                i++;
                                z3 = true;
                            }
                            if (i2 == 0) {
                                break;
                            }
                            i5++;
                            if (i5 == length) {
                                i5 = 0;
                            }
                        }
                        this.f708o = i5;
                        this.n = cVarArr[i5].b;
                    } else {
                        z3 = false;
                    }
                    if (i > 0) {
                        request(i);
                    }
                    if (!z3) {
                        synchronized (this) {
                            try {
                                if (!this.j) {
                                    try {
                                        this.i = false;
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        while (true) {
                                            try {
                                                break;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                this.j = false;
                            } catch (Throwable th3) {
                                th = th3;
                                z = false;
                            }
                        }
                        try {
                            break;
                            throw th;
                        } catch (Throwable th4) {
                            th = th4;
                            if (!z) {
                                synchronized (this) {
                                    this.i = false;
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                z = false;
            }
        }

        public void h(Object obj, long j) {
            try {
                this.a.onNext(obj);
                if (j != Long.MAX_VALUE) {
                    try {
                        this.d.produced(1);
                    }
                }
                int i = this.q + 1;
                if (i == this.p) {
                    this.q = 0;
                    q(i);
                } else {
                    this.q = i;
                }
                synchronized (this) {
                    if (!this.j) {
                        this.i = false;
                        return;
                    }
                    this.j = false;
                    g();
                }
            }
        }

        public void i(c cVar, Object obj, long j) {
            try {
                this.a.onNext(obj);
                if (j != Long.MAX_VALUE) {
                    try {
                        this.d.produced(1);
                    }
                }
                cVar.c(1L);
                synchronized (this) {
                    if (!this.j) {
                        this.i = false;
                        return;
                    }
                    this.j = false;
                    g();
                }
            }
        }

        public xz0 j() {
            boolean z;
            xz0 xz0Var = this.f;
            if (xz0Var == null) {
                synchronized (this) {
                    try {
                        xz0Var = this.f;
                        if (xz0Var == null) {
                            xz0Var = new xz0();
                            this.f = xz0Var;
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    add(xz0Var);
                }
            }
            return xz0Var;
        }

        public Queue k() {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.g;
            if (concurrentLinkedQueue == null) {
                synchronized (this) {
                    try {
                        concurrentLinkedQueue = this.g;
                        if (concurrentLinkedQueue == null) {
                            concurrentLinkedQueue = new ConcurrentLinkedQueue();
                            this.g = concurrentLinkedQueue;
                        }
                    } finally {
                    }
                }
            }
            return concurrentLinkedQueue;
        }

        @Override // o.qd5
        /* renamed from: l */
        public void onNext(rx.c cVar) {
            if (cVar == null) {
                return;
            }
            if (cVar == rx.c.A()) {
                f();
            } else if (cVar instanceof ScalarSynchronousObservable) {
                r(((ScalarSynchronousObservable) cVar).X0());
            } else {
                long j = this.m;
                this.m = 1 + j;
                c cVar2 = new c(this, j);
                c(cVar2);
                cVar.R0(cVar2);
                e();
            }
        }

        public void m(Object obj) {
            Queue spscExactAtomicArrayQueue;
            Queue queue = this.e;
            if (queue == null) {
                int i = this.c;
                if (i == Integer.MAX_VALUE) {
                    queue = new bm7(jn6.d);
                } else {
                    if (f16.a(i)) {
                        if (wd8.b()) {
                            spscExactAtomicArrayQueue = new ll7(i);
                        } else {
                            spscExactAtomicArrayQueue = new sl7(i);
                        }
                    } else {
                        spscExactAtomicArrayQueue = new SpscExactAtomicArrayQueue(i);
                    }
                    queue = spscExactAtomicArrayQueue;
                }
                this.e = queue;
            }
            if (!queue.offer(NotificationLite.h(obj))) {
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(new MissingBackpressureException(), obj));
            }
        }

        public void n(c cVar, Object obj) {
            jn6 jn6Var = cVar.d;
            if (jn6Var == null) {
                jn6Var = jn6.b();
                cVar.add(jn6Var);
                cVar.d = jn6Var;
            }
            try {
                jn6Var.g(NotificationLite.h(obj));
            } catch (IllegalStateException e) {
                if (!cVar.isUnsubscribed()) {
                    cVar.unsubscribe();
                    cVar.onError(e);
                }
            } catch (MissingBackpressureException e2) {
                cVar.unsubscribe();
                cVar.onError(e2);
            }
        }

        public void o(c cVar) {
            jn6 jn6Var = cVar.d;
            if (jn6Var != null) {
                jn6Var.j();
            }
            this.f.c(cVar);
            synchronized (this.k) {
                try {
                    c[] cVarArr = this.l;
                    int length = cVarArr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            if (!cVar.equals(cVarArr[i])) {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    if (i < 0) {
                        return;
                    }
                    if (length == 1) {
                        this.l = r;
                        return;
                    }
                    c[] cVarArr2 = new c[length - 1];
                    System.arraycopy(cVarArr, 0, cVarArr2, 0, i);
                    System.arraycopy(cVarArr, i + 1, cVarArr2, i, (length - i) - 1);
                    this.l = cVarArr2;
                } finally {
                }
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            this.h = true;
            e();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            k().offer(th);
            this.h = true;
            e();
        }

        public final void p() {
            ArrayList arrayList = new ArrayList(this.g);
            if (arrayList.size() == 1) {
                this.a.onError((Throwable) arrayList.get(0));
            } else {
                this.a.onError(new CompositeException(arrayList));
            }
        }

        public void q(long j) {
            request(j);
        }

        public void r(Object obj) {
            long j = this.d.get();
            boolean z = false;
            if (j != 0) {
                synchronized (this) {
                    try {
                        j = this.d.get();
                        if (!this.i && j != 0) {
                            z = true;
                            this.i = true;
                        }
                    } finally {
                    }
                }
            }
            if (z) {
                Queue queue = this.e;
                if (queue != null && !queue.isEmpty()) {
                    m(obj);
                    g();
                    return;
                }
                h(obj, j);
                return;
            }
            m(obj);
            e();
        }

        public void s(c cVar, Object obj) {
            long j = this.d.get();
            boolean z = false;
            if (j != 0) {
                synchronized (this) {
                    try {
                        j = this.d.get();
                        if (!this.i && j != 0) {
                            z = true;
                            this.i = true;
                        }
                    } finally {
                    }
                }
            }
            if (z) {
                jn6 jn6Var = cVar.d;
                if (jn6Var != null && !jn6Var.e()) {
                    n(cVar, obj);
                    g();
                    return;
                }
                i(cVar, obj, j);
                return;
            }
            n(cVar, obj);
            e();
        }
    }

    public OperatorMerge(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public static OperatorMerge b(boolean z) {
        if (z) {
            return a.a;
        }
        return b.a;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        d dVar = new d(nr7Var, this.a, this.b);
        MergeProducer mergeProducer = new MergeProducer(dVar);
        dVar.d = mergeProducer;
        nr7Var.add(dVar);
        nr7Var.setProducer(mergeProducer);
        return dVar;
    }
}
