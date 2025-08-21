package o;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.Comparator;
import java.util.concurrent.Callable;
/* loaded from: classes5.dex */
public abstract class yv2 {
    public static final kv2 a = new g();
    public static final Runnable b = new d();
    public static final x3 c = new a();
    public static final l31 d = new b();
    public static final l31 e = new e();
    public static final l31 f = new k();
    public static final zb4 g = new c();
    public static final f26 h = new l();
    public static final f26 i = new f();
    public static final Callable j = new j();
    public static final Comparator k = new i();
    public static final l31 l = new h();

    /* loaded from: classes5.dex */
    public static final class c implements zb4 {
    }

    /* loaded from: classes5.dex */
    public static final class e implements l31 {
        @Override // o.l31
        /* renamed from: a */
        public void accept(Throwable th) {
            bn6.p(th);
        }
    }

    /* loaded from: classes5.dex */
    public static final class f implements f26 {
        @Override // o.f26
        public boolean test(Object obj) {
            return false;
        }
    }

    /* loaded from: classes5.dex */
    public static final class h implements l31 {
        @Override // o.l31
        /* renamed from: a */
        public void accept(rr7 rr7Var) {
            rr7Var.request(Long.MAX_VALUE);
        }
    }

    /* loaded from: classes5.dex */
    public static final class i implements Comparator {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* loaded from: classes5.dex */
    public static final class j implements Callable {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* loaded from: classes5.dex */
    public static final class k implements l31 {
        @Override // o.l31
        /* renamed from: a */
        public void accept(Throwable th) {
            bn6.p(new OnErrorNotImplementedException(th));
        }
    }

    /* loaded from: classes5.dex */
    public static final class l implements f26 {
        @Override // o.f26
        public boolean test(Object obj) {
            return true;
        }
    }

    public static l31 a() {
        return d;
    }

    /* loaded from: classes5.dex */
    public static final class a implements x3 {
        public String toString() {
            return "EmptyAction";
        }

        @Override // o.x3
        public void run() {
        }
    }

    /* loaded from: classes5.dex */
    public static final class d implements Runnable {
        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements l31 {
        public String toString() {
            return "EmptyConsumer";
        }

        @Override // o.l31
        public void accept(Object obj) {
        }
    }

    /* loaded from: classes5.dex */
    public static final class g implements kv2 {
        public String toString() {
            return "IdentityFunction";
        }

        @Override // o.kv2
        public Object apply(Object obj) {
            return obj;
        }
    }
}
