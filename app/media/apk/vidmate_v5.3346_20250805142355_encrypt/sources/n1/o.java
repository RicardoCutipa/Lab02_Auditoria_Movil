package n1;

import android.util.Log;
import android.util.Pair;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class o extends jb.a {
    public final /* synthetic */ p1.b5 e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ jb f2976f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(jb jbVar, p1.b5 b5Var) {
        super(true);
        this.f2976f = jbVar;
        this.e = b5Var;
    }

    @Override // n1.jb.a
    public final void a() {
        for (int i6 = 0; i6 < this.f2976f.f2901b.size(); i6++) {
            if (this.e.equals(this.f2976f.f2901b.get(i6).first)) {
                this.f2976f.getClass();
                Log.w("FA", "OnEventListener already registered.");
                return;
            }
        }
        jb.c cVar = new jb.c(this.e);
        this.f2976f.f2901b.add(new Pair<>(this.e, cVar));
        this.f2976f.e.registerOnMeasurementEventListener(cVar);
    }
}
