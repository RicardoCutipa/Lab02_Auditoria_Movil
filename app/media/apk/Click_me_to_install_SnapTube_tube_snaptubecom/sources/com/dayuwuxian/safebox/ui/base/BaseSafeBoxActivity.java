package com.dayuwuxian.safebox.ui.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.dayuwuxian.safebox.R$anim;
import com.dayuwuxian.safebox.config.Preference;
import com.dayuwuxian.safebox.ui.home.SafeBoxHomeFragment;
import com.dayuwuxian.safebox.ui.password.PasswordFragment;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.base.BaseActivity;
import com.snaptube.player_guide.c;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import o.cr3;
import o.ef5;
import o.k31;
import o.l83;
import o.rx3;
import o.ve6;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010 \u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!JO\u0010%\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u001a2\u0006\u0010#\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010*\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013R\"\u00100\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010/R+\u00108\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001a8D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxActivity;", "Lcom/snaptube/base/BaseActivity;", "", "Lo/l83;", "<init>", "()V", "Lo/dd8;", "B0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "", "s", "()Z", "H", "", SnapAdConstants.KEY_X, "()I", "Landroidx/fragment/app/Fragment;", "fragment", "needAnimation", "needAddToBackStack", "y0", "(Landroidx/fragment/app/Fragment;ZZ)V", "", "fragmentName", "Landroid/app/Activity;", "activity", "argument", "needAdapt", "E0", "(Ljava/lang/String;Landroid/app/Activity;Landroid/os/Bundle;Z)V", "from", "launchFragment", "requestCode", "G0", "(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/app/Activity;Landroid/os/Bundle;ZI)V", "b", "I", "z0", "fragmentId", c.a, "Z", "C0", "D0", "(Z)V", "isFromPw", "<set-?>", "d", "Lcom/dayuwuxian/safebox/config/Preference;", "A0", "()Ljava/lang/String;", "setPasswordPreference", "(Ljava/lang/String;)V", "passwordPreference", "safebox_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public class BaseSafeBoxActivity extends BaseActivity implements l83 {
    public static final /* synthetic */ rx3[] e = {ve6.g(new MutablePropertyReference1Impl(BaseSafeBoxActivity.class, "passwordPreference", "getPasswordPreference()Ljava/lang/String;", 0))};
    public boolean c;
    public final int b = 16908290;
    public final Preference d = new Preference("key_is_safe_box_pw", "", null, null, 12, null);

    private final void B0() {
        BaseSafeBoxFragment safeBoxHomeFragment;
        BaseSafeBoxFragment baseSafeBoxFragment;
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("safe_box_content_sp");
        if (!TextUtils.isEmpty(stringExtra)) {
            Fragment instantiate = Fragment.instantiate(this, String.valueOf(stringExtra));
            cr3.d(instantiate, "null cannot be cast to non-null type com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment");
            baseSafeBoxFragment = (BaseSafeBoxFragment) instantiate;
            baseSafeBoxFragment.setArguments(intent.getBundleExtra("fragment_argument"));
        } else {
            if (k31.m() && !TextUtils.isEmpty(A0())) {
                safeBoxHomeFragment = new PasswordFragment();
            } else {
                safeBoxHomeFragment = new SafeBoxHomeFragment();
            }
            baseSafeBoxFragment = safeBoxHomeFragment;
        }
        y0(baseSafeBoxFragment, false, false);
    }

    public final String A0() {
        return (String) this.d.e(this, e[0]);
    }

    public final boolean C0() {
        return this.c;
    }

    public final void D0(boolean z) {
        this.c = z;
    }

    public void E0(String str, Activity activity, Bundle bundle, boolean z) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, activity.getClass());
        intent.putExtra("safe_box_content_sp", str);
        intent.putExtra("need_adapt", z);
        intent.putExtra("fragment_argument", bundle);
        activity.startActivity(intent);
    }

    public void G0(String str, Fragment fragment, String str2, Activity activity, Bundle bundle, boolean z, int i) {
        cr3.f(fragment, "launchFragment");
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, activity.getClass());
        intent.putExtra("safe_box_content_sp", str2);
        intent.putExtra("need_adapt", z);
        intent.putExtra("fragment_argument", bundle);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("vault_from", str);
        }
        fragment.startActivityForResult(intent, i);
    }

    @Override // o.l83
    public boolean H() {
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ef5 ef5Var;
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(this.b);
        if (findFragmentById instanceof ef5) {
            ef5Var = (ef5) findFragmentById;
        } else {
            ef5Var = null;
        }
        if (ef5Var != null && ef5Var.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        B0();
    }

    @Override // o.l83
    public boolean s() {
        if (getIntent() == null) {
            return true;
        }
        if (TextUtils.isEmpty(getIntent().getStringExtra("safe_box_content_sp")) && k31.m() && !TextUtils.isEmpty(A0())) {
            return false;
        }
        return !getIntent().getBooleanExtra("need_adapt", false);
    }

    @Override // o.l83
    public int x() {
        return 0;
    }

    public final void y0(Fragment fragment, boolean z, boolean z2) {
        cr3.f(fragment, "fragment");
        if (getSupportFragmentManager().findFragmentByTag(fragment.getClass().getCanonicalName()) != null) {
            return;
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        cr3.e(beginTransaction, "supportFragmentManager.beginTransaction()");
        if (z) {
            beginTransaction.setCustomAnimations(R$anim.fragment_open_enter, R$anim.fragment_open_exit, R$anim.fragment_close_enter, R$anim.fragment_close_exit);
        }
        beginTransaction.add(this.b, fragment, fragment.getClass().getCanonicalName());
        if (z2) {
            beginTransaction.addToBackStack(fragment.getClass().getCanonicalName());
        }
        beginTransaction.commitAllowingStateLoss();
    }

    public final int z0() {
        return this.b;
    }
}
