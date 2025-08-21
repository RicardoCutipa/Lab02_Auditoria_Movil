package com.snaptube.account.ktx;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Result;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import o.be1;
import o.cr3;
import o.d61;
import o.dd8;
import o.di6;
import o.dr3;
import o.ih3;
import o.ke5;
import o.kh0;
import o.nc0;
import o.nn1;
import o.t69;
import o.tu2;
import o.wq7;
import o.zd0;
/* loaded from: classes3.dex */
public abstract class AccountKt {
    public static final Object b(Continuation continuation) {
        Boolean m508constructorimpl;
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        di6 b = new di6.a().s("https://gitlab.mobiuspace.net/").g().b();
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(nc0.a(FirebasePerfOkHttpClient.execute(ke5.a(GlobalConfig.getAppContext()).a(b)).isSuccessful()));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(c.a(th));
        }
        Boolean a = nc0.a(false);
        if (Result.m513isFailureimpl(m508constructorimpl)) {
            m508constructorimpl = a;
        }
        kh0Var.resumeWith(Result.m508constructorimpl(nc0.a(((Boolean) m508constructorimpl).booleanValue())));
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        return u;
    }

    public static final boolean c(String str) {
        if (!wq7.w(str, "@dayuwuxian.com", false, 2, null) && !wq7.w(str, "@mobiuspace.com", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static final void d(ih3 ih3Var, tu2 tu2Var) {
        cr3.f(ih3Var, "<this>");
        cr3.f(tu2Var, "onSuccess");
        f(ih3Var, null, tu2Var, 1, null);
    }

    public static final void e(ih3 ih3Var, tu2 tu2Var, tu2 tu2Var2) {
        String d;
        String f;
        cr3.f(ih3Var, "<this>");
        cr3.f(tu2Var2, "onSuccess");
        t69 f2 = ih3Var.f();
        if (f2 != null && (f = f2.f()) != null) {
            if (!c(f)) {
                f = null;
            }
            if (f != null) {
                return;
            }
        }
        ih3.b c = ih3Var.c();
        if (c != null && (d = c.d()) != null) {
            if (!c(d)) {
                d = null;
            }
            if (d != null) {
                tu2Var2.invoke();
                dd8 dd8Var = dd8.a;
                return;
            }
        }
        zd0.d(d61.a(nn1.b()), null, null, new AccountKt$runIfIsMobiuspacer$4(tu2Var2, tu2Var, null), 3, null);
    }

    public static /* synthetic */ void f(ih3 ih3Var, tu2 tu2Var, tu2 tu2Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            tu2Var = null;
        }
        e(ih3Var, tu2Var, tu2Var2);
    }
}
