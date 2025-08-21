package n1;

import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class s extends jb.a {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f3052g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ jb f3054i;
    public final /* synthetic */ String e = "fcm";

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f3051f = "_ln";

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f3053h = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(jb jbVar, String str) {
        super(true);
        this.f3054i = jbVar;
        this.f3052g = str;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f3054i.e.setUserProperty(this.e, this.f3051f, new h1.b(this.f3052g), this.f3053h, this.f2904a);
    }
}
