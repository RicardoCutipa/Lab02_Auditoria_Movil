package com.snaptube.premium.marketActivitySupport;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.ToastDialog;
import com.snaptube.premium.marketActivitySupport.api.ActivityResponseBean;
import com.snaptube.premium.marketActivitySupport.api.ActivitySupportApiService;
import com.snaptube.premium.marketActivitySupport.api.SupportMarketActivityNetWorkHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.b;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.ee5;
import o.fb1;
import o.i14;
import o.nf1;
import o.rd1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class SupportMarketActivityManager {
    public static final a i = new a(null);
    public static final i14 j = b.b(new tu2() { // from class: com.snaptube.premium.marketActivitySupport.SupportMarketActivityManager$Companion$instance$2
        @Override // o.tu2
        @NotNull
        public final SupportMarketActivityManager invoke() {
            return new SupportMarketActivityManager(null);
        }
    });
    public final i14 a;
    public final i14 b;
    public final i14 c;
    public boolean d;
    public boolean e;
    public volatile boolean f;
    public ee5 g;
    public ActivitySupportApiService h;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final SupportMarketActivityManager a() {
            return (SupportMarketActivityManager) SupportMarketActivityManager.j.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ SupportMarketActivityManager(nf1 nf1Var) {
        this();
    }

    public static /* synthetic */ void h(SupportMarketActivityManager supportMarketActivityManager, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        supportMarketActivityManager.g(z, z2);
    }

    public final String c() {
        return (String) this.b.getValue();
    }

    public final boolean d() {
        String str = "";
        String string = Config.c0().getString("should_update_today", "");
        if (string != null) {
            str = string;
        }
        if (TextUtils.isEmpty(str)) {
            this.e = true;
        } else {
            int c0 = StringsKt__StringsKt.c0(str, ":", 0, false, 6, null);
            if (rd1.h(Long.parseLong(str.subSequence(0, c0).toString()), System.currentTimeMillis())) {
                String substring = str.substring(c0 + 1);
                cr3.e(substring, "substring(...)");
                this.e = Boolean.parseBoolean(substring);
            } else {
                this.e = true;
                h(this, true, false, 2, null);
            }
        }
        return this.e;
    }

    public final void e(FragmentManager fragmentManager, ActivityResponseBean activityResponseBean) {
        boolean z;
        if (activityResponseBean.getCode() == 0) {
            if (activityResponseBean.getData().getTodaySwitch() == 2) {
                z = true;
            } else {
                z = false;
            }
            g(false, z);
            j(fragmentManager, activityResponseBean);
        }
    }

    public final void f(boolean z) {
        this.d = z;
        Config.c0().edit().putBoolean("is_activity_valid", z).apply();
        ProductionEnv.debugLog("SupportMarketActivityManager", " saveActivity State " + z);
    }

    public final void g(boolean z, boolean z2) {
        this.e = z2;
        SharedPreferences.Editor edit = Config.c0().edit();
        if (z) {
            edit.putString("should_update_today", "").apply();
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            edit.putString("should_update_today", currentTimeMillis + ":" + z2).apply();
        }
        ProductionEnv.debugLog("SupportMarketActivityManager", " saveToadySwitch State shouldClear " + z + " and shouldUpdate " + z2);
    }

    public final void i(boolean z) {
        f(z);
    }

    public final void j(FragmentManager fragmentManager, ActivityResponseBean activityResponseBean) {
        if (this.f) {
            return;
        }
        this.f = true;
        ToastDialog toastDialog = new ToastDialog();
        Bundle bundle = new Bundle();
        bundle.putString("toast_title", activityResponseBean.getData().getTitle());
        bundle.putString("toast_content", activityResponseBean.getData().getContent());
        bundle.putInt("style_type", activityResponseBean.getData().getType());
        toastDialog.setArguments(bundle);
        toastDialog.G2(fragmentManager);
    }

    public SupportMarketActivityManager() {
        this.a = b.b(new tu2() { // from class: com.snaptube.premium.marketActivitySupport.SupportMarketActivityManager$mEnableActivitySupport$2
            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.enable_activity_support", false));
            }
        });
        this.b = b.b(new tu2() { // from class: com.snaptube.premium.marketActivitySupport.SupportMarketActivityManager$activityUrl$2
            @Override // o.tu2
            @NotNull
            public final String invoke() {
                String string = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.activity_url", SupportMarketActivityNetWorkHelper.DEFAULT_ACTIVITY_URL);
                return string == null ? "" : string;
            }
        });
        this.c = b.b(new tu2() { // from class: com.snaptube.premium.marketActivitySupport.SupportMarketActivityManager$delayShowToastTime$2
            @Override // o.tu2
            @NotNull
            public final Long invoke() {
                return Long.valueOf(GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.delay_show_toast_time", 1000));
            }
        });
        this.e = true;
        ee5 Y = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.B())).Y();
        cr3.e(Y, "get<AppComponent>(Phoeni…stance()).appHttpClient()");
        this.g = Y;
        this.d = Config.c0().getBoolean("is_activity_valid", false);
        d();
        this.h = SupportMarketActivityNetWorkHelper.INSTANCE.getActivityApiService(this.g);
    }
}
