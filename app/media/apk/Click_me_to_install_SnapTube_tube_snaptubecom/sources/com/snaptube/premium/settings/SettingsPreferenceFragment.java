package com.snaptube.premium.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.permission.a;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.reyclerbin.fragment.RecycleBinFragment;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel;
import com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel;
import com.snaptube.premium.views.SettingSummaryIconPreference;
import com.snaptube.premium.whatsapp.WhatsAppStatusActivity;
import com.wandoujia.zendesk.FeedbackViewModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import o.cr3;
import o.dd8;
import o.eg2;
import o.i14;
import o.ib7;
import o.ih3;
import o.j24;
import o.k24;
import o.k93;
import o.lo5;
import o.mt8;
import o.mv2;
import o.no5;
import o.nr7;
import o.nt8;
import o.pn2;
import o.pu6;
import o.rd5;
import o.t69;
import o.tg8;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vu2;
import o.w57;
import o.x77;
import o.xe5;
import o.y57;
import o.yh;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J#\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J-\u0010*\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u0014\u0010)\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u001e0(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010\u0005J\u0017\u0010/\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u00100J/\u00105\u001a\u00020\u00062\b\b\u0002\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000603H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u000bH\u0002¢\u0006\u0004\b7\u00100R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010>\u001a\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/snaptube/premium/settings/SettingsPreferenceFragment;", "Landroidx/preference/PreferenceFragmentCompat;", "Lo/k93;", "Lo/xe5;", "<init>", "()V", "Lo/dd8;", "d3", "X2", "Landroid/os/Bundle;", "savedInstanceState", "", "rootKey", "I2", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroidx/preference/Preference;", "preference", "", "r2", "(Landroidx/preference/Preference;)Z", "login", "Landroid/content/Intent;", "actionAfterLogin", "M", "(ZLandroid/content/Intent;)V", "", "unReadCount", "h3", "(I)V", "show", "k3", "(Z)V", "g3", "", "preferenceKey", "Lkotlin/Pair;", "info", "l3", "(Ljava/lang/CharSequence;Lkotlin/Pair;)V", "e3", "f3", "key", "a3", "(Ljava/lang/String;)I", "permissionName", "source", "Lkotlin/Function0;", "onNavigate", "i3", "(Ljava/lang/String;Ljava/lang/String;Lo/tu2;)V", "b3", "Lo/ih3;", "l", "Lo/ih3;", "userManager", "Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "m", "Lo/i14;", "c3", "()Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "viewModel", "Lcom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel;", "n", "Y2", "()Lcom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel;", "cleanViewModel", "Lcom/wandoujia/zendesk/FeedbackViewModel;", o.a, "Z2", "()Lcom/wandoujia/zendesk/FeedbackViewModel;", "feedbackViewModel", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSettingsPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsPreferenceFragment.kt\ncom/snaptube/premium/settings/SettingsPreferenceFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,453:1\n84#2,6:454\n56#2,10:460\n56#2,10:470\n*S KotlinDebug\n*F\n+ 1 SettingsPreferenceFragment.kt\ncom/snaptube/premium/settings/SettingsPreferenceFragment\n*L\n63#1:454,6\n64#1:460,10\n65#1:470,10\n*E\n"})
/* loaded from: classes4.dex */
public final class SettingsPreferenceFragment extends PreferenceFragmentCompat implements k93, xe5 {
    public final ih3 l;
    public final i14 m;
    public final i14 n;

    /* renamed from: o  reason: collision with root package name */
    public final i14 f466o;

    /* loaded from: classes4.dex */
    public static final class a extends nr7 {
        public a() {
        }

        @Override // o.qd5
        /* renamed from: c */
        public void onNext(UpgradeConfig upgradeConfig) {
            if (upgradeConfig == null) {
                SettingsPreferenceFragment.this.k3(false);
                return;
            }
            SettingsPreferenceFragment.this.k3(CheckSelfUpgradeManager.k(CheckSelfUpgradeManager.P(upgradeConfig)));
        }

