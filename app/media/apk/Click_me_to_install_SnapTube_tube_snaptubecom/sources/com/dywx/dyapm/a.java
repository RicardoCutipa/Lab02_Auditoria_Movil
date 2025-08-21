package com.dywx.dyapm;

import android.app.Application;
import com.dywx.dyapm.DyApmConfig;
import com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner;
import o.oy1;
import o.sy1;
import o.ty1;
/* loaded from: classes2.dex */
public class a {
    public static volatile a c;
    public DyApmConfig a;
    public ty1 b;

    public static a d() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void a(Application application, DyApmConfig dyApmConfig, oy1 oy1Var) {
        f(dyApmConfig);
        ty1 ty1Var = new ty1(this.a.a());
        this.b = ty1Var;
        ty1Var.c(application, new c(application, oy1Var));
        if (this.a.e()) {
            this.b.g();
        }
    }

    public sy1 b() {
        return null;
    }

    public DyApmConfig c() {
        return this.a;
    }

    public ty1 e() {
        return this.b;
    }

    public final void f(DyApmConfig dyApmConfig) {
        if (dyApmConfig.c() == DyApmConfig.SampleStrategy.TestStrategy) {
            this.a = new b();
        } else {
            this.a = dyApmConfig;
        }
    }

    public void g(String str) {
        ProcessUILifecycleOwner.y.s(str);
    }
}
