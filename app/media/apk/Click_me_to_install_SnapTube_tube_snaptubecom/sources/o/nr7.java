package o;
/* loaded from: classes5.dex */
public abstract class nr7 implements qd5, qr7 {
    private static final long NOT_SET = Long.MIN_VALUE;
    private x46 producer;
    private long requested;
    private final nr7 subscriber;
    private final bs7 subscriptions;

    public nr7() {
        this(null, false);
    }

    public final void add(qr7 qr7Var) {
        this.subscriptions.a(qr7Var);
    }

    public final void b(long j) {
        long j2 = this.requested;
        if (j2 == Long.MIN_VALUE) {
            this.requested = j;
            return;
        }
        long j3 = j2 + j;
        if (j3 < 0) {
            this.requested = Long.MAX_VALUE;
        } else {
            this.requested = j3;
        }
    }

    @Override // o.qr7
    public final boolean isUnsubscribed() {
        return this.subscriptions.isUnsubscribed();
    }

    public final void request(long j) {
        if (j >= 0) {
            synchronized (this) {
                x46 x46Var = this.producer;
                if (x46Var != null) {
                    x46Var.request(j);
                    return;
                } else {
                    b(j);
                    return;
                }
            }
        }
        throw new IllegalArgumentException("number requested cannot be negative: " + j);
    }

    public void setProducer(x46 x46Var) {
        long j;
        nr7 nr7Var;
        boolean z;
        synchronized (this) {
            j = this.requested;
            this.producer = x46Var;
            nr7Var = this.subscriber;
            if (nr7Var != null && j == Long.MIN_VALUE) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            nr7Var.setProducer(x46Var);
        } else if (j == Long.MIN_VALUE) {
            x46Var.request(Long.MAX_VALUE);
        } else {
            x46Var.request(j);
        }
    }

    @Override // o.qr7
    public final void unsubscribe() {
        this.subscriptions.unsubscribe();
    }

    public nr7(nr7 nr7Var) {
        this(nr7Var, true);
    }

    public nr7(nr7 nr7Var, boolean z) {
        this.requested = Long.MIN_VALUE;
        this.subscriber = nr7Var;
        this.subscriptions = (!z || nr7Var == null) ? new bs7() : nr7Var.subscriptions;
    }

    public void onStart() {
    }
}
