package com.snaptube.premium.utils;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import o.cr3;
import o.dd8;
import o.ig1;
import o.j24;
import o.jg1;
import o.tu2;
/* loaded from: classes4.dex */
public abstract class LifecycleKtxKt {
    public static final void a(Context context, tu2 tu2Var) {
        dd8 dd8Var;
        cr3.f(context, "<this>");
        cr3.f(tu2Var, "action");
        Lifecycle c = c(context);
        if (c != null) {
            b(c, tu2Var);
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            tu2Var.invoke();
        }
    }

    public static final void b(final Lifecycle lifecycle, final tu2 tu2Var) {
        cr3.f(lifecycle, "<this>");
        cr3.f(tu2Var, "action");
        if (lifecycle.b() == Lifecycle.State.RESUMED) {
            tu2Var.invoke();
        } else {
            lifecycle.a(new jg1() { // from class: com.snaptube.premium.utils.LifecycleKtxKt$doOnResume$1
                @Override // o.jg1
                public /* synthetic */ void F(j24 j24Var) {
                    ig1.c(this, j24Var);
                }

                @Override // o.jg1
                public void M(j24 j24Var) {
                    cr3.f(j24Var, "owner");
                    Lifecycle.this.d(this);
                    tu2Var.invoke();
                }

                @Override // o.jg1
                public /* synthetic */ void onDestroy(j24 j24Var) {
                    ig1.b(this, j24Var);
                }

                @Override // o.jg1
                public /* synthetic */ void onStart(j24 j24Var) {
                    ig1.e(this, j24Var);
                }

                @Override // o.jg1
                public /* synthetic */ void onStop(j24 j24Var) {
                    ig1.f(this, j24Var);
                }

                @Override // o.jg1
                public /* synthetic */ void u(j24 j24Var) {
                    ig1.a(this, j24Var);
                }
            });
        }
    }

    public static final Lifecycle c(Context context) {
        cr3.f(context, "<this>");
        j24 d = d(context);
        if (d != null) {
            return d.getLifecycle();
        }
        return null;
    }

    public static final j24 d(Context context) {
        cr3.f(context, "<this>");
        if (context instanceof j24) {
            return (j24) context;
        }
        return null;
    }
}
