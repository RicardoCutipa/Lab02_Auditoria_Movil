package o;

import java.util.NoSuchElementException;
import rx.e;
/* loaded from: classes5.dex */
public class fg5 implements e.c {
    public final rx.c a;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public boolean a;
        public boolean b;
        public Object c;
        public final /* synthetic */ rc7 d;

        public a(rc7 rc7Var) {
            this.d = rc7Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.a) {
                if (this.b) {
                    this.d.c(this.c);
                } else {
                    this.d.b(new NoSuchElementException("Observable emitted no items"));
                }
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.d.b(th);
            unsubscribe();
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (this.b) {
                this.a = true;
                this.d.b(new IllegalArgumentException("Observable emitted too many elements"));
                unsubscribe();
                return;
            }
            this.b = true;
            this.c = obj;
        }

        @Override // o.nr7
        public void onStart() {
            request(2L);
        }
    }

    public fg5(rx.c cVar) {
        this.a = cVar;
    }

    public static fg5 b(rx.c cVar) {
        return new fg5(cVar);
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(rc7 rc7Var) {
        a aVar = new a(rc7Var);
        rc7Var.a(aVar);
        this.a.R0(aVar);
    }
}
