package com.google.firebase.perf;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.perf.FirebasePerformance;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.eb1;
import o.gy0;
import o.lk2;
import o.mk1;
import o.ml2;
import o.my0;
import o.q88;
import o.rj2;
import o.sy0;
import o.yf6;
@Keep
/* loaded from: classes2.dex */
public class FirebasePerfRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-perf";

    /* JADX INFO: Access modifiers changed from: private */
    public static FirebasePerformance providesFirebasePerformance(my0 my0Var) {
        return eb1.b().b(new ml2((rj2) my0Var.a(rj2.class), (lk2) my0Var.a(lk2.class), my0Var.d(yf6.class), my0Var.d(q88.class))).a().a();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<gy0> getComponents() {
        return Arrays.asList(gy0.c(FirebasePerformance.class).h(LIBRARY_NAME).b(mk1.j(rj2.class)).b(mk1.k(yf6.class)).b(mk1.j(lk2.class)).b(mk1.k(q88.class)).f(new sy0() { // from class: o.il2
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                FirebasePerformance providesFirebasePerformance;
                providesFirebasePerformance = FirebasePerfRegistrar.providesFirebasePerformance(my0Var);
                return providesFirebasePerformance;
            }
        }).d(), a24.b(LIBRARY_NAME, "20.3.0"));
    }
}
