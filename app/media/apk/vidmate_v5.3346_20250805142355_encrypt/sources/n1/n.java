package n1;

import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class n extends jb.a {
    public final /* synthetic */ String e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q8 f2954f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ jb f2955g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(jb jbVar, String str, q8 q8Var) {
        super(true);
        this.f2955g = jbVar;
        this.e = str;
        this.f2954f = q8Var;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f2955g.e.getMaxUserProperties(this.e, this.f2954f);
    }

    @Override // n1.jb.a
    public final void b() {
        this.f2954f.f(null);
    }
}
