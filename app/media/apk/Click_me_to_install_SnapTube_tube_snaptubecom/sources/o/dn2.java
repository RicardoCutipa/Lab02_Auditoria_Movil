package o;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class dn2 implements d37 {
    public final d37 a;
    public final vu2 b;
    public final vu2 c;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public final Iterator a;
        public Iterator b;

        public a() {
            this.a = dn2.this.a.iterator();
        }

        public final boolean a() {
            Iterator it2 = this.b;
            if (it2 != null && !it2.hasNext()) {
                this.b = null;
            }
            while (true) {
                if (this.b == null) {
                    if (!this.a.hasNext()) {
                        return false;
                    }
                    Iterator it3 = (Iterator) dn2.this.c.invoke(dn2.this.b.invoke(this.a.next()));
                    if (it3.hasNext()) {
                        this.b = it3;
                        break;
                    }
                } else {
                    break;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return a();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (a()) {
                Iterator it2 = this.b;
                cr3.c(it2);
                return it2.next();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public dn2(d37 d37Var, vu2 vu2Var, vu2 vu2Var2) {
        cr3.f(d37Var, "sequence");
        cr3.f(vu2Var, "transformer");
        cr3.f(vu2Var2, "iterator");
        this.a = d37Var;
        this.b = vu2Var;
        this.c = vu2Var2;
    }

    @Override // o.d37
    public Iterator iterator() {
        return new a();
    }
}
