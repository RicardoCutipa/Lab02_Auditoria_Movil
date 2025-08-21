package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class q7 implements r7 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f3008a;

    /* renamed from: b  reason: collision with root package name */
    public static final o1 f3009b;

    /* renamed from: c  reason: collision with root package name */
    public static final o1 f3010c;

    /* renamed from: d  reason: collision with root package name */
    public static final o1 f3011d;

    static {
        r1 r1Var = new r1(l1.a());
        f3008a = r1Var.b("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f3009b = r1Var.b("measurement.audience.refresh_event_count_filters_timestamp", false);
        f3010c = r1Var.b("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f3011d = r1Var.b("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // n1.r7
    public final void a() {
    }

    @Override // n1.r7
    public final boolean b() {
        return ((Boolean) f3008a.c()).booleanValue();
    }

    @Override // n1.r7
    public final boolean c() {
        return ((Boolean) f3009b.c()).booleanValue();
    }

    @Override // n1.r7
    public final boolean d() {
        return ((Boolean) f3010c.c()).booleanValue();
    }

    @Override // n1.r7
    public final boolean e() {
        return ((Boolean) f3011d.c()).booleanValue();
    }
}
