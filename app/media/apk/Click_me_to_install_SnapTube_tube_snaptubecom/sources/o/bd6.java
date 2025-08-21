package o;

import android.graphics.Bitmap;
import android.os.Build;
import coil.memory.MemoryCache$Key;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.bd6;
import o.sc6;
/* loaded from: classes.dex */
public final class bd6 implements cy8 {
    public static final a c = new a(null);
    public final HashMap a = new HashMap();
    public int b;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements sc6.a {
        public final Bitmap a;
        public final boolean b;

        public b(Bitmap bitmap, boolean z) {
            cr3.f(bitmap, "bitmap");
            this.a = bitmap;
            this.b = z;
        }

        @Override // o.sc6.a
        public boolean a() {
            return this.b;
        }

        @Override // o.sc6.a
        public Bitmap b() {
            return this.a;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        public final int a;
        public final WeakReference b;
        public final boolean c;
        public final int d;

        public c(int i, WeakReference weakReference, boolean z, int i2) {
            cr3.f(weakReference, "bitmap");
            this.a = i;
            this.b = weakReference;
            this.c = z;
            this.d = i2;
        }

        public final WeakReference a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }

        public final int c() {
            return this.d;
        }

        public final boolean d() {
            return this.c;
        }
    }

    public bd6(hb4 hb4Var) {
    }

    public static final boolean g(c cVar) {
        cr3.f(cVar, "it");
        if (cVar.a().get() == null) {
            return true;
        }
        return false;
    }

    @Override // o.cy8
    public synchronized void a(int i) {
        if (i >= 10 && i != 20) {
            f();
        }
    }

    @Override // o.cy8
    public synchronized boolean b(Bitmap bitmap) {
        boolean z;
        try {
            cr3.f(bitmap, "bitmap");
            int identityHashCode = System.identityHashCode(bitmap);
            Collection values = i().values();
            cr3.e(values, "cache.values");
            Iterator it2 = values.iterator();
            loop0: while (true) {
                z = false;
                int i = 0;
                if (!it2.hasNext()) {
                    break;
                }
                ArrayList arrayList = (ArrayList) it2.next();
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i2 = i + 1;
                        if (((c) arrayList.get(i)).b() == identityHashCode) {
                            arrayList.remove(i);
                            z = true;
                            break loop0;
                        } else if (i2 > size) {
                            break;
                        } else {
                            i = i2;
                        }
                    }
                }
            }
            h();
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    @Override // o.cy8
    public synchronized sc6.a c(MemoryCache$Key memoryCache$Key) {
        b bVar;
        try {
            cr3.f(memoryCache$Key, "key");
            ArrayList arrayList = (ArrayList) this.a.get(memoryCache$Key);
            b bVar2 = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size() - 1;
            if (size >= 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    c cVar = (c) arrayList.get(i);
                    Bitmap bitmap = (Bitmap) cVar.a().get();
                    if (bitmap == null) {
                        bVar = null;
                    } else {
                        bVar = new b(bitmap, cVar.d());
                    }
                    if (bVar == null) {
                        if (i2 > size) {
                            break;
                        }
                        i = i2;
                    } else {
                        bVar2 = bVar;
                        break;
                    }
                }
            }
            h();
            return bVar2;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.cy8
    public synchronized void d(MemoryCache$Key memoryCache$Key, Bitmap bitmap, boolean z, int i) {
        try {
            cr3.f(memoryCache$Key, "key");
            cr3.f(bitmap, "bitmap");
            HashMap hashMap = this.a;
            Object obj = hashMap.get(memoryCache$Key);
            if (obj == null) {
                obj = new ArrayList();
                hashMap.put(memoryCache$Key, obj);
            }
            ArrayList arrayList = (ArrayList) obj;
            int identityHashCode = System.identityHashCode(bitmap);
            c cVar = new c(identityHashCode, new WeakReference(bitmap), z, i);
            int size = arrayList.size() - 1;
            if (size >= 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    Object obj2 = arrayList.get(i2);
                    cr3.e(obj2, "values[index]");
                    c cVar2 = (c) obj2;
                    if (i >= cVar2.c()) {
                        if (cVar2.b() == identityHashCode && cVar2.a().get() == bitmap) {
                            arrayList.set(i2, cVar);
                        } else {
                            arrayList.add(i2, cVar);
                        }
                    } else if (i3 > size) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
                h();
            }
            arrayList.add(cVar);
            h();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f() {
        Bitmap bitmap;
        this.b = 0;
        Iterator it2 = this.a.values().iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            cr3.e(next, "iterator.next()");
            ArrayList arrayList = (ArrayList) next;
            if (arrayList.size() <= 1) {
                c cVar = (c) CollectionsKt___CollectionsKt.a0(arrayList);
                if (cVar == null) {
                    bitmap = null;
                } else {
                    bitmap = (Bitmap) cVar.a().get();
                }
                if (bitmap == null) {
                    it2.remove();
                }
            } else {
                if (Build.VERSION.SDK_INT >= 24) {
                    arrayList.removeIf(new Predicate() { // from class: o.ad6
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            boolean g;
                            g = bd6.g((bd6.c) obj);
                            return g;
                        }
                    });
                } else {
                    int size = arrayList.size() - 1;
                    if (size >= 0) {
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            int i3 = i + 1;
                            int i4 = i - i2;
                            if (((c) arrayList.get(i4)).a().get() == null) {
                                arrayList.remove(i4);
                                i2++;
                            }
                            if (i3 > size) {
                                break;
                            }
                            i = i3;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    it2.remove();
                }
            }
        }
    }

    public final void h() {
        int i = this.b;
        this.b = i + 1;
        if (i >= 10) {
            f();
        }
    }

    public final HashMap i() {
        return this.a;
    }
}
