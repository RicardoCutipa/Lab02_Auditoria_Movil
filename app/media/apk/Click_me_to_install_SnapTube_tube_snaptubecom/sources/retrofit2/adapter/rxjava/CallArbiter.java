package retrofit2.adapter.rxjava;

import java.util.concurrent.atomic.AtomicInteger;
import o.an6;
import o.b62;
import o.nr7;
import o.qr7;
import o.x46;
import retrofit2.Call;
import retrofit2.Response;
import rx.exceptions.CompositeException;
import rx.exceptions.OnCompletedFailedException;
import rx.exceptions.OnErrorFailedException;
import rx.exceptions.OnErrorNotImplementedException;
/* loaded from: classes5.dex */
final class CallArbiter<T> extends AtomicInteger implements qr7, x46 {
    private static final int STATE_HAS_RESPONSE = 2;
    private static final int STATE_REQUESTED = 1;
    private static final int STATE_TERMINATED = 3;
    private static final int STATE_WAITING = 0;
    private final Call<T> call;
    private volatile Response<T> response;
    private final nr7 subscriber;
    private volatile boolean unsubscribed;

    public CallArbiter(Call<T> call, nr7 nr7Var) {
        super(0);
        this.call = call;
        this.subscriber = nr7Var;
    }

    private void deliverResponse(Response<T> response) {
        try {
            if (!isUnsubscribed()) {
                this.subscriber.onNext(response);
            }
            try {
                if (!isUnsubscribed()) {
                    this.subscriber.onCompleted();
                }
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
                an6.c().b().a(th);
            }
        } catch (OnCompletedFailedException e4) {
            e = e4;
            an6.c().b().a(e);
        } catch (OnErrorFailedException e5) {
            e = e5;
            an6.c().b().a(e);
        } catch (OnErrorNotImplementedException e6) {
            e = e6;
            an6.c().b().a(e);
        } catch (Throwable th2) {
            b62.e(th2);
            try {
                this.subscriber.onError(th2);
            } catch (OnCompletedFailedException e7) {
                e = e7;
                an6.c().b().a(e);
            } catch (OnErrorFailedException e8) {
                e = e8;
                an6.c().b().a(e);
            } catch (OnErrorNotImplementedException e9) {
                e = e9;
                an6.c().b().a(e);
            } catch (Throwable th3) {
                b62.e(th3);
                an6.c().b().a(new CompositeException(th2, th3));
            }
        }
    }

    public void emitError(Throwable th) {
        set(3);
        if (!isUnsubscribed()) {
            try {
                this.subscriber.onError(th);
            } catch (OnCompletedFailedException e) {
                e = e;
                an6.c().b().a(e);
            } catch (OnErrorFailedException e2) {
                e = e2;
                an6.c().b().a(e);
            } catch (OnErrorNotImplementedException e3) {
                e = e3;
                an6.c().b().a(e);
            } catch (Throwable th2) {
                b62.e(th2);
                an6.c().b().a(new CompositeException(th, th2));
            }
        }
    }

    public void emitResponse(Response<T> response) {
        while (true) {
            int i = get();
            if (i != 0) {
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new IllegalStateException("Unknown state: " + i);
                    }
                    throw new AssertionError();
                } else if (compareAndSet(1, 3)) {
                    deliverResponse(response);
                    return;
                }
            } else {
                this.response = response;
                if (compareAndSet(0, 2)) {
                    return;
                }
            }
        }
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        return this.unsubscribed;
    }

    @Override // o.x46
    public void request(long j) {
        if (j == 0) {
            return;
        }
        while (true) {
            int i = get();
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("Unknown state: " + i);
                        }
                        return;
                    } else if (compareAndSet(2, 3)) {
                        deliverResponse(this.response);
                        return;
                    }
                } else {
                    return;
                }
            } else if (compareAndSet(0, 1)) {
                return;
            }
        }
    }

    @Override // o.qr7
    public void unsubscribe() {
        this.unsubscribed = true;
        this.call.cancel();
    }
}
