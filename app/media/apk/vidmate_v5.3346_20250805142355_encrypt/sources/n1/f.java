package n1;

import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class f extends jb.a {
    public final /* synthetic */ String e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ jb f2807f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(jb jbVar, String str) {
        super(true);
        this.f2807f = jbVar;
        this.e = str;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f2807f.e.beginAdUnitExposure(this.e, this.f2905b);
    }
}
