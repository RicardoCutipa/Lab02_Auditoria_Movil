package com.snaptube.premium.settings;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.TwoStatePreference;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.base.BaseFragment;
import com.snaptube.permission.a;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ChooseDownloadPathActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.AdjustSpeedLimit;
import com.snaptube.premium.settings.DownloadSettingFragment;
import com.wandoujia.download.storage.DownloadRootDirStore;
import java.lang.ref.WeakReference;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ai;
import o.cr3;
import o.es1;
import o.fr2;
import o.i14;
import o.ib7;
import o.io7;
import o.k93;
import o.lo5;
import o.ms2;
import o.no5;
import o.ns0;
import o.ph6;
import o.pn2;
import o.sd;
import o.t57;
import o.tu2;
import o.ws2;
import o.y57;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0002 !B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0004R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/snaptube/premium/settings/DownloadSettingFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/k93;", "<init>", "()V", "Landroidx/appcompat/widget/Toolbar;", "O2", "()Landroidx/appcompat/widget/Toolbar;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "N2", "Lo/ms2;", f.c, "Lo/i14;", "M2", "()Lo/ms2;", "binding", "Landroidx/fragment/app/Fragment;", "g", "Landroidx/fragment/app/Fragment;", "preferenceFragment", "PreferenceFragment", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadSettingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadSettingFragment.kt\ncom/snaptube/premium/settings/DownloadSettingFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n*L\n1#1,276:1\n24#2:277\n*S KotlinDebug\n*F\n+ 1 DownloadSettingFragment.kt\ncom/snaptube/premium/settings/DownloadSettingFragment\n*L\n49#1:277\n*E\n"})
/* loaded from: classes4.dex */
public final class DownloadSettingFragment extends BaseFragment implements k93 {
    public final i14 f = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.settings.DownloadSettingFragment$special$$inlined$viewBinding$1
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

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0003R\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/snaptube/premium/settings/DownloadSettingFragment$PreferenceFragment;", "Landroidx/preference/PreferenceFragmentCompat;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "rootKey", "Lo/dd8;", "I2", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroidx/preference/Preference;", "preference", "", "r2", "(Landroidx/preference/Preference;)Z", "X2", "onDestroyView", "T2", "U2", "Landroid/app/Activity;", "activity", "S2", "(Landroid/app/Activity;)V", "R2", "W2", "V2", "Lcom/snaptube/premium/settings/DownloadSettingFragment$a;", "l", "Lcom/snaptube/premium/settings/DownloadSettingFragment$a;", "preferenceWindowFocusChangeListener", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class PreferenceFragment extends PreferenceFragmentCompat {
        public a l;

        /* loaded from: classes4.dex */
        public static final class a extends ib7 {
            public final /* synthetic */ Activity a;

            public a(Activity activity) {
                this.a = activity;
            }

            @Override // o.ib7
            public void d() {
                if (no5.c()) {
                    ChooseDownloadPathActivity.s.c(this.a, DownloadRootDirStore.a.m());
                }
            }
        }

        /* loaded from: classes4.dex */
        public static final class b extends ib7 {
            public final /* synthetic */ Activity a;

            public b(Activity activity) {
                this.a = activity;
            }

            @Override // o.ib7
            public void d() {
                if (no5.b()) {
                    ChooseDownloadPathActivity.s.c(this.a, DownloadRootDirStore.a.m());
                }
            }
        }

        @Override // androidx.preference.PreferenceFragmentCompat
        public void I2(Bundle bundle, String str) {
            A2(R.xml.download_settings);
        }

        public final void R2(Activity activity) {
            if (no5.c()) {
                es1.e();
                ChooseDownloadPathActivity.s.c(activity, DownloadRootDirStore.a.m());
                return;
            }
            lo5.a().f(this, new a.C0382a().g("android.permission.WRITE_EXTERNAL_STORAGE").h(new a(activity)).d(1).b(true).i("change_download_path").a());
        }

        public final void S2(Activity activity) {
            if (no5.b()) {
                es1.e();
                ChooseDownloadPathActivity.s.c(activity, DownloadRootDirStore.a.m());
                return;
            }
            lo5.a().f(this, new a.C0382a().g("android.permission.MANAGE_EXTERNAL_STORAGE").e(R.string.allow_files_access_to_change_download_path).h(new b(activity)).d(1).b(true).i("change_download_path").a());
        }

        public final void T2() {
            Preference t1 = t1("setting_download_path");
            if (t1 != null) {
                t1.u0(DownloadRootDirStore.a.m());
            }
        }

