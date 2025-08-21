package o;

import rx.internal.subscriptions.SequentialSubscription;
/* loaded from: classes5.dex */
public final class ky4 implements qr7 {
    public final SequentialSubscription a = new SequentialSubscription();

    public void a(qr7 qr7Var) {
        if (qr7Var != null) {
            this.a.replace(qr7Var);
            return;
        }
        throw new IllegalArgumentException("Subscription can not be null");
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        return this.a.isUnsubscribed();
    }

    @Override // o.qr7
    public void unsubscribe() {
        this.a.unsubscribe();
    }
}
