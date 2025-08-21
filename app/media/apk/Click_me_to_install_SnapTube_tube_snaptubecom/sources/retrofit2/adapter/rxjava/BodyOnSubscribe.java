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
final class BodyOnSubscribe<T> implements c.a {
    private final c.a upstream;

    /* loaded from: classes5.dex */
    public static class BodySubscriber<R> extends nr7 {
        private final nr7 subscriber;
        private boolean subscriberTerminated;

        public BodySubscriber(nr7 nr7Var) {
            super(nr7Var);
            this.subscriber = nr7Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.subscriberTerminated) {
                this.subscriber.onCompleted();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (!this.subscriberTerminated) {
                this.subscriber.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a Retrofit bug with the full stacktrace.");
            assertionError.initCause(th);
            an6.c().b().a(assertionError);
        }

        @Override // o.qd5
        public /* bridge */ /* synthetic */ void onNext(Object obj) {
            onNext((Response) ((Response) obj));
        }

        public void onNext(Response<R> response) {
            if (response.isSuccessful()) {
                this.subscriber.onNext(response.body());
                return;
            }
            this.subscriberTerminated = true;
            HttpException httpException = new HttpException(response);
            try {
                this.subscriber.onError(httpException);
            } catch (OnCompletedFailedException e) {
                e = e;
                an6.c().b().a(e);
            } catch (OnErrorFailedException e2) {
                e = e2;
                an6.c().b().a(e);
            } catch (OnErrorNotImplementedException e3) {
                e = e3;
                an6.c().b().a(e);
            } catch (Throwable th) {
                b62.e(th);
                an6.c().b().a(new CompositeException(httpException, th));
            }
        }
    }

    public BodyOnSubscribe(c.a aVar) {
        this.upstream = aVar;
    }

    @Override // o.w3
    public void call(nr7 nr7Var) {
        this.upstream.call(new BodySubscriber(nr7Var));
    }
}
