package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.c;
import com.bumptech.glide.load.engine.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import o.dy2;
import o.ej5;
import o.g06;
import o.gc1;
import o.hc1;
import o.hd2;
import o.jj6;
import o.lj6;
import o.ln7;
import o.pj5;
import o.qc1;
import o.rj6;
import o.s32;
import o.vm1;
import o.w78;
import o.xa4;
import o.xm1;
import o.yx3;
import o.z94;
import o.zl3;
/* loaded from: classes.dex */
public class DecodeJob implements c.a, Runnable, Comparable, hd2.f {
    public DataSource A;
    public qc1 B;
    public volatile com.bumptech.glide.load.engine.c C;
    public volatile boolean D;
    public volatile boolean E;
    public boolean F;
    public final e d;
    public final g06 e;
    public com.bumptech.glide.c h;
    public yx3 i;
    public Priority j;
    public s32 k;
    public int l;
    public int m;
    public xm1 n;

    /* renamed from: o  reason: collision with root package name */
    public pj5 f77o;
    public b p;
    public int q;
    public Stage r;
    public RunReason s;
    public long t;
    public boolean u;
    public Object v;
    public Thread w;
    public yx3 x;
    public yx3 y;
    public Object z;
    public final com.bumptech.glide.load.engine.d a = new com.bumptech.glide.load.engine.d();
    public final List b = new ArrayList();
    public final ln7 c = ln7.a();
    public final d f = new d();
    public final f g = new f();

    /* loaded from: classes.dex */
    public enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* loaded from: classes.dex */
    public enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void b(jj6 jj6Var, DataSource dataSource, boolean z);

        void c(GlideException glideException);

