package n1;

import android.os.Bundle;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class p extends jb.a {

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f2988f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f2989g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Bundle f2990h;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ jb f2993k;
    public final /* synthetic */ Long e = null;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ boolean f2991i = true;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ boolean f2992j = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(jb jbVar, String str, String str2, Bundle bundle) {
        super(true);
        this.f2993k = jbVar;
        this.f2988f = str;
        this.f2989g = str2;
        this.f2990h = bundle;
    }

    @Override // n1.jb.a
    public final void a() {
        long longValue;
        Long l6 = this.e;
        if (l6 == null) {
            longValue = this.f2904a;
        } else {
            longValue = l6.longValue();
        }
        this.f2993k.e.logEvent(this.f2988f, this.f2989g, this.f2990h, this.f2991i, this.f2992j, longValue);
    }
}
