package o;

import java.util.concurrent.TimeUnit;
import rx.c;
/* loaded from: classes5.dex */
public final class bj5 implements c.b {
    public final long a;
    public final rx.d b;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public long a;
        public final /* synthetic */ nr7 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nr7 nr7Var, nr7 nr7Var2) {
            super(nr7Var);
            this.b = nr7Var2;
            this.a = -1L;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.b.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            long b = bj5.this.b.b();
            long j = this.a;
            if (j == -1 || b < j || b - j >= bj5.this.a) {
                this.a = b;
                this.b.onNext(obj);
            }
        }

        @Override // o.nr7
        public void onStart() {
            request(Long.MAX_VALUE);
        }
    }

    public bj5(long j, TimeUnit timeUnit, rx.d dVar) {
        this.a = timeUnit.toMillis(j);
        this.b = dVar;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        return new a(nr7Var, nr7Var);
    }
}
