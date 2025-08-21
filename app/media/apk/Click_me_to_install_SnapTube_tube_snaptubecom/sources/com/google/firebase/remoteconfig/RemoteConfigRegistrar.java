package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.gy0;
import o.lg;
import o.lk2;
import o.mk1;
import o.my0;
import o.rj2;
import o.s1;
import o.sy0;
import o.yf6;
@Keep
/* loaded from: classes2.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ yf6 lambda$getComponents$0(my0 my0Var) {
        return new yf6((Context) my0Var.a(Context.class), (rj2) my0Var.a(rj2.class), (lk2) my0Var.a(lk2.class), ((s1) my0Var.a(s1.class)).b(FirebaseABTesting.OriginService.REMOTE_CONFIG), my0Var.d(lg.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<gy0> getComponents() {
        return Arrays.asList(gy0.c(yf6.class).h(LIBRARY_NAME).b(mk1.j(Context.class)).b(mk1.j(rj2.class)).b(mk1.j(lk2.class)).b(mk1.j(s1.class)).b(mk1.i(lg.class)).f(new sy0() { // from class: o.cg6
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                yf6 lambda$getComponents$0;
                lambda$getComponents$0 = RemoteConfigRegistrar.lambda$getComponents$0(my0Var);
                return lambda$getComponents$0;
            }
        }).e().d(), a24.b(LIBRARY_NAME, "21.2.0"));
    }
}
