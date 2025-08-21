package retrofit2.adapter.rxjava;

import o.an6;
import o.b62;
import o.nr7;
import retrofit2.Response;
import rx.c;
import rx.exceptions.CompositeException;
import rx.exceptions.OnCompletedFailedException;
import rx.exceptions.OnErrorFailedException;
import rx.exceptions.OnErrorNotImplementedException;
/* loaded from: classes5.dex */
final class ResultOnSubscribe<T> implements c.a {
    private final c.a upstream;

    /* loaded from: classes5.dex */
    public static class ResultSubscriber<R> extends nr7 {
        private final nr7 subscriber;

        public ResultSubscriber(nr7 nr7Var) {
            super(nr7Var);
            this.subscriber = nr7Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.subscriber.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            try {
                this.subscriber.onNext(Result.error(th));
                this.subscriber.onCompleted();
            } catch (Throwable th2) {
                try {
                    this.subscriber.onError(th2);
                } catch (OnCompletedFailedException e) {
                    e = e;
                    an6.c().b().a(e);
                } catch (OnErrorFailedException e2) {
                    e = e2;
                    an6.c().b().a(e);
                } catch (OnErrorNotImplementedException e3) {
                    e = e3;
                    an6.c().b().a(e);
                } catch (Throwable th3) {
                    b62.e(th3);
                    an6.c().b().a(new CompositeException(th2, th3));
                }
            }
        }

        @Override // o.qd5
        public /* bridge */ /* synthetic */ void onNext(Object obj) {
            onNext((Response) ((Response) obj));
        }

        public void onNext(Response<R> response) {
            this.subscriber.onNext(Result.response(response));
        }
    }

    public ResultOnSubscribe(c.a aVar) {
        this.upstream = aVar;
    }

    @Override // o.w3
    public void call(nr7 nr7Var) {
        this.upstream.call(new ResultSubscriber(nr7Var));
    }
}
