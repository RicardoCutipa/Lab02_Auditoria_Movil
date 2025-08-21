package o;

import java.util.concurrent.TimeUnit;
import rx.c;
import rx.d;
/* loaded from: classes5.dex */
public final class kg5 implements c.a {
    public final long a;
    public final TimeUnit b;
    public final rx.d c;

    /* loaded from: classes5.dex */
    public class a implements v3 {
        public final /* synthetic */ nr7 a;

        public a(nr7 nr7Var) {
            this.a = nr7Var;
        }

        @Override // o.v3
        public void call() {
            try {
                this.a.onNext(0L);
                this.a.onCompleted();
            } catch (Throwable th) {
                b62.f(th, this.a);
            }
        }
    }

    public kg5(long j, TimeUnit timeUnit, rx.d dVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = dVar;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        d.a a2 = this.c.a();
        nr7Var.add(a2);
        a2.c(new a(nr7Var), this.a, this.b);
    }
}
