package o;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
/* loaded from: classes3.dex */
public final class j3 {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentActivity fragmentActivity, boolean z, Intent intent) {
            xe5 xe5Var;
            cr3.f(fragmentActivity, "activity");
            List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
            cr3.e(fragments, "activity.supportFragmentManager.fragments");
            for (Fragment fragment : fragments) {
                if (fragment instanceof xe5) {
                    xe5Var = (xe5) fragment;
                } else {
                    xe5Var = null;
                }
                if (xe5Var != null) {
                    xe5Var.M(z, intent);
                }
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void a(FragmentActivity fragmentActivity, boolean z, Intent intent) {
        a.a(fragmentActivity, z, intent);
    }
}
