package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.gy0;
import o.lg;
import o.lk2;
import o.mk1;
import o.my0;
import o.rj2;
import o.sy0;
import o.t61;
/* loaded from: classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public final FirebaseCrashlytics b(my0 my0Var) {
        return FirebaseCrashlytics.a((rj2) my0Var.a(rj2.class), (lk2) my0Var.a(lk2.class), my0Var.e(t61.class), my0Var.e(lg.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(gy0.c(FirebaseCrashlytics.class).b(mk1.j(rj2.class)).b(mk1.j(lk2.class)).b(mk1.a(t61.class)).b(mk1.a(lg.class)).f(new sy0() { // from class: o.z61
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                FirebaseCrashlytics b;
                b = CrashlyticsRegistrar.this.b(my0Var);
                return b;
            }
        }).e().d(), a24.b("fire-cls", "18.2.10"));
    }
}
