package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class x6 implements y6 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f3157a;

    /* renamed from: b  reason: collision with root package name */
    public static final o1 f3158b;

    static {
        r1 r1Var = new r1(l1.a());
        f3157a = r1Var.b("measurement.service.configurable_service_limits", false);
        f3158b = r1Var.b("measurement.client.configurable_service_limits", false);
    }

    @Override // n1.y6
    public final void a() {
    }

    @Override // n1.y6
    public final boolean b() {
        return ((Boolean) f3157a.c()).booleanValue();
    }

    @Override // n1.y6
    public final boolean c() {
        return ((Boolean) f3158b.c()).booleanValue();
    }
}
