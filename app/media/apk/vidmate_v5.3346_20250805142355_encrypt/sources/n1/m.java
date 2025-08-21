package n1;

import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class m extends jb.a {
    public final /* synthetic */ String e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f2938f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f2939g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ q8 f2940h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ jb f2941i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(jb jbVar, String str, String str2, boolean z5, q8 q8Var) {
        super(true);
        this.f2941i = jbVar;
        this.e = str;
        this.f2938f = str2;
        this.f2939g = z5;
        this.f2940h = q8Var;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f2941i.e.getUserProperties(this.e, this.f2938f, this.f2939g, this.f2940h);
    }

    @Override // n1.jb.a
    public final void b() {
        this.f2940h.f(null);
    }
}
