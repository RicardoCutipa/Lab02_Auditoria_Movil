package o;

import rx.c;
import rx.internal.operators.OnSubscribeAutoConnect;
/* loaded from: classes5.dex */
public abstract class l21 extends rx.c {

    /* loaded from: classes5.dex */
    public class a implements w3 {
        public final /* synthetic */ qr7[] a;

        public a(qr7[] qr7VarArr) {
            this.a = qr7VarArr;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(qr7 qr7Var) {
            this.a[0] = qr7Var;
        }
    }

    public l21(c.a aVar) {
        super(aVar);
    }

    public rx.c V0() {
        return W0(1);
    }

    public rx.c W0(int i) {
        return X0(i, u4.a());
    }

    public rx.c X0(int i, w3 w3Var) {
        if (i <= 0) {
            Z0(w3Var);
            return this;
        }
        return rx.c.Q0(new OnSubscribeAutoConnect(this, i, w3Var));
    }

    public final qr7 Y0() {
        qr7[] qr7VarArr = new qr7[1];
        Z0(new a(qr7VarArr));
        return qr7VarArr[0];
    }

    public abstract void Z0(w3 w3Var);

    public rx.c a1() {
        return rx.c.Q0(new eg5(this));
    }
}
