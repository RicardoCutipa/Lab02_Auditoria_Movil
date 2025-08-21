package com.dayuwuxian.safebox.ui.base;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.dayuwuxian.safebox.R$id;
import com.dayuwuxian.safebox.config.Preference;
import com.dayuwuxian.safebox.ui.base.BaseSafeBoxFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import o.cr3;
import o.do7;
import o.fk8;
import o.qk8;
import o.rx3;
import o.ve6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\nJ\u000f\u0010$\u001a\u00020\bH\u0004¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\nJ\u000f\u0010(\u001a\u00020'H$¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H$¢\u0006\u0004\b*\u0010\u0004J)\u0010.\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020\b¢\u0006\u0004\b.\u0010/R\"\u00106\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R$\u0010A\u001a\u0004\u0018\u00010:8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00108R+\u0010J\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u00188B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u001bR+\u0010N\u001a\u00020\b2\u0006\u0010D\u001a\u00020\b8D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010F\u001a\u0004\bL\u0010\n\"\u0004\bM\u0010\u001eR+\u0010R\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u00188D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010F\u001a\u0004\bP\u0010H\"\u0004\bQ\u0010\u001bR$\u0010Z\u001a\u0004\u0018\u00010S8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/dayuwuxian/safebox/ui/base/BaseSafeBoxFragment;", "Landroidx/fragment/app/Fragment;", "", "<init>", "()V", "Lo/dd8;", "O2", "Q2", "", "F2", "()Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "title", "X2", "(Ljava/lang/String;)V", "isVisibleToUser", "setUserVisibleHint", "(Z)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "G2", "T2", "E2", "Y2", "S2", "", "H2", "()I", "N2", "fragment", "anim", "addBackStack", "C2", "(Landroidx/fragment/app/Fragment;ZZ)V", "b", "Landroid/view/View;", "K2", "()Landroid/view/View;", "W2", "(Landroid/view/View;)V", "root", c.a, "Z", "hasInit", "Landroidx/appcompat/widget/Toolbar;", "d", "Landroidx/appcompat/widget/Toolbar;", "L2", "()Landroidx/appcompat/widget/Toolbar;", "setToolbar", "(Landroidx/appcompat/widget/Toolbar;)V", "toolbar", "e", "viewInit", "<set-?>", f.c, "Lcom/dayuwuxian/safebox/config/Preference;", "getSecurityEmail", "()Ljava/lang/String;", "setSecurityEmail", "securityEmail", "g", "I2", "U2", "hasSetPw", h.a, "J2", "V2", "passwordPreference", "Lo/fk8;", "i", "Lo/fk8;", "M2", "()Lo/fk8;", "setVaultModel", "(Lo/fk8;)V", "vaultModel", "safebox_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public abstract class BaseSafeBoxFragment extends Fragment {
    public static final /* synthetic */ rx3[] j = {ve6.g(new MutablePropertyReference1Impl(BaseSafeBoxFragment.class, "securityEmail", "getSecurityEmail()Ljava/lang/String;", 0)), ve6.g(new MutablePropertyReference1Impl(BaseSafeBoxFragment.class, "hasSetPw", "getHasSetPw()Z", 0)), ve6.g(new MutablePropertyReference1Impl(BaseSafeBoxFragment.class, "passwordPreference", "getPasswordPreference()Ljava/lang/String;", 0))};
    public View b;
    public boolean c;
    public Toolbar d;
    public boolean e;
    public final Preference f = new Preference("key_security_email", "", null, null, 12, null);
    public final Preference g = new Preference("key_has_set_pw", Boolean.FALSE, null, null, 12, null);
    public final Preference h = new Preference("key_is_safe_box_pw", "", null, null, 12, null);
    public fk8 i;

    public static /* synthetic */ void D2(BaseSafeBoxFragment baseSafeBoxFragment, Fragment fragment, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            if ((i & 4) != 0) {
                z2 = true;
            }
            baseSafeBoxFragment.C2(fragment, z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFragment");
    }

    private final void O2() {
        if (S2() && getContext() != null) {
            K2().setPadding(K2().getPaddingLeft(), do7.b(getContext()) + K2().getPaddingTop(), K2().getPaddingRight(), K2().getPaddingBottom());
        }
        K2().setFocusable(true);
        K2().setFocusableInTouchMode(true);
        K2().requestFocus();
        K2().setOnKeyListener(new View.OnKeyListener() { // from class: o.t60
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                boolean P2;
                P2 = BaseSafeBoxFragment.P2(BaseSafeBoxFragment.this, view, i, keyEvent);
                return P2;
            }
        });
        Q2();
    }

    public static final boolean P2(BaseSafeBoxFragment baseSafeBoxFragment, View view, int i, KeyEvent keyEvent) {
        cr3.f(baseSafeBoxFragment, "this$0");
        if (keyEvent.getAction() == 0 && i == 4) {
            return baseSafeBoxFragment.T2();
        }
        return false;
    }

    private final void Q2() {
        ActionBar actionBar;
        Toolbar toolbar = (Toolbar) K2().findViewById(R$id.safe_box_tool_bar);
        this.d = toolbar;
        if (toolbar == null) {
            return;
        }
        if (getActivity() instanceof AppCompatActivity) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) getActivity();
            if (appCompatActivity != null) {
                appCompatActivity.setSupportActionBar(this.d);
            }
            if (appCompatActivity != null) {
                actionBar = appCompatActivity.getSupportActionBar();
            } else {
                actionBar = null;
            }
            if (actionBar != null) {
                actionBar.setTitle(R$string.label_vault);
            }
            Toolbar toolbar2 = this.d;
            if (toolbar2 != null) {
                toolbar2.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.u60
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BaseSafeBoxFragment.R2(BaseSafeBoxFragment.this, view);
                    }
                });
            }
        }
        setHasOptionsMenu(true);
    }

    public static final void R2(BaseSafeBoxFragment baseSafeBoxFragment, View view) {
        cr3.f(baseSafeBoxFragment, "this$0");
        baseSafeBoxFragment.T2();
    }

    public final void C2(Fragment fragment, boolean z, boolean z2) {
        BaseSafeBoxActivity baseSafeBoxActivity;
        cr3.f(fragment, "fragment");
        if ((getActivity() instanceof BaseSafeBoxActivity) && (baseSafeBoxActivity = (BaseSafeBoxActivity) getActivity()) != null) {
            baseSafeBoxActivity.y0(fragment, z, z2);
        }
    }

    public final boolean E2() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return true;
            }
            return true;
        }
        return false;
    }

    public final boolean F2() {
        if (getUserVisibleHint() && !this.c && this.e) {
            return true;
        }
        return false;
    }

    public void G2() {
    }

    public abstract int H2();

    public final boolean I2() {
        return ((Boolean) this.g.e(this, j[1])).booleanValue();
    }

    public final String J2() {
        return (String) this.h.e(this, j[2]);
    }

    public final View K2() {
        View view = this.b;
        if (view != null) {
            return view;
        }
        cr3.w("root");
        return null;
    }

    public final Toolbar L2() {
        return this.d;
    }

    public final fk8 M2() {
        return this.i;
    }

    public abstract void N2();

    public boolean S2() {
        return true;
    }

    public boolean T2() {
        return E2();
    }

    public final void U2(boolean z) {
        this.g.g(this, j[1], Boolean.valueOf(z));
    }

    public final void V2(String str) {
        cr3.f(str, "<set-?>");
        this.h.g(this, j[2], str);
    }

    public final void W2(View view) {
        cr3.f(view, "<set-?>");
        this.b = view;
    }

    public final void X2(String str) {
        ActionBar actionBar;
        cr3.f(str, "title");
        if (getActivity() instanceof AppCompatActivity) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) getActivity();
            ActionBar actionBar2 = null;
            if (appCompatActivity != null) {
                actionBar = appCompatActivity.getSupportActionBar();
            } else {
                actionBar = null;
            }
            if (actionBar != null) {
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) getActivity();
                if (appCompatActivity2 != null) {
                    actionBar2 = appCompatActivity2.getSupportActionBar();
                }
                if (actionBar2 != null) {
                    actionBar2.setTitle(str);
                }
            }
        }
    }

    public void Y2() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        cr3.f(context, "context");
        super.onAttach(context);
        if (context instanceof qk8) {
            this.i = ((qk8) context).A();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(H2(), viewGroup, false);
        cr3.e(inflate, "inflater.inflate(getCont…yout(), container, false)");
        W2(inflate);
        O2();
        K2().setClickable(true);
        return K2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        N2();
        Y2();
        this.e = true;
        if (F2()) {
            this.c = true;
            G2();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (F2()) {
            this.c = true;
            G2();
        }
    }
}
