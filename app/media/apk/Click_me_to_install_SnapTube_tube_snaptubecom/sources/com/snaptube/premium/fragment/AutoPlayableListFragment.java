package com.snaptube.premium.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.AutoPlayableListFragment;
import com.snaptube.premium.fragment.PlayableListFragment;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.mk3;
import o.nf1;
import o.qr7;
import o.vu2;
import o.w3;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J#\u0010\u0014\u001a\u00060\u0013R\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/snaptube/premium/fragment/AutoPlayableListFragment;", "Lcom/snaptube/premium/fragment/PlayableListFragment;", "<init>", "()V", "Lo/dd8;", "S5", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "I2", "(Landroid/view/View;)V", "", "isVisibleToUser", "setUserVisibleHint", "(Z)V", "onDestroyView", "Landroid/content/Context;", "context", "", "position", "Lcom/snaptube/premium/fragment/PlayableListFragment$a;", "L5", "(Landroid/content/Context;I)Lcom/snaptube/premium/fragment/PlayableListFragment$a;", "V5", "Lo/mk3;", "A0", "Lo/mk3;", "getMImmerseController", "()Lo/mk3;", "setMImmerseController", "(Lo/mk3;)V", "mImmerseController", "Lo/qr7;", "B0", "Lo/qr7;", "getMSubscription", "()Lo/qr7;", "setMSubscription", "(Lo/qr7;)V", "mSubscription", "Lcom/google/android/material/appbar/AppBarLayout;", "C0", "Lcom/google/android/material/appbar/AppBarLayout;", "T5", "()Lcom/google/android/material/appbar/AppBarLayout;", "setMAppBarLayout", "(Lcom/google/android/material/appbar/AppBarLayout;)V", "mAppBarLayout", "Ljava/lang/Runnable;", "D0", "Ljava/lang/Runnable;", "mAutoPlayRunnable", "E0", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public class AutoPlayableListFragment extends PlayableListFragment {
    public static final a E0 = new a(null);
    public mk3 A0;
    public qr7 B0;
    public AppBarLayout C0;
    public final Runnable D0 = new Runnable() { // from class: o.dy
        @Override // java.lang.Runnable
        public final void run() {
            AutoPlayableListFragment.U5(AutoPlayableListFragment.this);
        }
    };

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements mk3.c {
        public b() {
        }

        @Override // o.mk3.c
        public boolean a(int i) {
            if (!com.snaptube.premium.playback.window.c.B && !AutoPlayableListFragment.this.I5()) {
                return true;
            }
            return false;
        }
    }

    public static final void U5(AutoPlayableListFragment autoPlayableListFragment) {
        cr3.f(autoPlayableListFragment, "this$0");
        autoPlayableListFragment.S5();
    }

    public static final void W5(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        V5();
    }

    @Override // com.snaptube.premium.fragment.PlayableListFragment
    public PlayableListFragment.a L5(Context context, int i) {
        cr3.f(context, "context");
        return new PlayableListFragment.c(this, context, i);
    }

    public final void S5() {
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            mk3.f(mk3Var, 0, 0, 1, null);
        }
    }

    public final AppBarLayout T5() {
        return this.C0;
    }

    public final void V5() {
        AppBarLayout appBarLayout;
        if (!Config.E3()) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            appBarLayout = (AppBarLayout) activity.findViewById(R.id.app_bar_layout);
        } else {
            appBarLayout = null;
        }
        this.C0 = appBarLayout;
        RecyclerView w3 = w3();
        cr3.c(w3);
        this.A0 = new mk3(w3, this.C0, new b());
        rx.c c = RxBus.d().c(1063);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.fragment.AutoPlayableListFragment$makeAutoPlayable$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                AppBarLayout T5 = AutoPlayableListFragment.this.T5();
                if (T5 != null) {
                    T5.setExpanded(false);
                }
            }
        };
        this.B0 = c.r0(new w3() { // from class: o.cy
            @Override // o.w3
            public final void call(Object obj) {
                AutoPlayableListFragment.W5(vu2.this, obj);
            }
        });
    }

    @Override // com.snaptube.premium.fragment.PlayableListFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        mk3 mk3Var = this.A0;
        if (mk3Var != null) {
            mk3Var.k();
        }
        qr7 qr7Var = this.B0;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        super.onDestroyView();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            RecyclerView w3 = w3();
            if (w3 != null) {
                w3.postDelayed(this.D0, 1000L);
                return;
            }
            return;
        }
        RecyclerView w32 = w3();
        if (w32 != null) {
            w32.removeCallbacks(this.D0);
        }
    }
}
