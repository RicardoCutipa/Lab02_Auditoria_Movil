package com.dayuwuxian.clean.ui.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.dayuwuxian.clean.R$anim;
import com.dayuwuxian.clean.ui.appmanager.AppManageFragment;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.dayuwuxian.clean.ui.battery.BatteryListFragment;
import com.dayuwuxian.clean.ui.battery.BatteryLoadingFragment;
import com.dayuwuxian.clean.ui.boost.PhoneBoostEndFragment;
import com.dayuwuxian.clean.ui.boost.PhoneBoostHasJunkFragment;
import com.dayuwuxian.clean.ui.boost.PhoneBoostHasNoJunkFragment;
import com.dayuwuxian.clean.ui.detail.ScanJunkEndFragment;
import com.dayuwuxian.clean.ui.detail.ScanJunkFileFragment;
import com.dayuwuxian.clean.ui.large.ScanLargeFileEndFragment;
import com.dayuwuxian.clean.ui.large.ScanLargeFileFragment;
import com.dayuwuxian.clean.ui.main.CleanHomeFragment;
import com.dayuwuxian.clean.ui.media.DeleteFileFragment;
import com.dayuwuxian.clean.ui.specailclean.SpecialCleanLoadingFragment;
import com.dayuwuxian.clean.util.AppUtil;
import com.dayuwuxian.clean.util.BatteryUtil;
import com.snaptube.ads.base.CoroutineKt;
import com.snaptube.base.BaseCleanActivity;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import o.e51;
import o.f46;
import o.fb1;
import o.ir0;
import o.l83;
import o.nn1;
import o.u80;
import o.xp0;
/* loaded from: classes2.dex */
public class CleanBaseActivity extends BaseCleanActivity implements l83 {
    public static String c = CleanHomeFragment.class.getCanonicalName();
    public static String d = ScanJunkFileFragment.class.getCanonicalName();
    public static String e = ScanJunkEndFragment.class.getCanonicalName();
    public static String f = PhoneBoostHasJunkFragment.class.getCanonicalName();
    public static String g = PhoneBoostEndFragment.class.getCanonicalName();
    public static final String h = AppManageFragment.class.getCanonicalName();
    public static final String i = DeleteFileFragment.class.getCanonicalName();
    public static String j = BatteryListFragment.class.getCanonicalName();
    public static final String k = ScanLargeFileFragment.class.getCanonicalName();
    public static final String l = ScanLargeFileEndFragment.class.getCanonicalName();
    public static String m = "BoostOrBoostEnd";
    public Fragment a;
    public String b;

    /* loaded from: classes2.dex */
    public class a extends e51 {
        public final /* synthetic */ List a;
        public final /* synthetic */ String b;
        public final /* synthetic */ boolean c;

        public a(List list, String str, boolean z) {
            this.a = list;
            this.b = str;
            this.c = z;
        }

        @Override // o.e51
        public void c(Throwable th) {
        }

        @Override // o.e51
        /* renamed from: d */
        public void b(List list) {
            if (list != null) {
                this.a.addAll(list);
            }
            if ((!xp0.J() || this.a.size() <= 0) && !TextUtils.equals(this.b, "clean_phone_boost_result_page") && !TextUtils.equals(this.b, "battery_saver_result_page")) {
                CleanBaseActivity cleanBaseActivity = CleanBaseActivity.this;
                Fragment W3 = BatteryLoadingFragment.W3(null, this.b);
                boolean z = this.c;
                cleanBaseActivity.p0(W3, z, z);
                return;
            }
            CleanBaseActivity cleanBaseActivity2 = CleanBaseActivity.this;
            Fragment K3 = BatteryListFragment.K3(this.b);
            boolean z2 = this.c;
            cleanBaseActivity2.p0(K3, z2, z2);
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void o(CleanBaseActivity cleanBaseActivity);
    }

