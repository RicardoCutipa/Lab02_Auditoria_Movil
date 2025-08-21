package rx;
/* loaded from: classes5.dex */
public final class Notification {
    public static final Notification d = new Notification(Kind.OnCompleted, null, null);
    public final Kind a;
    public final Throwable b;
    public final Object c;

    /* loaded from: classes5.dex */
    public enum Kind {
        OnNext,
        OnError,
        OnCompleted
    }

    public Notification(Kind kind, Object obj, Throwable th) {
        this.c = obj;
        this.b = th;
        this.a = kind;
    }

    public static Notification a() {
        return d;
    }

    public static Notification b(Throwable th) {
        return new Notification(Kind.OnError, null, th);
    }

    public static Notification c(Object obj) {
        return new Notification(Kind.OnNext, obj, null);
    }

    public Kind d() {
        return this.a;
    }

    public Throwable e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj.getClass() != Notification.class) {
            return false;
        }
        Notification notification = (Notification) obj;
        if (notification.d() != d()) {
            return false;
        }
        Object obj2 = this.c;
        Object obj3 = notification.c;
        if (obj2 != obj3 && (obj2 == null || !obj2.equals(obj3))) {
            return false;
        }
        Throwable th = this.b;
        Throwable th2 = notification.b;
        if (th != th2 && (th == null || !th.equals(th2))) {
            return false;
        }
        return true;
    }

    public Object f() {
        return this.c;
    }

    public boolean g() {
        if (j() && this.b != null) {
            return true;
        }
        return false;
    }

    public boolean h() {
        if (k() && this.c != null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = d().hashCode();
        if (h()) {
            hashCode = (hashCode * 31) + f().hashCode();
        }
        if (g()) {
            return (hashCode * 31) + e().hashCode();
        }
        return hashCode;
    }

    public boolean i() {
        if (d() == Kind.OnCompleted) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if (d() == Kind.OnError) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (d() == Kind.OnNext) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append('[');
        sb.append(super.toString());
        sb.append(' ');
        sb.append(d());
        if (h()) {
            sb.append(' ');
            sb.append(f());
        }
        if (g()) {
            sb.append(' ');
            sb.append(e().getMessage());
        }
        sb.append(']');
        return sb.toString();
    }
}
