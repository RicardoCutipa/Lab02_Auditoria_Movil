package com.snaptube.premium.activity;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import o.ba3;
import o.i24;
import o.qr7;
import o.w3;
/* loaded from: classes3.dex */
public class RemoveDuplicateActivitiesHelper implements i24 {
    public qr7 a;
    public ba3 b;

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (!TextUtils.equals(dVar.d.toString(), RemoveDuplicateActivitiesHelper.this.b.getClass().getSimpleName()) || dVar.b == RemoveDuplicateActivitiesHelper.this.b.hashCode()) {
                return;
            }
            RemoveDuplicateActivitiesHelper.this.b.o(dVar);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    public RemoveDuplicateActivitiesHelper(ba3 ba3Var) {
        this.b = ba3Var;
        d(1068);
    }

    public final void c() {
        qr7 qr7Var = this.a;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.a = null;
        }
    }

    public final void d(int i) {
        qr7 qr7Var = this.a;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        this.a = RxBus.d().c(i).Z().g(RxBus.f).s0(new a(), new b());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        c();
    }
}
