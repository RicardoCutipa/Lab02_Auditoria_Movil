package com.snaptube.premium.settings;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.TwoStatePreference;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.base.BaseFragment;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.app.d;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.settings.NotificationSettingFragment;
import com.wandoujia.base.view.c;
import java.util.Timer;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ac5;
import o.cr3;
import o.fb1;
import o.fr2;
import o.i14;
import o.ih3;
import o.io7;
import o.ir0;
import o.k93;
import o.ms2;
import o.nf1;
import o.o58;
import o.pb5;
import o.pn2;
import o.t57;
import o.tu2;
import o.vv7;
import o.ws2;
import o.xp0;
import o.y57;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0002()B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0004R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/snaptube/premium/settings/NotificationSettingFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/k93;", "<init>", "()V", "Landroidx/appcompat/widget/Toolbar;", "O2", "()Landroidx/appcompat/widget/Toolbar;", "Lo/dd8;", "N2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Lo/ms2;", f.c, "Lo/i14;", "M2", "()Lo/ms2;", "binding", "Landroidx/fragment/app/Fragment;", "g", "Landroidx/fragment/app/Fragment;", "mPreferenceFragment", "", h.a, "I", "startForm", "i", "a", "PreferenceFragment", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nNotificationSettingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationSettingFragment.kt\ncom/snaptube/premium/settings/NotificationSettingFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n*L\n1#1,338:1\n24#2:339\n*S KotlinDebug\n*F\n+ 1 NotificationSettingFragment.kt\ncom/snaptube/premium/settings/NotificationSettingFragment\n*L\n45#1:339\n*E\n"})
/* loaded from: classes4.dex */
public final class NotificationSettingFragment extends BaseFragment implements k93 {
    public static final a i = new a(null);
    public final i14 f = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.settings.NotificationSettingFragment$special$$inlined$viewBinding$1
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
    public int h;

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 E2\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J)\u0010!\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J\u0019\u0010%\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R$\u0010=\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010D\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006G"}, d2 = {"Lcom/snaptube/premium/settings/NotificationSettingFragment$PreferenceFragment;", "Landroidx/preference/PreferenceFragmentCompat;", "<init>", "()V", "Lo/dd8;", "c3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "", "rootKey", "I2", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/preference/Preference;", "preference", "", "r2", "(Landroidx/preference/Preference;)Z", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "b3", "f3", "(Landroidx/preference/Preference;)V", "key", "isChecked", "d3", "(Ljava/lang/String;Z)V", "Lo/ih3;", "l", "Lo/ih3;", "getMUserManager", "()Lo/ih3;", "e3", "(Lo/ih3;)V", "mUserManager", "m", "Z", "lastCheck", "Ljava/util/Timer;", "n", "Ljava/util/Timer;", "getTimer", "()Ljava/util/Timer;", "setTimer", "(Ljava/util/Timer;)V", "timer", o.a, "I", "getFrom", "()I", "setFrom", "(I)V", "from", TtmlNode.TAG_P, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class PreferenceFragment extends PreferenceFragmentCompat {
        public static final a p = new a(null);
        public ih3 l;
        public boolean m;
        public Timer n;

        /* renamed from: o  reason: collision with root package name */
        public int f465o;

        /* loaded from: classes4.dex */
        public static final class a {
            public a() {
            }

            public final PreferenceFragment a(int i) {
                PreferenceFragment preferenceFragment = new PreferenceFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("toolbar_setting_start_from", i);
                preferenceFragment.setArguments(bundle);
                return preferenceFragment;
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        public static final void W2(Ref$BooleanRef ref$BooleanRef, PreferenceFragment preferenceFragment, Preference preference, DialogInterface dialogInterface, int i) {
            cr3.f(ref$BooleanRef, "$needResumeStatus");
            cr3.f(preferenceFragment, "this$0");
            cr3.f(dialogInterface, "dialogInterface");
            ref$BooleanRef.element = false;
            preferenceFragment.f3(preference);
        }

        public static final void X2(PreferenceFragment preferenceFragment, Preference preference, Ref$BooleanRef ref$BooleanRef, DialogInterface dialogInterface, int i) {
            cr3.f(preferenceFragment, "this$0");
            cr3.f(ref$BooleanRef, "$needResumeStatus");
            cr3.f(dialogInterface, "dialogInterface");
            if (!vv7.U(preferenceFragment.getContext())) {
                return;
            }
            cr3.d(preference, "null cannot be cast to non-null type androidx.preference.TwoStatePreference");
            ((TwoStatePreference) preference).E0(false);
            ref$BooleanRef.element = false;
            t57.o(preferenceFragment.getContext(), "Channel_Id_Tools_Bar", false);
            preferenceFragment.m = pb5.a.e();
            o58.d("setting_toolsbar_off", NotificationSettingFragment.i.b(preferenceFragment.f465o));
            NotificationToolBarHelper.Companion.s(NotificationToolBarHelper.a, false, 1, null);
            ac5.q();
            y57.t(false);
        }

        public static final void Y2(Ref$BooleanRef ref$BooleanRef, Preference preference, PreferenceFragment preferenceFragment, DialogInterface dialogInterface) {
            cr3.f(ref$BooleanRef, "$needResumeStatus");
            cr3.f(preferenceFragment, "this$0");
            if (ref$BooleanRef.element) {
                cr3.d(preference, "null cannot be cast to non-null type androidx.preference.TwoStatePreference");
                ((TwoStatePreference) preference).E0(true);
                preferenceFragment.f3(preference);
            }
        }

        public static final void Z2(final PreferenceFragment preferenceFragment) {
            cr3.f(preferenceFragment, "this$0");
            View view = preferenceFragment.getView();
            if (view != null) {
                view.postDelayed(new Runnable() { // from class: o.ob5
                    @Override // java.lang.Runnable
                    public final void run() {
                        NotificationSettingFragment.PreferenceFragment.a3(NotificationSettingFragment.PreferenceFragment.this);
                    }
                }, 500L);
            }
            ir0.d("system_notification_auth_ok", NotificationSettingFragment.i.b(preferenceFragment.f465o));
        }

        public static final void a3(PreferenceFragment preferenceFragment) {
            cr3.f(preferenceFragment, "this$0");
            preferenceFragment.b3();
        }

        private final void c3() {
            pb5.a aVar = pb5.a;
            d3("setting_setting_channel_push", aVar.d());
            d3("setting_setting_channel_download", aVar.c());
            d3("setting_setting_channel_cleaner", aVar.a());
            d3("setting_setting_channel_download_complete", aVar.b());
            Preference t1 = t1("setting_show_music_tools_bar");
            cr3.d(t1, "null cannot be cast to non-null type androidx.preference.TwoStatePreference");
            ((TwoStatePreference) t1).E0(aVar.e());
            Preference t12 = t1("setting_show_music_tools_bar");
            cr3.d(t12, "null cannot be cast to non-null type androidx.preference.TwoStatePreference");
            boolean D0 = ((TwoStatePreference) t12).D0();
            if (!this.m && D0 && getContext() != null) {
                NotificationToolBarHelper.Companion companion = NotificationToolBarHelper.a;
                Context requireContext = requireContext();
                cr3.e(requireContext, "requireContext()");
                companion.X(requireContext, true);
            }
        }

        @Override // androidx.preference.PreferenceFragmentCompat
        public void I2(Bundle bundle, String str) {
            A2(R.xml.notification_settings);
        }

        public final void b3() {
            this.m = true;
            FragmentActivity activity = getActivity();
            if (activity != null && vv7.U(activity)) {
                ac5.n(requireContext(), "Channel_Id_Tools_Bar", true);
                a aVar = NotificationSettingFragment.i;
                o58.d("setting_toolsbar_on", aVar.b(this.f465o));
                xp0.K0(aVar.b(this.f465o));
                NotificationToolBarHelper.a.X(activity, true);
            }
        }

        public final void d3(String str, boolean z) {
            Preference t1 = t1(str);
            cr3.d(t1, "null cannot be cast to non-null type androidx.preference.TwoStatePreference");
            ((TwoStatePreference) t1).E0(z);
        }

        public final void e3(ih3 ih3Var) {
            cr3.f(ih3Var, "<set-?>");
            this.l = ih3Var;
        }

        public final void f3(Preference preference) {
            FragmentActivity activity = getActivity();
            if (activity != null && vv7.U(activity)) {
                cr3.d(preference, "null cannot be cast to non-null type androidx.preference.TwoStatePreference");
                ((TwoStatePreference) preference).E0(true);
                t57.o(activity, "Channel_Id_Tools_Bar", true);
                this.m = pb5.a.e();
                NotificationToolBarHelper.a.X(activity, true);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int i, int i2, Intent intent) {
            super.onActivityResult(i, i2, intent);
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onAttach(Context context) {
            cr3.f(context, "context");
            super.onAttach(context);
            ih3 r = ((d) fb1.c(context)).r();
            cr3.e(r, "getUserScopeInjector<Use…t>(context).userManager()");
            e3(r);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.f465o = arguments.getInt("toolbar_setting_start_from");
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            c3();
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            super.onViewCreated(view, bundle);
            N2(null);
            D2().setPadding(0, pn2.a(8.0f), 0, 0);
            this.m = ac5.k(getContext());
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.c.InterfaceC0036c
        public boolean r2(final Preference preference) {
            boolean z;
            String str;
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
                    case -1988099230:
                        if (str.equals("setting_show_music_tools_bar")) {
                            if (!z) {
                                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                                ref$BooleanRef.element = true;
                                new c.e(getActivity()).m(R.string.toolsbar_dialog_off_tittle).f(R.string.toolsbar_dialog_off_hint).k(R.string.vault_dialog_private_quit_keep, new DialogInterface.OnClickListener() { // from class: o.kb5
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        NotificationSettingFragment.PreferenceFragment.W2(Ref$BooleanRef.this, this, preference, dialogInterface, i);
                                    }
                                }).h(R.string.vault_dialog_private_quit_off, new DialogInterface.OnClickListener() { // from class: o.lb5
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        NotificationSettingFragment.PreferenceFragment.X2(NotificationSettingFragment.PreferenceFragment.this, preference, ref$BooleanRef, dialogInterface, i);
                                    }
                                }).d(new DialogInterface.OnDismissListener() { // from class: o.mb5
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        NotificationSettingFragment.PreferenceFragment.Y2(Ref$BooleanRef.this, preference, this, dialogInterface);
                                    }
                                }).a().show();
                                break;
                            } else {
                                y57.t(true);
                                if (!ac5.m()) {
                                    ac5.n(getContext(), "Channel_Id_Tools_Bar", true);
                                    Timer timer = this.n;
                                    if (timer != null) {
                                        timer.cancel();
                                    }
                                    this.n = t57.p(requireActivity(), STNotification.TOOLS_BAR.getChannelId(), new Runnable() { // from class: o.nb5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            NotificationSettingFragment.PreferenceFragment.Z2(NotificationSettingFragment.PreferenceFragment.this);
                                        }
                                    });
                                    break;
                                } else {
                                    b3();
                                    break;
                                }
                            }
                        }
                        break;
                    case -1098718346:
                        if (str.equals("setting_setting_channel_download_complete")) {
                            t57.o(getContext(), "B_Channel_Id_Download_Completed", z);
                            y57.f(z);
                            break;
                        }
                        break;
                    case -505294604:
                        if (str.equals("setting_setting_channel_push")) {
                            t57.o(getContext(), "Channel_Id_Push", z);
                            y57.j(z);
                            break;
                        }
                        break;
                    case 1705487516:
                        if (str.equals("setting_setting_channel_cleaner")) {
                            t57.o(getContext(), "Channel_Id_Cleaner", z);
                            y57.s(z);
                            break;
                        }
                        break;
                    case 1968139618:
                        if (str.equals("setting_setting_channel_download")) {
                            t57.o(getContext(), "A_Channel_Id_Download_Progress", z);
                            y57.g(z);
                            break;
                        }
                        break;
                }
            }
            return super.r2(preference);
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final String a(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return "";
                    }
                    return "toolsbar";
                }
                return "clean_home_page";
            }
            return "setting";
        }

        public final String b(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return "";
                    }
                    return "toolsbar_setting_button";
                }
                return "clean_home_page";
            }
            return "setting";
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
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
        this.g = PreferenceFragment.p.a(this.h);
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment fragment = this.g;
        if (fragment == null) {
            cr3.w("mPreferenceFragment");
            fragment = null;
        }
        ws2.c(childFragmentManager, R.id.fragment_container, fragment, PreferenceFragment.class.getSimpleName());
    }

    private final Toolbar O2() {
        Toolbar toolbar = M2().c;
        toolbar.setTitle(R.string.notifications);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.jb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationSettingFragment.P2(NotificationSettingFragment.this, view);
            }
        });
        cr3.e(toolbar, "binding.toolbar.apply {\n…().navigateUp()\n    }\n  }");
        return toolbar;
    }

    public static final void P2(NotificationSettingFragment notificationSettingFragment, View view) {
        cr3.f(notificationSettingFragment, "this$0");
        fr2.a(notificationSettingFragment).O();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i2 = arguments.getInt("key_toolbar_setting_start_from");
        } else {
            i2 = 0;
        }
        this.h = i2;
        o58.d("toolsbar_setting_page_exposure", i.a(i2));
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b = M2().b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        y57.r("/setting/notification");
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
