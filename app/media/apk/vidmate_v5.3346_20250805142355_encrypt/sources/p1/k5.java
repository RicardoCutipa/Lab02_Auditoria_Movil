package p1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class k5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f3683a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3684b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3685c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f3686d;
    public final /* synthetic */ e5 e;

    public k5(e5 e5Var, String str, String str2, Object obj, long j6) {
        this.e = e5Var;
        this.f3683a = str;
        this.f3684b = str2;
        this.f3685c = obj;
        this.f3686d = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.F(this.f3683a, this.f3684b, this.f3685c, this.f3686d);
    }
}
