package m;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import l.e;
import m.d;
/* compiled from: FragmentTransition.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f2428a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8};

    /* renamed from: b  reason: collision with root package name */
    public static final p f2429b = new p();

    /* renamed from: c  reason: collision with root package name */
    public static final t f2430c;

    /* compiled from: FragmentTransition.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public d f2431a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2432b;

        /* renamed from: c  reason: collision with root package name */
        public m.a f2433c;

        /* renamed from: d  reason: collision with root package name */
        public d f2434d;
        public boolean e;
    }

    static {
        t tVar;
        try {
            tVar = (t) Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            tVar = null;
        }
        f2430c = tVar;
    }

    public static void a(ArrayList<View> arrayList, d.b<String, View> bVar, Collection<String> collection) {
        int i6 = bVar.f1112c;
        while (true) {
            i6--;
            if (i6 >= 0) {
                View i7 = bVar.i(i6);
                int i8 = l.e.f2206a;
                if (collection.contains(e.c.k(i7))) {
                    arrayList.add(i7);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0039, code lost:
        if (r6.f2316j != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0062, code lost:
        if (r6.f2332z == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0064, code lost:
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0078, code lost:
        if (r6.f2332z == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x007a, code lost:
        r12 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(m.a r11, m.a.C0038a r12, android.util.SparseArray<m.o.a> r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.o.b(m.a, m.a$a, android.util.SparseArray, boolean, boolean):void");
    }

    public static d.b<String, View> c(t tVar, d.b<String, String> bVar, Object obj, a aVar) {
        aVar.f2431a.getClass();
        bVar.isEmpty();
        bVar.clear();
        return null;
    }

    public static d.b d(d.b bVar, Object obj, a aVar) {
        if (!bVar.isEmpty() && obj != null) {
            d dVar = aVar.f2434d;
            d.b bVar2 = new d.b();
            dVar.getClass();
            t.f(bVar2, null);
            throw null;
        }
        bVar.clear();
        return null;
    }

    public static t e(d dVar, d dVar2) {
        boolean z5;
        Object obj;
        Object obj2;
        Object obj3;
        ArrayList arrayList = new ArrayList();
        if (dVar != null) {
            d.b bVar = dVar.J;
            if (bVar == null || (obj2 = bVar.f2339g) == d.P) {
                obj2 = null;
            }
            if (obj2 != null) {
                arrayList.add(obj2);
            }
            d.b bVar2 = dVar.J;
            if (bVar2 == null || (obj3 = bVar2.f2341i) == d.P) {
                obj3 = null;
            }
            if (obj3 != null) {
                arrayList.add(obj3);
            }
        }
        if (dVar2 != null) {
            d.b bVar3 = dVar2.J;
            if (bVar3 == null || (obj = bVar3.f2340h) == d.P) {
                obj = null;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        p pVar = f2429b;
        boolean z6 = true;
        if (pVar != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (true) {
                if (i6 < size) {
                    if (!pVar.d(arrayList.get(i6))) {
                        z5 = false;
                        break;
                    }
                    i6++;
                } else {
                    z5 = true;
                    break;
                }
            }
            if (z5) {
                return pVar;
            }
        }
        t tVar = f2430c;
        if (tVar != null) {
            int size2 = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size2) {
                    break;
                } else if (!tVar.d(arrayList.get(i7))) {
                    z6 = false;
                    break;
                } else {
                    i7++;
                }
            }
            if (z6) {
                return tVar;
            }
        }
        if (pVar == null && tVar == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static ArrayList<View> f(t tVar, Object obj, d dVar, ArrayList<View> arrayList, View view) {
        if (obj != null) {
            ArrayList<View> arrayList2 = new ArrayList<>();
            dVar.getClass();
            if (arrayList != null) {
                arrayList2.removeAll(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                arrayList2.add(view);
                tVar.b(obj, arrayList2);
                return arrayList2;
            }
            return arrayList2;
        }
        return null;
    }

    public static View g(d.b<String, View> bVar, a aVar, Object obj, boolean z5) {
        ArrayList<String> arrayList;
        String str;
        m.a aVar2 = aVar.f2433c;
        if (obj != null && bVar != null && (arrayList = aVar2.f2289q) != null && !arrayList.isEmpty()) {
            if (z5) {
                str = aVar2.f2289q.get(0);
            } else {
                str = aVar2.f2290r.get(0);
            }
            return bVar.get(str);
        }
        return null;
    }

    public static void h(ArrayList<View> arrayList, int i6) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0169, code lost:
        if (r8 == m.d.P) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0410 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void i(m.g r30, java.util.ArrayList<m.a> r31, java.util.ArrayList<java.lang.Boolean> r32, int r33, int r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 1059
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.o.i(m.g, java.util.ArrayList, java.util.ArrayList, int, int, boolean):void");
    }
}
