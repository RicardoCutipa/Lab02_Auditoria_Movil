package o;

import java.util.Queue;
/* loaded from: classes.dex */
public class bv4 {
    public final ie4 a;

    /* loaded from: classes.dex */
    public class a extends ie4 {
        public a(long j) {
            super(j);
        }

        @Override // o.ie4
        /* renamed from: n */
        public void j(b bVar, Object obj) {
            bVar.c();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public static final Queue d = oi8.f(0);
        public int a;
        public int b;
        public Object c;

        public static b a(Object obj, int i, int i2) {
            b bVar;
            Queue queue = d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b();
            }
            bVar.b(obj, i, i2);
            return bVar;
        }

        public final void b(Object obj, int i, int i2) {
            this.c = obj;
            this.b = i;
            this.a = i2;
        }

        public void c() {
            Queue queue = d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.b != bVar.b || this.a != bVar.a || !this.c.equals(bVar.c)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
        }
    }

    public bv4() {
        this(250L);
    }

    public Object a(Object obj, int i, int i2) {
        b a2 = b.a(obj, i, i2);
        Object g = this.a.g(a2);
        a2.c();
        return g;
    }

    public void b(Object obj, int i, int i2, Object obj2) {
        this.a.k(b.a(obj, i, i2), obj2);
    }

    public bv4(long j) {
        this.a = new a(j);
    }
}
