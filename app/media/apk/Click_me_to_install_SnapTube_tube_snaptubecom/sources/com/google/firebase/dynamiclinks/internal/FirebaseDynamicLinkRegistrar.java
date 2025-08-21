package com.google.firebase.dynamiclinks.internal;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.dynamiclinks.internal.FirebaseDynamicLinkRegistrar;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.bk2;
import o.ck2;
import o.gy0;
import o.lg;
import o.mk1;
import o.my0;
import o.rj2;
import o.sy0;
@Keep
@KeepForSdk
/* loaded from: classes2.dex */
public final class FirebaseDynamicLinkRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-dl";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ bk2 lambda$getComponents$0(my0 my0Var) {
        return new ck2((rj2) my0Var.a(rj2.class), my0Var.d(lg.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<gy0> getComponents() {
        return Arrays.asList(gy0.c(bk2.class).h(LIBRARY_NAME).b(mk1.j(rj2.class)).b(mk1.i(lg.class)).f(new sy0() { // from class: o.ak2
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                bk2 lambda$getComponents$0;
                lambda$getComponents$0 = FirebaseDynamicLinkRegistrar.lambda$getComponents$0(my0Var);
                return lambda$getComponents$0;
            }
        }).d(), a24.b(LIBRARY_NAME, "21.1.0"));
    }
}
