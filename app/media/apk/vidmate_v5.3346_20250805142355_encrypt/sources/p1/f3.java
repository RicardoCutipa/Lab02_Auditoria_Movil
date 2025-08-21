package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class f3<V> {

    /* renamed from: g  reason: collision with root package name */
    public static final Object f3546g = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final String f3547a;

    /* renamed from: b  reason: collision with root package name */
    public final d3<V> f3548b;

    /* renamed from: c  reason: collision with root package name */
    public final V f3549c;

    /* renamed from: d  reason: collision with root package name */
    public final V f3550d;
    public final Object e;

    /* renamed from: f  reason: collision with root package name */
    public volatile V f3551f;

    public f3() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f3(String str, Object obj, Object obj2, d3 d3Var) {
        this.e = new Object();
        this.f3551f = null;
        this.f3547a = str;
        this.f3549c = obj;
        this.f3550d = obj2;
        this.f3548b = d3Var;
    }

    public final V a(V v5) {
        V v6;
        synchronized (this.e) {
        }
        if (v5 != null) {
            return v5;
        }
        if (c1.a.f355c == null) {
            return this.f3549c;
        }
        synchronized (f3546g) {
            if (u1.a.O()) {
                if (this.f3551f == null) {
                    v6 = this.f3549c;
                } else {
                    v6 = this.f3551f;
                }
                return v6;
            }
            try {
                for (f3<?> f3Var : m.f3711a) {
                    if (!u1.a.O()) {
                        V v7 = null;
                        try {
                            d3<?> d3Var = f3Var.f3548b;
                            if (d3Var != null) {
                                v7 = (V) d3Var.a();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f3546g) {
                            f3Var.f3551f = v7;
                        }
                    } else {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                }
            } catch (SecurityException unused2) {
            }
            d3<V> d3Var2 = this.f3548b;
            if (d3Var2 == null) {
                return this.f3549c;
            }
            try {
                return d3Var2.a();
            } catch (IllegalStateException unused3) {
                return this.f3549c;
            } catch (SecurityException unused4) {
                return this.f3549c;
            }
        }
    }
}
