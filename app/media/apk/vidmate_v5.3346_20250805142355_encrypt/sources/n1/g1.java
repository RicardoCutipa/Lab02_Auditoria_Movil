package n1;

import android.database.ContentObserver;
import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class g1 extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d1 f2834a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(d1 d1Var) {
        super(null);
        this.f2834a = d1Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        d1 d1Var = this.f2834a;
        synchronized (d1Var.f2785d) {
            d1Var.e = null;
            n1.f2960i.incrementAndGet();
        }
        synchronized (d1Var) {
            Iterator it = d1Var.f2786f.iterator();
            while (it.hasNext()) {
                ((f1) it.next()).a();
            }
        }
    }
}
