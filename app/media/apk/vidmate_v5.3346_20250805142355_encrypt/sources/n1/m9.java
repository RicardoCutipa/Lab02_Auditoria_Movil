package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class m9 implements j9 {

    /* renamed from: a  reason: collision with root package name */
    public static final p1 f2952a;

    static {
        r1 r1Var = new r1(l1.a());
        r1Var.c(0L, "measurement.id.max_bundles_per_iteration");
        f2952a = r1Var.c(2L, "measurement.max_bundles_per_iteration");
    }

    @Override // n1.j9
    public final long a() {
        return ((Long) f2952a.c()).longValue();
    }
}
