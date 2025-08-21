package com.snaptube.premium.activity;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.premium.activity.CleanAdRedirectActivity;
import kotlin.Metadata;
import o.cr3;
import o.o58;
import o.sp0;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\n\u0010\bJ-\u0010\u0011\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/snaptube/premium/activity/BatteryCleanActivity;", "Lcom/snaptube/premium/activity/CleanActivity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Lo/dd8;", "l1", "(Landroid/content/Intent;)V", "v0", "onNewIntent", "Lcom/snaptube/ads/base/AdsPos;", "adsPos", "", "entrance", "Lo/sp0;", "callback", "j0", "(Lcom/snaptube/ads/base/AdsPos;Ljava/lang/String;Lo/sp0;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class BatteryCleanActivity extends CleanActivity {
    private final void l1(Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getStringExtra("clean_from");
        } else {
            str = null;
        }
        if (cr3.a(str, "clean_from_toolbar")) {
            o58.c("click_toolsbar_battery_saver", intent.getBooleanExtra("is_have_guide_badge", false), intent.getStringExtra("guide_badge_type"));
        }
        if (super.T0()) {
            return;
        }
        y0(false, "toolsbar");
    }

    @Override // com.snaptube.premium.activity.CleanActivity, o.wp0
    public void j0(AdsPos adsPos, String str, sp0 sp0Var) {
        CleanAdRedirectActivity.a aVar = CleanAdRedirectActivity.c;
        String name = BatteryCleanActivity.class.getName();
        cr3.e(name, "this.javaClass.name");
        String stringExtra = getIntent().getStringExtra("clean_from");
        if (stringExtra == null) {
            stringExtra = "shortcut_entrance";
        }
        String str2 = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("fragment_name");
        if (stringExtra2 == null) {
            stringExtra2 = CleanBaseActivity.m;
        }
        String str3 = stringExtra2;
        cr3.e(str3, "intent.getStringExtra(FR…ivity.TARGET_BOOST_OR_END");
        boolean a = aVar.a(this, adsPos, str, name, str2, str3);
        if (sp0Var != null) {
            sp0Var.a(a);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        String str;
        super.onNewIntent(intent);
        Fragment fragment = this.a;
        String str2 = null;
        if (fragment != null) {
            str = fragment.getClass().getCanonicalName();
        } else {
            str = null;
        }
        if (intent != null) {
            str2 = intent.getStringExtra("fragment_name");
        }
        if (cr3.a(str, str2)) {
            return;
        }
        l1(intent);
    }

    @Override // com.snaptube.premium.activity.CleanActivity, com.dayuwuxian.clean.ui.base.CleanBaseActivity
    public void v0() {
        l1(getIntent());
    }
}
