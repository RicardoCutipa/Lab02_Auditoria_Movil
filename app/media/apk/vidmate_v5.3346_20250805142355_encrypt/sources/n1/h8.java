package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class h8 implements e8 {

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f2857a;

    static {
        r1 r1Var = new r1(l1.a());
        f2857a = r1Var.b("measurement.client.sessions.check_on_reset_and_enable2", true);
        r1Var.b("measurement.client.sessions.check_on_startup", true);
        r1Var.b("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // n1.e8
    public final void a() {
    }

    @Override // n1.e8
    public final boolean b() {
        return ((Boolean) f2857a.c()).booleanValue();
    }
}
