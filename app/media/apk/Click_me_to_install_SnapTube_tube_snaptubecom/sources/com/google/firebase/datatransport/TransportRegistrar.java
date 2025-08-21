package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.cf0;
import o.d98;
import o.gy0;
import o.mk1;
import o.my0;
import o.q88;
import o.sy0;
@Keep
/* loaded from: classes2.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ q88 lambda$getComponents$0(my0 my0Var) {
        d98.f((Context) my0Var.a(Context.class));
        return d98.c().g(cf0.h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<gy0> getComponents() {
        return Arrays.asList(gy0.c(q88.class).h(LIBRARY_NAME).b(mk1.j(Context.class)).f(new sy0() { // from class: o.c98
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                q88 lambda$getComponents$0;
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(my0Var);
                return lambda$getComponents$0;
            }
        }).d(), a24.b(LIBRARY_NAME, "18.1.7"));
    }
}
