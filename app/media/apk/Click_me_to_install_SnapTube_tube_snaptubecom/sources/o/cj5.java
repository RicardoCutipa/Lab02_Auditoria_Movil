package o;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import rx.c;
import rx.internal.producers.SingleDelayedProducer;
/* loaded from: classes5.dex */
public final class cj5 implements c.b {

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public boolean a;
        public List b = new LinkedList();
        public final /* synthetic */ SingleDelayedProducer c;
        public final /* synthetic */ nr7 d;

        public a(SingleDelayedProducer singleDelayedProducer, nr7 nr7Var) {
            this.c = singleDelayedProducer;
            this.d = nr7Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.a) {
                this.a = true;
                try {
                    ArrayList arrayList = new ArrayList(this.b);
                    this.b = null;
                    this.c.setValue(arrayList);
                } catch (Throwable th) {
                    b62.f(th, this);
                }
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.d.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (!this.a) {
                this.b.add(obj);
            }
        }

        @Override // o.nr7
        public void onStart() {
            request(Long.MAX_VALUE);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public static final cj5 a = new cj5();
    }

    public static cj5 b() {
        return b.a;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(nr7Var);
        a aVar = new a(singleDelayedProducer, nr7Var);
        nr7Var.add(aVar);
        nr7Var.setProducer(singleDelayedProducer);
        return aVar;
    }
}
