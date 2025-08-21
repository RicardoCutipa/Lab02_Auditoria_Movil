package z1;

import android.os.Bundle;
import java.util.HashSet;
import p1.b5;
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.4.0 */
/* loaded from: classes.dex */
public final class b implements b5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f4844a;

    public b(c cVar) {
        this.f4844a = cVar;
    }

    @Override // p1.b5
    public final void a(long j6, Bundle bundle, String str, String str2) {
        if (!this.f4844a.f4845a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        HashSet hashSet = a.f4839a;
        String s6 = c1.a.s(str2, u1.a.f4474l, u1.a.f4473k);
        if (s6 != null) {
            str2 = s6;
        }
        bundle2.putString("events", str2);
        ((b2.a) this.f4844a.f4846b).a(2, bundle2);
    }
}
