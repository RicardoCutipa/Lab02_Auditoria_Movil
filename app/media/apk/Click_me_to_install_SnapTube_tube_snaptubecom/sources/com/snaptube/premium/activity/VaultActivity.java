package com.snaptube.premium.activity;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity;
import com.dayuwuxian.safebox.ui.login.GoogleLoginWebViewFragment;
import com.dayuwuxian.safebox.ui.password.PasswordFragment;
import com.dayuwuxian.safebox.ui.setting.SecurityEmailFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.vault.VaultModelImpl;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.ef5;
import o.fb1;
import o.fk8;
import o.g6;
import o.k31;
import o.lc3;
import o.qk8;
import o.qz3;
import o.tu2;
import o.v45;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\rJ\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0005¨\u0006\""}, d2 = {"Lcom/snaptube/premium/activity/VaultActivity;", "Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxActivity;", "Lo/qk8;", "Lo/v45$a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "", "useThemeColor", "()Z", "Lo/fk8;", "A", "()Lo/fk8;", "forceUseNightMode", "Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "o0", "()Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "onResume", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", OpsMetricTracker.FINISH, "onBackPressed", "z", "H0", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVaultActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VaultActivity.kt\ncom/snaptube/premium/activity/VaultActivity\n+ 2 ActivityManager.kt\ncom/snaptube/premium/fragment/moweb/moutils/ActivityManager\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n59#2:138\n288#3,2:139\n*S KotlinDebug\n*F\n+ 1 VaultActivity.kt\ncom/snaptube/premium/activity/VaultActivity\n*L\n126#1:138\n126#1:139,2\n*E\n"})
/* loaded from: classes3.dex */
public class VaultActivity extends BaseSafeBoxActivity implements qk8, v45.a {
    @Override // o.qk8
    public fk8 A() {
        lc3 j = ((com.snaptube.premium.app.a) fb1.a(getApplicationContext())).j();
        cr3.e(j, "get<AppComponent>(applicationContext).mediaDB()");
        return new VaultModelImpl(this, j);
    }

    public final void H0() {
        Object obj;
        if (TextUtils.equals(getIntent().getStringExtra("vault_from"), "homescreen")) {
            Iterator it2 = g6.b().iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (((Activity) obj) instanceof ExploreActivity) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            Activity activity = (Activity) obj;
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        cr3.f(context, "newBase");
        v45.d(context, this, qz3.b(qz3.a()), true, true);
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        String stringExtra = getIntent().getStringExtra("vault_from");
        if (TextUtils.equals(stringExtra, "myfile_pull_down") || TextUtils.equals(stringExtra, "safe_box")) {
            overridePendingTransition(R.anim.slide_bottom_in, R.anim.slide_top_out);
        }
        H0();
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean forceUseNightMode() {
        return true;
    }

    @Override // com.snaptube.base.BaseActivity
    public UiDarkConfig o0() {
        return new UiDarkConfig(new tu2() { // from class: com.snaptube.premium.activity.VaultActivity$getDefaultUiDarkConfig$1
            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        }, new tu2() { // from class: com.snaptube.premium.activity.VaultActivity$getDefaultUiDarkConfig$2
            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        }, new tu2() { // from class: com.snaptube.premium.activity.VaultActivity$getDefaultUiDarkConfig$3
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(VaultActivity.this.getResources().getColor(R.color.bg_dark));
            }
        }, new tu2() { // from class: com.snaptube.premium.activity.VaultActivity$getDefaultUiDarkConfig$4
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(VaultActivity.this.getResources().getColor(R.color.bg_dark));
            }
        });
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ef5 ef5Var;
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(z0());
        if (findFragmentById instanceof ef5) {
            ef5Var = (ef5) findFragmentById;
        } else {
            ef5Var = null;
        }
        if (ef5Var != null && ef5Var.onBackPressed()) {
            return;
        }
        H0();
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        cr3.f(configuration, "newConfig");
        v45.h(this, configuration, qz3.b(qz3.a()), true);
        super.onConfigurationChanged(configuration);
    }

    @Override // com.dayuwuxian.safebox.ui.base.BaseSafeBoxActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (forceUseNightMode()) {
            getDelegate().O(2);
        }
        getWindow().setBackgroundDrawableResource(R.color.vault_primary_color);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(16908290);
        if (findFragmentById instanceof GoogleLoginWebViewFragment) {
            return;
        }
        if (C0()) {
            D0(false);
        } else if (!(findFragmentById instanceof PasswordFragment)) {
            if ((!(findFragmentById instanceof SecurityEmailFragment) || getSupportFragmentManager().getBackStackEntryCount() != 0) && k31.m() && !TextUtils.isEmpty(A0())) {
                PasswordFragment.B.a(this, false, false, "from_resume");
            }
        }
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean useThemeColor() {
        return false;
    }

    @Override // o.v45.a
    public boolean z() {
        return false;
    }
}
