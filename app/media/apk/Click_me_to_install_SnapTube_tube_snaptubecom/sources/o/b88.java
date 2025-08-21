package o;

import java.util.Iterator;
/* loaded from: classes5.dex */
public final class b88 implements d37 {
    public final d37 a;
    public final vu2 b;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public final Iterator a;

        public a() {
            this.a = b88.this.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return b88.this.b.invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b88(d37 d37Var, vu2 vu2Var) {
        cr3.f(d37Var, "sequence");
        cr3.f(vu2Var, "transformer");
        this.a = d37Var;
        this.b = vu2Var;
    }

    public final d37 d(vu2 vu2Var) {
        cr3.f(vu2Var, "iterator");
        return new dn2(this.a, this.b, vu2Var);
    }

    @Override // o.d37
    public Iterator iterator() {
        return new a();
    }
}
