package com.snaptube.premium.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.snaptube.ads.base.AdsPos;
import com.wandoujia.base.config.GlobalConfig;
import o.o58;
import o.sp0;
import o.t57;
import o.w27;
/* loaded from: classes3.dex */
public class PhoneBoostActivity extends CleanActivity {
    @Override // com.snaptube.premium.activity.CleanActivity, o.wp0
    public void j0(AdsPos adsPos, String str, sp0 sp0Var) {
        String stringExtra = getIntent().getStringExtra("clean_from");
        String stringExtra2 = getIntent().getStringExtra("fragment_name");
        if (TextUtils.isEmpty(stringExtra2)) {
            stringExtra2 = CleanBaseActivity.m;
        }
        boolean a = CleanAdRedirectActivity.c.a(this, adsPos, str, getClass().getName(), stringExtra, stringExtra2);
        if (sp0Var != null) {
            sp0Var.a(a);
        }
    }

    public final void l1(Intent intent) {
        String stringExtra = intent.getStringExtra("clean_from");
        if (TextUtils.equals(stringExtra, "from_short_cut")) {
            o58.a("click_shortcut_boost");
        } else if (TextUtils.equals(stringExtra, "toolsbar")) {
            o58.c("click_toolsbar_boost", intent.getBooleanExtra("is_have_guide_badge", false), intent.getStringExtra("guide_badge_type"));
        }
    }

    @Override // com.snaptube.premium.activity.CleanActivity, com.dayuwuxian.clean.ui.base.CleanBaseActivity, com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l1(getIntent());
        w27.b().d();
    }

    @Override // com.snaptube.premium.activity.CleanActivity, com.dayuwuxian.clean.ui.base.CleanBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (TextUtils.equals(this.b, "from_shark") && GlobalConfig.isOnlineSharkScanEnable() && t57.j()) {
            w27.b().c();
        }
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (K(CleanBaseActivity.f)) {
            j1(this.b, CleanBaseActivity.f);
            finish();
        }
        z0();
        l1(intent);
    }
}
