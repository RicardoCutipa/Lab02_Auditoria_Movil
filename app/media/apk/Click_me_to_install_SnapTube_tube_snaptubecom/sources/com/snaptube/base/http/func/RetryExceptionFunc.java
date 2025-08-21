package com.snaptube.base.http.func;

import com.snaptube.base.http.exception.ResponseException;
import com.snaptube.base.http.func.RetryExceptionFunc;
import com.snaptube.util.ProductionEnv;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import o.cr3;
import o.nf1;
import o.pu2;
import o.qu2;
import o.vu2;
import rx.c;
/* loaded from: classes3.dex */
public final class RetryExceptionFunc implements pu2 {
    public static final a d = new a(null);
    public static final String e = RetryExceptionFunc.class.getSimpleName();
    public final int a;
    public final long b;
    public final long c;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public final class b {
        public final Throwable a;
        public final int b;
        public final /* synthetic */ RetryExceptionFunc c;

        public b(RetryExceptionFunc retryExceptionFunc, Throwable th, int i) {
            cr3.f(th, "throwable");
            this.c = retryExceptionFunc;
            this.a = th;
            this.b = i;
        }

        public final int a() {
            return this.b;
        }

        public final Throwable b() {
            return this.a;
        }
    }

    public RetryExceptionFunc(int i, long j, long j2) {
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public static final b f(RetryExceptionFunc retryExceptionFunc, Throwable th, Integer num) {
        cr3.f(retryExceptionFunc, "this$0");
        cr3.e(th, "throwable");
        cr3.e(num, "integer");
        return new b(retryExceptionFunc, th, num.intValue());
    }

    public static final c g(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    @Override // o.pu2
    /* renamed from: e */
    public c call(c cVar) {
        cr3.f(cVar, "observable");
        c U0 = cVar.U0(c.g0(1, this.a + 1), new qu2() { // from class: o.cl6
            @Override // o.qu2
            public final Object a(Object obj, Object obj2) {
                RetryExceptionFunc.b f;
                f = RetryExceptionFunc.f(RetryExceptionFunc.this, (Throwable) obj, (Integer) obj2);
                return f;
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.base.http.func.RetryExceptionFunc$call$2
            {
                super(1);
            }

            @Override // o.vu2
            public final c<? extends Object> invoke(RetryExceptionFunc.b bVar) {
                boolean k;
                String str;
                if (bVar.a() > 1) {
                    str = RetryExceptionFunc.e;
                    int a2 = bVar.a();
                    ProductionEnv.d(str, "重试次数：" + a2);
                }
                RetryExceptionFunc retryExceptionFunc = RetryExceptionFunc.this;
                cr3.e(bVar, "wrapper");
                k = retryExceptionFunc.k(bVar);
                if (k && bVar.a() < RetryExceptionFunc.this.h() + 1) {
                    return c.K0(RetryExceptionFunc.this.i() + ((bVar.a() - 1) * RetryExceptionFunc.this.j()), TimeUnit.MILLISECONDS);
                }
                return c.B(bVar.b());
            }
        };
        c F = U0.F(new pu2() { // from class: o.dl6
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c g;
                g = RetryExceptionFunc.g(vu2.this, obj);
                return g;
            }
        });
        cr3.e(F, "override fun call(observ…le)\n        }\n      }\n  }");
        return F;
    }

    public final int h() {
        return this.a;
    }

    public final long i() {
        return this.b;
    }

    public final long j() {
        return this.c;
    }

    public final boolean k(b bVar) {
        boolean z;
        boolean z2;
        Throwable b2 = bVar.b();
        if (b2 instanceof ResponseException) {
            if (((ResponseException) bVar.b()).getCode() != 1002 && ((ResponseException) bVar.b()).getCode() != 1006) {
                return false;
            }
        } else {
            if (b2 instanceof ConnectException) {
                z = true;
            } else {
                z = b2 instanceof SocketTimeoutException;
            }
            if (z) {
                z2 = true;
            } else {
                z2 = b2 instanceof TimeoutException;
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    public RetryExceptionFunc() {
        this(0, 500L);
    }

    public RetryExceptionFunc(int i, long j) {
        this(i, j, 3000L);
    }
}
