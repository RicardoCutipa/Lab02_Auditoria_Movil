package n1;

import android.app.Activity;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class d extends jb.a {
    public final /* synthetic */ Activity e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f2777f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f2778g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ jb f2779h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(jb jbVar, Activity activity, String str, String str2) {
        super(true);
        this.f2779h = jbVar;
        this.e = activity;
        this.f2777f = str;
        this.f2778g = str2;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f2779h.e.setCurrentScreen(new h1.b(this.e), this.f2777f, this.f2778g, this.f2904a);
    }
}
