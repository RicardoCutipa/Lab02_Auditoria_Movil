package o;

import java.util.Iterator;
/* loaded from: classes5.dex */
public abstract class l37 {

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public int a;
        public final /* synthetic */ j37 b;

        public a(j37 j37Var) {
            this.b = j37Var;
            this.a = j37Var.e();
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public j37 next() {
            j37 j37Var = this.b;
            int e = j37Var.e();
            int i = this.a;
            this.a = i - 1;
            return j37Var.h(e - i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements Iterator, ix3 {
        public int a;
        public final /* synthetic */ j37 b;

        public b(j37 j37Var) {
            this.b = j37Var;
            this.a = j37Var.e();
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public String next() {
            j37 j37Var = this.b;
            int e = j37Var.e();
            int i = this.a;
            this.a = i - 1;
            return j37Var.f(e - i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements Iterable, ix3 {
        public final /* synthetic */ j37 a;

        public c(j37 j37Var) {
            this.a = j37Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.a);
        }
    }

    /* loaded from: classes5.dex */
    public static final class d implements Iterable, ix3 {
        public final /* synthetic */ j37 a;

        public d(j37 j37Var) {
            this.a = j37Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new b(this.a);
        }
    }

    public static final Iterable a(j37 j37Var) {
        cr3.f(j37Var, "<this>");
        return new c(j37Var);
    }

    public static final Iterable b(j37 j37Var) {
        cr3.f(j37Var, "<this>");
        return new d(j37Var);
    }
}
