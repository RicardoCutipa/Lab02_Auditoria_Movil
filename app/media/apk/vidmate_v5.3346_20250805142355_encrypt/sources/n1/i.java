package n1;

import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class i extends jb.a {
    public final /* synthetic */ q8 e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ jb f2866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(jb jbVar, q8 q8Var) {
        super(true);
        this.f2866f = jbVar;
        this.e = q8Var;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f2866f.e.getCachedAppInstanceId(this.e);
    }

    @Override // n1.jb.a
    public final void b() {
        this.e.f(null);
    }
}
