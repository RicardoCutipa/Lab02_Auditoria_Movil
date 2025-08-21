package com.snaptube.premium.fragment.youtube.popup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.c;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.fragment.youtube.popup.YtbSignInPopFragment;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.PopupFragment;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.i14;
import o.k3;
import o.nf1;
import o.tu2;
import o.v45;
import o.ya9;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/snaptube/premium/fragment/youtube/popup/YtbSignInPopFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "<init>", "()V", "Lo/dd8;", "a3", "Y2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Intent;", "q", "Landroid/content/Intent;", "intent", "Lo/ya9;", CampaignEx.JSON_KEY_AD_R, "Lo/i14;", "X2", "()Lo/ya9;", "binding", "s", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nYtbSignInPopFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YtbSignInPopFragment.kt\ncom/snaptube/premium/fragment/youtube/popup/YtbSignInPopFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n*L\n1#1,77:1\n24#2:78\n*S KotlinDebug\n*F\n+ 1 YtbSignInPopFragment.kt\ncom/snaptube/premium/fragment/youtube/popup/YtbSignInPopFragment\n*L\n27#1:78\n*E\n"})
/* loaded from: classes4.dex */
public final class YtbSignInPopFragment extends PopupFragment {
    public static final a s = new a(null);
    public Intent q;
    public final i14 r = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.fragment.youtube.popup.YtbSignInPopFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ya9 invoke() {
            Object invoke = ya9.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (ya9) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.YoutubeSignInViewBinding");
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    private final void Y2() {
        X2().d.setOnClickListener(new View.OnClickListener() { // from class: o.tc9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YtbSignInPopFragment.Z2(YtbSignInPopFragment.this, view);
            }
        });
    }

    public static final void Z2(YtbSignInPopFragment ytbSignInPopFragment, View view) {
        String str;
        cr3.f(ytbSignInPopFragment, "this$0");
        Intent intent = ytbSignInPopFragment.q;
        if (intent != null) {
            NavigationManager.q1(ytbSignInPopFragment.requireActivity(), intent);
            Intent intent2 = ytbSignInPopFragment.q;
            if (intent2 != null) {
                str = intent2.getStringExtra("from");
            } else {
                str = null;
            }
            k3.d(str);
        }
    }

    private final void a3() {
        int i;
        Intent intent;
        ConstraintLayout constraintLayout = X2().e;
        Context y = PhoenixApplication.y();
        cr3.e(y, "getAppContext()");
        if (v45.b(y)) {
            i = R.drawable.shape_corner_8dp_tr_tl_gray00_opacity100;
        } else {
            i = R.drawable.shape_corner_8dp_tr_tl_lib_gray100;
        }
        constraintLayout.setBackgroundResource(i);
        CommonPopupView Q2 = Q2();
        if (Q2 != null) {
            Q2.setIsContentViewNeedBackground(false);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            intent = (Intent) arguments.getParcelable("key_intent");
        } else {
            intent = null;
        }
        this.q = intent;
    }

    public final ya9 X2() {
        return (ya9) this.r.getValue();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b = X2().b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        a3();
        Y2();
    }
}
