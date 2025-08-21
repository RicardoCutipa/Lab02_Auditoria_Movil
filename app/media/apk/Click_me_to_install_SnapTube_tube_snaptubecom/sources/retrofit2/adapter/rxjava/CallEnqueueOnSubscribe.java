package retrofit2.adapter.rxjava;

import o.b62;
import o.nr7;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import rx.c;
/* loaded from: classes5.dex */
final class CallEnqueueOnSubscribe<T> implements c.a {
    private final Call<T> originalCall;

    public CallEnqueueOnSubscribe(Call<T> call) {
        this.originalCall = call;
    }

    @Override // o.w3
    public void call(nr7 nr7Var) {
        Call<T> mo543clone = this.originalCall.mo543clone();
        final CallArbiter callArbiter = new CallArbiter(mo543clone, nr7Var);
        nr7Var.add(callArbiter);
        nr7Var.setProducer(callArbiter);
        mo543clone.enqueue(new Callback<T>() { // from class: retrofit2.adapter.rxjava.CallEnqueueOnSubscribe.1
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call, Throwable th) {
                b62.e(th);
                callArbiter.emitError(th);
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call, Response<T> response) {
                callArbiter.emitResponse(response);
            }
        });
    }
}
