package o;

import com.google.firebase.messaging.reporting.MessagingClientEvent;
/* loaded from: classes2.dex */
public final class or4 {
    public static final or4 b = new a().a();
    public final MessagingClientEvent a;

    /* loaded from: classes2.dex */
    public static final class a {
        public MessagingClientEvent a = null;

        public or4 a() {
            return new or4(this.a);
        }

        public a b(MessagingClientEvent messagingClientEvent) {
            this.a = messagingClientEvent;
            return this;
        }
    }

    public or4(MessagingClientEvent messagingClientEvent) {
        this.a = messagingClientEvent;
    }

    public static a b() {
        return new a();
    }

    public MessagingClientEvent a() {
        return this.a;
    }

    public byte[] c() {
        return n66.a(this);
    }
}
