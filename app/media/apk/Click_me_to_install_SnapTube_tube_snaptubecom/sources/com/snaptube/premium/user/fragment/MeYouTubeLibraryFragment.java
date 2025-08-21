package com.snaptube.premium.user.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.base.BaseFragment;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.YouTubeLoginActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.fragment.youtube.YouTubeLoginFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment;
import com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel;
import com.snaptube.premium.youtube.PlaylistVideoFragment;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.wandoujia.base.view.c;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.fr2;
import o.hi6;
import o.i14;
import o.ih3;
import o.io7;
import o.k24;
import o.k93;
import o.mt8;
import o.mv2;
import o.nf3;
import o.nn1;
import o.nt8;
import o.p79;
import o.po0;
import o.pr2;
import o.q48;
import o.rd5;
import o.tu2;
import o.u56;
import o.uv2;
import o.ve6;
import o.vu2;
import o.xe5;
import o.y57;
import o.z35;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J#\u0010\u000f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J+\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\u0005J!\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00162\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010F\u001a\n C*\u0004\u0018\u00010B0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u00106\u001a\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010<¨\u0006N"}, d2 = {"Lcom/snaptube/premium/user/fragment/MeYouTubeLibraryFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/xe5;", "Lo/k93;", "<init>", "()V", "Lo/dd8;", "e3", "Landroidx/appcompat/widget/Toolbar;", "f3", "()Landroidx/appcompat/widget/Toolbar;", "h3", "", "avatar", "username", "A3", "(Ljava/lang/String;Ljava/lang/String;)V", "C3", "q3", "r3", "x3", "s3", "", "checked", "o3", "(Z)V", "activeRestrictedMode", "a3", "y3", "b3", "v3", "w3", "p3", "B3", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "login", "Landroid/content/Intent;", "actionAfterLogin", "M", "(ZLandroid/content/Intent;)V", "Lo/pr2;", f.c, "Lo/i14;", "c3", "()Lo/pr2;", "binding", "Landroid/app/Dialog;", "g", "Landroid/app/Dialog;", "loadingDialog", "Landroid/content/DialogInterface$OnDismissListener;", h.a, "Landroid/content/DialogInterface$OnDismissListener;", "restrictedModeDismissListener", "Lo/ih3;", "kotlin.jvm.PlatformType", "i", "Lo/ih3;", "userManager", "Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "j", "d3", "()Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "viewModel", CampaignEx.JSON_KEY_AD_K, "loginDialog", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMeYouTubeLibraryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeYouTubeLibraryFragment.kt\ncom/snaptube/premium/user/fragment/MeYouTubeLibraryFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,311:1\n24#2:312\n56#3,10:313\n*S KotlinDebug\n*F\n+ 1 MeYouTubeLibraryFragment.kt\ncom/snaptube/premium/user/fragment/MeYouTubeLibraryFragment\n*L\n62#1:312\n68#1:313,10\n*E\n"})
/* loaded from: classes4.dex */
public final class MeYouTubeLibraryFragment extends BaseFragment implements xe5, k93 {
    public Dialog g;
    public final i14 j;
    public Dialog k;
    public final i14 f = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final pr2 invoke() {
            Object invoke = pr2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (pr2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentMeYoutubeLibraryBinding");
        }
    });
    public final DialogInterface.OnDismissListener h = new DialogInterface.OnDismissListener() { // from class: o.fk4
        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            MeYouTubeLibraryFragment.z3(MeYouTubeLibraryFragment.this, dialogInterface);
        }
    };
    public final ih3 i = PhoenixApplication.B().b().r();

    /* loaded from: classes4.dex */
    public static final class a implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public a(vu2 vu2Var) {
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

    public MeYouTubeLibraryFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.j = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(YtbUserAccountViewModel.class), new tu2() { // from class: com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$special$$inlined$viewModels$default$3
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

    private final YtbUserAccountViewModel d3() {
        return (YtbUserAccountViewModel) this.j.getValue();
    }

    private final void e3() {
        d3().T().i(getViewLifecycleOwner(), new a(new vu2() { // from class: com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$initObserver$1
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
                    MeYouTubeLibraryFragment.this.C3();
                }
            }
        }));
        if (YtbLoginStatusHelper.l()) {
            B3();
        }
    }

    private final Toolbar f3() {
        Toolbar toolbar = c3().u;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.gk4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeYouTubeLibraryFragment.g3(MeYouTubeLibraryFragment.this, view);
            }
        });
        cr3.e(toolbar, "binding.toolbar.apply {\n…\n      onBack()\n    }\n  }");
        return toolbar;
    }

    public static final void g3(MeYouTubeLibraryFragment meYouTubeLibraryFragment, View view) {
        cr3.f(meYouTubeLibraryFragment, "this$0");
        meYouTubeLibraryFragment.p3();
    }

    private final void h3() {
        c3().g.setOnClickListener(new View.OnClickListener() { // from class: o.zj4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeYouTubeLibraryFragment.i3(MeYouTubeLibraryFragment.this, view);
            }
        });
        c3().h.setOnClickListener(new View.OnClickListener() { // from class: o.ak4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeYouTubeLibraryFragment.j3(MeYouTubeLibraryFragment.this, view);
            }
        });
        c3().k.setOnClickListener(new View.OnClickListener() { // from class: o.bk4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeYouTubeLibraryFragment.k3(MeYouTubeLibraryFragment.this, view);
            }
        });
        c3().s.setOnClickListener(new View.OnClickListener() { // from class: o.ck4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeYouTubeLibraryFragment.l3(MeYouTubeLibraryFragment.this, view);
            }
        });
        c3().i.setOnClickListener(new View.OnClickListener() { // from class: o.dk4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeYouTubeLibraryFragment.m3(MeYouTubeLibraryFragment.this, view);
            }
        });
        c3().j.setOnClickListener(new View.OnClickListener() { // from class: o.ek4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MeYouTubeLibraryFragment.n3(MeYouTubeLibraryFragment.this, view);
            }
        });
    }

    public static final void i3(MeYouTubeLibraryFragment meYouTubeLibraryFragment, View view) {
        cr3.f(meYouTubeLibraryFragment, "this$0");
        meYouTubeLibraryFragment.q3();
    }

    public static final void j3(MeYouTubeLibraryFragment meYouTubeLibraryFragment, View view) {
        cr3.f(meYouTubeLibraryFragment, "this$0");
        meYouTubeLibraryFragment.r3();
    }

    public static final void k3(MeYouTubeLibraryFragment meYouTubeLibraryFragment, View view) {
        cr3.f(meYouTubeLibraryFragment, "this$0");
        meYouTubeLibraryFragment.x3();
    }

    public static final void l3(MeYouTubeLibraryFragment meYouTubeLibraryFragment, View view) {
        cr3.f(meYouTubeLibraryFragment, "this$0");
        meYouTubeLibraryFragment.s3();
    }

    public static final void m3(MeYouTubeLibraryFragment meYouTubeLibraryFragment, View view) {
        cr3.f(meYouTubeLibraryFragment, "this$0");
        meYouTubeLibraryFragment.v3();
    }

    public static final void n3(MeYouTubeLibraryFragment meYouTubeLibraryFragment, View view) {
        cr3.f(meYouTubeLibraryFragment, "this$0");
        meYouTubeLibraryFragment.w3();
    }

    public static final void t3(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void u3(MeYouTubeLibraryFragment meYouTubeLibraryFragment, DialogInterface dialogInterface, int i) {
        cr3.f(meYouTubeLibraryFragment, "this$0");
        meYouTubeLibraryFragment.a3(!meYouTubeLibraryFragment.c3().t.isChecked());
        dialogInterface.dismiss();
    }

    public static final void z3(MeYouTubeLibraryFragment meYouTubeLibraryFragment, DialogInterface dialogInterface) {
        cr3.f(meYouTubeLibraryFragment, "this$0");
        meYouTubeLibraryFragment.y3();
    }

    public final void A3(String str, String str2) {
        if (str != null) {
            ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.v(requireContext()).y(str).e0(R.drawable.svg_icon_default_avatar)).m(R.drawable.svg_icon_default_avatar)).r0(new po0())).H0(c3().l);
        }
        if (str2 != null) {
            c3().w.setText(str2);
        }
    }

    public final void B3() {
        Dialog dialog = this.k;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        DialogHelper.Companion companion = DialogHelper.a;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        this.k = DialogHelper.Companion.s(companion, requireContext, null, R.string.not_now, false, null, new tu2() { // from class: com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment$showYtbLoginExpired$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m198invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m198invoke() {
                MeYouTubeLibraryFragment.this.p3();
            }
        }, true, "youtube_account", 16, null);
    }

    public final void C3() {
        if (this.i.d() && this.i.f() != null) {
            A3(this.i.f().d(), this.i.f().f());
        } else {
            d3().N();
        }
    }

    @Override // o.xe5
    public void M(boolean z, Intent intent) {
        if (!this.i.d()) {
            p3();
        } else {
            C3();
        }
    }

    public final void a3(boolean z) {
        o3(z);
        if (this.g == null) {
            this.g = u56.a(getActivity(), R.layout.dialog_loading_view, this.h);
        } else {
            u56.d(getActivity(), this.g, this.h);
        }
        zd0.d(k24.a(this), nn1.b(), null, new MeYouTubeLibraryFragment$applyYoutubeRestrictedMode$1(z, this, null), 2, null);
    }

    public final void b3() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent(activity, ExploreActivity.class);
            intent.setPackage(PhoenixApplication.y().getPackageName());
            intent.setAction("snaptube.intent.action.ACTION_RESTART_ACTIVITY");
            intent.setFlags(335544320);
            startActivity(intent);
        }
    }

    public final pr2 c3() {
        return (pr2) this.f.getValue();
    }

    public final void o3(boolean z) {
        String str;
        nf3 eventName = ReportPropertyBuilder.e().setEventName("Click");
        if (z) {
            str = "restricted_mode_on";
        } else {
            str = "restricted_mode_off";
        }
        eventName.setAction(str).reportEvent();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b = c3().b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        y57.r("/setting/account");
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        io7.f(view, true, false, false, 2, null);
        f3();
        h3();
        e3();
        C3();
        y3();
    }

    public final void p3() {
        fr2.a(this).O();
    }

    public final void q3() {
        String string = getResources().getString(R.string.youtube_menu_history);
        cr3.e(string, "resources.getString(com.…ing.youtube_menu_history)");
        Intent a2 = p79.a(string);
        STNavigator sTNavigator = STNavigator.a;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        sTNavigator.a(requireContext, "/setting_youtube_history", PlaylistVideoFragment.o6(a2), LaunchFlag.SINGLE_TOP);
        ReportPropertyBuilder.e().setEventName("Click").setAction("click_youtube_library_history").reportEvent();
    }

    public final void r3() {
        String string = getResources().getString(R.string.youtube_menu_playlist);
        cr3.e(string, "resources.getString(com.…ng.youtube_menu_playlist)");
        Intent c = p79.c(string);
        STNavigator sTNavigator = STNavigator.a;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        sTNavigator.a(requireContext, "/setting_youtube_history", PlaylistVideoFragment.o6(c), LaunchFlag.SINGLE_TOP);
        ReportPropertyBuilder.e().setEventName("Click").setAction("click_youtube_library_playlists").reportEvent();
    }

    public final void s3() {
        c.e f = new c.e(getContext()).m(R.string.account_youtube_restricted_mode_restart_tip).f(R.string.settings_restricted_mode_desc);
        String string = getString(R.string.cancel);
        cr3.e(string, "getString(com.wandoujia.base.R.string.cancel)");
        Locale locale = Locale.getDefault();
        cr3.e(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        cr3.e(upperCase, "toUpperCase(...)");
        c.e i = f.i(upperCase, new DialogInterface.OnClickListener() { // from class: o.hk4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                MeYouTubeLibraryFragment.t3(dialogInterface, i2);
            }
        });
        String string2 = getString(R.string.ok);
        cr3.e(string2, "getString(com.wandoujia.base.R.string.ok)");
        Locale locale2 = Locale.getDefault();
        cr3.e(locale2, "getDefault()");
        String upperCase2 = string2.toUpperCase(locale2);
        cr3.e(upperCase2, "toUpperCase(...)");
        i.l(upperCase2, new DialogInterface.OnClickListener() { // from class: o.ik4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                MeYouTubeLibraryFragment.u3(MeYouTubeLibraryFragment.this, dialogInterface, i2);
            }
        }).c(false).e(true).p();
    }

    public final void v3() {
        Intent intent = new Intent(getContext(), YouTubeLoginActivity.class);
        intent.putExtra("phoenix.intent.extra.ACTION", 1);
        intent.putExtra("from", "switch_account");
        startActivity(intent);
        ReportPropertyBuilder.e().setEventName("YouTubeAccount").setAction("click_switch_account_button").setProperty("position_source", "youtube_me_profile").reportEvent();
    }

    public final void w3() {
        ReportPropertyBuilder.e().setEventName("YouTubeAccount").setAction("click_sign_out_button").setProperty("position_source", "youtube_me_profile").reportEvent();
        if (!z35.B(getContext())) {
            q48.l(getContext(), R.string.no_network_tips2);
            return;
        }
        YouTubeLoginFragment youTubeLoginFragment = new YouTubeLoginFragment();
        Bundle arguments = getArguments();
        int i = 2;
        if (arguments != null) {
            i = arguments.getInt("phoenix.intent.extra.ACTION", 2);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("phoenix.intent.extra.ACTION", i);
        youTubeLoginFragment.setArguments(bundle);
        getChildFragmentManager().beginTransaction().add(youTubeLoginFragment, (String) null).commitAllowingStateLoss();
    }

    public final void x3() {
        String string = getResources().getString(R.string.youtube_menu_watch_later);
        cr3.e(string, "resources.getString(com.…youtube_menu_watch_later)");
        Intent d = p79.d(string);
        cr3.e(d, "buildWatchLaterIntent(title)");
        STNavigator sTNavigator = STNavigator.a;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        sTNavigator.a(requireContext, "/setting_youtube_history", PlaylistVideoFragment.o6(d), LaunchFlag.SINGLE_TOP);
        ReportPropertyBuilder.e().setEventName("Click").setAction("click_youtube_library_watch_later").reportEvent();
    }

    public final void y3() {
        c3().t.setChecked(PhoenixApplication.B().b().s().getSafeMode());
    }
}
