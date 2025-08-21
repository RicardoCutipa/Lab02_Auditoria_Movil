package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class b9 implements c9 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f2757a;

    /* renamed from: b  reason: collision with root package name */
    public static final o1 f2758b;

    /* renamed from: c  reason: collision with root package name */
    public static final o1 f2759c;

    /* renamed from: d  reason: collision with root package name */
    public static final o1 f2760d;

    static {
        r1 r1Var = new r1(l1.a());
        f2757a = r1Var.b("measurement.sdk.collection.enable_extend_user_property_size", true);
        f2758b = r1Var.b("measurement.sdk.collection.last_deep_link_referrer2", true);
        f2759c = r1Var.b("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        f2760d = r1Var.b("measurement.sdk.collection.last_gclid_from_referrer2", false);
        r1Var.c(0L, "measurement.id.sdk.collection.last_deep_link_referrer2");
    }

    @Override // n1.c9
    public final boolean a() {
        return ((Boolean) f2757a.c()).booleanValue();
    }

    @Override // n1.c9
    public final boolean b() {
        return ((Boolean) f2758b.c()).booleanValue();
    }

    @Override // n1.c9
    public final boolean c() {
        return ((Boolean) f2759c.c()).booleanValue();
    }

    @Override // n1.c9
    public final boolean d() {
        return ((Boolean) f2760d.c()).booleanValue();
    }
}
