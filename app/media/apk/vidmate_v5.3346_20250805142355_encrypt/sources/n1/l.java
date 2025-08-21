package n1;

import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class l extends jb.a {
    public final /* synthetic */ String e = "Error with data collection. Data lost.";

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f2925f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ jb f2926g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(jb jbVar, Object obj) {
        super(false);
        this.f2926g = jbVar;
        this.f2925f = obj;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f2926g.e.logHealthData(5, this.e, new h1.b(this.f2925f), new h1.b(null), new h1.b(null));
    }
}
