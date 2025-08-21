package com.snaptube.premium.dialog.coordinator.element;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.incremental_upgrade.IUpgradeDownloader$DownloadMode;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import java.util.Set;
import o.f60;
import o.i24;
import o.rw0;
/* loaded from: classes4.dex */
public class UpgradePopElement extends f60 implements i24, rw0 {
    public UpgradePopElement(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
        appCompatActivity.getLifecycle().a(this);
    }

    @Override // o.f60
    public void C(Set set) {
        super.C(set);
    }

    @Override // o.f60
    public boolean T(ViewGroup viewGroup, View view) {
        UpgradeConfig M = CheckSelfUpgradeManager.M();
        if (!CheckSelfUpgradeManager.i(this.a, M, ExploreActivity.F)) {
            return false;
        }
        if (Config.B4() && M.getPriority() == UpgradeConfig.UpdatePriority.MID) {
            CheckSelfUpgradeManager.J().C(IUpgradeDownloader$DownloadMode.MANUALLY, M, ExploreActivity.F);
            return true;
        } else if (M.getPriority() != UpgradeConfig.UpdatePriority.NORMAL) {
            return false;
        } else {
            NavigationManager.s0(this.a, M, ExploreActivity.F);
            return true;
        }
    }

    @Override // o.f60
    public boolean V() {
        return true;
    }

    @Override // o.f60, com.snaptube.premium.dialog.coordinator.IPopElement
    public boolean a() {
        return true;
    }

    @Override // com.snaptube.premium.dialog.coordinator.IPopElement
    public int c() {
        if (Config.Z3()) {
            return 1;
        }
        return 2;
    }

    @Override // o.rw0
    public void n(Object obj) {
        h();
    }

    @Override // o.f60
    public boolean o() {
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onActivityDestroy() {
        this.a.getLifecycle().d(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onActivityResume() {
        CheckSelfUpgradeManager.r(this.a, ExploreActivity.F);
    }

    @Override // o.f60
    public boolean t() {
        UpgradeConfig M = CheckSelfUpgradeManager.M();
        if (M != null && CheckSelfUpgradeManager.g0(M) && M.getPriority() != UpgradeConfig.UpdatePriority.STRONG) {
            return true;
        }
        return false;
    }
}