        @Override // o.qd5
        public void onCompleted() {
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            SettingsPreferenceFragment.this.k3(false);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ib7 {
        public final /* synthetic */ String b;
        public final /* synthetic */ tu2 c;

        public b(String str, tu2 tu2Var) {
            this.b = str;
            this.c = tu2Var;
        }

        @Override // o.ib7
        public void d() {
            if (FragmentKt.d(SettingsPreferenceFragment.this) && no5.k(this.b)) {
                this.c.invoke();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public c(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public SettingsPreferenceFragment() {
        PhoenixApplication B = PhoenixApplication.B();
        cr3.e(B, "getInstance()");
        this.l = tg8.a(B);
        this.m = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(YtbUserAccountViewModel.class), new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
                cr3.e(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
                cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.n = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(HomeSettingsCleanViewModel.class), new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = ((nt8) tu2.this.invoke()).getViewModelStore();
                cr3.e(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                d dVar = invoke instanceof d ? (d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        final tu2 tu2Var2 = new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.f466o = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(FeedbackViewModel.class), new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = ((nt8) tu2.this.invoke()).getViewModelStore();
                cr3.e(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                d dVar = invoke instanceof d ? (d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    private final void X2() {
        CheckSelfUpgradeManager.p(getContext(), "MeFragment").x0(pu6.d()).W(yh.c()).v0(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final YtbUserAccountViewModel c3() {
        return (YtbUserAccountViewModel) this.m.getValue();
    }

    private final void d3() {
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        k24.a(viewLifecycleOwner).d(new SettingsPreferenceFragment$initObserver$1(this, null));
        c3().T().i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$initObserver$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                cr3.e(bool, "it");
                if (bool.booleanValue()) {
                    SettingsPreferenceFragment.this.g3();
                }
            }
        }));
        c3().S().i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$initObserver$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                YtbUserAccountViewModel c3;
                if (num != null) {
                    c3 = SettingsPreferenceFragment.this.c3();
                    c3.N();
                }
            }
        }));
        Z2().i0().i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$initObserver$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                SettingsPreferenceFragment settingsPreferenceFragment = SettingsPreferenceFragment.this;
                cr3.e(num, "it");
                settingsPreferenceFragment.h3(num.intValue());
            }
        }));
    }

    public static /* synthetic */ void j3(SettingsPreferenceFragment settingsPreferenceFragment, String str, String str2, tu2 tu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = no5.e();
            cr3.e(str, "getExternalStoragePermissionName()");
        }
        settingsPreferenceFragment.i3(str, str2, tu2Var);
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public void I2(Bundle bundle, String str) {
        A2(R.xml.snaptube_settings);
    }

    @Override // o.xe5
    public void M(boolean z, Intent intent) {
        g3();
    }

    public final HomeSettingsCleanViewModel Y2() {
        return (HomeSettingsCleanViewModel) this.n.getValue();
    }

    public final FeedbackViewModel Z2() {
        return (FeedbackViewModel) this.f466o.getValue();
    }

    public final int a3(String str) {
        String str2;
        switch (str.hashCode()) {
            case -1404727813:
                str2 = "clean_app_uninstaller";
                break;
            case -847610754:
                str2 = "clean_junk";
                break;
            case -602937656:
                str2 = "clean_whatsapp";
                break;
            case -571080299:
                if (!str.equals("whatsapp_status_saver")) {
                    return R.drawable.ic_cleaner;
                }
                return 0;
            case -513695187:
                if (!str.equals("clean_boost")) {
                    return R.drawable.ic_cleaner;
                }
                return R.drawable.ic_boost;
            case -77244819:
                if (!str.equals("clean_battery_saver")) {
                    return R.drawable.ic_cleaner;
                }
                return R.drawable.ic_battery;
            case 1429105148:
                str2 = "photo_clean";
                break;
            case 1949314941:
                str2 = "clean_large_files";
                break;
            default:
                return R.drawable.ic_cleaner;
        }
        str.equals(str2);
        return R.drawable.ic_cleaner;
    }

    public final int b3(String str) {
        switch (str.hashCode()) {
            case -1430323650:
                if (str.equals("visit_vault")) {
                    return R.string.allow_files_access_to_use_vault;
                }
                break;
            case -1268816121:
                if (str.equals("wa_status")) {
                    return R.string.allow_files_access_to_view_and_download_status;
                }
                break;
            case -314500886:
                if (str.equals("large_files_cleaner")) {
                    return R.string.allow_files_access_to_clean_junk;
                }
                break;
            case 856773814:
                if (str.equals("cleaner")) {
                    return R.string.allow_files_access_to_clean_junk;
                }
                break;
            case 1429105148:
                if (str.equals("photo_clean")) {
                    return R.string.access_auth_hint1;
                }
                break;
            case 2075304001:
                if (str.equals("wa_cleaner")) {
                    return R.string.allow_files_access_to_clean_whatsApp;
                }
                break;
        }
        return R.string.storage_dialog_title;
    }

    public final void e3() {
        int i;
        Integer num = (Integer) Z2().i0().f();
        boolean z = false;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        if (i > 0) {
            z = true;
        }
        eg2.f("me", Boolean.valueOf(z));
        NavigationManager.K(getContext(), SnaptubeNativeAdModel.NETWORK_NAME, Config.P3());
    }

    public final void f3() {
        x77.r0(getContext(), "me_share_snaptube", "expo", "", Config.Y3(getContext()));
    }

    public final void g3() {
        String str;
        Preference t1 = t1("setting_account");
        if (t1 != null) {
            if (this.l.d()) {
                if (this.l.f() == null) {
                    c3().N();
                    return;
                }
                t69 f = this.l.f();
                if (f != null) {
                    str = f.f();
                } else {
                    str = null;
                }
                t1.u0(str);
                return;
            }
            t1.u0(getString(R.string.youtube_sign_in));
        }
    }

    public final void h3(int i) {
        int i2;
        Preference t1 = t1("setting_feedback");
        if (t1 != null && (t1 instanceof SettingSummaryIconPreference)) {
            if (i > 0) {
                i2 = 4;
            } else {
                i2 = 1;
            }
            w57 w57Var = new w57(0, "setting_feedback", "", i2, null, null, 48, null);
            SettingSummaryIconPreference settingSummaryIconPreference = (SettingSummaryIconPreference) t1;
            settingSummaryIconPreference.u0(getString(R.string.new_reply));
            settingSummaryIconPreference.E0(w57Var.f(), w57Var.e());
        }
    }

    public final void i3(String str, String str2, tu2 tu2Var) {
        if (no5.k(str)) {
            tu2Var.invoke();
            return;
        }
        com.snaptube.permission.a a2 = new a.C0382a().g(str).d(1).h(new b(str, tu2Var)).b(true).i(str2).e(b3(str2)).a();
        cr3.e(a2, "private fun requestPermi…ission(this, request)\n  }");
        lo5.a().f(this, a2);
    }

    public final void k3(boolean z) {
        String str;
        Preference t1 = t1("setting_about");
        if (t1 != null) {
            if (z) {
                str = getString(R.string.drawer_subtitle_upgrade);
            } else {
                str = "";
            }
            t1.u0(str);
        }
        if (z) {
            com.snaptube.premium.selfupgrade.incremental_upgrade.b.t();
        }
    }

    public final void l3(CharSequence charSequence, Pair pair) {
        String str;
        Preference t1 = t1(charSequence);
        if (t1 != null && (str = (String) pair.getFirst()) != null) {
            t1.u0((CharSequence) pair.getFirst());
            if (t1 instanceof SettingSummaryIconPreference) {
                if (((Number) pair.getSecond()).intValue() == 4) {
                    ((SettingSummaryIconPreference) t1).D0(a3(charSequence.toString()));
                }
                ((SettingSummaryIconPreference) t1).E0(str, ((Number) pair.getSecond()).intValue());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        boolean z;
        super.onResume();
        X2();
        y57.r("/new_setting");
        Integer num = (Integer) Z2().i0().f();
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        y57.h(z);
        Y2().J0();
        Y2().H0();
        if (c3().V()) {
            j3(this, null, "cleaner", new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$onResume$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m193invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m193invoke() {
                    FragmentActivity activity = SettingsPreferenceFragment.this.getActivity();
                    if (activity != null) {
                        NavigationManager.F0(activity, "new_setting");
                    }
                }
            }, 1, null);
            c3().X(false);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        N2(null);
        D2().setPadding(0, 0, 0, pn2.a(17.0f));
        D2().setClipChildren(false);
        D2().setClipToPadding(false);
        d3();
        g3();
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.c.InterfaceC0036c
    public boolean r2(Preference preference) {
        cr3.f(preference, "preference");
        String p = preference.p();
        if (p != null) {
            switch (p.hashCode()) {
                case -1717622636:
                    if (p.equals("setting_feedback")) {
                        e3();
                        break;
                    }
                    break;
                case -1404727813:
                    if (p.equals("clean_app_uninstaller")) {
                        Y2().z0("clean_app_uninstaller");
                        NavigationManager.X(getContext(), "new_setting", CleanBaseActivity.h);
                        break;
                    }
                    break;
                case -1235094956:
                    if (p.equals("region_language_setting")) {
                        STNavigator sTNavigator = STNavigator.a;
                        Context requireContext = requireContext();
                        cr3.e(requireContext, "requireContext()");
                        sTNavigator.a(requireContext, "/setting_region_language", null, LaunchFlag.SINGLE_TASK);
                        break;
                    }
                    break;
                case -1175414562:
                    if (p.equals("setting_about")) {
                        NavigationManager.P(getContext());
                        break;
                    }
                    break;
                case -847610754:
                    if (p.equals("clean_junk")) {
                        Y2().z0("clean_junk");
                        j3(this, null, "cleaner", new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$onPreferenceTreeClick$4
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m189invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m189invoke() {
                                NavigationManager.F0(SettingsPreferenceFragment.this.getContext(), "new_setting");
                            }
                        }, 1, null);
                        break;
                    }
                    break;
                case -602937656:
                    if (p.equals("clean_whatsapp")) {
                        Y2().z0("clean_whatsapp");
                        j3(this, null, "wa_cleaner", new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$onPreferenceTreeClick$7
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m192invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m192invoke() {
                                NavigationManager.e1(SettingsPreferenceFragment.this.getContext(), "new_setting");
                            }
                        }, 1, null);
                        break;
                    }
                    break;
                case -591686768:
                    if (p.equals("vault_settings")) {
                        j3(this, null, "visit_vault", new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$onPreferenceTreeClick$3
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m188invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m188invoke() {
                                NavigationManager.B0(SettingsPreferenceFragment.this.requireContext(), "setting");
                            }
                        }, 1, null);
                        break;
                    }
                    break;
                case -571080299:
                    if (p.equals("whatsapp_status_saver")) {
                        Y2().B0();
                        j3(this, null, "wa_status", new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$onPreferenceTreeClick$2
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m187invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m187invoke() {
                                WhatsAppStatusActivity.f1(SettingsPreferenceFragment.this.getContext(), WhatsAppStatusActivity.n);
                            }
                        }, 1, null);
                        break;
                    }
                    break;
                case -513695187:
                    if (p.equals("clean_boost")) {
                        Y2().z0("clean_boost");
                        NavigationManager.X(getContext(), "new_setting", CleanBaseActivity.m);
                        break;
                    }
                    break;
                case -108866804:
                    if (p.equals("recover_deleted_files_settings")) {
                        j3(this, null, "recycle_bin", new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$onPreferenceTreeClick$1
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m186invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m186invoke() {
                                RecycleBinFragment.a aVar = RecycleBinFragment.t;
                                FragmentManager supportFragmentManager = SettingsPreferenceFragment.this.requireActivity().getSupportFragmentManager();
                                cr3.e(supportFragmentManager, "requireActivity().supportFragmentManager");
                                aVar.d(supportFragmentManager);
                            }
                        }, 1, null);
                        break;
                    }
                    break;
                case -77244819:
                    if (p.equals("clean_battery_saver")) {
                        Y2().z0("clean_battery_saver");
                        NavigationManager.S(getContext(), "new_setting");
                        break;
                    }
                    break;
                case 20377406:
                    if (p.equals("setting_account")) {
                        if (this.l.d()) {
                            STNavigator sTNavigator2 = STNavigator.a;
                            FragmentActivity requireActivity = requireActivity();
                            cr3.e(requireActivity, "requireActivity()");
                            sTNavigator2.a(requireActivity, "/setting_account_profile", null, LaunchFlag.SINGLE_TASK);
                            break;
                        } else {
                            NavigationManager.g1(requireContext(), null, "setting_entrance", "setting_entrance", true, "setting_entrance");
                            break;
                        }
                    }
                    break;
                case 418164967:
                    if (p.equals("setting_enable_push")) {
                        STNavigator sTNavigator3 = STNavigator.a;
                        Context requireContext2 = requireContext();
                        cr3.e(requireContext2, "requireContext()");
                        sTNavigator3.a(requireContext2, "/setting_notification", null, LaunchFlag.SINGLE_TASK);
                        break;
                    }
                    break;
                case 1249000954:
                    if (p.equals("download_settings")) {
                        STNavigator sTNavigator4 = STNavigator.a;
                        Context requireContext3 = requireContext();
                        cr3.e(requireContext3, "requireContext()");
                        sTNavigator4.a(requireContext3, "/setting_download", null, LaunchFlag.SINGLE_TASK);
                        break;
                    }
                    break;
                case 1429105148:
                    if (p.equals("photo_clean")) {
                        Y2().z0("photo_clean");
                        j3(this, null, "photo_cleaner", new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$onPreferenceTreeClick$5
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m190invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m190invoke() {
                                NavigationManager.O(SettingsPreferenceFragment.this.getContext(), "new_setting");
                            }
                        }, 1, null);
                        break;
                    }
                    break;
                case 1674547897:
                    if (p.equals("setting_night_mode")) {
                        STNavigator sTNavigator5 = STNavigator.a;
                        Context requireContext4 = requireContext();
                        cr3.e(requireContext4, "requireContext()");
                        sTNavigator5.a(requireContext4, "/setting_theme_day_night", null, LaunchFlag.SINGLE_TASK);
                        break;
                    }
                    break;
                case 1949314941:
                    if (p.equals("clean_large_files")) {
                        Y2().z0("clean_large_files");
                        j3(this, null, "large_files_cleaner", new tu2() { // from class: com.snaptube.premium.settings.SettingsPreferenceFragment$onPreferenceTreeClick$6
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m191invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m191invoke() {
                                NavigationManager.p0(SettingsPreferenceFragment.this.getContext(), "new_setting");
                            }
                        }, 1, null);
                        break;
                    }
                    break;
                case 2025086928:
                    if (p.equals("setting_share_st")) {
                        f3();
                        break;
                    }
                    break;
            }
        }
        return super.r2(preference);
    }
}
