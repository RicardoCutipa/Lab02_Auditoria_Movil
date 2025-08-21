package n1;

import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class b extends jb.a {
    public final /* synthetic */ String e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f2743f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ q8 f2744g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ jb f2745h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(jb jbVar, String str, String str2, q8 q8Var) {
        super(true);
        this.f2745h = jbVar;
        this.e = str;
        this.f2743f = str2;
        this.f2744g = q8Var;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f2745h.e.getConditionalUserProperties(this.e, this.f2743f, this.f2744g);
    }

    @Override // n1.jb.a
    public final void b() {
        this.f2744g.f(null);
    }
}
