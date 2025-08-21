package com.google.firebase.abt;

import android.content.Context;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.b76;
import o.lg;
import o.t1;
/* loaded from: classes2.dex */
public class FirebaseABTesting {
    public final b76 a;
    public final String b;
    public Integer c = null;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface OriginService {
        public static final String INAPP_MESSAGING = "fiam";
        public static final String REMOTE_CONFIG = "frc";
    }

    public FirebaseABTesting(Context context, b76 b76Var, String str) {
        this.a = b76Var;
        this.b = str;
    }

    public static List c(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(t1.a((Map) it2.next()));
        }
        return arrayList;
    }

    public final void a(lg.c cVar) {
        ((lg) this.a.get()).b(cVar);
    }

    public final void b(List list) {
        ArrayDeque arrayDeque = new ArrayDeque(d());
        int g = g();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            t1 t1Var = (t1) it2.next();
            while (arrayDeque.size() >= g) {
                i(((lg.c) arrayDeque.pollFirst()).b);
            }
            lg.c d = t1Var.d(this.b);
            a(d);
            arrayDeque.offer(d);
        }
    }

    public final List d() {
        return ((lg) this.a.get()).g(this.b, "");
    }

    public final ArrayList e(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            t1 t1Var = (t1) it2.next();
            if (!set.contains(t1Var.b())) {
                arrayList.add(t1Var);
            }
        }
        return arrayList;
    }

    public final ArrayList f(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            lg.c cVar = (lg.c) it2.next();
            if (!set.contains(cVar.b)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public final int g() {
        if (this.c == null) {
            this.c = Integer.valueOf(((lg) this.a.get()).f(this.b));
        }
        return this.c.intValue();
    }

    public void h() {
        m();
        j(d());
    }

    public final void i(String str) {
        ((lg) this.a.get()).clearConditionalUserProperty(str, null, null);
    }

    public final void j(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            i(((lg.c) it2.next()).b);
        }
    }

    public void k(List list) {
        m();
        if (list != null) {
            l(c(list));
            return;
        }
        throw new IllegalArgumentException("The replacementExperiments list is null.");
    }

    public final void l(List list) {
        if (list.isEmpty()) {
            h();
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashSet.add(((t1) it2.next()).b());
        }
        List<lg.c> d = d();
        HashSet hashSet2 = new HashSet();
        for (lg.c cVar : d) {
            hashSet2.add(cVar.b);
        }
        j(f(d, hashSet));
        b(e(list, hashSet2));
    }

    public final void m() {
        if (this.a.get() != null) {
            return;
        }
        throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
    }
}
