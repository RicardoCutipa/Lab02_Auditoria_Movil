package o;

import rx.c;
/* loaded from: classes5.dex */
public class w37 extends fr7 {
    public final v37 b;
    public final fr7 c;

    /* loaded from: classes5.dex */
    public class a implements c.a {
        public final /* synthetic */ fr7 a;

        public a(fr7 fr7Var) {
            this.a = fr7Var;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            this.a.R0(nr7Var);
        }
    }

    public w37(fr7 fr7Var) {
        super(new a(fr7Var));
        this.c = fr7Var;
        this.b = new v37(fr7Var);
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
        this.b.onNext(obj);
    }
}
