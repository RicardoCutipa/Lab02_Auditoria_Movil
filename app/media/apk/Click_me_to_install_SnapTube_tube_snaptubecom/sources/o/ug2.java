package o;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.force.AppForceUpdateHelper;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import o.sz;
/* loaded from: classes4.dex */
public final class ug2 implements sz {

    /* loaded from: classes4.dex */
    public static final class a extends rb7 {
        @Override // o.rb7
        /* renamed from: d */
        public void c(UpgradeConfig upgradeConfig) {
            if (upgradeConfig != null && g6.d() != null) {
                AppForceUpdateHelper appForceUpdateHelper = AppForceUpdateHelper.a;
                Context y = PhoenixApplication.y();
                cr3.e(y, "getAppContext()");
                appForceUpdateHelper.r(y, upgradeConfig, "cold_start");
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        CheckSelfUpgradeManager.ConfigFetcher.UPGRADE.fetchUpgradeConfig(true, false, "cold_start").W(yh.c()).v0(new a());
        com.snaptube.premium.selfupgrade.incremental_upgrade.b.y();
    }

    @Override // o.vg3
    public String tag() {
        return "FetchUpgradeTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
