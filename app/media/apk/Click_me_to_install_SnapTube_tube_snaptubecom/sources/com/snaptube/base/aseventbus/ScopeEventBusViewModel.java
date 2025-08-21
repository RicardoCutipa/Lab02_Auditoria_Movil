package com.snaptube.base.aseventbus;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.gt8;
import o.gv6;
import o.hv6;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class ScopeEventBusViewModel extends gt8 {
    public final i14 a = b.b(new tu2() { // from class: com.snaptube.base.aseventbus.ScopeEventBusViewModel$mEventListener$2
        @Override // o.tu2
        @NotNull
        public final List<hv6> invoke() {
            return new ArrayList();
        }
    });

    public final void C(hv6 hv6Var) {
        cr3.f(hv6Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        s().remove(hv6Var);
    }

    @Override // o.gt8
    public void onCleared() {
        s().clear();
    }

    public final List s() {
        return (List) this.a.getValue();
    }

    public final void t(gv6 gv6Var) {
        cr3.f(gv6Var, NotificationCompat.CATEGORY_EVENT);
        for (hv6 hv6Var : CollectionsKt___CollectionsKt.J0(s())) {
            hv6Var.onEvent(gv6Var);
        }
    }

    public final void y(hv6 hv6Var) {
        cr3.f(hv6Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        s().add(hv6Var);
    }
}
