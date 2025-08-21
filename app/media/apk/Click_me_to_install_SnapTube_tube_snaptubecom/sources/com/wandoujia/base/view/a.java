package com.wandoujia.base.view;

import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import o.w3;
import o.xz0;
/* loaded from: classes4.dex */
public class a {
    public final c a;
    public xz0 b;

    /* renamed from: com.wandoujia.base.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0478a implements w3 {
        public C0478a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (a.this.a != null) {
                a.this.a.close();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.logException("RxjavaExecuteException", th);
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void close();
    }

    public a(c cVar) {
        this.a = cVar;
    }

    public static a c(a aVar, c cVar) {
        if (aVar == null) {
            a aVar2 = new a(cVar);
            aVar2.e();
            return aVar2;
        }
        return aVar;
    }

    public static void f(a aVar) {
        if (aVar != null) {
            aVar.d();
        }
    }

    public final xz0 b() {
        xz0 xz0Var = this.b;
        if (xz0Var == null) {
            this.b = new xz0();
        } else {
            xz0Var.b();
        }
        return this.b;
    }

    public void d() {
        xz0 xz0Var = this.b;
        if (xz0Var != null) {
            xz0Var.b();
        }
    }

    public void e() {
        b().a(RxBus.d().c(1099).g(RxBus.f).s0(new C0478a(), new b()));
    }
}
