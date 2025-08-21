package com.snaptube.premium.upgrade;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.wandoujia.base.utils.RxBus;
import o.i24;
import o.nr7;
import o.pu6;
import o.yh;
/* loaded from: classes4.dex */
public class CheckVersionAction implements i24 {

    /* loaded from: classes4.dex */
    public class a extends nr7 {
        public a() {
        }

        @Override // o.qd5
        /* renamed from: c */
        public void onNext(UpgradeConfig upgradeConfig) {
            if (!CheckSelfUpgradeManager.k(upgradeConfig) || TextUtils.equals(Config.c0().getString("last_show_me_tab_point_version", ""), upgradeConfig.getBigVersion())) {
                return;
            }
            RxBus.d().i(new RxBus.d(1101));
        }

        @Override // o.qd5
        public void onCompleted() {
        }

        @Override // o.qd5
        public void onError(Throwable th) {
        }
    }

    public CheckVersionAction(Fragment fragment) {
        fragment.getLifecycle().a(this);
    }

    private void a() {
        CheckSelfUpgradeManager.ConfigFetcher.UPGRADE.fetchUpgradeConfig(true, "HomePageFragment").x0(pu6.d()).W(yh.c()).v0(new a());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onFragmentCreate() {
        a();
    }
}
