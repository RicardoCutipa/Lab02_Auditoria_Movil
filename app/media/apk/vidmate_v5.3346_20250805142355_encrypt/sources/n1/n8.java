package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class n8 implements k8 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f2973a;

    /* renamed from: b  reason: collision with root package name */
    public static final o1 f2974b;

    static {
        r1 r1Var = new r1(l1.a());
        f2973a = r1Var.b("measurement.collection.efficient_engagement_reporting_enabled_2", true);
        f2974b = r1Var.b("measurement.collection.redundant_engagement_removal_enabled", false);
    }

    @Override // n1.k8
    public final boolean a() {
        return ((Boolean) f2973a.c()).booleanValue();
    }

    @Override // n1.k8
    public final boolean b() {
        return ((Boolean) f2974b.c()).booleanValue();
    }
}
