package o;

import java.util.concurrent.TimeUnit;
import rx.c;
import rx.d;
/* loaded from: classes5.dex */
public final class lg5 implements c.a {
    public final long a;
    public final long b;
    public final TimeUnit c;
    public final rx.d d;

    /* loaded from: classes5.dex */
    public class a implements v3 {
        public long a;
        public final /* synthetic */ nr7 b;
        public final /* synthetic */ d.a c;

        public a(nr7 nr7Var, d.a aVar) {
            this.b = nr7Var;
            this.c = aVar;
        }

        @Override // o.v3
        public void call() {
            try {
                nr7 nr7Var = this.b;
                long j = this.a;
                this.a = 1 + j;
                nr7Var.onNext(Long.valueOf(j));
            } catch (Throwable th) {
                try {
                    this.c.unsubscribe();
                } finally {
                    b62.f(th, this.b);
                }
            }
        }
    }

    public lg5(long j, long j2, TimeUnit timeUnit, rx.d dVar) {
        this.a = j;
        this.b = j2;
        this.c = timeUnit;
        this.d = dVar;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        d.a a2 = this.d.a();
        nr7Var.add(a2);
        a2.d(new a(nr7Var, a2), this.a, this.b, this.c);
    }
}
