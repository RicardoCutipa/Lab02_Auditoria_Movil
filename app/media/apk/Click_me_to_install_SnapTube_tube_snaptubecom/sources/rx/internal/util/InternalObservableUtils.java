package rx.internal.util;

import java.util.List;
import java.util.concurrent.TimeUnit;
import o.hi5;
import o.j58;
import o.l21;
import o.ou2;
import o.pu2;
import o.qu2;
import o.w3;
import o.y3;
import rx.Notification;
import rx.c;
import rx.exceptions.OnErrorNotImplementedException;
/* loaded from: classes5.dex */
public enum InternalObservableUtils {
    ;
    
    public static final h LONG_COUNTER = new qu2() { // from class: rx.internal.util.InternalObservableUtils.h
        @Override // o.qu2
        /* renamed from: b */
        public Long a(Long l2, Object obj) {
            return Long.valueOf(l2.longValue() + 1);
        }
    };
    public static final f OBJECT_EQUALS = new qu2() { // from class: rx.internal.util.InternalObservableUtils.f
        @Override // o.qu2
        /* renamed from: b */
        public Boolean a(Object obj, Object obj2) {
            boolean z;
            if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    };
    public static final q TO_ARRAY = new pu2() { // from class: rx.internal.util.InternalObservableUtils.q
        @Override // o.pu2
        /* renamed from: a */
        public rx.c[] call(List list) {
            return (rx.c[]) list.toArray(new rx.c[list.size()]);
        }
    };
    static final o RETURNS_VOID = new o();
    public static final g COUNTER = new qu2() { // from class: rx.internal.util.InternalObservableUtils.g
        @Override // o.qu2
        /* renamed from: b */
        public Integer a(Integer num, Object obj) {
            return Integer.valueOf(num.intValue() + 1);
        }
    };
    static final e ERROR_EXTRACTOR = new e();
    public static final w3 ERROR_NOT_IMPLEMENTED = new w3() { // from class: rx.internal.util.InternalObservableUtils.c
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }
    };
    public static final c.b IS_EMPTY = new hi5(UtilityFunctions.a(), true);

    /* loaded from: classes5.dex */
    public static final class a implements qu2 {
        public final y3 a;

        public a(y3 y3Var) {
            this.a = y3Var;
        }

        @Override // o.qu2
        public Object a(Object obj, Object obj2) {
            this.a.a(obj, obj2);
            return obj;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements pu2 {
        public final Object a;

        public b(Object obj) {
            this.a = obj;
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(Object obj) {
            boolean z;
            Object obj2 = this.a;
            if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes5.dex */
    public static final class d implements pu2 {
        public final Class a;

        public d(Class cls) {
            this.a = cls;
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(Object obj) {
            return Boolean.valueOf(this.a.isInstance(obj));
        }
    }

    /* loaded from: classes5.dex */
    public static final class e implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public Throwable call(Notification notification) {
            return notification.e();
        }
    }

    /* loaded from: classes5.dex */
    public static final class i implements pu2 {
        public final pu2 a;

        public i(pu2 pu2Var) {
            this.a = pu2Var;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(rx.c cVar) {
            return (rx.c) this.a.call(cVar.S(InternalObservableUtils.RETURNS_VOID));
        }
    }

    /* loaded from: classes5.dex */
    public static final class j implements ou2 {
        public final rx.c a;
        public final int b;

        public j(rx.c cVar, int i) {
            this.a = cVar;
            this.b = i;
        }

        @Override // o.ou2, java.util.concurrent.Callable
        /* renamed from: a */
        public l21 call() {
            return this.a.i0(this.b);
        }
    }

    /* loaded from: classes5.dex */
    public static final class k implements ou2 {
        public final TimeUnit a;
        public final rx.c b;
        public final long c;
        public final rx.d d;

        public k(rx.c cVar, long j, TimeUnit timeUnit, rx.d dVar) {
            this.a = timeUnit;
            this.b = cVar;
            this.c = j;
            this.d = dVar;
        }

        @Override // o.ou2, java.util.concurrent.Callable
        /* renamed from: a */
        public l21 call() {
            return this.b.k0(this.c, this.a, this.d);
        }
    }

    /* loaded from: classes5.dex */
    public static final class l implements ou2 {
        public final rx.c a;

        public l(rx.c cVar) {
            this.a = cVar;
        }

        @Override // o.ou2, java.util.concurrent.Callable
        /* renamed from: a */
        public l21 call() {
            return this.a.h0();
        }
    }

    /* loaded from: classes5.dex */
    public static final class m implements ou2 {
        public final long a;
        public final TimeUnit b;
        public final rx.d c;
        public final int d;
        public final rx.c e;

        public m(rx.c cVar, int i, long j, TimeUnit timeUnit, rx.d dVar) {
            this.a = j;
            this.b = timeUnit;
            this.c = dVar;
            this.d = i;
            this.e = cVar;
        }

        @Override // o.ou2, java.util.concurrent.Callable
        /* renamed from: a */
        public l21 call() {
            return this.e.j0(this.d, this.a, this.b, this.c);
        }
    }

    /* loaded from: classes5.dex */
    public static final class n implements pu2 {
        public final pu2 a;

        public n(pu2 pu2Var) {
            this.a = pu2Var;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(rx.c cVar) {
            return (rx.c) this.a.call(cVar.S(InternalObservableUtils.ERROR_EXTRACTOR));
        }
    }

    /* loaded from: classes5.dex */
    public static final class o implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public Void call(Object obj) {
            return null;
        }
    }

    /* loaded from: classes5.dex */
    public static final class p implements pu2 {
        public final pu2 a;
        public final rx.d b;

        public p(pu2 pu2Var, rx.d dVar) {
            this.a = pu2Var;
            this.b = dVar;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(rx.c cVar) {
            return ((rx.c) this.a.call(cVar)).W(this.b);
        }
    }

    public static <T, R> qu2 createCollectorCaller(y3 y3Var) {
        return new a(y3Var);
    }

    public static pu2 createRepeatDematerializer(pu2 pu2Var) {
        return new i(pu2Var);
    }

    public static <T, R> pu2 createReplaySelectorAndObserveOn(pu2 pu2Var, rx.d dVar) {
        return new p(pu2Var, dVar);
    }

    public static <T> ou2 createReplaySupplier(rx.c<T> cVar) {
        return new l(cVar);
    }

    public static pu2 createRetryDematerializer(pu2 pu2Var) {
        return new n(pu2Var);
    }

    public static pu2 equalsWith(Object obj) {
        return new b(obj);
    }

    public static pu2 isInstanceOf(Class<?> cls) {
        return new d(cls);
    }

    public static InternalObservableUtils valueOf(String str) {
        j58.a(Enum.valueOf(InternalObservableUtils.class, str));
        return null;
    }

    public static <T> ou2 createReplaySupplier(rx.c<T> cVar, int i2) {
        return new j(cVar, i2);
    }

    public static <T> ou2 createReplaySupplier(rx.c<T> cVar, long j2, TimeUnit timeUnit, rx.d dVar) {
        return new k(cVar, j2, timeUnit, dVar);
    }

    public static <T> ou2 createReplaySupplier(rx.c<T> cVar, int i2, long j2, TimeUnit timeUnit, rx.d dVar) {
        return new m(cVar, i2, j2, timeUnit, dVar);
    }
}
