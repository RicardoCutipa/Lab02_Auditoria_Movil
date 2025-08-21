package n1;

import android.app.Activity;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class z extends jb.a {
    public final /* synthetic */ Activity e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ jb.b f3176f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(jb.b bVar, Activity activity) {
        super(true);
        this.f3176f = bVar;
        this.e = activity;
    }

    @Override // n1.jb.a
    public final void a() {
        jb.this.e.onActivityDestroyed(new h1.b(this.e), this.f2905b);
    }
}
