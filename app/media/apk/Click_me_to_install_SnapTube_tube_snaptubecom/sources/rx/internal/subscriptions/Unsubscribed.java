package rx.internal.subscriptions;

import o.qr7;
/* loaded from: classes5.dex */
public enum Unsubscribed implements qr7 {
    INSTANCE;

    @Override // o.qr7
    public boolean isUnsubscribed() {
        return true;
    }

    @Override // o.qr7
    public void unsubscribe() {
    }
}
