package o;
/* loaded from: classes5.dex */
public final class ll7 extends ql7 {
    public ll7(int i) {
        super(i);
    }

    private long h() {
        return wd8.a.getLongVolatile(this, nl7.i);
    }

    private long i() {
        return wd8.a.getLongVolatile(this, rl7.h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        if (i() == h()) {
            return true;
        }
        return false;
    }

    public final void j(long j) {
        wd8.a.putOrderedLong(this, nl7.i, j);
    }

    public final void k(long j) {
        wd8.a.putOrderedLong(this, rl7.h, j);
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        if (obj != null) {
            Object[] objArr = this.b;
            long j = this.producerIndex;
            long a = a(j);
            if (e(objArr, a) != null) {
                return false;
            }
            f(objArr, a, obj);
            k(j + 1);
            return true;
        }
        throw new NullPointerException("null elements not allowed");
    }

    @Override // java.util.Queue
    public Object peek() {
        return d(a(this.consumerIndex));
    }

    @Override // java.util.Queue, o.lr4
    public Object poll() {
        long j = this.consumerIndex;
        long a = a(j);
        Object[] objArr = this.b;
        Object e = e(objArr, a);
        if (e == null) {
            return null;
        }
        f(objArr, a, null);
        j(j + 1);
        return e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long h = h();
        while (true) {
            long i = i();
            long h2 = h();
            if (h == h2) {
                return (int) (i - h2);
            }
            h = h2;
        }
    }
}
