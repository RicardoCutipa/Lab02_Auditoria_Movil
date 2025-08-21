package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class g9 implements d9 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f2844a;

    /* renamed from: b  reason: collision with root package name */
    public static final o1 f2845b;

    /* renamed from: c  reason: collision with root package name */
    public static final o1 f2846c;

    static {
        r1 r1Var = new r1(l1.a());
        r1Var.c(0L, "measurement.id.lifecycle.app_in_background_parameter");
        f2844a = r1Var.b("measurement.lifecycle.app_backgrounded_engagement", false);
        f2845b = r1Var.b("measurement.lifecycle.app_backgrounded_tracking", true);
        f2846c = r1Var.b("measurement.lifecycle.app_in_background_parameter", false);
        r1Var.c(0L, "measurement.id.lifecycle.app_backgrounded_tracking");
    }

    @Override // n1.d9
    public final boolean a() {
        return ((Boolean) f2844a.c()).booleanValue();
    }

    @Override // n1.d9
    public final boolean b() {
        return ((Boolean) f2845b.c()).booleanValue();
    }

    @Override // n1.d9
    public final boolean c() {
        return ((Boolean) f2846c.c()).booleanValue();
    }
}
