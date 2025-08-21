package o;

import io.reactivex.internal.schedulers.ExecutorScheduler;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* loaded from: classes5.dex */
public abstract class ou6 {
    public static final iu6 a = bn6.g(new h());
    public static final iu6 b = bn6.d(new b());
    public static final iu6 c = bn6.e(new c());
    public static final iu6 d = n78.e();
    public static final iu6 e = bn6.f(new f());

    /* loaded from: classes5.dex */
    public static final class a {
        public static final iu6 a = new b01();
    }

    /* loaded from: classes5.dex */
    public static final class b implements Callable {
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public iu6 call() {
            return a.a;
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements Callable {
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public iu6 call() {
            return d.a;
        }
    }

    /* loaded from: classes5.dex */
    public static final class d {
        public static final iu6 a = new lr3();
    }

    /* loaded from: classes5.dex */
    public static final class e {
        public static final iu6 a = new o45();
    }

    /* loaded from: classes5.dex */
    public static final class f implements Callable {
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public iu6 call() {
            return e.a;
        }
    }

    /* loaded from: classes5.dex */
    public static final class g {
        public static final iu6 a = new io.reactivex.internal.schedulers.b();
    }

    /* loaded from: classes5.dex */
    public static final class h implements Callable {
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public iu6 call() {
            return g.a;
        }
    }

    public static iu6 a() {
        return bn6.o(b);
    }

    public static iu6 b(Executor executor) {
        return new ExecutorScheduler(executor, false);
    }

    public static iu6 c() {
        return bn6.q(c);
    }

    public static iu6 d() {
        return bn6.s(a);
    }
}
