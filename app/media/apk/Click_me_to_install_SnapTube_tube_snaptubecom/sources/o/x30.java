package o;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.phoenix.utils.ThreadPool;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
/* loaded from: classes4.dex */
public abstract class x30 {
    public final Set b = new HashSet();
    public final Set c = new HashSet();
    public Handler a = new Handler(Looper.getMainLooper());

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ int c;
        public final /* synthetic */ WeakReference d;
        public final /* synthetic */ String e;
        public final /* synthetic */ d f;

        /* renamed from: o.x30$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0572a implements Runnable {
            public final /* synthetic */ e a;

            public RunnableC0572a(e eVar) {
                this.a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d b = a.this.b();
                if (b != null) {
                    a aVar = a.this;
                    b.b(aVar.a, aVar.c, this.a);
                }
            }
        }

        /* loaded from: classes4.dex */
        public class b implements Runnable {
            public final /* synthetic */ List a;

            public b(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                d b = a.this.b();
                if (b != null) {
                    a aVar = a.this;
                    b.b(aVar.a, aVar.c, new e(this.a));
                }
            }
        }

        /* loaded from: classes4.dex */
        public class c implements Runnable {
            public final /* synthetic */ ExecutionException a;

            public c(ExecutionException executionException) {
                this.a = executionException;
            }

            @Override // java.lang.Runnable
            public void run() {
                d b = a.this.b();
                if (b != null) {
                    b.a(a.this.a, this.a);
                }
            }
        }

        /* loaded from: classes4.dex */
        public class d implements Runnable {
            public final /* synthetic */ List a;

            public d(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = (d) a.this.d.get();
                if (dVar != null) {
                    a aVar = a.this;
                    dVar.b(aVar.a, aVar.c, new e(this.a));
                }
            }
        }

        /* loaded from: classes4.dex */
        public class e implements Runnable {
            public final /* synthetic */ ExecutionException a;

            public e(ExecutionException executionException) {
                this.a = executionException;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = (d) a.this.d.get();
                if (dVar != null) {
                    dVar.a(a.this.a, this.a);
                }
            }
        }

        public a(int i, boolean z, int i2, WeakReference weakReference, String str, d dVar) {
            this.a = i;
            this.b = z;
            this.c = i2;
            this.d = weakReference;
            this.e = str;
            this.f = dVar;
        }

        public final d b() {
            if (x30.this.p()) {
                return this.f;
            }
            return (d) this.d.get();
        }

        public final boolean c() {
            if (!x30.this.p() && this.d.get() == null) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 282
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: o.x30.a.run():void");
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public SparseArray a = new SparseArray();

        public synchronized Object a(int i) {
            Object obj;
            Reference reference = (Reference) this.a.get(i);
            if (reference == null) {
                obj = null;
            } else {
                obj = reference.get();
            }
            return obj;
        }

        public synchronized void b(int i, Reference reference) {
            if (reference != null) {
                this.a.put(i, reference);
            }
        }

        public synchronized void c(int i) {
            this.a.remove(i);
        }

        public synchronized int d() {
            return this.a.size();
        }
    }

    /* loaded from: classes4.dex */
    public static class c {
        public static Map a = new HashMap();

        public static synchronized b b(String str) {
            b bVar;
            synchronized (c.class) {
                try {
                    bVar = (b) a.get(str);
                    if (bVar == null) {
                        bVar = new b();
                    }
                    a.put(str, bVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return bVar;
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void a(int i, ExecutionException executionException);

        void b(int i, int i2, e eVar);
    }

    public static String j(int i, int i2, Object obj) {
        return i + "." + i2 + "." + String.valueOf(obj);
    }

    public static String l(String str, Class cls) {
        if (str == null) {
            return null;
        }
        return cls.getName() + '*' + str;
    }

    public List e(int i, int i2) {
        List n;
        List g = g(i, i2);
        if (g.size() < i2 && (n = n(i + g.size(), i2 - g.size())) != null) {
            g.addAll(n);
        }
        return g;
    }

    public synchronized void f(int i, int i2, d dVar, boolean z) {
        WeakReference weakReference = new WeakReference(dVar);
        String j = j(i, i2, weakReference.get());
        if (this.b.contains(j)) {
            return;
        }
        a aVar = new a(i, z, i2, weakReference, j, dVar);
        this.b.add(j);
        this.c.add(aVar);
        ThreadPool.a(aVar);
    }

    public final List g(int i, int i2) {
        b k = k();
        ArrayList arrayList = new ArrayList();
        if (k == null) {
            return arrayList;
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = k.d();
        }
        while (i < i3) {
            Object a2 = k.a(i);
            if (a2 == null) {
                break;
            }
            arrayList.add(a2);
            i++;
        }
        return arrayList;
    }

    public e h(int i, int i2) {
        return null;
    }

    public abstract List i(int i, int i2);

    public final b k() {
        String l = l(m(), getClass());
        if (l != null) {
            return c.b(l);
        }
        return null;
    }

    public abstract String m();

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
        o(r7, r8, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0030, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List n(int r7, int r8) {
        /*
            r6 = this;
            r0 = 3
        L1:
            int r1 = r0 + (-1)
            if (r0 <= 0) goto L2c
            java.util.List r0 = r6.i(r7, r8)     // Catch: java.util.concurrent.ExecutionException -> La
            goto L2d
        La:
            r0 = move-exception
            boolean r2 = o.x63.a(r0)
            if (r2 == 0) goto L23
            if (r1 <= 0) goto L23
            int r0 = 2 - r1
            r2 = 1
            int r0 = r2 << r0
            long r2 = (long) r0
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            java.lang.Thread.sleep(r2)     // Catch: java.lang.InterruptedException -> L21
            goto L29
        L21:
            goto L29
        L23:
            boolean r2 = o.x63.c(r0)
            if (r2 == 0) goto L2b
        L29:
            r0 = r1
            goto L1
        L2b:
            throw r0
        L2c:
            r0 = 0
        L2d:
            r6.o(r7, r8, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.x30.n(int, int):java.util.List");
    }

    public final void o(int i, int i2, List list) {
        Object obj;
        b k = k();
        if (k == null) {
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (list != null && i3 < list.size()) {
                obj = list.get(i3);
            } else {
                obj = null;
            }
            if (obj != null) {
                k.b(i + i3, q(obj));
            } else if (i3 < k.d()) {
                k.c(i + i3);
            } else {
                return;
            }
        }
    }

    public boolean p() {
        return false;
    }

    public Reference q(Object obj) {
        return new WeakReference(obj);
    }

    /* loaded from: classes4.dex */
    public static class e implements Cloneable {
        public final List a;
        public final Boolean b;

        public e(List list, Boolean bool) {
            this.a = list == null ? new LinkedList() : list;
            this.b = bool;
        }

        public Object clone() {
            return super.clone();
        }

        public e(List list) {
            this.a = list == null ? new LinkedList() : list;
            this.b = null;
        }
    }
}
