package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class u9 implements v9 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f3093a;

    /* renamed from: b  reason: collision with root package name */
    public static final p1 f3094b;

    /* renamed from: c  reason: collision with root package name */
    public static final p1 f3095c;

    /* renamed from: d  reason: collision with root package name */
    public static final p1 f3096d;
    public static final o1 e;

    static {
        r1 r1Var = new r1(l1.a());
        f3093a = r1Var.b("measurement.test.boolean_flag", false);
        Object obj = n1.f2957f;
        f3094b = new p1(r1Var, "measurement.test.double_flag", Double.valueOf(-3.0d), 1);
        f3095c = r1Var.c(-2L, "measurement.test.int_flag");
        f3096d = r1Var.c(-1L, "measurement.test.long_flag");
        e = r1Var.a("measurement.test.string_flag", "---");
    }

    @Override // n1.v9
    public final boolean a() {
        return ((Boolean) f3093a.c()).booleanValue();
    }

    @Override // n1.v9
    public final double b() {
        return ((Double) f3094b.c()).doubleValue();
    }

    @Override // n1.v9
    public final long c() {
        return ((Long) f3095c.c()).longValue();
    }

    @Override // n1.v9
    public final long d() {
        return ((Long) f3096d.c()).longValue();
    }

    @Override // n1.v9
    public final String e() {
        return (String) e.c();
    }
}
