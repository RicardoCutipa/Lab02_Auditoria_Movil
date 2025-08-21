package com.snaptube.premium.activity;

import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.dayuwuxian.clean.ui.main.CleanHomeFragment;
import com.dayuwuxian.clean.util.AppUtil;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import o.af7;
import o.cr3;
import o.o58;
import o.xp0;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/snaptube/premium/activity/BaseScanActivity;", "Lcom/snaptube/premium/activity/CleanActivity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Lo/dd8;", "l1", "(Landroid/content/Intent;)V", "v0", "onNewIntent", "m1", "", "backToCleanHome", "n1", "(Z)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public abstract class BaseScanActivity extends CleanActivity {
    private final void l1(Intent intent) {
        String str;
        String str2 = null;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (cr3.a(str, "phoenix.intent.action.CLEAR_TOP")) {
            return;
        }
        if (intent != null) {
            str2 = intent.getStringExtra("clean_from");
        }
        boolean z = false;
        if (str2 != null) {
            int hashCode = str2.hashCode();
            if (hashCode != -1108980081) {
                if (hashCode != 1525019164) {
                    if (hashCode == 1797083659 && str2.equals("homescreen")) {
                        String stringExtra = intent.getStringExtra("fragment_name");
                        if (this.a != null) {
                            z = true;
                        }
                        C0(stringExtra, z);
                        return;
                    }
                } else if (str2.equals("clean_from_toolbar")) {
                    GlobalConfig.setClickCleanToolBarTime(System.currentTimeMillis());
                    RxBus.d().f(1145);
                    o58.b("click_toolsbar_cleaner", ((float) intent.getLongExtra("junk_info_size", 0L)) / AppUtil.c.floatValue(), intent.getBooleanExtra("is_have_guide_badge", false), intent.getStringExtra("guide_badge_type"));
                    m1();
                    return;
                }
            } else if (str2.equals("shortcut_entrance")) {
                o58.a("click_shortcut_cleaner");
                String stringExtra2 = intent.getStringExtra("fragment_name");
                if (TextUtils.equals(stringExtra2, CleanBaseActivity.d)) {
                    if (xp0.I(t0())) {
                        C0(CleanBaseActivity.d, false);
                        return;
                    } else {
                        C0(CleanBaseActivity.e, false);
                        return;
                    }
                }
                if (this.a != null) {
                    z = true;
                }
                C0(stringExtra2, z);
                return;
            }
        }
        if (intent != null) {
            z = intent.getBooleanExtra("is_back_to_business_home", false);
        }
        n1(z);
    }

    public final void m1() {
        n1(false);
    }

    public final void n1(boolean z) {
        boolean z2;
        if (K(CleanBaseActivity.d)) {
            af7.a.c(this, this.b, CleanBaseActivity.d);
            finish();
            return;
        }
        boolean z3 = true;
        if (this.a != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            p0(new CleanHomeFragment(), false, false);
        } else {
            z3 = z2;
        }
        C0(CleanBaseActivity.d, z3);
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