    public static void E0(String str, Activity activity, Class cls, Bundle bundle, boolean z) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, cls);
        intent.putExtra("fragment_name", str);
        intent.putExtra("data", bundle);
        intent.putExtra("need_adapt", z);
        activity.startActivity(intent);
    }

    public void A0(boolean z) {
        if (xp0.L()) {
            long f2 = f46.b().f();
            if (f2 > 0) {
                p0(PhoneBoostHasJunkFragment.T3(f2), z, false);
                return;
            } else {
                p0(PhoneBoostHasNoJunkFragment.K3(), z, false);
                return;
            }
        }
        p0(new PhoneBoostEndFragment(), z, false);
    }

    public final void B0(String str) {
        p0(ScanJunkEndFragment.K3(str), false, false);
    }

    public void C0(String str, boolean z) {
        try {
            if (s0(str)) {
                return;
            }
            Fragment instantiate = Fragment.instantiate(this, str);
            this.a = instantiate;
            p0(instantiate, z, false);
        } catch (Exception e2) {
            ProductionEnv.logException("navigateToTargetFragment", e2);
        }
    }

    public void D0(boolean z) {
        p0(SpecialCleanLoadingFragment.G3(this.b), z, false);
    }

    @Override // o.l83
    public boolean H() {
        return false;
    }

    @Override // com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.b = getIntent().getStringExtra("clean_from");
        v0();
        u0();
        ((b) fb1.a(getApplication().getApplicationContext())).o(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    public void p0(Fragment fragment, boolean z, boolean z2) {
        if (getSupportFragmentManager().findFragmentByTag(fragment.getClass().getCanonicalName()) != null && z) {
            return;
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        if (z2) {
            if (fragment instanceof PhoneBoostHasJunkFragment) {
                beginTransaction.setCustomAnimations(R$anim.slide_bottom_in, R$anim.fragment_open_exit, R$anim.fragment_close_enter, R$anim.slide_bottom_out);
            } else {
                beginTransaction.setCustomAnimations(R$anim.fragment_open_enter, R$anim.fragment_open_exit, R$anim.fragment_close_enter, R$anim.fragment_close_exit);
            }
        }
        beginTransaction.replace(16908290, fragment, fragment.getClass().getCanonicalName());
        if (z) {
            beginTransaction.addToBackStack(fragment.getClass().getCanonicalName());
        }
        beginTransaction.commitAllowingStateLoss();
    }

    public final boolean q0(String str) {
        if (!TextUtils.equals(str, k) || !AppUtil.j() || !xp0.U()) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("need_jump_to_scan", true);
        Fragment instantiate = Fragment.instantiate(this, c);
        this.a = instantiate;
        instantiate.setArguments(bundle);
        p0(this.a, false, false);
        return true;
    }

    @Override // o.l83
    public boolean s() {
        if (getIntent() == null) {
            return true;
        }
        return true ^ getIntent().getBooleanExtra("need_adapt", false);
    }

    public final boolean s0(String str) {
        if (!TextUtils.equals(str, d)) {
            return false;
        }
        if (!xp0.I(300000L)) {
            B0(this.b);
            return true;
        } else if (!AppUtil.j() || !xp0.U()) {
            return false;
        } else {
            Bundle bundle = new Bundle();
            bundle.putBoolean("need_jump_to_scan", true);
            Fragment instantiate = Fragment.instantiate(this, c);
            this.a = instantiate;
            instantiate.setArguments(bundle);
            p0(this.a, false, false);
            return true;
        }
    }

    public final void u0() {
        Fragment fragment = this.a;
        if (fragment instanceof CleanHomeFragment) {
            boolean P = AppUtil.P();
            boolean R = AppUtil.R();
            u80 k2 = BatteryUtil.k(this);
            ir0.s(this.b, P, R, (int) (k2.d() / 10.0f), k2.b());
        } else if (fragment instanceof ScanJunkFileFragment) {
            ir0.u(this.b);
        }
        if ("clean_from_download".equals(this.b)) {
            xp0.l0(true);
        }
        if (getIntent().getBooleanExtra("is_from_notify", false)) {
            ir0.e(this.b);
        }
    }

    public void v0() {
        boolean z;
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("fragment_name");
        boolean booleanExtra = intent.getBooleanExtra("is_back_to_business_home", false);
        if (!TextUtils.isEmpty(stringExtra)) {
            if (booleanExtra) {
                p0(new CleanHomeFragment(), false, false);
                z = true;
            } else {
                z = false;
            }
            if (TextUtils.equals(stringExtra, m)) {
                A0(z);
                return;
            } else if (TextUtils.equals(stringExtra, "BatteryListOrEnd")) {
                y0(z, this.b);
                return;
            } else if (TextUtils.equals(stringExtra, "WhatsAppListOrEnd")) {
                ir0.O("whatsapp_cleaner_process_page_exposure", this.b);
                D0(z);
                return;
            } else if (s0(stringExtra) || q0(stringExtra)) {
                return;
            } else {
                if (TextUtils.equals(stringExtra, h)) {
                    String str = this.b;
                    this.a = AppManageFragment.W3(str, TextUtils.equals(str, "myfiles_bottom"));
                } else {
                    this.a = Fragment.instantiate(this, stringExtra);
                }
                Bundle bundleExtra = intent.getBundleExtra("data");
                if (bundleExtra != null) {
                    this.a.setArguments(bundleExtra);
                }
                Fragment fragment = this.a;
                if (fragment instanceof PhoneBoostHasJunkFragment) {
                    ((PhoneBoostHasJunkFragment) fragment).U3(intent.getLongExtra("boost_value", 0L));
                }
            }
        } else {
            this.a = new CleanHomeFragment();
            z = false;
        }
        p0(this.a, z, false);
    }

    @Override // o.l83
    public int x() {
        return 0;
    }

    public final /* synthetic */ void x0(String str, boolean z) {
        BatteryUtil.i(new a(new ArrayList(), str, z));
    }

    public void y0(final boolean z, final String str) {
        CoroutineKt.b(new Runnable() { // from class: o.up0
            @Override // java.lang.Runnable
            public final void run() {
                CleanBaseActivity.this.x0(str, z);
            }
        }, nn1.c());
    }

    public void z0() {
        A0(false);
    }
}
