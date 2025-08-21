package com.snaptube.premium.fragment.youtube.popup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.c;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.fragment.youtube.popup.YtLoginPopFragment;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.PopupFragment;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.i14;
import o.io7;
import o.k3;
import o.nf1;
import o.tu2;
import o.u06;
import o.v45;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/snaptube/premium/fragment/youtube/popup/YtLoginPopFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "<init>", "()V", "Lo/dd8;", "a3", "Y2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Intent;", "q", "Landroid/content/Intent;", "intent", "Lo/u06;", CampaignEx.JSON_KEY_AD_R, "Lo/i14;", "X2", "()Lo/u06;", "binding", "s", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nYtLoginPopFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YtLoginPopFragment.kt\ncom/snaptube/premium/fragment/youtube/popup/YtLoginPopFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n*L\n1#1,128:1\n24#2:129\n*S KotlinDebug\n*F\n+ 1 YtLoginPopFragment.kt\ncom/snaptube/premium/fragment/youtube/popup/YtLoginPopFragment\n*L\n34#1:129\n*E\n"})
/* loaded from: classes4.dex */
public final class YtLoginPopFragment extends PopupFragment {
    public static final a s = new a(null);
    public Intent q;
    public final i14 r = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.fragment.youtube.popup.YtLoginPopFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final u06 invoke() {
            Object invoke = u06.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (u06) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.PopupYoutubeLoginBinding");
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentManager fragmentManager, Intent intent) {
            cr3.f(fragmentManager, "fragmentManager");
            cr3.f(intent, "intent");
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_intent", intent);
            YtLoginPopFragment ytLoginPopFragment = new YtLoginPopFragment();
            ytLoginPopFragment.setArguments(bundle);
            ytLoginPopFragment.show(fragmentManager, "YoutubeLoginPopFragment");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    private final void Y2() {
        X2().n.setOnClickListener(new View.OnClickListener() { // from class: o.ub9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YtLoginPopFragment.Z2(YtLoginPopFragment.this, view);
            }
        });
    }

    public static final void Z2(YtLoginPopFragment ytLoginPopFragment, View view) {
        String str;
        cr3.f(ytLoginPopFragment, "this$0");
        Intent intent = ytLoginPopFragment.q;
        if (intent != null) {
            NavigationManager.q1(ytLoginPopFragment.requireActivity(), intent);
            Intent intent2 = ytLoginPopFragment.q;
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
        ConstraintLayout constraintLayout = X2().c;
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
        ConstraintLayout constraintLayout2 = X2().c;
        cr3.e(constraintLayout2, "binding.contentLayout");
        io7.f(constraintLayout2, false, true, false, 5, null);
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null) {
            intent = (Intent) arguments.getParcelable("key_intent");
        } else {
            intent = null;
        }
        this.q = intent;
        if (intent != null) {
            str = intent.getStringExtra("from");
        }
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -970805194) {
                if (hashCode != -48958944) {
                    if (hashCode == 1191039772 && str.equals("watch_later")) {
                        X2().b.setText(R.string.account_youtube_watch_later_description);
                        X2().q.setText(R.string.account_youtube_history);
                        X2().h.setImageResource(R.drawable.ic_history);
                        X2().r.setText(R.string.account_youtube_library_description);
                        X2().i.setImageResource(R.drawable.ic_youtube);
                        X2().s.setText(R.string.youtube_sign_in_hint_desc_4);
                        X2().j.setImageResource(R.drawable.ic_followed);
                        return;
                    }
                } else if (str.equals("video_detail_subscribe")) {
                    X2().b.setText(R.string.account_youtube_subscribe_description);
                    X2().q.setText(R.string.youtube_sign_in_hint_desc_4);
                    X2().h.setImageResource(R.drawable.ic_followed);
                    X2().r.setText(R.string.account_youtube_library_description);
                    X2().i.setImageResource(R.drawable.ic_youtube);
                    X2().s.setText(R.string.account_youtube_history);
                    X2().j.setImageResource(R.drawable.ic_history);
                    return;
                }
            } else if (str.equals("from_watch_detail")) {
                X2().b.setText(R.string.account_youtube_like_description);
                X2().q.setText(R.string.account_youtube_library_description);
                X2().h.setImageResource(R.drawable.ic_youtube);
                X2().r.setText(R.string.account_youtube_history);
                X2().i.setImageResource(R.drawable.ic_history);
                X2().s.setText(R.string.youtube_sign_in_hint_desc_4);
                X2().j.setImageResource(R.drawable.ic_followed);
                return;
            }
        }
        X2().b.setText(R.string.youtube_sign_in_with_description);
        X2().q.setText(R.string.account_youtube_library_description);
        X2().h.setImageResource(R.drawable.ic_youtube);
        X2().r.setText(R.string.account_youtube_history);
        X2().i.setImageResource(R.drawable.ic_history);
        X2().s.setText(R.string.youtube_sign_in_hint_desc_4);
        X2().j.setImageResource(R.drawable.ic_followed);
    }

    public static final void b3(FragmentManager fragmentManager, Intent intent) {
        s.a(fragmentManager, intent);
    }

    public final u06 X2() {
        return (u06) this.r.getValue();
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
