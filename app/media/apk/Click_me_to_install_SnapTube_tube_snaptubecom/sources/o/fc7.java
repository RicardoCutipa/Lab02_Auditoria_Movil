package o;

import java.util.NoSuchElementException;
import rx.c;
import rx.e;
/* loaded from: classes5.dex */
public final class fc7 implements e.c {
    public final c.a a;

    /* loaded from: classes5.dex */
    public static final class a extends nr7 {
        public final rc7 a;
        public Object b;
        public int c;

        public a(rc7 rc7Var) {
            this.a = rc7Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            int i = this.c;
            if (i == 0) {
                this.a.b(new NoSuchElementException());
            } else if (i == 1) {
                this.c = 2;
                Object obj = this.b;
                this.b = null;
                this.a.c(obj);
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (this.c == 2) {
                xm6.j(th);
                return;
            }
            this.b = null;
            this.a.b(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            int i = this.c;
            if (i == 0) {
                this.c = 1;
                this.b = obj;
            } else if (i == 1) {
                this.c = 2;
                this.a.b(new IndexOutOfBoundsException("The upstream produced more than one value"));
            }
        }
    }

    public fc7(c.a aVar) {
        this.a = aVar;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(rc7 rc7Var) {
        a aVar = new a(rc7Var);
        rc7Var.a(aVar);
        this.a.call(aVar);
    }
}
