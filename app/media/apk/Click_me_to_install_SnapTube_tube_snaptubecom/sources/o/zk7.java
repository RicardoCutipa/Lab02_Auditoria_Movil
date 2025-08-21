package o;
/* loaded from: classes5.dex */
public final class zk7 extends dl7 {
    public zk7(int i) {
        super(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        if (k() == h()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        if (obj != null) {
            Object[] objArr = this.b;
            long j = this.a;
            long h = h();
            long a = a(h);
            if (e(objArr, a) != null) {
                if (h - k() > j) {
                    return false;
                }
                do {
                } while (e(objArr, a) != null);
                g(objArr, a, obj);
                i(h + 1);
                return true;
            }
            g(objArr, a, obj);
            i(h + 1);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // java.util.Queue
    public Object peek() {
        Object d;
        long l = l();
        do {
            long k = k();
            if (k >= l) {
                long h = h();
                if (k >= h) {
                    return null;
                }
                m(h);
            }
            d = d(a(k));
        } while (d == null);
        return d;
    }

    @Override // java.util.Queue, o.lr4
    public Object poll() {
        long k;
        long l = l();
        do {
            k = k();
            if (k >= l) {
                long h = h();
                if (k >= h) {
                    return null;
                }
                m(h);
            }
        } while (!j(k, 1 + k));
        long a = a(k);
        Object[] objArr = this.b;
        Object c = c(objArr, a);
        f(objArr, a, null);
        return c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long k = k();
        while (true) {
            long h = h();
            long k2 = k();
            if (k == k2) {
                return (int) (h - k2);
            }
            k = k2;
        }
    }
}
