package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class i5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3628a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f3629b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e5 f3630c;

    public /* synthetic */ i5(e5 e5Var, long j6, int i6) {
        this.f3628a = i6;
        this.f3630c = e5Var;
        this.f3629b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3628a) {
            case 0:
                this.f3630c.q().f4030r.b(this.f3629b);
                this.f3630c.k().f3774n.a(Long.valueOf(this.f3629b), "Session timeout duration set");
                return;
            default:
                this.f3630c.q().f4029q.b(this.f3629b);
                this.f3630c.k().f3774n.a(Long.valueOf(this.f3629b), "Minimum session duration set");
                return;
        }
    }
}
