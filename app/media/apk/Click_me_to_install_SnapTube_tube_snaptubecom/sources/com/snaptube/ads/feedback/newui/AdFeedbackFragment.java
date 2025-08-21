package com.snaptube.ads.feedback.newui;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.feedback.AdFeedbackDataManager;
import com.snaptube.ads.feedback.data.FeedbackData;
import com.snaptube.ads.feedback.newui.AdFeedbackFragment;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.base.popup.CommonPopupView;
import com.snaptube.base.popup.PopupFragment;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.player_guide.c;
import com.snaptube.premium.base.ui.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.f9;
import o.fb1;
import o.h9;
import o.i14;
import o.j24;
import o.m8;
import o.nf1;
import o.pn2;
import o.rb;
import o.th7;
import o.tu2;
import o.vv7;
import o.wq7;
import o.ws2;
import o.x6;
import o.xz2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 <2\u00020\u0001:\u0002=>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0017\u0010\u0003J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010\u0003R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108¨\u0006?"}, d2 = {"Lcom/snaptube/ads/feedback/newui/AdFeedbackFragment;", "Lcom/snaptube/base/popup/PopupFragment;", "<init>", "()V", "", "M2", "()Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onPause", "onDestroy", "i3", "e3", "", "c3", "()Ljava/lang/String;", "k3", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adData", "m3", "(Lnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "n3", "Lo/f9;", "q", "Lo/i14;", "a3", "()Lo/f9;", "binding", "Lo/th7;", CampaignEx.JSON_KEY_AD_R, "d3", "()Lo/th7;", "softInputUtil", "", "s", "b3", "()[I", "groupStartIndexArray", "t", "Z", "removeAd", "u", "isSoftInputShow", "", "v", "I", "navigationBarHeight", "w", "adFeedbackSubmitMarginBottom", SnapAdConstants.KEY_X, "a", "b", "ads_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAdFeedbackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdFeedbackFragment.kt\ncom/snaptube/ads/feedback/newui/AdFeedbackFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n+ 6 FragmentActivity.kt\ncom/snaptube/ktx/activity/FragmentActivityKt\n*L\n1#1,237:1\n24#2:238\n65#3,16:239\n93#3,3:255\n1#4:258\n368#5:259\n27#6:260\n15#6:261\n28#6,12:262\n*S KotlinDebug\n*F\n+ 1 AdFeedbackFragment.kt\ncom/snaptube/ads/feedback/newui/AdFeedbackFragment\n*L\n40#1:238\n110#1:239,16\n110#1:255,3\n149#1:259\n176#1:260\n176#1:261\n176#1:262,12\n*E\n"})
/* loaded from: classes3.dex */
public final class AdFeedbackFragment extends PopupFragment {
    public static final a x = new a(null);
    public final i14 q = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.ads.feedback.newui.AdFeedbackFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final f9 invoke() {
            Object invoke = f9.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (f9) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.ads.databinding.AdFeedbackFragmentLayoutBinding");
        }
    });
    public final i14 r = kotlin.b.b(new tu2() { // from class: com.snaptube.ads.feedback.newui.AdFeedbackFragment$softInputUtil$2
        @Override // o.tu2
        @NotNull
        public final th7 invoke() {
            return new th7();
        }
    });
    public final i14 s = kotlin.b.b(new tu2() { // from class: com.snaptube.ads.feedback.newui.AdFeedbackFragment$groupStartIndexArray$2
        @Override // o.tu2
        @NotNull
        public final int[] invoke() {
            return new int[]{2, 4};
        }
    });
    public boolean t;
    public boolean u;
    public int v;
    public int w;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ boolean d(a aVar, Context context, Bundle bundle, tu2 tu2Var, int i, Object obj) {
            if ((i & 4) != 0) {
                tu2Var = null;
            }
            return aVar.c(context, bundle, tu2Var);
        }

        public static final void e(tu2 tu2Var) {
            if (tu2Var != null) {
                tu2Var.invoke();
            }
        }

        public final FragmentActivity b(Context context) {
            FragmentActivity fragmentActivity;
            Activity i = vv7.i(context);
            FragmentActivity fragmentActivity2 = null;
            if (i instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) i;
            } else {
                fragmentActivity = null;
            }
            if (fragmentActivity == null) {
                Activity c = x6.c();
                if (c instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) c;
                }
                return fragmentActivity2;
            }
            return fragmentActivity;
        }

        public final boolean c(Context context, Bundle bundle, final tu2 tu2Var) {
            cr3.f(context, "context");
            FragmentActivity b = b(context);
            if (b == null) {
                return false;
            }
            FragmentManager supportFragmentManager = b.getSupportFragmentManager();
            cr3.e(supportFragmentManager, "activity.supportFragmentManager");
            if (supportFragmentManager.isDestroyed()) {
                return false;
            }
            if (ws2.b(supportFragmentManager, "AdFeedbackFragment")) {
                return true;
            }
            AdFeedbackFragment adFeedbackFragment = new AdFeedbackFragment();
            if (bundle != null) {
                adFeedbackFragment.setArguments(new Bundle(bundle));
            }
            adFeedbackFragment.Q2(new CommonPopupView.g() { // from class: o.e9
                @Override // com.snaptube.base.popup.CommonPopupView.g
                public final void Z() {
                    AdFeedbackFragment.a.e(tu2.this);
                }
            });
            adFeedbackFragment.show(supportFragmentManager.beginTransaction(), "AdFeedbackFragment");
            return true;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void o0(AdFeedbackFragment adFeedbackFragment);
    }

    /* loaded from: classes3.dex */
    public static final class c implements TextWatcher {
        public c() {
            AdFeedbackFragment.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AdFeedbackFragment.this.n3();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final boolean f3(AdFeedbackFragment adFeedbackFragment, View view, MotionEvent motionEvent) {
        cr3.f(adFeedbackFragment, "this$0");
        if (view.getId() == adFeedbackFragment.a3().b.getId()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            if (motionEvent.getAction() == 1) {
                view.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return false;
    }

    public static final void g3(AdFeedbackFragment adFeedbackFragment, boolean z, int i, int i2) {
        int i3;
        cr3.f(adFeedbackFragment, "this$0");
        ProductionEnv.d("AdFeedbackFragment", "height: " + i + ", show: " + z + " offset: " + i2);
        adFeedbackFragment.u = z;
        CommonPopupView O2 = adFeedbackFragment.O2();
        if (O2 != null) {
            int scrollX = adFeedbackFragment.O2().getScrollX();
            if (z) {
                i3 = i2 + pn2.a(24.0f);
            } else {
                i3 = 0;
            }
            O2.scrollTo(scrollX, i3);
        }
    }

    public static final boolean h3(AdFeedbackFragment adFeedbackFragment) {
        cr3.f(adFeedbackFragment, "this$0");
        if (adFeedbackFragment.u) {
            th7.e(adFeedbackFragment.a3().b);
            return true;
        }
        return false;
    }

    public static final void j3(rb rbVar, AdFeedbackFragment adFeedbackFragment, View view, m8 m8Var, int i) {
        cr3.f(rbVar, "$this_apply");
        cr3.f(adFeedbackFragment, "this$0");
        if (rbVar.getData() != null && rbVar.getData().size() > i) {
            FeedbackData feedbackData = (FeedbackData) rbVar.getData().get(i);
            feedbackData.setSelected(!feedbackData.isSelected());
            if (feedbackData.isSelected()) {
                int size = rbVar.getData().size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (i2 != i && ((FeedbackData) rbVar.getData().get(i2)).isSelected()) {
                            ((FeedbackData) rbVar.getData().get(i2)).setSelected(false);
                            m8Var.notifyItemChanged(i2);
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                }
            }
            m8Var.notifyItemChanged(i);
            adFeedbackFragment.n3();
            th7.e(adFeedbackFragment.a3().b);
        }
    }

    public static final void l3(AdFeedbackFragment adFeedbackFragment, View view) {
        cr3.f(adFeedbackFragment, "this$0");
        PubnativeAdModel o2 = AdFeedbackDataManager.p().o();
        if (o2 != null) {
            AdFeedbackDataManager.p().E(o2, adFeedbackFragment.c3());
            adFeedbackFragment.t = true;
            adFeedbackFragment.dismiss();
        }
    }

    @Override // com.snaptube.base.popup.PopupFragment
    public boolean M2() {
        return false;
    }

    public final f9 a3() {
        return (f9) this.q.getValue();
    }

    public final int[] b3() {
        return (int[]) this.s.getValue();
    }

    public final String c3() {
        Editable text = a3().b.getText();
        if (text == null) {
            return null;
        }
        if (text.length() <= 0) {
            text = null;
        }
        if (text == null) {
            return null;
        }
        return text.toString();
    }

    public final th7 d3() {
        return (th7) this.r.getValue();
    }

    public final void e3() {
        EditText editText = a3().b;
        cr3.e(editText, "initDetailInfo$lambda$7");
        editText.addTextChangedListener(new c());
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: o.z8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean f3;
                f3 = AdFeedbackFragment.f3(AdFeedbackFragment.this, view, motionEvent);
                return f3;
            }
        });
        editText.clearFocus();
        d3().b(getActivity(), a3().b, new th7.a() { // from class: o.a9
            @Override // o.th7.a
            public final void a(boolean z, int i, int i2) {
                AdFeedbackFragment.g3(AdFeedbackFragment.this, z, i, i2);
            }
        });
        R2(new CommonPopupView.j() { // from class: o.b9
            @Override // com.snaptube.base.popup.CommonPopupView.j
            public final boolean a() {
                boolean h3;
                h3 = AdFeedbackFragment.h3(AdFeedbackFragment.this);
                return h3;
            }
        });
    }

    public final void i3() {
        RecyclerView recyclerView = a3().e;
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        final rb rbVar = new rb();
        rbVar.setNewData(AdFeedbackDataManager.p().q());
        rbVar.i(new m8.a() { // from class: o.d9
            @Override // o.m8.a
            public final void a(View view, m8 m8Var, int i) {
                AdFeedbackFragment.j3(rb.this, this, view, m8Var, i);
            }
        });
        Drawable drawable = ContextCompat.getDrawable(recyclerView.getContext(), R$drawable.feedback_group_divider);
        if (drawable != null) {
            int[] b3 = b3();
            cr3.e(drawable, "it");
            recyclerView.addItemDecoration(new xz2(b3, drawable));
        }
        recyclerView.setAdapter(rbVar);
    }

    public final void k3() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        if (this.v == 0) {
            this.v = th7.d(getContext());
        }
        if (this.w == 0) {
            Button button = a3().c;
            cr3.e(button, "binding.adFeedbackSubmit");
            ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                i = marginLayoutParams.bottomMargin;
            } else {
                i = 0;
            }
            this.w = i;
        }
        Button button2 = a3().c;
        cr3.e(button2, "binding.adFeedbackSubmit");
        ViewKt.j(button2, this.v + this.w);
        a3().c.setOnClickListener(new View.OnClickListener() { // from class: o.c9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdFeedbackFragment.l3(AdFeedbackFragment.this, view);
            }
        });
    }

    public final void m3(PubnativeAdModel pubnativeAdModel) {
        RxBus.d().i(new RxBus.d(1052, pubnativeAdModel.getAdPos(), pubnativeAdModel));
    }

    public final void n3() {
        Button button = a3().c;
        Editable text = a3().b.getText();
        cr3.e(text, "binding.adFeedbackDetailInfoEd.text");
        boolean z = true;
        if (!(!wq7.A(text)) && !AdFeedbackDataManager.p().s()) {
            z = false;
        }
        button.setEnabled(z);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b2 = a3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        final PubnativeAdModel o2;
        d3().c(getActivity());
        super.onDestroy();
        if (this.t && (o2 = AdFeedbackDataManager.p().o()) != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && !AdFeedbackActivity.c.a(activity)) {
                final FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    cr3.e(activity2, "activity");
                    if (activity2.isFinishing() || activity2.getLifecycle().b() == Lifecycle.State.DESTROYED) {
                        m3(o2);
                        return;
                    } else {
                        activity2.getLifecycle().a(new g() { // from class: com.snaptube.ads.feedback.newui.AdFeedbackFragment$onDestroy$lambda$15$lambda$14$$inlined$doOnDestroyed$1
                            @Override // androidx.lifecycle.g
                            public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                                cr3.f(j24Var, "source");
                                cr3.f(event, NotificationCompat.CATEGORY_EVENT);
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    AdFeedbackFragment adFeedbackFragment = this;
                                    cr3.e(o2, "adData");
                                    adFeedbackFragment.m3(o2);
                                    j24Var.getLifecycle().d(this);
                                }
                            }
                        });
                        return;
                    }
                }
                return;
            }
            m3(o2);
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        th7.e(a3().b);
        super.onPause();
    }

    @Override // com.snaptube.base.popup.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        ((b) fb1.a(requireContext().getApplicationContext())).o0(this);
        PubnativeAdModel o2 = AdFeedbackDataManager.p().o();
        if (o2 != null) {
            h9.f(o2);
        }
        CommonPopupView O2 = O2();
        if (O2 != null) {
            O2.setIsContentViewNeedBackground(false);
        }
        AdFeedbackDataManager.p().B();
        i3();
        e3();
        k3();
    }
}
