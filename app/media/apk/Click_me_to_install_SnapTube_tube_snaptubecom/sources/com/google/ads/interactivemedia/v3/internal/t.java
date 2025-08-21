package com.google.ads.interactivemedia.v3.internal;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class t implements q {
    private final q a;

    public t(q qVar) {
        this.a = qVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.q
    public final JSONObject a(View view) {
        return z.a(0, 0, 0, 0);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.q
    public final void a(View view, JSONObject jSONObject, r rVar, boolean z) {
        View rootView;
        ArrayList arrayList = new ArrayList();
        j a = j.a();
        if (a != null) {
            Collection<e> c = a.c();
            IdentityHashMap identityHashMap = new IdentityHashMap((c.size() << 1) + 3);
            for (e eVar : c) {
                View g = eVar.g();
                if (g != null && ho.c(g) && (rootView = g.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float a2 = ho.a(rootView);
                    int size = arrayList.size();
                    while (size > 0 && ho.a((View) arrayList.get(size - 1)) > a2) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            rVar.a((View) obj, this.a, jSONObject);
        }
    }
}
