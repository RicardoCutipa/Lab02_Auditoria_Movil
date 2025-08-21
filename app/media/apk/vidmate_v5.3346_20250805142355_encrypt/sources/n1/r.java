package n1;

import android.os.Bundle;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class r extends jb.a {
    public final /* synthetic */ Bundle e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ jb f3018f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(jb jbVar, Bundle bundle) {
        super(true);
        this.f3018f = jbVar;
        this.e = bundle;
    }

    @Override // n1.jb.a
    public final void a() {
        this.f3018f.e.setConditionalUserProperty(this.e, this.f2904a);
    }
}
