package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.ndk.CrashlyticsNdkRegistrar;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.gy0;
import o.jl1;
import o.mk1;
import o.my0;
import o.sy0;
import o.t61;
/* loaded from: classes2.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    public final t61 b(my0 my0Var) {
        Context context = (Context) my0Var.a(Context.class);
        return a.f(context, !jl1.g(context));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(gy0.c(t61.class).b(mk1.j(Context.class)).f(new sy0() { // from class: o.x61
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                t61 b;
                b = CrashlyticsNdkRegistrar.this.b(my0Var);
                return b;
            }
        }).e().d(), a24.b("fire-cls-ndk", "18.2.10"));
    }
}
