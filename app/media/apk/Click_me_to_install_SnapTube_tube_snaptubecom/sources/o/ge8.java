package o;

import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public abstract class ge8 {
    public static final boolean a(UpgradeConfig upgradeConfig) {
        cr3.f(upgradeConfig, "<this>");
        if (upgradeConfig.getVersionCode() > vv7.P(GlobalConfig.getAppContext())) {
            return true;
        }
        return false;
    }

    public static final boolean b(UpgradeConfig upgradeConfig) {
        cr3.f(upgradeConfig, "<this>");
        if (upgradeConfig.getVersionCode() <= vv7.P(GlobalConfig.getAppContext())) {
            return true;
        }
        return false;
    }
}
