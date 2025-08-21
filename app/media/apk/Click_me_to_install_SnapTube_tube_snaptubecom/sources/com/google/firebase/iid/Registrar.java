package com.google.firebase.iid;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.util.Arrays;
import java.util.List;
import o.a24;
import o.gy0;
import o.lk2;
import o.mk1;
import o.my0;
import o.nf6;
import o.of6;
import o.pf6;
import o.qg8;
import o.rj2;
import o.uk2;
@Keep
@KeepForSdk
/* loaded from: classes2.dex */
public final class Registrar implements ComponentRegistrar {

    /* loaded from: classes2.dex */
    public static class a implements uk2 {
        public final FirebaseInstanceId a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.a = firebaseInstanceId;
        }

        @Override // o.uk2
        public String a() {
            return this.a.m();
        }

        @Override // o.uk2
        public void b(uk2.a aVar) {
            this.a.a(aVar);
        }

        @Override // o.uk2
        public Task c() {
            String m = this.a.m();
            if (m != null) {
                return Tasks.forResult(m);
            }
            return this.a.i().continueWith(pf6.a);
        }
    }

    public static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(my0 my0Var) {
        return new FirebaseInstanceId((rj2) my0Var.a(rj2.class), my0Var.d(qg8.class), my0Var.d(HeartBeatInfo.class), (lk2) my0Var.a(lk2.class));
    }

    public static final /* synthetic */ uk2 lambda$getComponents$1$Registrar(my0 my0Var) {
        return new a((FirebaseInstanceId) my0Var.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<gy0> getComponents() {
        return Arrays.asList(gy0.c(FirebaseInstanceId.class).b(mk1.j(rj2.class)).b(mk1.i(qg8.class)).b(mk1.i(HeartBeatInfo.class)).b(mk1.j(lk2.class)).f(nf6.a).c().d(), gy0.c(uk2.class).b(mk1.j(FirebaseInstanceId.class)).f(of6.a).d(), a24.b("fire-iid", "21.1.0"));
    }
}
