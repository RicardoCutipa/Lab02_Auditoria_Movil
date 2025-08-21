package m;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import l.e;
/* compiled from: FragmentTransitionImpl.java */
/* loaded from: classes.dex */
public final class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f2447a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f2448b;

    public r(ArrayList arrayList, d.b bVar) {
        this.f2447a = arrayList;
        this.f2448b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        int size = this.f2447a.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) this.f2447a.get(i6);
            int i7 = l.e.f2206a;
            String k6 = e.c.k(view);
            if (k6 != null) {
                Iterator it = this.f2448b.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (k6.equals(entry.getValue())) {
                            str = (String) entry.getKey();
                            break;
                        }
                    } else {
                        str = null;
                        break;
                    }
                }
                e.c.v(view, str);
            }
        }
    }
}
