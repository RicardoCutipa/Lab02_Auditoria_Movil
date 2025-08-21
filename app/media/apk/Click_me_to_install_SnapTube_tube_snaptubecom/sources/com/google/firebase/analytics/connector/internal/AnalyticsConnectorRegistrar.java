package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.gy0;
import o.lg;
import o.mk1;
import o.or7;
import o.rj2;
import o.sy0;
@Keep
@KeepForSdk
/* loaded from: classes2.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    @KeepForSdk
    public List<gy0> getComponents() {
        return Arrays.asList(gy0.c(lg.class).b(mk1.j(rj2.class)).b(mk1.j(Context.class)).b(mk1.j(or7.class)).f(new sy0() { // from class: o.hk9
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                lg h;
                h = mg.h((rj2) my0Var.a(rj2.class), (Context) my0Var.a(Context.class), (or7) my0Var.a(or7.class));
                return h;
            }
        }).e().d(), a24.b("fire-analytics", "21.3.0"));
    }
}
