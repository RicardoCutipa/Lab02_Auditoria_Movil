package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class c7 implements z6 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f2774a;

    /* renamed from: b  reason: collision with root package name */
    public static final o1 f2775b;

    static {
        r1 r1Var = new r1(l1.a());
        f2774a = r1Var.b("measurement.sdk.dynamite.allow_remote_dynamite", false);
        r1Var.b("measurement.collection.init_params_control_enabled", true);
        f2775b = r1Var.b("measurement.sdk.dynamite.use_dynamite3", true);
        r1Var.c(0L, "measurement.id.sdk.dynamite.use_dynamite");
    }

    @Override // n1.z6
    public final boolean a() {
        return ((Boolean) f2774a.c()).booleanValue();
    }

    @Override // n1.z6
    public final boolean b() {
        return ((Boolean) f2775b.c()).booleanValue();
    }
}
