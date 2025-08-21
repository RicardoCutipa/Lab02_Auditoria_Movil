package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.gy0;
import o.lg;
import o.mk1;
import o.my0;
import o.s1;
import o.sy0;
@Keep
/* loaded from: classes2.dex */
public class AbtRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ s1 lambda$getComponents$0(my0 my0Var) {
        return new s1((Context) my0Var.a(Context.class), my0Var.d(lg.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<gy0> getComponents() {
        return Arrays.asList(gy0.c(s1.class).b(mk1.j(Context.class)).b(mk1.i(lg.class)).f(new sy0() { // from class: o.u1
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                s1 lambda$getComponents$0;
                lambda$getComponents$0 = AbtRegistrar.lambda$getComponents$0(my0Var);
                return lambda$getComponents$0;
            }
        }).d(), a24.b("fire-abt", "21.0.2"));
    }
}
