package o;

import java.util.Iterator;
/* loaded from: classes.dex */
public abstract class ki7 {

    /* loaded from: classes.dex */
    public static final class a implements Iterator, ix3 {
        public int a;
        public final /* synthetic */ ji7 b;

        public a(ji7 ji7Var) {
            this.b = ji7Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a < this.b.q()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            ji7 ji7Var = this.b;
            int i = this.a;
            this.a = i + 1;
            return ji7Var.r(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final Iterator a(ji7 ji7Var) {
        cr3.g(ji7Var, "receiver$0");
        return new a(ji7Var);
    }
}
