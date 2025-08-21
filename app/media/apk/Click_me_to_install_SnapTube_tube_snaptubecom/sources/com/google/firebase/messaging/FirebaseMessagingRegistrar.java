package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.gy0;
import o.lk2;
import o.mk1;
import o.my0;
import o.or7;
import o.q88;
import o.qg8;
import o.rj2;
import o.sy0;
import o.uk2;
@Keep
@KeepForSdk
/* loaded from: classes2.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(my0 my0Var) {
        return new FirebaseMessaging((rj2) my0Var.a(rj2.class), (uk2) my0Var.a(uk2.class), my0Var.d(qg8.class), my0Var.d(HeartBeatInfo.class), (lk2) my0Var.a(lk2.class), (q88) my0Var.a(q88.class), (or7) my0Var.a(or7.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<gy0> getComponents() {
        return Arrays.asList(gy0.c(FirebaseMessaging.class).h(LIBRARY_NAME).b(mk1.j(rj2.class)).b(mk1.h(uk2.class)).b(mk1.i(qg8.class)).b(mk1.i(HeartBeatInfo.class)).b(mk1.h(q88.class)).b(mk1.j(lk2.class)).b(mk1.j(or7.class)).f(new sy0() { // from class: o.dl2
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                FirebaseMessaging lambda$getComponents$0;
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(my0Var);
                return lambda$getComponents$0;
            }
        }).c().d(), a24.b(LIBRARY_NAME, "23.1.1"));
    }
}
