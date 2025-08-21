package rx.internal.operators;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import o.nr7;
import o.x46;
import o.zz;
import rx.c;
import rx.exceptions.MissingBackpressureException;
/* loaded from: classes5.dex */
public final class OperatorBufferWithSize implements c.b {
    public final int a;
    public final int b;

    /* loaded from: classes5.dex */
    public static final class BufferOverlap extends nr7 {
        public final nr7 a;
        public final int b;
        public final int c;
        public long d;
        public final ArrayDeque e = new ArrayDeque();
        public final AtomicLong f = new AtomicLong();
        public long g;

        /* loaded from: classes5.dex */
        public final class BufferOverlapProducer extends AtomicBoolean implements x46 {
            private static final long serialVersionUID = -4015894850868853147L;

            public BufferOverlapProducer() {
            }

            @Override // o.x46
            public void request(long j) {
                BufferOverlap bufferOverlap = BufferOverlap.this;
                if (zz.g(bufferOverlap.f, j, bufferOverlap.e, bufferOverlap.a) && j != 0) {
                    if (get() || !compareAndSet(false, true)) {
                        bufferOverlap.request(zz.c(bufferOverlap.c, j));
                    } else {
                        bufferOverlap.request(zz.a(zz.c(bufferOverlap.c, j - 1), bufferOverlap.b));
                    }
                }
            }
        }

        public BufferOverlap(nr7 nr7Var, int i, int i2) {
            this.a = nr7Var;
            this.b = i;
            this.c = i2;
            request(0L);
        }

        public x46 e() {
            return new BufferOverlapProducer();
        }

        @Override // o.qd5
        public void onCompleted() {
            long j = this.g;
            if (j != 0) {
                if (j > this.f.get()) {
                    nr7 nr7Var = this.a;
                    nr7Var.onError(new MissingBackpressureException("More produced than requested? " + j));
                    return;
                }
                this.f.addAndGet(-j);
            }
            zz.d(this.f, this.e, this.a);
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.e.clear();
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            long j = this.d;
            if (j == 0) {
                this.e.offer(new ArrayList(this.b));
            }
            long j2 = j + 1;
            if (j2 == this.c) {
                this.d = 0L;
            } else {
                this.d = j2;
            }
            Iterator it2 = this.e.iterator();
            while (it2.hasNext()) {
                ((List) it2.next()).add(obj);
            }
            List list = (List) this.e.peek();
            if (list != null && list.size() == this.b) {
                this.e.poll();
                this.g++;
                this.a.onNext(list);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class BufferSkip extends nr7 {
        public final nr7 a;
        public final int b;
        public final int c;
        public long d;
        public List e;

        /* loaded from: classes5.dex */
        public final class BufferSkipProducer extends AtomicBoolean implements x46 {
            private static final long serialVersionUID = 3428177408082367154L;

            public BufferSkipProducer() {
            }

            @Override // o.x46
            public void request(long j) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i >= 0) {
                    if (i != 0) {
                        BufferSkip bufferSkip = BufferSkip.this;
                        if (get() || !compareAndSet(false, true)) {
                            bufferSkip.request(zz.c(j, bufferSkip.c));
                            return;
                        } else {
                            bufferSkip.request(zz.a(zz.c(j, bufferSkip.b), zz.c(bufferSkip.c - bufferSkip.b, j - 1)));
                            return;
                        }
                    }
                    return;
                }
                throw new IllegalArgumentException("n >= 0 required but it was " + j);
            }
        }

        public BufferSkip(nr7 nr7Var, int i, int i2) {
            this.a = nr7Var;
            this.b = i;
            this.c = i2;
            request(0L);
        }

        public x46 e() {
            return new BufferSkipProducer();
        }

        @Override // o.qd5
        public void onCompleted() {
            List list = this.e;
            if (list != null) {
                this.e = null;
                this.a.onNext(list);
            }
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.e = null;
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            long j = this.d;
            List list = this.e;
            if (j == 0) {
                list = new ArrayList(this.b);
                this.e = list;
            }
            long j2 = j + 1;
            if (j2 == this.c) {
                this.d = 0L;
            } else {
                this.d = j2;
            }
            if (list != null) {
                list.add(obj);
                if (list.size() == this.b) {
                    this.e = null;
                    this.a.onNext(list);
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class a extends nr7 {
        public final nr7 a;
        public final int b;
        public List c;

        /* renamed from: rx.internal.operators.OperatorBufferWithSize$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0599a implements x46 {
            public C0599a() {
            }

            @Override // o.x46
            public void request(long j) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i >= 0) {
                    if (i != 0) {
                        a.this.request(zz.c(j, a.this.b));
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("n >= required but it was " + j);
            }
        }

        public a(nr7 nr7Var, int i) {
            this.a = nr7Var;
            this.b = i;
            request(0L);
        }

        public x46 d() {
            return new C0599a();
        }

        @Override // o.qd5
        public void onCompleted() {
            List list = this.c;
            if (list != null) {
                this.a.onNext(list);
            }
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.c = null;
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            List list = this.c;
            if (list == null) {
                list = new ArrayList(this.b);
                this.c = list;
            }
            list.add(obj);
            if (list.size() == this.b) {
                this.c = null;
                this.a.onNext(list);
            }
        }
    }

    public OperatorBufferWithSize(int i, int i2) {
        if (i > 0) {
            if (i2 > 0) {
                this.a = i;
                this.b = i2;
                return;
            }
            throw new IllegalArgumentException("skip must be greater than 0");
        }
        throw new IllegalArgumentException("count must be greater than 0");
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        int i = this.b;
        int i2 = this.a;
        if (i == i2) {
            a aVar = new a(nr7Var, i2);
            nr7Var.add(aVar);
            nr7Var.setProducer(aVar.d());
            return aVar;
        } else if (i > i2) {
            BufferSkip bufferSkip = new BufferSkip(nr7Var, i2, i);
            nr7Var.add(bufferSkip);
            nr7Var.setProducer(bufferSkip.e());
            return bufferSkip;
        } else {
            BufferOverlap bufferOverlap = new BufferOverlap(nr7Var, i2, i);
            nr7Var.add(bufferOverlap);
            nr7Var.setProducer(bufferOverlap.e());
            return bufferOverlap;
        }
    }
}
