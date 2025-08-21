package m;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import l.e;
/* compiled from: FragmentTransitionImpl.java */
/* loaded from: classes.dex */
public final class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2449a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f2450b;

    public s(ArrayList arrayList, d.b bVar) {
        this.f2449a = arrayList;
        this.f2450b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int size = this.f2449a.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) this.f2449a.get(i6);
            int i7 = l.e.f2206a;
            e.c.v(view, (String) this.f2450b.get(e.c.k(view)));
        }
    }
}
