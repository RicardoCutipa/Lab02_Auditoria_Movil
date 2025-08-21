package com.snaptube.premium.settings;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.TwoStatePreference;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.base.BaseFragment;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ThemeChangeActivity;
import com.snaptube.premium.home.decoration.HomeDecorationHelper;
import com.snaptube.premium.settings.ThemeDayNightSettingFragment;
import com.snaptube.premium.views.SettingSelectCompatSvgPreference;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.fr2;
import o.i14;
import o.io7;
import o.k93;
import o.ms2;
import o.pn2;
import o.t57;
import o.tu2;
import o.v45;
import o.ws2;
import o.y57;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/snaptube/premium/settings/ThemeDayNightSettingFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/k93;", "<init>", "()V", "Lo/dd8;", "N2", "Landroidx/appcompat/widget/Toolbar;", "O2", "()Landroidx/appcompat/widget/Toolbar;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lo/ms2;", f.c, "Lo/i14;", "M2", "()Lo/ms2;", "binding", "Landroidx/fragment/app/Fragment;", "g", "Landroidx/fragment/app/Fragment;", "preferenceFragment", "PreferenceFragment", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nThemeDayNightSettingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThemeDayNightSettingFragment.kt\ncom/snaptube/premium/settings/ThemeDayNightSettingFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n*L\n1#1,198:1\n24#2:199\n*S KotlinDebug\n*F\n+ 1 ThemeDayNightSettingFragment.kt\ncom/snaptube/premium/settings/ThemeDayNightSettingFragment\n*L\n35#1:199\n*E\n"})
/* loaded from: classes4.dex */
public final class ThemeDayNightSettingFragment extends BaseFragment implements k93 {
    public final i14 f = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.settings.ThemeDayNightSettingFragment$special$$inlined$viewBinding$1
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

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001dH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0003¨\u0006-"}, d2 = {"Lcom/snaptube/premium/settings/ThemeDayNightSettingFragment$PreferenceFragment;", "Landroidx/preference/PreferenceFragmentCompat;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "rootKey", "Lo/dd8;", "I2", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/preference/Preference;", "preference", "", "r2", "(Landroidx/preference/Preference;)Z", "T2", "W2", "(Landroidx/preference/Preference;)V", "", "oldMode", "newMode", "V2", "(II)Z", "nightMode", "U2", "(I)Z", "selectKey", "S2", "(Ljava/lang/String;)I", "R2", "(I)Ljava/lang/String;", "Y2", "(Ljava/lang/String;)V", "X2", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nThemeDayNightSettingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThemeDayNightSettingFragment.kt\ncom/snaptube/premium/settings/ThemeDayNightSettingFragment$PreferenceFragment\n+ 2 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,198:1\n8#2:199\n*S KotlinDebug\n*F\n+ 1 ThemeDayNightSettingFragment.kt\ncom/snaptube/premium/settings/ThemeDayNightSettingFragment$PreferenceFragment\n*L\n101#1:199\n*E\n"})
    /* loaded from: classes4.dex */
    public static final class PreferenceFragment extends PreferenceFragmentCompat {
        @Override // androidx.preference.PreferenceFragmentCompat
        public void I2(Bundle bundle, String str) {
            A2(R.xml.theme_daynight_settings);
        }

        public final String R2(int i) {
            if (i != -1) {
                if (i != 1) {
                    if (i != 2) {
                        String string = getString(R.string.key_setting_system_setting_theme);
                        cr3.e(string, "getString(R.string.key_s…ing_system_setting_theme)");
                        return string;
                    }
                    String string2 = getString(R.string.key_setting_theme_dark);
                    cr3.e(string2, "getString(R.string.key_setting_theme_dark)");
                    return string2;
                }
                String string3 = getString(R.string.key_setting_theme_light);
                cr3.e(string3, "getString(R.string.key_setting_theme_light)");
                return string3;
            }
            String string4 = getString(R.string.key_setting_system_setting_theme);
            cr3.e(string4, "getString(R.string.key_s…ing_system_setting_theme)");
            return string4;
        }

        public final int S2(String str) {
            if (cr3.a(str, getString(R.string.key_setting_theme_dark))) {
                return 2;
            }
            if (cr3.a(str, getString(R.string.key_setting_theme_light))) {
                return 1;
            }
            cr3.a(str, getString(R.string.key_setting_system_setting_theme));
            return -1;
        }

        public final void T2() {
            Y2(R2(v45.k()));
        }

        public final boolean U2(int i) {
            if (i != -1) {
                if (i == 1 || i != 2) {
                    return false;
                }
                return true;
            }
            Context requireContext = requireContext();
            cr3.e(requireContext, "requireContext()");
            return v45.o(requireContext);
        }

        public final boolean V2(int i, int i2) {
            if ((i != -1 && i2 == -1) || U2(i) != U2(i2)) {
                return true;
            }
            return false;
        }

        public final void W2(final Preference preference) {
            preference.t0(false);
            String p = preference.p();
            cr3.e(p, "preference.key");
            Y2(p);
            String p2 = preference.p();
            cr3.e(p2, "preference.key");
            int S2 = S2(p2);
            if (V2(v45.k(), S2)) {
                ThemeChangeActivity.h.c(getActivity(), S2, new tu2() { // from class: com.snaptube.premium.settings.ThemeDayNightSettingFragment$PreferenceFragment$switchNightMode$1
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m194invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m194invoke() {
                        Preference.this.t0(true);
                    }
                });
                return;
            }
            v45.c(S2);
            preference.t0(true);
        }

        public final void X2() {
            TwoStatePreference twoStatePreference;
            boolean m = HomeDecorationHelper.a.m();
            Preference t1 = t1(getString(R.string.key_setting_home_decoration_divider));
            if (t1 != null) {
                t1.x0(m);
            }
            Preference t12 = t1(getString(R.string.key_setting_home_title));
            if (t12 != null) {
                t12.x0(m);
            }
            Preference t13 = t1(getString(R.string.key_setting_home_decoration));
            if (t13 instanceof TwoStatePreference) {
                twoStatePreference = (TwoStatePreference) t13;
            } else {
                twoStatePreference = null;
            }
            if (twoStatePreference != null) {
                twoStatePreference.x0(m);
                twoStatePreference.E0(t57.f());
            }
        }

        public final void Y2(String str) {
            int J0 = E2().J0();
            for (int i = 0; i < J0; i++) {
                Preference I0 = E2().I0(i);
                if (I0 instanceof SettingSelectCompatSvgPreference) {
                    SettingSelectCompatSvgPreference settingSelectCompatSvgPreference = (SettingSelectCompatSvgPreference) I0;
                    settingSelectCompatSvgPreference.E0(cr3.a(str, settingSelectCompatSvgPreference.p()));
                }
            }
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            cr3.f(layoutInflater, "inflater");
            View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
            X2();
            return onCreateView;
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            super.onViewCreated(view, bundle);
            D2().setPadding(0, pn2.a(8.0f), 0, 0);
            N2(null);
            T2();
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.c.InterfaceC0036c
        public boolean r2(Preference preference) {
            SettingSelectCompatSvgPreference settingSelectCompatSvgPreference;
            boolean z;
            cr3.f(preference, "preference");
            if (preference instanceof SettingSelectCompatSvgPreference) {
                settingSelectCompatSvgPreference = preference;
            } else {
                settingSelectCompatSvgPreference = null;
            }
            SettingSelectCompatSvgPreference settingSelectCompatSvgPreference2 = settingSelectCompatSvgPreference;
            if (settingSelectCompatSvgPreference2 != null && settingSelectCompatSvgPreference2.D0()) {
                return super.r2(preference);
            }
            if (preference instanceof TwoStatePreference) {
                z = ((TwoStatePreference) preference).D0();
            } else {
                z = false;
            }
            if (cr3.a(preference.p(), getString(R.string.key_setting_home_decoration))) {
                t57.u(z);
            } else {
                y57 y57Var = y57.a;
                String p = preference.p();
                cr3.e(p, "preference.key");
                y57Var.i(S2(p));
                W2(preference);
            }
            return super.r2(preference);
        }
    }

    private final ms2 M2() {
        return (ms2) this.f.getValue();
    }

    private final void N2() {
        Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag(PreferenceFragment.class.getSimpleName());
        if (findFragmentByTag instanceof PreferenceFragment) {
            this.g = findFragmentByTag;
            return;
        }
        this.g = new PreferenceFragment();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment fragment = this.g;
        if (fragment == null) {
            cr3.w("preferenceFragment");
            fragment = null;
        }
        ws2.c(childFragmentManager, R.id.fragment_container, fragment, PreferenceFragment.class.getSimpleName());
    }

    private final Toolbar O2() {
        Toolbar toolbar = M2().c;
        toolbar.setTitle(R.string.theme);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.s08
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThemeDayNightSettingFragment.P2(ThemeDayNightSettingFragment.this, view);
            }
        });
        cr3.e(toolbar, "binding.toolbar.apply {\n…().navigateUp()\n    }\n  }");
        return toolbar;
    }

    public static final void P2(ThemeDayNightSettingFragment themeDayNightSettingFragment, View view) {
        cr3.f(themeDayNightSettingFragment, "this$0");
        fr2.a(themeDayNightSettingFragment).O();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b = M2().b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        io7.f(view, true, false, false, 2, null);
        O2();
        N2();
    }
}
