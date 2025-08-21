package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class d7 implements e7 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f2795a;

    /* renamed from: b  reason: collision with root package name */
    public static final o1 f2796b;

    /* renamed from: c  reason: collision with root package name */
    public static final o1 f2797c;

    /* renamed from: d  reason: collision with root package name */
    public static final o1 f2798d;
    public static final o1 e;

    /* renamed from: f  reason: collision with root package name */
    public static final o1 f2799f;

    static {
        r1 r1Var = new r1(l1.a());
        f2795a = r1Var.b("measurement.gold.enhanced_ecommerce.format_logs", false);
        r1Var.c(0L, "measurement.id.gold.enhanced_ecommerce.service");
        f2796b = r1Var.b("measurement.gold.enhanced_ecommerce.log_nested_complex_events", true);
        f2797c = r1Var.b("measurement.gold.enhanced_ecommerce.nested_param_daily_event_count", false);
        f2798d = r1Var.b("measurement.gold.enhanced_ecommerce.updated_schema.client", true);
        e = r1Var.b("measurement.gold.enhanced_ecommerce.updated_schema.service", false);
        f2799f = r1Var.b("measurement.gold.enhanced_ecommerce.upload_nested_complex_events", false);
    }

    @Override // n1.e7
    public final void a() {
    }

    @Override // n1.e7
    public final boolean b() {
        return ((Boolean) f2795a.c()).booleanValue();
    }

    @Override // n1.e7
    public final boolean c() {
        return ((Boolean) f2796b.c()).booleanValue();
    }

    @Override // n1.e7
    public final boolean d() {
        return ((Boolean) f2797c.c()).booleanValue();
    }

    @Override // n1.e7
    public final boolean e() {
        return ((Boolean) f2798d.c()).booleanValue();
    }

    @Override // n1.e7
    public final boolean f() {
        return ((Boolean) e.c()).booleanValue();
    }

    @Override // n1.e7
    public final boolean m() {
        return ((Boolean) f2799f.c()).booleanValue();
    }
}
