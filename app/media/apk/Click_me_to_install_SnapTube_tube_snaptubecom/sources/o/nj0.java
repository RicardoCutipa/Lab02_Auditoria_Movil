package o;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
/* loaded from: classes2.dex */
public abstract class nj0 implements hs7 {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final PriorityQueue c;
    public b d;
    public long e;
    public long f;

    /* loaded from: classes2.dex */
    public static final class b extends ks7 implements Comparable {
        public long i;

        public b() {
        }

        @Override // java.lang.Comparable
        /* renamed from: s */
        public int compareTo(b bVar) {
            if (h() != bVar.h()) {
                if (!h()) {
                    return -1;
                }
                return 1;
            }
            long j = this.e - bVar.e;
            if (j == 0) {
                j = this.i - bVar.i;
                if (j == 0) {
                    return 0;
                }
            }
            if (j <= 0) {
                return -1;
            }
            return 1;
        }
    }

    /* loaded from: classes2.dex */
    public final class c extends ms7 {
        public c() {
        }

        @Override // o.ms7, o.yj5
        public final void k() {
            nj0.this.h(this);
        }
    }

    public nj0() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new b());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            this.b.add(new c());
        }
        this.c = new PriorityQueue();
    }

    public abstract es7 a();

    public abstract void b(ks7 ks7Var);

    @Override // o.ke1
    /* renamed from: c */
    public ks7 dequeueInputBuffer() {
        boolean z;
        if (this.d == null) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        if (this.a.isEmpty()) {
            return null;
        }
        b bVar = (b) this.a.pollFirst();
        this.d = bVar;
        return bVar;
    }

    @Override // o.ke1
    /* renamed from: d */
    public ms7 dequeueOutputBuffer() {
        if (this.b.isEmpty()) {
            return null;
        }
        while (!this.c.isEmpty() && ((b) this.c.peek()).e <= this.e) {
            b bVar = (b) this.c.poll();
            if (bVar.h()) {
                ms7 ms7Var = (ms7) this.b.pollFirst();
                ms7Var.a(4);
                g(bVar);
                return ms7Var;
            }
            b(bVar);
            if (e()) {
                es7 a2 = a();
                if (!bVar.g()) {
                    ms7 ms7Var2 = (ms7) this.b.pollFirst();
                    ms7Var2.l(bVar.e, a2, Long.MAX_VALUE);
                    g(bVar);
                    return ms7Var2;
                }
            }
            g(bVar);
        }
        return null;
    }

    public abstract boolean e();

    @Override // o.ke1
    /* renamed from: f */
    public void queueInputBuffer(ks7 ks7Var) {
        boolean z;
        if (ks7Var == this.d) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        if (ks7Var.g()) {
            g(this.d);
        } else {
            b bVar = this.d;
            long j = this.f;
            this.f = 1 + j;
            bVar.i = j;
            this.c.add(this.d);
        }
        this.d = null;
    }

    @Override // o.ke1
    public void flush() {
        this.f = 0L;
        this.e = 0L;
        while (!this.c.isEmpty()) {
            g((b) this.c.poll());
        }
        b bVar = this.d;
        if (bVar != null) {
            g(bVar);
            this.d = null;
        }
    }

    public final void g(b bVar) {
        bVar.b();
        this.a.add(bVar);
    }

    public void h(ms7 ms7Var) {
        ms7Var.b();
        this.b.add(ms7Var);
    }

    @Override // o.hs7
    public void setPositionUs(long j) {
        this.e = j;
    }

    @Override // o.ke1
    public void release() {
    }
}
