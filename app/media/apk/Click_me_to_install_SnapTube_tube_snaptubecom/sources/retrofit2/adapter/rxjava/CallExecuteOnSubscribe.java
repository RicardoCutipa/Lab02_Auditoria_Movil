package retrofit2.adapter.rxjava;

import o.b62;
import o.nr7;
import retrofit2.Call;
import rx.c;
/* loaded from: classes5.dex */
final class CallExecuteOnSubscribe<T> implements c.a {
    private final Call<T> originalCall;

    public CallExecuteOnSubscribe(Call<T> call) {
        this.originalCall = call;
    }

    @Override // o.w3
    public void call(nr7 nr7Var) {
        Call<T> mo543clone = this.originalCall.mo543clone();
        CallArbiter callArbiter = new CallArbiter(mo543clone, nr7Var);
        nr7Var.add(callArbiter);
        nr7Var.setProducer(callArbiter);
        try {
            callArbiter.emitResponse(mo543clone.execute());
        } catch (Throwable th) {
            b62.e(th);
            callArbiter.emitError(th);
        }
    }
}
