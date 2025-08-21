package com.snaptube.premium.selfupgrade.force;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.premium.selfupgrade.normal.NormalUpdateActivity;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.dd8;
import o.ge8;
import o.no5;
import o.qr7;
import o.tm6;
import o.tu2;
/* loaded from: classes4.dex */
public final class AppForceUpdateHelper {
    public static boolean d;
    public static qr7 e;
    public static final AppForceUpdateHelper a = new AppForceUpdateHelper();
    public static final Set b = new HashSet();
    public static final Set c = new HashSet();
    public static final Application.ActivityLifecycleCallbacks f = new a();

    /* loaded from: classes4.dex */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            cr3.f(activity, "activity");
            AppForceUpdateHelper.b.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            cr3.f(activity, "activity");
            AppForceUpdateHelper.b.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            cr3.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            cr3.f(activity, "activity");
            AppForceUpdateHelper appForceUpdateHelper = AppForceUpdateHelper.a;
            if (appForceUpdateHelper.n(activity)) {
                appForceUpdateHelper.g(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            cr3.f(activity, "activity");
            cr3.f(bundle, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            cr3.f(activity, "activity");
            AppForceUpdateHelper.c.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            cr3.f(activity, "activity");
            AppForceUpdateHelper.c.remove(activity);
            if (AppForceUpdateHelper.c.isEmpty()) {
                AppForceUpdateHelper appForceUpdateHelper = AppForceUpdateHelper.a;
                if (appForceUpdateHelper.j()) {
                    appForceUpdateHelper.q(false);
                }
            }
        }
    }

    public final boolean f(UpgradeConfig upgradeConfig) {
        if (!upgradeConfig.isApkExist() && !l()) {
            return true;
        }
        return false;
    }

    public final void g(final Activity activity) {
        qr7 qr7Var = e;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            return;
        }
        e = tm6.d(null, new tu2() { // from class: com.snaptube.premium.selfupgrade.force.AppForceUpdateHelper$checkForceUpdateAsync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m184invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m184invoke() {
                AppForceUpdateHelper appForceUpdateHelper = AppForceUpdateHelper.a;
                if (appForceUpdateHelper.r(activity, CheckSelfUpgradeManager.M(), "any_page_visible")) {
                    return;
                }
                appForceUpdateHelper.s(activity, "any_page_visible_normal");
            }
        }, 1, null);
    }

    public final void h() {
        for (Activity activity : b) {
            activity.finish();
        }
    }

    public final void i() {
        Set set = b;
        ArrayList<Activity> arrayList = new ArrayList();
        for (Object obj : set) {
            if (!(((Activity) obj) instanceof ForceUpdateActivity)) {
                arrayList.add(obj);
            }
        }
        for (Activity activity : arrayList) {
            activity.finish();
        }
    }

    public final boolean j() {
        return d;
    }

    public final void k(Application application) {
        cr3.f(application, MimeTypes.BASE_TYPE_APPLICATION);
        application.registerActivityLifecycleCallbacks(f);
    }

    public final boolean l() {
        int c2 = Config.c2();
        if (c2 == 0 || TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - CheckSelfUpgradeManager.I()) <= c2) {
            return true;
        }
        return false;
    }

    public final void m(Context context, UpgradeConfig upgradeConfig, String str) {
        ForceUpdateActivity.s.a(context, upgradeConfig, str);
        i();
    }

    public final boolean n(Activity activity) {
        String canonicalName = activity.getClass().getCanonicalName();
        if ((canonicalName == null || !StringsKt__StringsKt.R(canonicalName, GlobalConfig.INTERCOM, false, 2, null)) && !(activity instanceof ForceUpdateActivity) && !(activity instanceof NormalUpdateActivity)) {
            return true;
        }
        return false;
    }

    public final boolean o(UpgradeConfig upgradeConfig, String str) {
        if (ge8.b(upgradeConfig) || !no5.c() || !upgradeConfig.isStrongUpdate()) {
            return false;
        }
        if (upgradeConfig.isStrictForceUpdate()) {
            return true;
        }
        if (upgradeConfig.isApkExist() && !d) {
            if (upgradeConfig.isApkMd5Correct()) {
                return true;
            }
            upgradeConfig.deleteApk();
            CheckSelfUpgradeManager.r(null, str);
            return false;
        }
        return f(upgradeConfig);
    }

    public final boolean p(UpgradeConfig upgradeConfig) {
        if (!ge8.b(upgradeConfig) && no5.c() && upgradeConfig.isNormalUpdate() && !upgradeConfig.isApkExist() && !l() && CheckSelfUpgradeManager.g0(upgradeConfig)) {
            return true;
        }
        return false;
    }

    public final void q(boolean z) {
        d = z;
    }

    public final boolean r(Context context, UpgradeConfig upgradeConfig, String str) {
        UpgradeConfig upgradeConfig2;
        cr3.f(context, "context");
        cr3.f(str, "popTriggerScene");
        if (upgradeConfig != null) {
            AppForceUpdateHelper appForceUpdateHelper = a;
            if (appForceUpdateHelper.o(upgradeConfig, str)) {
                upgradeConfig2 = upgradeConfig;
            } else {
                upgradeConfig2 = null;
            }
            if (upgradeConfig2 != null) {
                if (appForceUpdateHelper.f(upgradeConfig)) {
                    str = "any_page_visible_force";
                }
                appForceUpdateHelper.m(context, upgradeConfig2, str);
                return true;
            }
        }
        return false;
    }

    public final void s(Activity activity, String str) {
        UpgradeConfig M = CheckSelfUpgradeManager.M();
        if (M != null) {
            if (!a.p(M)) {
                M = null;
            }
            if (M != null) {
                NavigationManager.s0(activity, M, str);
            }
        }
    }
}
