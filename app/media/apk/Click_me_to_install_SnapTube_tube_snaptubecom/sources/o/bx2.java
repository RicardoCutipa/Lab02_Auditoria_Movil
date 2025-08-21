package o;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class bx2 implements d37 {
    public final tu2 a;
    public final vu2 b;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public Object a;
        public int b = -2;

        public a() {
        }

        private final void a() {
            Object invoke;
            int i;
            if (this.b != -2) {
                vu2 vu2Var = bx2.this.b;
                Object obj = this.a;
                cr3.c(obj);
                invoke = vu2Var.invoke(obj);
            } else {
                invoke = bx2.this.a.invoke();
            }
            this.a = invoke;
            if (invoke == null) {
                i = 0;
            } else {
                i = 1;
            }
            this.b = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < 0) {
                a();
            }
            if (this.b == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.b < 0) {
                a();
            }
            if (this.b != 0) {
                Object obj = this.a;
                cr3.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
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

    public bx2(tu2 tu2Var, vu2 vu2Var) {
        cr3.f(tu2Var, "getInitialValue");
        cr3.f(vu2Var, "getNextValue");
        this.a = tu2Var;
        this.b = vu2Var;
    }

    @Override // o.d37
    public Iterator iterator() {
        return new a();
    }
}
