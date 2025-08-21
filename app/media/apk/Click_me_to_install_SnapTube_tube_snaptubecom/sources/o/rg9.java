package o;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import o.ve9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class rg9 implements ve9 {
    public final ve9 a;

    public rg9(ve9 ve9Var) {
        this.a = ve9Var;
    }

    @Override // o.ve9
    public JSONObject a(View view) {
        JSONObject c = sg9.c(0, 0, 0, 0);
        sg9.e(c, hh9.a());
        return c;
    }

    public ArrayList b() {
        View rootView;
        ArrayList arrayList = new ArrayList();
        qg9 e = qg9.e();
        if (e != null) {
            Collection<se9> a = e.a();
            IdentityHashMap identityHashMap = new IdentityHashMap((a.size() * 2) + 3);
            for (se9 se9Var : a) {
                View j = se9Var.j();
                if (j != null && fi9.g(j) && (rootView = j.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float d = fi9.d(rootView);
                    int size = arrayList.size();
                    while (size > 0 && fi9.d((View) arrayList.get(size - 1)) > d) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // o.ve9
    public void a(View view, JSONObject jSONObject, ve9.a aVar, boolean z, boolean z2) {
        Iterator it2 = b().iterator();
        while (it2.hasNext()) {
            aVar.a((View) it2.next(), this.a, jSONObject, z2);
        }
    }
}
