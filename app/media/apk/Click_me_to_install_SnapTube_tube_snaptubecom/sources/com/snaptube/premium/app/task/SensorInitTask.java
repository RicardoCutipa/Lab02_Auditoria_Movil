package com.snaptube.premium.app.task;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.account.ktx.AccountKt;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.task.SensorInitTask;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import o.g6;
import o.ih3;
import o.sz;
import o.t57;
import o.w27;
/* loaded from: classes4.dex */
public final class SensorInitTask implements sz {
    public static final void b() {
        List b = g6.b();
        if (!(!b.isEmpty())) {
            b = null;
        }
        if (b != null) {
            NavigationManager.L((Context) b.get(b.size() - 1), "from_shark");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (GlobalConfig.isOnlineSharkScanEnable() && t57.j()) {
            w27.b().a(new w27.a() { // from class: o.u27
                @Override // o.w27.a
                public final void onShake() {
                    SensorInitTask.b();
                }
            });
            w27.b().c();
        }
        ih3 r = PhoenixApplication.B().b().r();
        if (r != null) {
            AccountKt.f(r, null, SensorInitTask$run$2.INSTANCE, 1, null);
        }
    }

    @Override // o.vg3
    public String tag() {
        return "SensorInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
