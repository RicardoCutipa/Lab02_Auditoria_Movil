package com.snaptube.premium.settings;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.i14;
import o.io7;
import o.k93;
import o.ms2;
import o.tu2;
import o.ws2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/snaptube/premium/settings/SettingsHomeFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/k93;", "<init>", "()V", "Landroidx/appcompat/widget/Toolbar;", "N2", "()Landroidx/appcompat/widget/Toolbar;", "Lo/dd8;", "M2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lo/ms2;", f.c, "Lo/i14;", "L2", "()Lo/ms2;", "binding", "Landroidx/fragment/app/Fragment;", "g", "Landroidx/fragment/app/Fragment;", "preferenceFragment", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSettingsHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsHomeFragment.kt\ncom/snaptube/premium/settings/SettingsHomeFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n*L\n1#1,81:1\n24#2:82\n*S KotlinDebug\n*F\n+ 1 SettingsHomeFragment.kt\ncom/snaptube/premium/settings/SettingsHomeFragment\n*L\n29#1:82\n*E\n"})
/* loaded from: classes4.dex */
public final class SettingsHomeFragment extends BaseFragment implements k93 {
    public final i14 f = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.settings.SettingsHomeFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ms2 invoke() {
            Object invoke = ms2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (ms2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentSettingContainerBinding");
        }
    });
    public Fragment g;

    private final ms2 L2() {
        return (ms2) this.f.getValue();
    }

    private final void M2() {
        Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag(SettingsPreferenceFragment.class.getSimpleName());
        if (findFragmentByTag instanceof SettingsPreferenceFragment) {
            this.g = findFragmentByTag;
            return;
        }
        this.g = new SettingsPreferenceFragment();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment fragment = this.g;
        if (fragment == null) {
            cr3.w("preferenceFragment");
            fragment = null;
        }
        ws2.c(childFragmentManager, R.id.fragment_container, fragment, SettingsPreferenceFragment.class.getSimpleName());
    }

    private final Toolbar N2() {
        Toolbar toolbar = L2().c;
        toolbar.setTitle(R.string.setting_label);
        toolbar.setNavigationIcon((Drawable) null);
        cr3.e(toolbar, "binding.toolbar.apply {\n…navigationIcon = null\n  }");
        return toolbar;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Intent intent;
        Bundle extras;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        final String str = null;
        if (arguments != null) {
            intent = (Intent) arguments.getParcelable("extra_intent_wrap");
        } else {
            intent = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.remove("extra_intent_wrap");
        }
        if (intent != null && (extras = intent.getExtras()) != null) {
            str = extras.getString("target_path");
        }
        FragmentKt.a(this, new tu2() { // from class: com.snaptube.premium.settings.SettingsHomeFragment$onCreate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m185invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m185invoke() {
                SettingsHomeFragment settingsHomeFragment;
                Context context;
                String str2 = str;
                if (str2 == null || (context = (settingsHomeFragment = this).getContext()) == null) {
                    return;
                }
                STNavigator sTNavigator = STNavigator.a;
                cr3.e(context, "ctx");
                sTNavigator.a(context, str2, settingsHomeFragment.getArguments(), LaunchFlag.SINGLE_TASK);
            }
        });
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b = L2().b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        io7.f(view, true, false, false, 2, null);
        N2();
        M2();
    }
}
