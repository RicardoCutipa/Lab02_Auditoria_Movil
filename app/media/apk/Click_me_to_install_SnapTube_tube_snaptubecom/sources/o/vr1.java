package o;

import android.util.LongSparseArray;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes4.dex */
public class vr1 {
    public static vr1 c = new vr1();
    public nm3 a;
    public final LongSparseArray b = new LongSparseArray();

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ com.wandoujia.download.rpc.h a;

        public a(com.wandoujia.download.rpc.h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ProductionEnv.i("May", "[notify] " + this.a.d() + " " + this.a.d + " taskId-> " + this.a.a + " ");
            vr1.this.a.c(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ long a;
        public final /* synthetic */ String b;

        public b(long j, String str) {
            this.a = j;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            vr1.this.a.a(this.a, this.b);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {
        public final /* synthetic */ com.wandoujia.download.rpc.h a;

        public c(com.wandoujia.download.rpc.h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            vr1.this.a.b(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d {
        public long c;
        public AtomicInteger b = new AtomicInteger();
        public cg0 a = new cg0(1, 10000);

        /* loaded from: classes4.dex */
        public class a implements Runnable {
            public final /* synthetic */ Runnable a;

            public a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.run();
                d.this.b.decrementAndGet();
                d.this.c = System.currentTimeMillis();
            }
        }

        public void c(Runnable runnable) {
            this.b.incrementAndGet();
            this.a.execute(new a(runnable));
        }

        public boolean d() {
            if (this.b.get() <= 0 && System.currentTimeMillis() - this.c > 10000) {
                return true;
            }
            return false;
        }
    }

    public static vr1 b() {
        return c;
    }

    public final void c(long j, Runnable runnable) {
        synchronized (this.b) {
            try {
                d dVar = (d) this.b.get(j);
                if (dVar != null) {
                    dVar.c(runnable);
                } else {
                    d dVar2 = null;
                    for (int i = 0; i < this.b.size(); i++) {
                        long keyAt = this.b.keyAt(i);
                        d dVar3 = (d) this.b.get(keyAt);
                        if (((d) this.b.get(keyAt)).d()) {
                            this.b.remove(keyAt);
                            if (dVar2 == null) {
                                dVar2 = (d) this.b.get(keyAt);
                            }
                        }
                    }
                    if (dVar2 == null) {
                        dVar2 = new d();
                    }
                    this.b.put(j, dVar2);
                    dVar2.c(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(long j, String str) {
        if (this.a != null) {
            c(j, new b(j, str));
        }
    }

    public void e(com.wandoujia.download.rpc.h hVar) {
        if (this.a != null && hVar.d() == 192) {
            c(hVar.a, new c(hVar.clone()));
        }
    }

    public void f(com.wandoujia.download.rpc.h hVar) {
        if (this.a != null) {
            c(hVar.a, new a(hVar.clone()));
        }
    }

    public void g(nm3 nm3Var) {
        this.a = nm3Var;
    }
}
