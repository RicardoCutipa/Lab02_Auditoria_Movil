package com.dayuwuxian.clean.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.NavDestination;
import com.dayuwuxian.clean.R$anim;
import com.dayuwuxian.clean.R$menu;
import com.dayuwuxian.clean.R$style;
import com.dayuwuxian.clean.base.BaseFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.player_guide.c;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
import o.af5;
import o.cf5;
import o.cr3;
import o.dd8;
import o.ec1;
import o.fr2;
import o.i14;
import o.ib7;
import o.no5;
import o.tu2;
import o.vu2;
import o.x15;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u001cH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001cH\u0016¢\u0006\u0004\b)\u0010\u001eJ7\u0010.\u001a\u00020\u00062\u0006\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020&2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020&H&¢\u0006\u0004\b0\u0010(J\u0011\u00102\u001a\u0004\u0018\u000101H&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005J\u0017\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u00028\u0000H&¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H&¢\u0006\u0004\b9\u0010\u0005R\u0018\u0010<\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001d\u0010B\u001a\u0004\u0018\u00010=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0014\u00106\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006J"}, d2 = {"Lcom/dayuwuxian/clean/base/BaseFragment;", "Landroidx/databinding/ViewDataBinding;", "V", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Lo/dd8;", "M2", "E2", "Lo/x15;", "D2", "()Lo/x15;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onStop", "onDestroyView", "", "S2", "()Z", "V2", "", "J2", "()Ljava/lang/String;", "doRequested", "U2", "(Z)V", "", "I2", "()I", "onBackPressed", "id", "targetId", "args", "navOptions", "Q2", "(IILandroid/os/Bundle;Lo/x15;)V", "H2", "Landroidx/appcompat/widget/Toolbar;", "K2", "()Landroidx/appcompat/widget/Toolbar;", "L2", "T2", "binding", "P2", "(Landroidx/databinding/ViewDataBinding;)V", "W2", "b", "Landroidx/databinding/ViewDataBinding;", "_binding", "Landroidx/activity/OnBackPressedDispatcher;", c.a, "Lo/i14;", "F2", "()Landroidx/activity/OnBackPressedDispatcher;", "backDispatcher", "d", "Z", "isRequestBySettings", "e", "needCheckPermission", "G2", "()Landroidx/databinding/ViewDataBinding;", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public abstract class BaseFragment<V extends ViewDataBinding> extends Fragment {
    public ViewDataBinding b;
    public final i14 c = kotlin.b.b(new tu2(this) { // from class: com.dayuwuxian.clean.base.BaseFragment$backDispatcher$2
        final /* synthetic */ BaseFragment<V> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        @Override // o.tu2
        @Nullable
        public final OnBackPressedDispatcher invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                return activity.getOnBackPressedDispatcher();
            }
            return null;
        }
    });
    public boolean d;
    public boolean e;

    /* loaded from: classes2.dex */
    public static final class a implements PermissionHelper.a {
        public a() {
            BaseFragment.this = r1;
        }

        @Override // com.snaptube.permission.PermissionHelper.a
        public void a() {
            BaseFragment.this.d = true;
        }

        @Override // com.snaptube.permission.PermissionHelper.a
        public void b() {
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends ib7 {
        public b() {
            BaseFragment.this = r1;
        }

        @Override // o.ib7
        public void d() {
            BaseFragment.this.U2(true);
        }
    }

    private final void E2() {
        this.d = false;
        this.e = false;
        if (!no5.g()) {
            PermissionHelper.a.j(this, new a.C0382a().g(no5.e()).h(new b()).d(1).b(true).i(J2()).e(R$string.access_auth_hint1).a(), new a());
            return;
        }
        U2(false);
    }

    private final void M2() {
        Toolbar K2 = K2();
        if (K2 != null) {
            K2.setTitleTextAppearance(requireContext(), R$style.ThirdTitleTextSize);
            K2.getMenu().clear();
            K2.inflateMenu(I2());
            K2.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.z30
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseFragment.N2(BaseFragment.this, view);
                }
            });
            K2.setOnMenuItemClickListener(new Toolbar.h() { // from class: o.a40
                @Override // androidx.appcompat.widget.Toolbar.h
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean O2;
                    O2 = BaseFragment.O2(BaseFragment.this, menuItem);
                    return O2;
                }
            });
            onPrepareOptionsMenu(K2.getMenu());
            setHasOptionsMenu(true);
        }
    }

    public static final void N2(BaseFragment baseFragment, View view) {
        cr3.f(baseFragment, "this$0");
        FragmentActivity activity = baseFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final boolean O2(BaseFragment baseFragment, MenuItem menuItem) {
        cr3.f(baseFragment, "this$0");
        return baseFragment.onOptionsItemSelected(menuItem);
    }

    public static /* synthetic */ void R2(BaseFragment baseFragment, int i, int i2, Bundle bundle, x15 x15Var, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 4) != 0) {
                bundle = null;
            }
            if ((i3 & 8) != 0) {
                x15Var = null;
            }
            baseFragment.Q2(i, i2, bundle, x15Var);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigation");
    }

    public final x15 D2() {
        x15.a aVar = new x15.a();
        aVar.b(R$anim.fragment_open_enter);
        aVar.c(R$anim.fragment_open_exit);
        aVar.e(R$anim.fragment_close_enter);
        aVar.f(R$anim.fragment_close_exit);
        return aVar.a();
    }

    public final OnBackPressedDispatcher F2() {
        return (OnBackPressedDispatcher) this.c.getValue();
    }

    public final ViewDataBinding G2() {
        ViewDataBinding viewDataBinding = this.b;
        cr3.c(viewDataBinding);
        return viewDataBinding;
    }

    public abstract int H2();

    public int I2() {
        return R$menu.menu_normal;
    }

    public String J2() {
        return "";
    }

    public abstract Toolbar K2();

    public void L2() {
    }

    public abstract void P2(ViewDataBinding viewDataBinding);

    public final void Q2(int i, int i2, Bundle bundle, x15 x15Var) {
        NavDestination A = fr2.a(this).A();
        if (A != null && A.k() == i2) {
            if (x15Var == null) {
                x15Var = D2();
            }
            fr2.a(this).K(i, bundle, x15Var);
        }
    }

    public boolean S2() {
        return false;
    }

    public void T2() {
    }

    public void U2(boolean z) {
    }

    public void V2() {
    }

    public abstract void W2();

    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        this.b = ec1.e(layoutInflater, H2(), viewGroup, false);
        if (S2()) {
            E2();
        }
        return G2().q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.b = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        V2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.d && this.e) {
            U2(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.e = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        L2();
        T2();
        M2();
        P2(G2());
        W2();
        OnBackPressedDispatcher F2 = F2();
        if (F2 != null) {
            cf5.b(F2, this, false, new vu2(this) { // from class: com.dayuwuxian.clean.base.BaseFragment$onViewCreated$1
                final /* synthetic */ BaseFragment<V> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((af5) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull af5 af5Var) {
                    FragmentActivity activity;
                    cr3.f(af5Var, "$this$addCallback");
                    if (this.this$0.onBackPressed() || (activity = this.this$0.getActivity()) == null) {
                        return;
                    }
                    activity.finish();
                }
            }, 2, null);
        }
    }
}
