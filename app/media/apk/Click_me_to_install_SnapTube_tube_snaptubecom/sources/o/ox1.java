package o;

import java.util.Iterator;
/* loaded from: classes5.dex */
public final class ox1 implements d37, sx1 {
    public final d37 a;
    public final int b;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public final Iterator a;
        public int b;

        public a(ox1 ox1Var) {
            this.a = ox1Var.a.iterator();
            this.b = ox1Var.b;
        }

        public final void a() {
            while (this.b > 0 && this.a.hasNext()) {
                this.a.next();
                this.b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            return this.a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ox1(d37 d37Var, int i) {
        cr3.f(d37Var, "sequence");
        this.a = d37Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // o.sx1
    public d37 a(int i) {
        int i2 = this.b + i;
        if (i2 < 0) {
            return new ox1(this, i);
        }
        return new ox1(this.a, i2);
    }

    @Override // o.d37
    public Iterator iterator() {
        return new a(this);
    }
}
