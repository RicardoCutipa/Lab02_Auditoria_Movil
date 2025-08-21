package com.snaptube.premium.whatsapp;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import kotlin.Metadata;
import o.cr3;
import o.ef5;
import o.io7;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/snaptube/premium/whatsapp/WhatsAppHelpFragment;", "Lcom/snaptube/premium/whatsapp/WhatsAppHowToUseFragment;", "Lo/ef5;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "O2", "", "onBackPressed", "()Z", "i", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class WhatsAppHelpFragment extends WhatsAppHowToUseFragment implements ef5 {
    public static final a i = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(FragmentManager fragmentManager) {
            if (fragmentManager.findFragmentByTag("WhatsAppHelpFragment") != null) {
                return true;
            }
            return false;
        }

        public final WhatsAppHelpFragment b(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_empty_page", z);
            WhatsAppHelpFragment whatsAppHelpFragment = new WhatsAppHelpFragment();
            whatsAppHelpFragment.setArguments(bundle);
            return whatsAppHelpFragment;
        }

        public final void c(FragmentManager fragmentManager, boolean z) {
            cr3.f(fragmentManager, "fragmentManager");
            if (a(fragmentManager)) {
                return;
            }
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            beginTransaction.setCustomAnimations(R.anim.activity_open_enter, R.anim.activity_open_exit, R.anim.activity_close_enter, R.anim.activity_close_exit);
            beginTransaction.add(16908290, WhatsAppHelpFragment.i.b(z), "WhatsAppHelpFragment").addToBackStack("WhatsAppHelpFragment").setReorderingAllowed(true).commitAllowingStateLoss();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // com.snaptube.premium.whatsapp.WhatsAppHowToUseFragment
    public void O2() {
        getParentFragmentManager().popBackStack();
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        O2();
        return true;
    }

    @Override // com.snaptube.premium.whatsapp.WhatsAppHowToUseFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        io7.f(view, true, true, false, 4, null);
    }
}
