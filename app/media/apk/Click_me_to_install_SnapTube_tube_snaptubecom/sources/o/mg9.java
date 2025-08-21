package o;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import o.ef9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class mg9 implements ef9 {
    public final ef9 a;

    public mg9(ef9 ef9Var) {
        this.a = ef9Var;
    }

    @Override // o.ef9
    public JSONObject a(View view) {
        JSONObject c = ng9.c(0, 0, 0, 0);
        ng9.e(c, ih9.a());
        return c;
    }

    public ArrayList b() {
        View rootView;
        ArrayList arrayList = new ArrayList();
        lg9 e = lg9.e();
        if (e != null) {
            Collection<bf9> a = e.a();
            IdentityHashMap identityHashMap = new IdentityHashMap((a.size() * 2) + 3);
            for (bf9 bf9Var : a) {
                View o2 = bf9Var.o();
                if (o2 != null && ei9.e(o2) && (rootView = o2.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float c = ei9.c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && ei9.c((View) arrayList.get(size - 1)) > c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // o.ef9
    public void a(View view, JSONObject jSONObject, ef9.a aVar, boolean z, boolean z2) {
        Iterator it2 = b().iterator();
        while (it2.hasNext()) {
            aVar.a((View) it2.next(), this.a, jSONObject, z2);
        }
    }
}
