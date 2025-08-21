package v3;

import k4.d;
/* compiled from: Notification.java */
/* loaded from: classes.dex */
public final class c<T> {

    /* renamed from: b  reason: collision with root package name */
    public static final c<Object> f4549b = new c<>(null);

    /* renamed from: a  reason: collision with root package name */
    public final Object f4550a;

    public c(Object obj) {
        this.f4550a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return b4.b.a(this.f4550a, ((c) obj).f4550a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f4550a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        Object obj = this.f4550a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (obj instanceof d.a) {
            StringBuilder c6 = c.b.c("OnErrorNotification[");
            c6.append(((d.a) obj).f2174a);
            c6.append("]");
            return c6.toString();
        }
        StringBuilder c7 = c.b.c("OnNextNotification[");
        c7.append(this.f4550a);
        c7.append("]");
        return c7.toString();
    }
}
