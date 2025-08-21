package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.e23;
import o.f23;
import o.gy0;
import o.lk2;
import o.mk1;
import o.my0;
import o.rj2;
import o.sy0;
@Keep
/* loaded from: classes2.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lk2 lambda$getComponents$0(my0 my0Var) {
        return new a((rj2) my0Var.a(rj2.class), my0Var.d(f23.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<gy0> getComponents() {
        return Arrays.asList(gy0.c(lk2.class).h(LIBRARY_NAME).b(mk1.j(rj2.class)).b(mk1.i(f23.class)).f(new sy0() { // from class: o.mk2
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                lk2 lambda$getComponents$0;
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(my0Var);
                return lambda$getComponents$0;
            }
        }).d(), e23.a(), a24.b(LIBRARY_NAME, "17.1.0"));
    }
}
