package o;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class yw7 implements d37 {
    public final d37 a;
    public final vu2 b;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public final Iterator a;
        public int b = -1;
        public Object c;

        public a() {
            this.a = yw7.this.a.iterator();
        }

        private final void a() {
            if (this.a.hasNext()) {
                Object next = this.a.next();
                if (((Boolean) yw7.this.b.invoke(next)).booleanValue()) {
                    this.b = 1;
                    this.c = next;
                    return;
                }
            }
            this.b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == -1) {
                a();
            }
            if (this.b == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.b == -1) {
                a();
            }
            if (this.b != 0) {
                Object obj = this.c;
                this.c = null;
                this.b = -1;
                return obj;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public yw7(d37 d37Var, vu2 vu2Var) {
        cr3.f(d37Var, "sequence");
        cr3.f(vu2Var, "predicate");
        this.a = d37Var;
        this.b = vu2Var;
    }

    @Override // o.d37
    public Iterator iterator() {
        return new a();
    }
}
