package n1;

import android.app.Activity;
import android.os.Bundle;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class u extends jb.a {
    public final /* synthetic */ Activity e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Bundle f3082f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ jb.b f3083g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(jb.b bVar, Activity activity, Bundle bundle) {
        super(true);
        this.f3083g = bVar;
        this.e = activity;
        this.f3082f = bundle;
    }

    @Override // n1.jb.a
    public final void a() {
        jb.this.e.onActivityCreated(new h1.b(this.e), this.f3082f, this.f2905b);
    }
}
