package n1;

import android.os.Bundle;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class c extends jb.a {
    public final /* synthetic */ String e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f2761f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Bundle f2762g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ jb f2763h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(jb jbVar, String str, String str2, Bundle bundle) {
        super(true);
        this.f2763h = jbVar;
        this.e = str;
        this.f2761f = str2;
        this.f2762g = bundle;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f2763h.e.clearConditionalUserProperty(this.e, this.f2761f, this.f2762g);
    }
}
