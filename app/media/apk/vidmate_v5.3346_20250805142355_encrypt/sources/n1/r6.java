package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class r6 implements s6 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f3048a;

    /* renamed from: b  reason: collision with root package name */
    public static final p1 f3049b;

    static {
        r1 r1Var = new r1(l1.a());
        f3048a = r1Var.b("measurement.sdk.attribution.cache", true);
        f3049b = r1Var.c(604800000L, "measurement.sdk.attribution.cache.ttl");
    }

    @Override // n1.s6
    public final boolean a() {
        return ((Boolean) f3048a.c()).booleanValue();
    }

    @Override // n1.s6
    public final long b() {
        return ((Long) f3049b.c()).longValue();
    }
}
