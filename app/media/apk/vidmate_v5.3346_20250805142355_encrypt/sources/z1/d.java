package z1;

import android.os.Bundle;
import p1.b5;
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.4.0 */
/* loaded from: classes.dex */
public final class d implements b5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f4847a;

    public d(e eVar) {
        this.f4847a = eVar;
    }

    @Override // p1.b5
    public final void a(long j6, Bundle bundle, String str, String str2) {
        if (str != null && !str.equals("crash") && (!a.f4839a.contains(str2))) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("name", str2);
            bundle2.putLong("timestampInMillis", j6);
            bundle2.putBundle("params", bundle);
            ((b2.a) this.f4847a.f4848a).a(3, bundle2);
        }
    }
}
