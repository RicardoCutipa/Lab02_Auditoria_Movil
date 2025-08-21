package rx.internal.operators;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import o.ai5;
import o.b62;
import o.ds7;
import o.f24;
import o.l21;
import o.nr7;
import o.ou2;
import o.q38;
import o.qr7;
import o.v3;
import o.w3;
import o.x46;
import rx.c;
import rx.exceptions.OnErrorThrowable;
/* loaded from: classes5.dex */
public final class OperatorReplay extends l21 implements qr7 {
    public static final ou2 e = new a();
    public final rx.c b;
    public final AtomicReference c;
    public final ou2 d;

    /* loaded from: classes5.dex */
    public static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements e {
        private static final long serialVersionUID = 2346567790059478686L;
        long index;
        int size;
        Node tail;

        public BoundedReplayBuffer() {
            Node node = new Node(null, 0L);
            this.tail = node;
            set(node);
        }

        public final void addLast(Node node) {
            this.tail.set(node);
            this.tail = node;
            this.size++;
        }

        public final void collect(Collection<? super T> collection) {
            Node initialHead = getInitialHead();
            while (true) {
                initialHead = initialHead.get();
                if (initialHead != null) {
                    Object leaveTransform = leaveTransform(initialHead.value);
                    if (!NotificationLite.f(leaveTransform) && !NotificationLite.g(leaveTransform)) {
                        collection.add((Object) NotificationLite.e(leaveTransform));
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // rx.internal.operators.OperatorReplay.e
        public final void complete() {
            Object enterTransform = enterTransform(NotificationLite.b());
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(enterTransform, j));
            truncateFinal();
        }

        public Object enterTransform(Object obj) {
            return obj;
        }

        @Override // rx.internal.operators.OperatorReplay.e
        public final void error(Throwable th) {
            Object enterTransform = enterTransform(NotificationLite.c(th));
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(enterTransform, j));
            truncateFinal();
        }

        public Node getInitialHead() {
            return get();
        }

        public boolean hasCompleted() {
            Object obj = this.tail.value;
            if (obj != null && NotificationLite.f(leaveTransform(obj))) {
                return true;
            }
            return false;
        }

        public boolean hasError() {
            Object obj = this.tail.value;
            if (obj != null && NotificationLite.g(leaveTransform(obj))) {
                return true;
            }
            return false;
        }

        public Object leaveTransform(Object obj) {
            return obj;
        }

        @Override // rx.internal.operators.OperatorReplay.e
        public final void next(T t) {
            Object enterTransform = enterTransform(NotificationLite.h(t));
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(enterTransform, j));
            truncate();
        }

        public final void removeFirst() {
            Node node = get().get();
            if (node != null) {
                this.size--;
                setFirst(node);
                return;
            }
            throw new IllegalStateException("Empty list!");
        }

        public final void removeSome(int i) {
            Node node = get();
            while (i > 0) {
                node = node.get();
                i--;
                this.size--;
            }
            setFirst(node);
        }

        @Override // rx.internal.operators.OperatorReplay.e
        public final void replay(InnerProducer<T> innerProducer) {
            nr7 nr7Var;
            Node node;
            synchronized (innerProducer) {
                try {
                    if (innerProducer.emitting) {
                        innerProducer.missed = true;
                        return;
                    }
                    innerProducer.emitting = true;
                    while (!innerProducer.isUnsubscribed()) {
                        Node node2 = (Node) innerProducer.index();
                        if (node2 == null) {
                            node2 = getInitialHead();
                            innerProducer.index = node2;
                            innerProducer.addTotalRequested(node2.index);
                        }
                        if (innerProducer.isUnsubscribed() || (nr7Var = innerProducer.child) == null) {
                            return;
                        }
                        long j = innerProducer.get();
                        long j2 = 0;
                        while (j2 != j && (node = node2.get()) != null) {
                            Object leaveTransform = leaveTransform(node.value);
                            try {
                                if (NotificationLite.a(nr7Var, leaveTransform)) {
                                    innerProducer.index = null;
                                    return;
                                }
                                j2++;
                                if (innerProducer.isUnsubscribed()) {
                                    return;
                                }
                                node2 = node;
                            } catch (Throwable th) {
                                innerProducer.index = null;
                                b62.e(th);
                                innerProducer.unsubscribe();
                                if (!NotificationLite.g(leaveTransform) && !NotificationLite.f(leaveTransform)) {
                                    nr7Var.onError(OnErrorThrowable.addValueAsLastCause(th, NotificationLite.e(leaveTransform)));
                                    return;
                                }
                                return;
                            }
                        }
                        if (j2 != 0) {
                            innerProducer.index = node2;
                            if (j != Long.MAX_VALUE) {
                                innerProducer.produced(j2);
                            }
                        }
                        synchronized (innerProducer) {
                            try {
                                if (!innerProducer.missed) {
                                    innerProducer.emitting = false;
                                    return;
                                }
                                innerProducer.missed = false;
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        public final void setFirst(Node node) {
            set(node);
        }

        public void truncate() {
        }

        public void truncateFinal() {
        }
    }

    /* loaded from: classes5.dex */
    public static final class InnerProducer<T> extends AtomicLong implements x46, qr7 {
        static final long UNSUBSCRIBED = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        nr7 child;
        boolean emitting;
        Object index;
        boolean missed;
        final f parent;
        final AtomicLong totalRequested = new AtomicLong();

        public InnerProducer(f fVar, nr7 nr7Var) {
            this.parent = fVar;
            this.child = nr7Var;
        }

        public void addTotalRequested(long j) {
            long j2;
            long j3;
            do {
                j2 = this.totalRequested.get();
                j3 = j2 + j;
                if (j3 < 0) {
                    j3 = Long.MAX_VALUE;
                }
            } while (!this.totalRequested.compareAndSet(j2, j3));
        }

        public <U> U index() {
            return (U) this.index;
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        public long produced(long j) {
            long j2;
            long j3;
            if (j > 0) {
                do {
                    j2 = get();
                    if (j2 == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    j3 = j2 - j;
                    if (j3 < 0) {
                        throw new IllegalStateException("More produced (" + j + ") than requested (" + j2 + ")");
                    }
                } while (!compareAndSet(j2, j3));
                return j3;
            }
            throw new IllegalArgumentException("Cant produce zero or less");
        }

        @Override // o.x46
        public void request(long j) {
            long j2;
            long j3;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i < 0) {
                return;
            }
            do {
                j2 = get();
                if (j2 == Long.MIN_VALUE) {
                    return;
                }
                if (j2 >= 0 && i == 0) {
                    return;
                }
                j3 = j2 + j;
                if (j3 < 0) {
                    j3 = Long.MAX_VALUE;
                }
            } while (!compareAndSet(j2, j3));
            addTotalRequested(j);
            this.parent.g(this);
            this.parent.a.replay(this);
        }

        @Override // o.qr7
        public void unsubscribe() {
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.h(this);
                this.parent.g(this);
                this.child = null;
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class Node extends AtomicReference<Node> {
        private static final long serialVersionUID = 245354315435971818L;
        final long index;
        final Object value;

        public Node(Object obj, long j) {
            this.value = obj;
            this.index = j;
        }
    }

    /* loaded from: classes5.dex */
    public static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        final int limit;
        final long maxAgeInMillis;
        final rx.d scheduler;

        public SizeAndTimeBoundReplayBuffer(int i, long j, rx.d dVar) {
            this.scheduler = dVar;
            this.limit = i;
            this.maxAgeInMillis = j;
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Object enterTransform(Object obj) {
            return new q38(this.scheduler.b(), obj);
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Node getInitialHead() {
            Node node;
            long b = this.scheduler.b() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                Object obj = node2.value;
                Object leaveTransform = leaveTransform(obj);
                if (NotificationLite.f(leaveTransform) || NotificationLite.g(leaveTransform) || ((q38) obj).a() > b) {
                    break;
                }
                node3 = node2.get();
            }
            return node;
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Object leaveTransform(Object obj) {
            return ((q38) obj).b();
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncate() {
            Node node;
            long b = this.scheduler.b() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 != null) {
                    int i2 = this.size;
                    if (i2 > this.limit) {
                        i++;
                        this.size = i2 - 1;
                        node3 = node2.get();
                    } else if (((q38) node2.value).a() > b) {
                        break;
                    } else {
                        i++;
                        this.size--;
                        node3 = node2.get();
                    }
                } else {
                    break;
                }
            }
            if (i != 0) {
                setFirst(node);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
            setFirst(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
            return;
         */
        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void truncateFinal() {
            /*
                r10 = this;
                rx.d r0 = r10.scheduler
                long r0 = r0.b()
                long r2 = r10.maxAgeInMillis
                long r0 = r0 - r2
                java.lang.Object r2 = r10.get()
                rx.internal.operators.OperatorReplay$Node r2 = (rx.internal.operators.OperatorReplay.Node) r2
                java.lang.Object r3 = r2.get()
                rx.internal.operators.OperatorReplay$Node r3 = (rx.internal.operators.OperatorReplay.Node) r3
                r4 = 0
            L16:
                r9 = r3
                r3 = r2
                r2 = r9
                if (r2 == 0) goto L3a
                int r5 = r10.size
                r6 = 1
                if (r5 <= r6) goto L3a
                java.lang.Object r5 = r2.value
                o.q38 r5 = (o.q38) r5
                long r7 = r5.a()
                int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r5 > 0) goto L3a
                int r4 = r4 + 1
                int r3 = r10.size
                int r3 = r3 - r6
                r10.size = r3
                java.lang.Object r3 = r2.get()
                rx.internal.operators.OperatorReplay$Node r3 = (rx.internal.operators.OperatorReplay.Node) r3
                goto L16
            L3a:
                if (r4 == 0) goto L3f
                r10.setFirst(r3)
            L3f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OperatorReplay.SizeAndTimeBoundReplayBuffer.truncateFinal():void");
        }
    }

    /* loaded from: classes5.dex */
    public static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        final int limit;

        public SizeBoundReplayBuffer(int i) {
            this.limit = i;
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncate() {
            if (this.size > this.limit) {
                removeFirst();
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements e {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;

        public UnboundedReplayBuffer(int i) {
            super(i);
        }

        @Override // rx.internal.operators.OperatorReplay.e
        public void complete() {
            add(NotificationLite.b());
            this.size++;
        }

        @Override // rx.internal.operators.OperatorReplay.e
        public void error(Throwable th) {
            add(NotificationLite.c(th));
            this.size++;
        }

        @Override // rx.internal.operators.OperatorReplay.e
        public void next(T t) {
            add(NotificationLite.h(t));
            this.size++;
        }

        @Override // rx.internal.operators.OperatorReplay.e
        public void replay(InnerProducer<T> innerProducer) {
            int i;
            synchronized (innerProducer) {
                try {
                    if (innerProducer.emitting) {
                        innerProducer.missed = true;
                        return;
                    }
                    innerProducer.emitting = true;
                    while (!innerProducer.isUnsubscribed()) {
                        int i2 = this.size;
                        Integer num = (Integer) innerProducer.index();
                        if (num != null) {
                            i = num.intValue();
                        } else {
                            i = 0;
                        }
                        nr7 nr7Var = innerProducer.child;
                        if (nr7Var == null) {
                            return;
                        }
                        long j = innerProducer.get();
                        long j2 = 0;
                        while (j2 != j && i < i2) {
                            Object obj = get(i);
                            try {
                                if (NotificationLite.a(nr7Var, obj) || innerProducer.isUnsubscribed()) {
                                    return;
                                }
                                i++;
                                j2++;
                            } catch (Throwable th) {
                                b62.e(th);
                                innerProducer.unsubscribe();
                                if (!NotificationLite.g(obj) && !NotificationLite.f(obj)) {
                                    nr7Var.onError(OnErrorThrowable.addValueAsLastCause(th, NotificationLite.e(obj)));
                                    return;
                                }
                                return;
                            }
                        }
                        if (j2 != 0) {
                            innerProducer.index = Integer.valueOf(i);
                            if (j != Long.MAX_VALUE) {
                                innerProducer.produced(j2);
                            }
                        }
                        synchronized (innerProducer) {
                            try {
                                if (!innerProducer.missed) {
                                    innerProducer.emitting = false;
                                    return;
                                }
                                innerProducer.missed = false;
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class a implements ou2 {
        @Override // o.ou2, java.util.concurrent.Callable
        public Object call() {
            return new UnboundedReplayBuffer(16);
        }
    }

    /* loaded from: classes5.dex */
    public static class b implements ou2 {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // o.ou2, java.util.concurrent.Callable
        /* renamed from: a */
        public e call() {
            return new SizeBoundReplayBuffer(this.a);
        }
    }

    /* loaded from: classes5.dex */
    public static class c implements ou2 {
        public final /* synthetic */ int a;
        public final /* synthetic */ long b;
        public final /* synthetic */ rx.d c;

        public c(int i, long j, rx.d dVar) {
            this.a = i;
            this.b = j;
            this.c = dVar;
        }

        @Override // o.ou2, java.util.concurrent.Callable
        /* renamed from: a */
        public e call() {
            return new SizeAndTimeBoundReplayBuffer(this.a, this.b, this.c);
        }
    }

    /* loaded from: classes5.dex */
    public static class d implements c.a {
        public final /* synthetic */ AtomicReference a;
        public final /* synthetic */ ou2 b;

        public d(AtomicReference atomicReference, ou2 ou2Var) {
            this.a = atomicReference;
            this.b = ou2Var;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            f fVar;
            while (true) {
                fVar = (f) this.a.get();
                if (fVar != null) {
                    break;
                }
                f fVar2 = new f((e) this.b.call());
                fVar2.e();
                if (f24.a(this.a, fVar, fVar2)) {
                    fVar = fVar2;
                    break;
                }
            }
            InnerProducer innerProducer = new InnerProducer(fVar, nr7Var);
            fVar.c(innerProducer);
            nr7Var.add(innerProducer);
            fVar.a.replay(innerProducer);
            nr7Var.setProducer(innerProducer);
        }
    }

    /* loaded from: classes5.dex */
    public interface e {
        void complete();

        void error(Throwable th);

        void next(Object obj);

        void replay(InnerProducer innerProducer);
    }

    /* loaded from: classes5.dex */
    public static final class f extends nr7 implements qr7 {
        public static final InnerProducer[] p = new InnerProducer[0];
        public static final InnerProducer[] q = new InnerProducer[0];
        public final e a;
        public boolean b;
        public volatile boolean c;
        public volatile long f;
        public long g;
        public boolean i;
        public boolean j;
        public long k;
        public long l;
        public volatile x46 m;
        public List n;

        /* renamed from: o  reason: collision with root package name */
        public boolean f709o;
        public final ai5 d = new ai5();
        public InnerProducer[] e = p;
        public final AtomicBoolean h = new AtomicBoolean();

        /* loaded from: classes5.dex */
        public class a implements v3 {
            public a() {
            }

            @Override // o.v3
            public void call() {
                if (!f.this.c) {
                    synchronized (f.this.d) {
                        try {
                            if (!f.this.c) {
                                f.this.d.g();
                                f.this.f++;
                                f.this.c = true;
                            }
                        } finally {
                        }
                    }
                }
            }
        }

        public f(e eVar) {
            this.a = eVar;
            request(0L);
        }

        public boolean c(InnerProducer innerProducer) {
            innerProducer.getClass();
            if (this.c) {
                return false;
            }
            synchronized (this.d) {
                try {
                    if (this.c) {
                        return false;
                    }
                    this.d.a(innerProducer);
                    this.f++;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public InnerProducer[] d() {
            InnerProducer[] innerProducerArr;
            synchronized (this.d) {
                Object[] h = this.d.h();
                int length = h.length;
                innerProducerArr = new InnerProducer[length];
                System.arraycopy(h, 0, innerProducerArr, 0, length);
            }
            return innerProducerArr;
        }

        public void e() {
            add(ds7.a(new a()));
        }

        public void f(long j, long j2) {
            long j3 = this.l;
            x46 x46Var = this.m;
            long j4 = j - j2;
            if (j4 != 0) {
                this.k = j;
                if (x46Var != null) {
                    if (j3 != 0) {
                        this.l = 0L;
                        x46Var.request(j3 + j4);
                        return;
                    }
                    x46Var.request(j4);
                    return;
                }
                long j5 = j3 + j4;
                if (j5 < 0) {
                    j5 = Long.MAX_VALUE;
                }
                this.l = j5;
            } else if (j3 != 0 && x46Var != null) {
                this.l = 0L;
                x46Var.request(j3);
            }
        }

        public void g(InnerProducer innerProducer) {
            InnerProducer[] d;
            long j;
            List<InnerProducer> list;
            boolean z;
            long j2;
            InnerProducer[] d2;
            if (isUnsubscribed()) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.i) {
                        if (innerProducer != null) {
                            List list2 = this.n;
                            if (list2 == null) {
                                list2 = new ArrayList();
                                this.n = list2;
                            }
                            list2.add(innerProducer);
                        } else {
                            this.f709o = true;
                        }
                        this.j = true;
                        return;
                    }
                    this.i = true;
                    long j3 = this.k;
                    if (innerProducer != null) {
                        j = Math.max(j3, innerProducer.totalRequested.get());
                    } else {
                        long j4 = j3;
                        for (InnerProducer innerProducer2 : d()) {
                            if (innerProducer2 != null) {
                                j4 = Math.max(j4, innerProducer2.totalRequested.get());
                            }
                        }
                        j = j4;
                    }
                    f(j, j3);
                    while (!isUnsubscribed()) {
                        synchronized (this) {
                            try {
                                if (!this.j) {
                                    this.i = false;
                                    return;
                                }
                                this.j = false;
                                list = this.n;
                                this.n = null;
                                z = this.f709o;
                                this.f709o = false;
                            } finally {
                            }
                        }
                        long j5 = this.k;
                        if (list != null) {
                            j2 = j5;
                            for (InnerProducer innerProducer3 : list) {
                                j2 = Math.max(j2, innerProducer3.totalRequested.get());
                            }
                        } else {
                            j2 = j5;
                        }
                        if (z) {
                            for (InnerProducer innerProducer4 : d()) {
                                if (innerProducer4 != null) {
                                    j2 = Math.max(j2, innerProducer4.totalRequested.get());
                                }
                            }
                        }
                        f(j2, j5);
                    }
                } finally {
                }
            }
        }

        public void h(InnerProducer innerProducer) {
            if (this.c) {
                return;
            }
            synchronized (this.d) {
                try {
                    if (this.c) {
                        return;
                    }
                    this.d.e(innerProducer);
                    if (this.d.b()) {
                        this.e = p;
                    }
                    this.f++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void i() {
            InnerProducer[] innerProducerArr = this.e;
            if (this.g != this.f) {
                synchronized (this.d) {
                    try {
                        innerProducerArr = this.e;
                        Object[] h = this.d.h();
                        int length = h.length;
                        if (innerProducerArr.length != length) {
                            innerProducerArr = new InnerProducer[length];
                            this.e = innerProducerArr;
                        }
                        System.arraycopy(h, 0, innerProducerArr, 0, length);
                        this.g = this.f;
                    } finally {
                    }
                }
            }
            e eVar = this.a;
            for (InnerProducer innerProducer : innerProducerArr) {
                if (innerProducer != null) {
                    eVar.replay(innerProducer);
                }
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.b) {
                this.b = true;
                try {
                    this.a.complete();
                    i();
                } finally {
                    unsubscribe();
                }
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (!this.b) {
                this.b = true;
                try {
                    this.a.error(th);
                    i();
                } finally {
                    unsubscribe();
                }
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (!this.b) {
                this.a.next(obj);
                i();
            }
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            if (this.m == null) {
                this.m = x46Var;
                g(null);
                i();
                return;
            }
            throw new IllegalStateException("Only a single producer can be set on a Subscriber.");
        }
    }

    public OperatorReplay(c.a aVar, rx.c cVar, AtomicReference atomicReference, ou2 ou2Var) {
        super(aVar);
        this.b = cVar;
        this.c = atomicReference;
        this.d = ou2Var;
    }

    public static l21 b1(rx.c cVar) {
        return f1(cVar, e);
    }

    public static l21 c1(rx.c cVar, int i) {
        if (i == Integer.MAX_VALUE) {
            return b1(cVar);
        }
        return f1(cVar, new b(i));
    }

    public static l21 d1(rx.c cVar, long j, TimeUnit timeUnit, rx.d dVar) {
        return e1(cVar, j, timeUnit, dVar, Integer.MAX_VALUE);
    }

    public static l21 e1(rx.c cVar, long j, TimeUnit timeUnit, rx.d dVar, int i) {
        return f1(cVar, new c(i, timeUnit.toMillis(j), dVar));
    }

    public static l21 f1(rx.c cVar, ou2 ou2Var) {
        AtomicReference atomicReference = new AtomicReference();
        return new OperatorReplay(new d(atomicReference, ou2Var), cVar, atomicReference, ou2Var);
    }

    @Override // o.l21
    public void Z0(w3 w3Var) {
        f fVar;
        while (true) {
            fVar = (f) this.c.get();
            if (fVar != null && !fVar.isUnsubscribed()) {
                break;
            }
            f fVar2 = new f((e) this.d.call());
            fVar2.e();
            if (f24.a(this.c, fVar, fVar2)) {
                fVar = fVar2;
                break;
            }
        }
        boolean z = false;
        if (!fVar.h.get() && fVar.h.compareAndSet(false, true)) {
            z = true;
        }
        w3Var.call(fVar);
        if (z) {
            this.b.R0(fVar);
        }
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        f fVar = (f) this.c.get();
        if (fVar != null && !fVar.isUnsubscribed()) {
            return false;
        }
        return true;
    }

    @Override // o.qr7
    public void unsubscribe() {
        this.c.lazySet(null);
    }
}
