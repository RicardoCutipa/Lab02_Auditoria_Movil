package com.bykv.vk.openvk.EW.EW.NP.NP;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.vk.openvk.EW.EW.NP.NP.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.c02;
import o.g05;
import o.i05;
import o.ri9;
import o.si9;
import o.tj9;
import o.yi9;
/* loaded from: classes.dex */
public class Zd {
    public static volatile Zd k;
    public volatile int a = 163840;
    public final SparseArray b;
    public final NP c;
    public final ExecutorService d;
    public volatile si9 e;
    public volatile ri9 f;
    public final HashSet g;
    public final b.InterfaceC0075b h;
    public volatile String i;
    public volatile boolean j;

    /* loaded from: classes.dex */
    public static final class NP<T> extends LinkedBlockingDeque<T> {
        private ThreadPoolExecutor EW;

        private NP() {
        }

        public void EW(ThreadPoolExecutor threadPoolExecutor) {
            synchronized (this) {
                try {
                    if (this.EW == null) {
                        if (threadPoolExecutor != null) {
                            this.EW = threadPoolExecutor;
                        } else {
                            throw new NullPointerException("executor argument can't be null!");
                        }
                    } else {
                        throw new IllegalStateException("You can only call setExecutor() once!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(T t) {
            synchronized (this) {
                try {
                    int poolSize = this.EW.getPoolSize();
                    int activeCount = this.EW.getActiveCount();
                    int maximumPoolSize = this.EW.getMaximumPoolSize();
                    if (activeCount >= poolSize && poolSize < maximumPoolSize) {
                        if (tj9.c) {
                            Log.i("TAG_PROXY_TT", "create new preloader thread");
                        }
                        return false;
                    }
                    return offerFirst(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ NP(a aVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public class a implements b.InterfaceC0075b {
        public a() {
        }

        @Override // com.bykv.vk.openvk.EW.EW.NP.NP.b.InterfaceC0075b
        public void a(com.bykv.vk.openvk.EW.EW.NP.NP.b bVar) {
            int f = bVar.f();
            synchronized (Zd.this.b) {
                try {
                    Map map = (Map) Zd.this.b.get(f);
                    if (map != null) {
                        map.remove(bVar.g);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (tj9.c) {
                Log.d("TAG_PROXY_Preloader", "afterExecute, key: " + bVar.g);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends com.bytedance.sdk.component.dZO.dZO {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, boolean z, boolean z2, String str2) {
            super(str);
            this.a = z;
            this.b = z2;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bykv.vk.openvk.EW.EW.NP.NP.b bVar;
            String a;
            synchronized (Zd.this.b) {
                try {
                    Map map = (Map) Zd.this.b.get(i05.a(this.a));
                    if (map != null) {
                        if (this.b) {
                            a = this.c;
                        } else {
                            a = g05.a(this.c);
                        }
                        bVar = (com.bykv.vk.openvk.EW.EW.NP.NP.b) map.remove(a);
                    } else {
                        bVar = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c extends com.bytedance.sdk.component.dZO.dZO {
        public c(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<com.bykv.vk.openvk.EW.EW.NP.NP.b> arrayList = new ArrayList();
            synchronized (Zd.this.b) {
                try {
                    int size = Zd.this.b.size();
                    for (int i = 0; i < size; i++) {
                        Map map = (Map) Zd.this.b.get(Zd.this.b.keyAt(i));
                        if (map != null) {
                            arrayList.addAll(map.values());
                            map.clear();
                        }
                    }
                    Zd.this.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (com.bykv.vk.openvk.EW.EW.NP.NP.b bVar : arrayList) {
                bVar.b();
                if (tj9.c) {
                    Log.w("TAG_PROXY_Preloader", "PreloadTask: " + bVar + ", canceled!!!");
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class d implements ThreadFactory {

        /* loaded from: classes.dex */
        public class a extends Thread {
            public a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused) {
                }
                super.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            a aVar = new a(runnable);
            new StringBuilder("csj_video_preload_").append(aVar.getId());
            if (tj9.c) {
                Log.i("TAG_PROXY_Preloader", "new preload thead: " + aVar.getName());
            }
            return aVar;
        }
    }

    /* loaded from: classes.dex */
    public static class e implements RejectedExecutionHandler {
        public final /* synthetic */ NP a;

        public e(NP np) {
            this.a = np;
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            try {
                this.a.offerFirst(runnable);
                if (tj9.c) {
                    Log.i("TAG_PROXY_TT", "task rejected in preloader, put first!!!");
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class f {
        public final boolean a;
        public final boolean b;
        public final int c;
        public final String d;
        public final Map e;
        public final String[] f;

        public f(boolean z, boolean z2, int i, String str, Map map, String[] strArr) {
            this.a = z;
            this.b = z2;
            this.c = i;
            this.d = str;
            this.e = map;
            this.f = strArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            if (this.a != fVar.a || this.b != fVar.b || this.c != fVar.c) {
                return false;
            }
            return this.d.equals(fVar.d);
        }

        public int hashCode() {
            return ((((((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31) + this.c) * 31) + this.d.hashCode();
        }
    }

    public Zd() {
        SparseArray sparseArray = new SparseArray(2);
        this.b = sparseArray;
        this.g = new HashSet();
        this.h = new a();
        NP np = new NP(null);
        this.c = np;
        ExecutorService b2 = b(np);
        this.d = b2;
        np.EW((ThreadPoolExecutor) b2);
        sparseArray.put(0, new HashMap());
        sparseArray.put(1, new HashMap());
    }

    public static ExecutorService b(NP np) {
        int i;
        int a2 = c02.a();
        if (a2 <= 0) {
            i = 1;
        } else if (a2 > 4) {
            i = 4;
        } else {
            i = a2;
        }
        return new ThreadPoolExecutor(0, i, 60L, TimeUnit.SECONDS, np, new d(), new e(np));
    }

    public static Zd o() {
        if (k == null) {
            synchronized (Zd.class) {
                try {
                    if (k == null) {
                        k = new Zd();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return k;
    }

    public yi9 c() {
        return null;
    }

    public void d(int i) {
        if (i > 0) {
            this.a = i;
        }
        if (tj9.c) {
            Log.i("TAG_PROXY_Preloader", "MaxPreloadSize: ".concat(String.valueOf(i)));
        }
    }

    public void e(String str) {
        k(false, false, str);
    }

    public void f(ri9 ri9Var) {
        this.f = ri9Var;
    }

    public void g(si9 si9Var) {
        this.e = si9Var;
    }

    public void h(boolean z, String str) {
        this.i = str;
        this.j = z;
        if (tj9.c) {
            Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, ".concat(String.valueOf(str)));
        }
        HashSet hashSet = null;
        HashSet hashSet2 = null;
        com.bykv.vk.openvk.EW.EW.NP.NP.b bVar = null;
        if (str == null) {
            synchronized (this.g) {
                try {
                    if (!this.g.isEmpty()) {
                        hashSet2 = new HashSet(this.g);
                        this.g.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (hashSet2 != null) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    f fVar = (f) it2.next();
                    i(fVar.a, fVar.b, fVar.c, fVar.d, fVar.e, fVar.f);
                    if (tj9.c) {
                        Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, resume preload: " + fVar.d);
                    }
                }
                return;
            }
            return;
        }
        int i = tj9.i;
        if (i != 3 && i != 2) {
            if (i == 1) {
                synchronized (this.b) {
                    try {
                        Map map = (Map) this.b.get(i05.a(z));
                        if (map != null) {
                            bVar = (com.bykv.vk.openvk.EW.EW.NP.NP.b) map.remove(str);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (bVar != null) {
                    bVar.b();
                    return;
                }
                return;
            }
            return;
        }
        synchronized (this.b) {
            try {
                int size = this.b.size();
                for (int i2 = 0; i2 < size; i2++) {
                    SparseArray sparseArray = this.b;
                    Map map2 = (Map) sparseArray.get(sparseArray.keyAt(i2));
                    if (map2 != null) {
                        Collection values = map2.values();
                        if (values != null && !values.isEmpty()) {
                            if (hashSet == null) {
                                hashSet = new HashSet();
                            }
                            hashSet.addAll(values);
                        }
                        map2.clear();
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (hashSet != null && !hashSet.isEmpty()) {
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                com.bykv.vk.openvk.EW.EW.NP.NP.b bVar2 = (com.bykv.vk.openvk.EW.EW.NP.NP.b) it3.next();
                bVar2.b();
                if (tj9.c) {
                    Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, cancel preload: " + bVar2.f);
                }
            }
            if (i == 3) {
                synchronized (this.g) {
                    try {
                        Iterator it4 = hashSet.iterator();
                        while (it4.hasNext()) {
                            f fVar2 = (f) ((com.bykv.vk.openvk.EW.EW.NP.NP.b) it4.next()).r;
                            if (fVar2 != null) {
                                this.g.add(fVar2);
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0148 A[Catch: all -> 0x00f4, TryCatch #3 {all -> 0x00f4, blocks: (B:46:0x00c4, B:48:0x00cb, B:50:0x00d0, B:51:0x00d2, B:55:0x00db, B:58:0x00f7, B:66:0x0101, B:67:0x0110, B:70:0x0114, B:72:0x0118, B:75:0x0122, B:76:0x013a, B:79:0x013e, B:81:0x0148, B:83:0x0158, B:85:0x0160, B:86:0x016c, B:88:0x0170, B:89:0x01ad, B:52:0x00d3, B:53:0x00d8), top: B:99:0x00c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i(boolean r20, boolean r21, int r22, java.lang.String r23, java.util.Map r24, java.lang.String... r25) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.EW.EW.NP.NP.Zd.i(boolean, boolean, int, java.lang.String, java.util.Map, java.lang.String[]):void");
    }

    public void j(boolean z, boolean z2, int i, String str, String... strArr) {
        i(z, z2, i, str, null, strArr);
    }

    public void k(boolean z, boolean z2, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c02.l(new b("cancel b b S", z, z2, str));
    }

    public yi9 m() {
        return null;
    }

    public void n() {
        c02.l(new c("cancelAll"));
    }
}
