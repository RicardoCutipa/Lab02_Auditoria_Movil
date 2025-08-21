package a2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import u1.c;
/* compiled from: ComponentRuntime.java */
/* loaded from: classes.dex */
public final class k extends a {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f114a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f115b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f116c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final q f117d;

    public k(c.ExecutorC0059c executorC0059c, ArrayList arrayList, d... dVarArr) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        q qVar = new q(executorC0059c);
        this.f117d = qVar;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(d.b(qVar, q.class, h2.d.class, h2.c.class));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((g) it.next()).getComponents());
        }
        for (d dVar : dVarArr) {
            if (dVar != null) {
                arrayList2.add(dVar);
            }
        }
        HashMap hashMap = new HashMap(arrayList2.size());
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            d dVar2 = (d) it2.next();
            l lVar = new l(dVar2);
            Iterator it3 = dVar2.f99a.iterator();
            while (it3.hasNext()) {
                Class cls = (Class) it3.next();
                if (dVar2.f102d == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z11 = !z10;
                m mVar = new m(cls, z11);
                if (!hashMap.containsKey(mVar)) {
                    hashMap.put(mVar, new HashSet());
                }
                Set set = (Set) hashMap.get(mVar);
                if (!set.isEmpty() && !z11) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
                set.add(lVar);
            }
        }
        for (Set<l> set2 : hashMap.values()) {
            for (l lVar2 : set2) {
                for (n nVar : lVar2.f118a.f100b) {
                    if (nVar.f125c == 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        Class<?> cls2 = nVar.f123a;
                        if (nVar.f124b == 2) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        Set<l> set3 = (Set) hashMap.get(new m(cls2, z9));
                        if (set3 != null) {
                            for (l lVar3 : set3) {
                                lVar2.f119b.add(lVar3);
                                lVar3.f120c.add(lVar2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Set set4 : hashMap.values()) {
            hashSet.addAll(set4);
        }
        HashSet hashSet2 = new HashSet();
        Iterator it4 = hashSet.iterator();
        while (it4.hasNext()) {
            l lVar4 = (l) it4.next();
            if (lVar4.f120c.isEmpty()) {
                hashSet2.add(lVar4);
            }
        }
        int i6 = 0;
        while (!hashSet2.isEmpty()) {
            l lVar5 = (l) hashSet2.iterator().next();
            hashSet2.remove(lVar5);
            i6++;
            Iterator it5 = lVar5.f119b.iterator();
            while (it5.hasNext()) {
                l lVar6 = (l) it5.next();
                lVar6.f120c.remove(lVar5);
                if (lVar6.f120c.isEmpty()) {
                    hashSet2.add(lVar6);
                }
            }
        }
        if (i6 == arrayList2.size()) {
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                final d dVar3 = (d) it6.next();
                this.f114a.put(dVar3, new r(new l2.a(this, dVar3) { // from class: a2.h

                    /* renamed from: a  reason: collision with root package name */
                    public final k f109a;

                    /* renamed from: b  reason: collision with root package name */
                    public final d f110b;

                    {
                        this.f109a = this;
                        this.f110b = dVar3;
                    }

                    @Override // l2.a
                    public final Object get() {
                        k kVar = this.f109a;
                        d dVar4 = this.f110b;
                        return dVar4.e.c(new t(dVar4, kVar));
                    }
                }));
            }
            for (Map.Entry entry : this.f114a.entrySet()) {
                d dVar4 = (d) entry.getKey();
                if (dVar4.f102d == 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    r rVar = (r) entry.getValue();
                    Iterator it7 = dVar4.f99a.iterator();
                    while (it7.hasNext()) {
                        this.f115b.put((Class) it7.next(), rVar);
                    }
                }
            }
            for (d dVar5 : this.f114a.keySet()) {
                for (n nVar2 : dVar5.f100b) {
                    if (nVar2.f124b == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6 && !this.f115b.containsKey(nVar2.f123a)) {
                        throw new s(String.format("Unsatisfied dependency for component %s: %s", dVar5, nVar2.f123a));
                    }
                }
            }
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry2 : this.f114a.entrySet()) {
                d dVar6 = (d) entry2.getKey();
                if (dVar6.f102d == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    r rVar2 = (r) entry2.getValue();
                    Iterator it8 = dVar6.f99a.iterator();
                    while (it8.hasNext()) {
                        Class cls3 = (Class) it8.next();
                        if (!hashMap2.containsKey(cls3)) {
                            hashMap2.put(cls3, new HashSet());
                        }
                        ((Set) hashMap2.get(cls3)).add(rVar2);
                    }
                }
            }
            for (Map.Entry entry3 : hashMap2.entrySet()) {
                this.f116c.put((Class) entry3.getKey(), new r(new i(0, (Set) entry3.getValue())));
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it9 = hashSet.iterator();
        while (it9.hasNext()) {
            l lVar7 = (l) it9.next();
            if (!lVar7.f120c.isEmpty() && !lVar7.f119b.isEmpty()) {
                arrayList3.add(lVar7.f118a);
            }
        }
        throw new o(arrayList3);
    }

    @Override // a2.e
    public final <T> l2.a<T> b(Class<T> cls) {
        return (l2.a) this.f115b.get(cls);
    }

    @Override // a2.e
    public final l2.a c() {
        r rVar = (r) this.f116c.get(s2.d.class);
        if (rVar != null) {
            return rVar;
        }
        return new l2.a() { // from class: a2.j
            @Override // l2.a
            public final Object get() {
                return Collections.emptySet();
            }
        };
    }
}
