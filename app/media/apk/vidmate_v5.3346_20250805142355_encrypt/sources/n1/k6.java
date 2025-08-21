package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class k6 implements l6 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f2920a;

    static {
        r1 r1Var = new r1(l1.a());
        f2920a = r1Var.b("measurement.androidId.delete_feature", true);
        r1Var.b("measurement.log_androidId_enabled", false);
    }

    @Override // n1.l6
    public final boolean a() {
        return ((Boolean) f2920a.c()).booleanValue();
    }
}
