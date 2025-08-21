package n1;

import android.app.Activity;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class x extends jb.a {
    public final /* synthetic */ Activity e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q8 f3150f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ jb.b f3151g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(jb.b bVar, Activity activity, q8 q8Var) {
        super(true);
        this.f3151g = bVar;
        this.e = activity;
        this.f3150f = q8Var;
    }

    @Override // n1.jb.a
    public final void a() {
        jb.this.e.onActivitySaveInstanceState(new h1.b(this.e), this.f3150f, this.f2905b);
    }
}
