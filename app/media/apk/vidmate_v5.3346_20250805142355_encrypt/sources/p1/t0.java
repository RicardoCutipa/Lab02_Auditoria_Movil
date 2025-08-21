package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class t0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3943a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f3944b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3945c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ u1 f3946d;

    public /* synthetic */ t0(u1 u1Var, Object obj, long j6, int i6) {
        this.f3943a = i6;
        this.f3946d = u1Var;
        this.f3945c = obj;
        this.f3944b = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3943a) {
            case 0:
                a aVar = (a) this.f3946d;
                String str = (String) this.f3945c;
                long j6 = this.f3944b;
                aVar.d();
                aVar.n();
                a1.n.d(str);
                if (aVar.f3422d.isEmpty()) {
                    aVar.e = j6;
                }
                Integer num = (Integer) aVar.f3422d.get(str);
                if (num != null) {
                    aVar.f3422d.put(str, Integer.valueOf(num.intValue() + 1));
                    return;
                }
                d.b bVar = aVar.f3422d;
                if (bVar.f1112c >= 100) {
                    aVar.k().f3770j.b("Too many ads visible");
                    return;
                }
                bVar.put(str, 1);
                aVar.f3421c.put(str, Long.valueOf(j6));
                return;
            default:
                y5.F((y5) this.f3946d, (z5) this.f3945c, false, this.f3944b);
                y5 y5Var = (y5) this.f3946d;
                y5Var.f4066d = null;
                c6 u5 = y5Var.u();
                u5.n();
                u5.y();
                u5.a(new z0.k(4, u5, (Object) null));
                return;
        }
    }
}
