package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class h9 implements i9 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f2858a;

    /* renamed from: b  reason: collision with root package name */
    public static final o1 f2859b;

    static {
        r1 r1Var = new r1(l1.a());
        f2858a = r1Var.b("measurement.sdk.screen.manual_screen_view_logging", true);
        f2859b = r1Var.b("measurement.sdk.screen.disabling_automatic_reporting", true);
    }

    @Override // n1.i9
    public final void a() {
    }

    @Override // n1.i9
    public final boolean b() {
        return ((Boolean) f2858a.c()).booleanValue();
    }

    @Override // n1.i9
    public final boolean c() {
        return ((Boolean) f2859b.c()).booleanValue();
    }
}