        public final void U2() {
            Preference t1 = t1("setting_max_download_task");
            FragmentActivity activity = getActivity();
            if (t1 != null && activity != null) {
                String quantityString = activity.getResources().getQuantityString(R.plurals.setting_max_download_wifi_tasks, Config.x2(), Integer.valueOf(Config.x2()));
                cr3.e(quantityString, "activity.resources.getQu…xDownloadTask()\n        )");
                String quantityString2 = activity.getResources().getQuantityString(R.plurals.setting_max_download_data_tasks, Config.u(), Integer.valueOf(Config.u()));
                cr3.e(quantityString2, "activity.resources.getQu…xDownloadTask()\n        )");
                t1.u0(quantityString + " | " + quantityString2);
            }
        }

        public final void V2() {
            Preference t1 = t1("setting_enable_download_via_mobile_data");
            cr3.d(t1, "null cannot be cast to non-null type androidx.preference.TwoStatePreference");
            ((TwoStatePreference) t1).E0(!t57.n());
        }

        public final void W2() {
            Preference t1 = t1("setting_speed_limit");
            FragmentActivity activity = getActivity();
            if (t1 != null && activity != null) {
                t1.u0(AdjustSpeedLimit.e(activity));
            }
        }

        public final void X2() {
            T2();
            U2();
            V2();
            W2();
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public void onDestroyView() {
            ViewTreeObserver viewTreeObserver;
            View view = getView();
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnWindowFocusChangeListener(this.l);
            }
            this.l = null;
            super.onDestroyView();
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            X2();
            y57.r("/setting/download");
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            super.onViewCreated(view, bundle);
            this.l = new a(this);
            view.getViewTreeObserver().addOnWindowFocusChangeListener(this.l);
            D2().setItemAnimator(null);
            D2().setPadding(0, pn2.a(8.0f), 0, 0);
            N2(null);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.c.InterfaceC0036c
        public boolean r2(Preference preference) {
            boolean z;
            String str;
            String str2;
            if (preference instanceof TwoStatePreference) {
                z = ((TwoStatePreference) preference).D0();
            } else {
                z = false;
            }
            if (preference != null) {
                str = preference.p();
            } else {
                str = null;
            }
            if (str != null) {
                switch (str.hashCode()) {
                    case -2013300974:
                        if (str.equals("setting_max_download_task")) {
                            new sd(getActivity()).f();
                            ph6.a("click_max_download_tasks");
                            break;
                        }
                        break;
                    case -33844652:
                        if (str.equals("setting_speed_limit")) {
                            new AdjustSpeedLimit(getActivity()).f();
                            ph6.a("click_download_speed_limit");
                            break;
                        }
                        break;
                    case 782885354:
                        if (str.equals("setting_enable_multi_thread_download")) {
                            t57.r(z);
                            break;
                        }
                        break;
                    case 1269956045:
                        if (str.equals("setting_download_path")) {
                            if (ai.c()) {
                                FragmentActivity activity = getActivity();
                                cr3.c(activity);
                                S2(activity);
                            } else {
                                FragmentActivity activity2 = getActivity();
                                cr3.c(activity2);
                                R2(activity2);
                            }
                            ph6.a("click_download_path");
                            break;
                        }
                        break;
                    case 1333895837:
                        if (str.equals("setting_clean_cache")) {
                            NavigationManager.W(getContext(), "clean_from_setting");
                            ns0.a("enter_clean_up_from_setting");
                            break;
                        }
                        break;
                    case 1567282700:
                        if (str.equals("setting_enable_download_via_mobile_data")) {
                            t57.s(!z);
                            if (!z) {
                                str2 = "download_via_mobile_data_off";
                            } else {
                                str2 = "download_via_mobile_data_on";
                            }
                            ph6.a(str2);
                            break;
                        }
                        break;
                }
            }
            return super.r2(preference);
        }
    }

    /* loaded from: classes4.dex */
    public static final class a implements ViewTreeObserver.OnWindowFocusChangeListener {
        public WeakReference a;

        public a(PreferenceFragment preferenceFragment) {
            cr3.f(preferenceFragment, "fragment");
            this.a = new WeakReference(preferenceFragment);
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public void onWindowFocusChanged(boolean z) {
            WeakReference weakReference;
            PreferenceFragment preferenceFragment;
            if (z && (weakReference = this.a) != null && (preferenceFragment = (PreferenceFragment) weakReference.get()) != null) {
                preferenceFragment.X2();
            }
        }
    }

    private final Toolbar O2() {
        Toolbar toolbar = M2().c;
        toolbar.setTitle(R.string.setting_category_download);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.ms1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadSettingFragment.P2(DownloadSettingFragment.this, view);
            }
        });
        cr3.e(toolbar, "binding.toolbar.apply {\n…().navigateUp()\n    }\n  }");
        return toolbar;
    }

    public static final void P2(DownloadSettingFragment downloadSettingFragment, View view) {
        cr3.f(downloadSettingFragment, "this$0");
        fr2.a(downloadSettingFragment).O();
    }

    public final ms2 M2() {
        return (ms2) this.f.getValue();
    }

    public final void N2() {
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