        void e(DecodeJob decodeJob);
    }

    /* loaded from: classes.dex */
    public final class c implements e.a {
        public final DataSource a;

        public c(DataSource dataSource) {
            this.a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.e.a
        public jj6 a(jj6 jj6Var) {
            return DecodeJob.this.w(this.a, jj6Var);
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public yx3 a;
        public rj6 b;
        public z94 c;

        public void a() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public void b(e eVar, pj5 pj5Var) {
            dy2.a("DecodeJob.encode");
            try {
                eVar.a().a(this.a, new hc1(this.b, this.c, pj5Var));
            } finally {
                this.c.h();
                dy2.e();
            }
        }

        public boolean c() {
            if (this.c != null) {
                return true;
            }
            return false;
        }

        public void d(yx3 yx3Var, rj6 rj6Var, z94 z94Var) {
            this.a = yx3Var;
            this.b = rj6Var;
            this.c = z94Var;
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        vm1 a();
    }

    /* loaded from: classes.dex */
    public static class f {
        public boolean a;
        public boolean b;
        public boolean c;

        public final boolean a(boolean z) {
            if ((this.c || z || this.b) && this.a) {
                return true;
            }
            return false;
        }

        public synchronized boolean b() {
            this.b = true;
            return a(false);
        }

        public synchronized boolean c() {
            this.c = true;
            return a(false);
        }

        public synchronized boolean d(boolean z) {
            this.a = true;
            return a(z);
        }

        public synchronized void e() {
            this.b = false;
            this.a = false;
            this.c = false;
        }
    }

    public DecodeJob(e eVar, g06 g06Var) {
        this.d = eVar;
        this.e = g06Var;
    }

    public final void A() {
        this.g.e();
        this.f.a();
        this.a.a();
        this.D = false;
        this.h = null;
        this.i = null;
        this.f77o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.t = 0L;
        this.E = false;
        this.v = null;
        this.b.clear();
        this.e.b(this);
    }

    public final void B(RunReason runReason) {
        this.s = runReason;
        this.p.e(this);
    }

    public final void C() {
        this.w = Thread.currentThread();
        this.t = xa4.b();
        boolean z = false;
        while (!this.E && this.C != null && !(z = this.C.d())) {
            this.r = l(this.r);
            this.C = k();
            if (this.r == Stage.SOURCE) {
                B(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.r == Stage.FINISHED || this.E) && !z) {
            t();
        }
    }

    public final jj6 D(Object obj, DataSource dataSource, i iVar) {
        pj5 m = m(dataSource);
        com.bumptech.glide.load.data.a l = this.h.i().l(obj);
        try {
            return iVar.a(l, m, this.l, this.m, new c(dataSource));
        } finally {
            l.b();
        }
    }

    public final void E() {
        int i = a.a[this.s.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    j();
                    return;
                }
                throw new IllegalStateException("Unrecognized run reason: " + this.s);
            }
            C();
            return;
        }
        this.r = l(Stage.INITIALIZE);
        this.C = k();
        C();
    }

    public final void F() {
        Throwable th;
        this.c.c();
        if (this.D) {
            if (this.b.isEmpty()) {
                th = null;
            } else {
                List list = this.b;
                th = (Throwable) list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.D = true;
    }

    public boolean G() {
        Stage l = l(Stage.INITIALIZE);
        if (l != Stage.RESOURCE_CACHE && l != Stage.DATA_CACHE) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void a(yx3 yx3Var, Object obj, qc1 qc1Var, DataSource dataSource, yx3 yx3Var2) {
        this.x = yx3Var;
        this.z = obj;
        this.B = qc1Var;
        this.A = dataSource;
        this.y = yx3Var2;
        boolean z = false;
        if (yx3Var != this.a.c().get(0)) {
            z = true;
        }
        this.F = z;
        if (Thread.currentThread() != this.w) {
            B(RunReason.DECODE_DATA);
            return;
        }
        dy2.a("DecodeJob.decodeFromRetrievedData");
        try {
            j();
        } finally {
            dy2.e();
        }
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void b(yx3 yx3Var, Exception exc, qc1 qc1Var, DataSource dataSource) {
        qc1Var.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(yx3Var, dataSource, qc1Var.a());
        this.b.add(glideException);
        if (Thread.currentThread() != this.w) {
            B(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            C();
        }
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void c() {
        B(RunReason.SWITCH_TO_SOURCE_SERVICE);
    }

    @Override // o.hd2.f
    public ln7 d() {
        return this.c;
    }

    public void f() {
        this.E = true;
        com.bumptech.glide.load.engine.c cVar = this.C;
        if (cVar != null) {
            cVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: g */
    public int compareTo(DecodeJob decodeJob) {
        int n = n() - decodeJob.n();
        if (n == 0) {
            return this.q - decodeJob.q;
        }
        return n;
    }

    public final jj6 h(qc1 qc1Var, Object obj, DataSource dataSource) {
        if (obj == null) {
            qc1Var.b();
            return null;
        }
        try {
            long b2 = xa4.b();
            jj6 i = i(obj, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                p("Decoded result " + i, b2);
            }
            return i;
        } finally {
            qc1Var.b();
        }
    }

    public final jj6 i(Object obj, DataSource dataSource) {
        return D(obj, dataSource, this.a.h(obj.getClass()));
    }

    public final void j() {
        jj6 jj6Var;
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.t;
            q("Retrieved data", j, "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        try {
            jj6Var = h(this.B, this.z, this.A);
        } catch (GlideException e2) {
            e2.setLoggingDetails(this.y, this.A);
            this.b.add(e2);
            jj6Var = null;
        }
        if (jj6Var != null) {
            s(jj6Var, this.A, this.F);
        } else {
            C();
        }
    }

    public final com.bumptech.glide.load.engine.c k() {
        int i = a.b[this.r.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return null;
                    }
                    throw new IllegalStateException("Unrecognized stage: " + this.r);
                }
                return new k(this.a, this);
            }
            return new com.bumptech.glide.load.engine.b(this.a, this);
        }
        return new j(this.a, this);
    }

    public final Stage l(Stage stage) {
        int i = a.b[stage.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i == 5) {
                        if (this.n.b()) {
                            return Stage.RESOURCE_CACHE;
                        }
                        return l(Stage.RESOURCE_CACHE);
                    }
                    throw new IllegalArgumentException("Unrecognized stage: " + stage);
                }
                return Stage.FINISHED;
            } else if (this.u) {
                return Stage.FINISHED;
            } else {
                return Stage.SOURCE;
            }
        } else if (this.n.a()) {
            return Stage.DATA_CACHE;
        } else {
            return l(Stage.DATA_CACHE);
        }
    }

    public final pj5 m(DataSource dataSource) {
        boolean z;
        pj5 pj5Var = this.f77o;
        if (Build.VERSION.SDK_INT < 26) {
            return pj5Var;
        }
        if (dataSource != DataSource.RESOURCE_DISK_CACHE && !this.a.x()) {
            z = false;
        } else {
            z = true;
        }
        ej5 ej5Var = com.bumptech.glide.load.resource.bitmap.a.j;
        Boolean bool = (Boolean) pj5Var.a(ej5Var);
        if (bool != null && (!bool.booleanValue() || z)) {
            return pj5Var;
        }
        pj5 pj5Var2 = new pj5();
        pj5Var2.b(this.f77o);
        pj5Var2.c(ej5Var, Boolean.valueOf(z));
        return pj5Var2;
    }

    public final int n() {
        return this.j.ordinal();
    }

    public DecodeJob o(com.bumptech.glide.c cVar, Object obj, s32 s32Var, yx3 yx3Var, int i, int i2, Class cls, Class cls2, Priority priority, xm1 xm1Var, Map map, boolean z, boolean z2, boolean z3, pj5 pj5Var, b bVar, int i3) {
        this.a.v(cVar, obj, yx3Var, i, i2, xm1Var, cls, cls2, priority, pj5Var, map, z, z2, this.d);
        this.h = cVar;
        this.i = yx3Var;
        this.j = priority;
        this.k = s32Var;
        this.l = i;
        this.m = i2;
        this.n = xm1Var;
        this.u = z3;
        this.f77o = pj5Var;
        this.p = bVar;
        this.q = i3;
        this.s = RunReason.INITIALIZE;
        this.v = obj;
        return this;
    }

    public final void p(String str, long j) {
        q(str, j, null);
    }

    public final void q(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(xa4.a(j));
        sb.append(", load key: ");
        sb.append(this.k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    public final void r(jj6 jj6Var, DataSource dataSource, boolean z) {
        F();
        this.p.b(jj6Var, dataSource, z);
    }

    @Override // java.lang.Runnable
    public void run() {
        dy2.c("DecodeJob#run(reason=%s, model=%s)", this.s, this.v);
        qc1 qc1Var = this.B;
        try {
            try {
                if (this.E) {
                    t();
                    if (qc1Var != null) {
                        qc1Var.b();
                    }
                    dy2.e();
                    return;
                }
                E();
                if (qc1Var != null) {
                    qc1Var.b();
                }
                dy2.e();
            } catch (Throwable th) {
                if (qc1Var != null) {
                    qc1Var.b();
                }
                dy2.e();
                throw th;
            }
        } catch (CallbackException e2) {
            throw e2;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.E + ", stage: " + this.r, th2);
            }
            if (this.r != Stage.ENCODE) {
                this.b.add(th2);
                t();
            }
            if (!this.E) {
                throw th2;
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(jj6 jj6Var, DataSource dataSource, boolean z) {
        z94 z94Var;
        dy2.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (jj6Var instanceof zl3) {
                ((zl3) jj6Var).b();
            }
            if (this.f.c()) {
                jj6Var = z94.f(jj6Var);
                z94Var = jj6Var;
            } else {
                z94Var = 0;
            }
            r(jj6Var, dataSource, z);
            this.r = Stage.ENCODE;
            if (this.f.c()) {
                this.f.b(this.d, this.f77o);
            }
            if (z94Var != 0) {
                z94Var.h();
            }
            u();
            dy2.e();
        } catch (Throwable th) {
            dy2.e();
            throw th;
        }
    }

    public final void t() {
        F();
        this.p.c(new GlideException("Failed to load resource", new ArrayList(this.b)));
        v();
    }

    public final void u() {
        if (this.g.b()) {
            A();
        }
    }

    public final void v() {
        if (this.g.c()) {
            A();
        }
    }

    public jj6 w(DataSource dataSource, jj6 jj6Var) {
        jj6 jj6Var2;
        w78 w78Var;
        EncodeStrategy encodeStrategy;
        yx3 gc1Var;
        Class<?> cls = jj6Var.get().getClass();
        rj6 rj6Var = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            w78 s = this.a.s(cls);
            w78Var = s;
            jj6Var2 = s.transform(this.h, jj6Var, this.l, this.m);
        } else {
            jj6Var2 = jj6Var;
            w78Var = null;
        }
        if (!jj6Var.equals(jj6Var2)) {
            jj6Var.c();
        }
        if (this.a.w(jj6Var2)) {
            rj6Var = this.a.n(jj6Var2);
            encodeStrategy = rj6Var.a(this.f77o);
        } else {
            encodeStrategy = EncodeStrategy.NONE;
        }
        rj6 rj6Var2 = rj6Var;
        if (this.n.d(!this.a.y(this.x), dataSource, encodeStrategy)) {
            if (rj6Var2 != null) {
                int i = a.c[encodeStrategy.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        gc1Var = new lj6(this.a.b(), this.x, this.i, this.l, this.m, w78Var, cls, this.f77o);
                    } else {
                        throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
                    }
                } else {
                    gc1Var = new gc1(this.x, this.i);
                }
                z94 f2 = z94.f(jj6Var2);
                this.f.d(gc1Var, rj6Var2, f2);
                return f2;
            }
            throw new Registry.NoResultEncoderAvailableException(jj6Var2.get().getClass());
        }
        return jj6Var2;
    }

    public void y(boolean z) {
        if (this.g.d(z)) {
            A();
        }
    }
}
