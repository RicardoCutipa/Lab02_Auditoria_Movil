package com.snaptube.premium.push.fcm.handler;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import o.cr3;
import o.dd8;
import o.ef3;
import o.oy2;
import o.zd0;
/* loaded from: classes4.dex */
public final class PushInterceptorManager {
    public List a = new ArrayList();

    /* loaded from: classes4.dex */
    public static final class a {
        public final List a = new ArrayList();

        public final a a(ef3 ef3Var) {
            cr3.f(ef3Var, "interceptor");
            this.a.add(ef3Var);
            return this;
        }

        public final PushInterceptorManager b() {
            PushInterceptorManager pushInterceptorManager = new PushInterceptorManager();
            pushInterceptorManager.a = this.a;
            return pushInterceptorManager;
        }
    }

    public final void c() {
        for (ef3 ef3Var : this.a) {
            zd0.d(oy2.a, null, null, new PushInterceptorManager$handle$1$1(this, ef3Var, null), 3, null);
        }
    }

    public final Object d(ef3 ef3Var, Continuation continuation) {
        if (!ef3Var.g()) {
            ef3Var.c();
        }
        if (ef3Var.h() && !ef3Var.i()) {
            ef3Var.b();
            return dd8.a;
        } else if (!ef3Var.j()) {
            ef3Var.e();
            return dd8.a;
        } else {
            if (ef3Var.d()) {
                ef3Var.a();
            } else {
                ef3Var.f();
            }
            return dd8.a;
        }
    }
}
