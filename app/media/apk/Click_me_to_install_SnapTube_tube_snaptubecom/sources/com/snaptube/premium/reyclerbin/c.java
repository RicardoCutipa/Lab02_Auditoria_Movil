package com.snaptube.premium.reyclerbin;

import com.snaptube.premium.reyclerbin.db.AppDatabase;
import com.snaptube.util.ProductionEnv;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import o.cr3;
import o.nf1;
import o.no5;
import o.ok4;
/* loaded from: classes4.dex */
public final class c {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final ok4 a(ok4 ok4Var) {
            cr3.f(ok4Var, "source");
            Object newProxyInstance = Proxy.newProxyInstance(ok4Var.getClass().getClassLoader(), new Class[]{ok4.class}, new b(ok4Var));
            cr3.d(newProxyInstance, "null cannot be cast to non-null type com.snaptube.premium.reyclerbin.MediaBakDataSource");
            return (ok4) newProxyInstance;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements InvocationHandler {
        public final ok4 a;

        public b(ok4 ok4Var) {
            cr3.f(ok4Var, "source");
            this.a = ok4Var;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (!no5.c() || !AppDatabase.a.b() || method == null) {
                return null;
            }
            try {
                ok4 ok4Var = this.a;
                if (objArr == null) {
                    objArr = new Object[0];
                }
                return method.invoke(ok4Var, Arrays.copyOf(objArr, objArr.length));
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
                AppDatabase.a.c();
                return null;
            }
        }
    }
}
