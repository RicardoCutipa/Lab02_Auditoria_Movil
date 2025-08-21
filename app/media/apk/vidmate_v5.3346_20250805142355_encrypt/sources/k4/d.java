package k4;

import java.io.Serializable;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NotificationLite.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f2172a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ d[] f2173b;

    /* compiled from: NotificationLite.java */
    /* loaded from: classes.dex */
    public static final class a implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        public final Throwable f2174a;

        public a(Throwable th) {
            this.f2174a = th;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return b4.b.a(this.f2174a, ((a) obj).f2174a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f2174a.hashCode();
        }

        public final String toString() {
            StringBuilder c6 = c.b.c("NotificationLite.Error[");
            c6.append(this.f2174a);
            c6.append("]");
            return c6.toString();
        }
    }

    static {
        d dVar = new d();
        f2172a = dVar;
        f2173b = new d[]{dVar};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f2173b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
