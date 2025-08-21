package com.snaptube.premium.home;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.d;
import androidx.lifecycle.k;
import androidx.lifecycle.n;
import androidx.navigation.NavBackStackEntry;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.base.BaseFragment;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.ktx.FlowKt;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.home.SearchHomeFragment;
import com.snaptube.premium.home.a;
import com.snaptube.premium.home.decoration.ResourceUrl;
import com.snaptube.premium.home.social.SocialPasteDownloadFragment;
import com.snaptube.premium.home.viewmodel.SearchHomeViewModel;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.manager.SearchHistoryManager;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.search.HomeSearchTextViewSwitcher;
import com.snaptube.premium.search.HomeSearchView;
import com.snaptube.premium.search.SearchConst$SearchFrom;
import com.snaptube.premium.search.SearchConst$SearchType;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import o.bo6;
import o.cr3;
import o.cz4;
import o.d88;
import o.dd8;
import o.e53;
import o.fb1;
import o.fh7;
import o.fr2;
import o.fz8;
import o.gh7;
import o.hi6;
import o.hk3;
import o.i14;
import o.j24;
import o.k24;
import o.kd8;
import o.ln;
import o.ls2;
import o.mo2;
import o.mr4;
import o.mt8;
import o.mv2;
import o.nf1;
import o.nn1;
import o.nt8;
import o.pc4;
import o.q18;
import o.rd5;
import o.sd4;
import o.sq8;
import o.ts7;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vu2;
import o.wc3;
import o.xg7;
import o.y91;
import o.yc4;
import o.yw1;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 e2\u00020\u00012\u00020\u0002:\u0002fgB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0005*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u0013\u0010#\u001a\u00020\u0005*\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u0005*\u00020\"H\u0002¢\u0006\u0004\b%\u0010$J\u0019\u0010(\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J+\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b/\u00100J!\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u00020.2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u0004J\u0019\u00107\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b7\u0010)R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010R\u001a\u0004\u0018\u00010N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010:\u001a\u0004\bP\u0010QR\u001a\u0010W\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\"\u0010_\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010:\u001a\u0004\bb\u0010c¨\u0006h"}, d2 = {"Lcom/snaptube/premium/home/SearchHomeFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/mr4;", "<init>", "()V", "Lo/dd8;", "D3", "Lcom/snaptube/premium/home/decoration/ResourceUrl;", "resourceUrl", "v3", "(Lcom/snaptube/premium/home/decoration/ResourceUrl;)V", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "o3", "(Ljava/lang/String;)Z", "u3", "n3", "Lo/j24;", "lifecycleOwner", "r3", "(Lo/j24;)V", "Lo/gh7;", "socialListItem", "E3", "(Lo/gh7;)V", "Lcom/snaptube/premium/search/HomeSearchView;", "j3", "(Lcom/snaptube/premium/search/HomeSearchView;)V", "toResult", "p3", "(Z)V", "s3", "t3", "Landroid/widget/TextSwitcher;", "F3", "(Landroid/widget/TextSwitcher;)V", "G3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "args", "Z1", "Lo/ls2;", f.c, "Lo/i14;", "e3", "()Lo/ls2;", "binding", "Lo/e53;", "g", "Lo/e53;", "searchBarBinding", "Lcom/snaptube/premium/home/viewmodel/SearchHomeViewModel;", h.a, "i3", "()Lcom/snaptube/premium/home/viewmodel/SearchHomeViewModel;", "viewModel", "i", "Z", "firstCreateView", "Lo/kd8;", "j", "Lo/kd8;", "clip", "Landroidx/recyclerview/widget/RecyclerView;", CampaignEx.JSON_KEY_AD_K, "g3", "()Landroidx/recyclerview/widget/RecyclerView;", "rvSocial", "l", "Ljava/lang/String;", "getFRAGMENTS_TAG", "()Ljava/lang/String;", "FRAGMENTS_TAG", "Lo/wc3;", "m", "Lo/wc3;", "f3", "()Lo/wc3;", "setMixedListDelegate", "(Lo/wc3;)V", "mixedListDelegate", "Ljava/lang/Runnable;", "n", "h3", "()Ljava/lang/Runnable;", "viewCreatedRunnable", o.a, "a", "b", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSearchHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchHomeFragment.kt\ncom/snaptube/premium/home/SearchHomeFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Any.kt\ncom/snaptube/ktx/AnyKt\n+ 8 Utils.kt\ncom/snaptube/ktx/UtilsKt\n*L\n1#1,489:1\n24#2:490\n56#3,10:491\n262#4,2:501\n262#4,2:503\n262#4,2:505\n262#4,2:507\n262#4,2:509\n262#4,2:511\n262#4,2:523\n262#4,2:525\n262#4,2:527\n262#4,2:529\n262#4,2:531\n262#4,2:533\n1855#5,2:513\n1#6:515\n8#7:516\n8#7:517\n8#7:518\n8#7:519\n8#7:520\n7#8,2:521\n10#8:535\n*S KotlinDebug\n*F\n+ 1 SearchHomeFragment.kt\ncom/snaptube/premium/home/SearchHomeFragment\n*L\n95#1:490\n97#1:491,10\n126#1:501,2\n127#1:503,2\n128#1:505,2\n131#1:507,2\n132#1:509,2\n133#1:511,2\n167#1:523,2\n174#1:525,2\n179#1:527,2\n194#1:529,2\n197#1:531,2\n198#1:533,2\n440#1:513,2\n470#1:516\n471#1:517\n475#1:518\n476#1:519\n203#1:520\n165#1:521,2\n165#1:535\n*E\n"})
/* loaded from: classes4.dex */
public final class SearchHomeFragment extends BaseFragment implements mr4 {

    /* renamed from: o  reason: collision with root package name */
    public static final a f440o = new a(null);
    public final i14 f = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ls2 invoke() {
            Object invoke = ls2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (ls2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentSearchHomeBinding");
        }
    });
    public e53 g;
    public final i14 h;
    public boolean i;
    public kd8 j;
    public final i14 k;
    public final String l;
    @Inject
    public wc3 m;
    public final i14 n;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void B(SearchHomeFragment searchHomeFragment);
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

    /* loaded from: classes4.dex */
    public static final class d extends y91 {
        public final /* synthetic */ Ref$ObjectRef d;
        public final /* synthetic */ AtomicBoolean e;
        public final /* synthetic */ SearchHomeFragment f;
        public final /* synthetic */ Ref$ObjectRef g;
        public final /* synthetic */ Ref$ObjectRef h;
        public final /* synthetic */ Ref$ObjectRef i;

        public d(Ref$ObjectRef ref$ObjectRef, AtomicBoolean atomicBoolean, SearchHomeFragment searchHomeFragment, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4) {
            this.d = ref$ObjectRef;
            this.e = atomicBoolean;
            this.f = searchHomeFragment;
            this.g = ref$ObjectRef2;
            this.h = ref$ObjectRef3;
            this.i = ref$ObjectRef4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // o.ax7
        /* renamed from: a */
        public void i(File file, d88 d88Var) {
            cr3.f(file, "resource");
            Ref$ObjectRef ref$ObjectRef = this.d;
            ref$ObjectRef.element = file;
            SearchHomeFragment.B3(this.e, this.f, this.g, this.h, ref$ObjectRef, this.i);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            SearchHomeFragment.A3(this.e, this.f);
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends y91 {
        public final /* synthetic */ Ref$ObjectRef d;
        public final /* synthetic */ AtomicBoolean e;
        public final /* synthetic */ SearchHomeFragment f;
        public final /* synthetic */ Ref$ObjectRef g;
        public final /* synthetic */ Ref$ObjectRef h;
        public final /* synthetic */ Ref$ObjectRef i;

        public e(Ref$ObjectRef ref$ObjectRef, AtomicBoolean atomicBoolean, SearchHomeFragment searchHomeFragment, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4) {
            this.d = ref$ObjectRef;
            this.e = atomicBoolean;
            this.f = searchHomeFragment;
            this.g = ref$ObjectRef2;
            this.h = ref$ObjectRef3;
            this.i = ref$ObjectRef4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            Ref$ObjectRef ref$ObjectRef = this.d;
            ref$ObjectRef.element = drawable;
            SearchHomeFragment.B3(this.e, this.f, this.g, this.h, this.i, ref$ObjectRef);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            SearchHomeFragment.A3(this.e, this.f);
        }
    }

    public SearchHomeFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.h = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(SearchHomeViewModel.class), new tu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$special$$inlined$viewModels$default$3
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
        this.i = true;
        this.k = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$rvSocial$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final RecyclerView invoke() {
                ls2 e3;
                e3 = SearchHomeFragment.this.e3();
                View inflate = e3.g.inflate();
                cr3.d(inflate, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                return (RecyclerView) inflate;
            }
        });
        this.l = "android:support:fragments";
        this.n = kotlin.b.b(new SearchHomeFragment$viewCreatedRunnable$2(this));
    }

    public static final void A3(AtomicBoolean atomicBoolean, SearchHomeFragment searchHomeFragment) {
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            searchHomeFragment.D3();
        }
    }

    public static final void B3(AtomicBoolean atomicBoolean, final SearchHomeFragment searchHomeFragment, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4) {
        Drawable bitmapDrawable;
        ImageView imageView;
        HomeSearchTextViewSwitcher homeSearchTextViewSwitcher;
        ImageView imageView2;
        ImageView imageView3;
        if (!atomicBoolean.get() && FragmentKt.d(searchHomeFragment)) {
            try {
                T t = ref$ObjectRef.element;
                T t2 = ref$ObjectRef2.element;
                T t3 = ref$ObjectRef3.element;
                T t4 = ref$ObjectRef4.element;
                if (t != 0 && t2 != 0 && t3 != 0 && t4 != 0) {
                    Drawable drawable = (Drawable) t4;
                    LottieAnimationView lottieAnimationView = searchHomeFragment.e3().d;
                    cr3.e(lottieAnimationView, "showDecorationHomePage$o…Success$lambda$8$lambda$2");
                    lottieAnimationView.setVisibility(0);
                    lottieAnimationView.setRepeatCount(-1);
                    ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                    lottieAnimationView.setScaleType(scaleType);
                    lottieAnimationView.setComposition((pc4) t);
                    lottieAnimationView.x();
                    LottieAnimationView lottieAnimationView2 = searchHomeFragment.e3().e;
                    cr3.e(lottieAnimationView2, "showDecorationHomePage$o…Success$lambda$8$lambda$3");
                    lottieAnimationView2.setVisibility(0);
                    lottieAnimationView2.setRepeatCount(-1);
                    lottieAnimationView2.setScaleType(scaleType);
                    lottieAnimationView2.setComposition((pc4) t2);
                    lottieAnimationView2.x();
                    ImageView imageView4 = searchHomeFragment.e3().c;
                    cr3.e(imageView4, "binding.ivLogo");
                    imageView4.setVisibility(8);
                    Bitmap decodeStream = BitmapFactory.decodeStream(new FileInputStream((File) t3));
                    byte[] ninePatchChunk = decodeStream.getNinePatchChunk();
                    HomeSearchView homeSearchView = searchHomeFragment.e3().f;
                    if (ninePatchChunk != null && NinePatch.isNinePatchChunk(ninePatchChunk)) {
                        bitmapDrawable = new NinePatchDrawable(searchHomeFragment.getResources(), decodeStream, ninePatchChunk, new Rect(), null);
                    } else {
                        bitmapDrawable = new BitmapDrawable(searchHomeFragment.getResources(), decodeStream);
                    }
                    homeSearchView.setBackground(bitmapDrawable);
                    e53 e53Var = searchHomeFragment.g;
                    if (e53Var != null && (imageView3 = e53Var.d) != null) {
                        cr3.e(imageView3, "showDecorationHomePage$o…Success$lambda$8$lambda$4");
                        imageView3.setVisibility(0);
                        imageView3.setImageDrawable(drawable);
                    }
                    e53 e53Var2 = searchHomeFragment.g;
                    if (e53Var2 != null) {
                        imageView = e53Var2.c;
                    } else {
                        imageView = null;
                    }
                    if (imageView != null) {
                        cr3.e(imageView, "ivSearch");
                        imageView.setVisibility(8);
                    }
                    ImageView imageView5 = searchHomeFragment.e3().b;
                    cr3.e(imageView5, "binding.ivBg");
                    imageView5.setVisibility(8);
                    searchHomeFragment.e3().e.setOnClickListener(new View.OnClickListener() { // from class: o.ey6
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SearchHomeFragment.C3(SearchHomeFragment.this, view);
                        }
                    });
                    e53 e53Var3 = searchHomeFragment.g;
                    if (e53Var3 != null && (imageView2 = e53Var3.b) != null) {
                        hk3.c(imageView2, ln.a(searchHomeFragment.requireContext(), R.color.lib_white_opacity60));
                    }
                    e53 e53Var4 = searchHomeFragment.g;
                    if (e53Var4 != null && (homeSearchTextViewSwitcher = e53Var4.e) != null) {
                        cr3.e(homeSearchTextViewSwitcher, "searchBoxEdit");
                        searchHomeFragment.F3(homeSearchTextViewSwitcher);
                    }
                    searchHomeFragment.t3();
                }
            } catch (Exception e2) {
                ProductionEnv.printStacktrace(e2);
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    searchHomeFragment.D3();
                }
            }
        }
    }

    public static final void C3(SearchHomeFragment searchHomeFragment, View view) {
        String str;
        String str2;
        cr3.f(searchHomeFragment, "this$0");
        Intent g0 = searchHomeFragment.i3().g0();
        if (g0 != null) {
            Uri data = g0.getData();
            if (data != null) {
                str = data.getPath();
            } else {
                str = null;
            }
            if (searchHomeFragment.o3(str)) {
                Fragment parentFragment = searchHomeFragment.getParentFragment();
                if (parentFragment != null) {
                    cr3.e(parentFragment, "parentFragment");
                    if (!(parentFragment instanceof com.snaptube.premium.home.a)) {
                        parentFragment = null;
                    }
                    com.snaptube.premium.home.a aVar = (com.snaptube.premium.home.a) parentFragment;
                    if (aVar != null) {
                        Uri data2 = g0.getData();
                        if (data2 != null) {
                            str2 = data2.getPath();
                        } else {
                            str2 = null;
                        }
                        cr3.c(str2);
                        a.C0412a.a(aVar, str2, null, 2, null);
                        return;
                    }
                    return;
                }
                return;
            }
            searchHomeFragment.f3().g0(searchHomeFragment.requireContext(), null, g0);
        }
    }

    public static final void k3(SearchHomeFragment searchHomeFragment, View view) {
        cr3.f(searchHomeFragment, "this$0");
        q3(searchHomeFragment, false, 1, null);
        sq8.a("click_search_input_box");
    }

    public static final void l3(SearchHomeFragment searchHomeFragment, View view) {
        cr3.f(searchHomeFragment, "this$0");
        searchHomeFragment.p3(true);
        sq8.a("click_search_button");
    }

    public static final void m3(SearchHomeFragment searchHomeFragment, View view) {
        cr3.f(searchHomeFragment, "this$0");
        searchHomeFragment.p3(true);
        sq8.a("click_search_button");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n3() {
        k i;
        cz4 e2;
        j24 K2 = K2();
        if (K2 != null) {
            mo2.J(mo2.M(FlowExtKt.b(i3().j0(), K2.getLifecycle(), null, 2, null), new SearchHomeFragment$initEvents$1$1(this, null)), k24.a(K2));
            FlowKt.c(i3().h0(), K2, null, new vu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$initEvents$1$2
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ResourceUrl) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull ResourceUrl resourceUrl) {
                    cr3.f(resourceUrl, "it");
                    if (resourceUrl.isValid()) {
                        SearchHomeFragment.this.v3(resourceUrl);
                    } else {
                        SearchHomeFragment.this.D3();
                    }
                }
            }, 2, null);
            r3(K2);
            NavBackStackEntry z = fr2.a(this).z();
            if (z != null && (i = z.i()) != null && (e2 = i.e("extras")) != null) {
                e2.i(K2, new c(new vu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$initEvents$1$3
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Bundle) obj);
                        return dd8.a;
                    }

                    public final void invoke(Bundle bundle) {
                        FragmentKt.b(SearchHomeFragment.this).putAll(bundle);
                    }
                }));
            }
            i3().n0();
        }
    }

    public static /* synthetic */ void q3(SearchHomeFragment searchHomeFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        searchHomeFragment.p3(z);
    }

    public static final void w3(AtomicBoolean atomicBoolean, SearchHomeFragment searchHomeFragment, Throwable th) {
        cr3.f(atomicBoolean, "$loadError");
        cr3.f(searchHomeFragment, "this$0");
        A3(atomicBoolean, searchHomeFragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void x3(Ref$ObjectRef ref$ObjectRef, AtomicBoolean atomicBoolean, SearchHomeFragment searchHomeFragment, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, pc4 pc4Var) {
        cr3.f(ref$ObjectRef, "$logoComposition");
        cr3.f(atomicBoolean, "$loadError");
        cr3.f(searchHomeFragment, "this$0");
        cr3.f(ref$ObjectRef2, "$bgComposition");
        cr3.f(ref$ObjectRef3, "$bgSearch");
        cr3.f(ref$ObjectRef4, "$icSearch");
        ref$ObjectRef.element = pc4Var;
        B3(atomicBoolean, searchHomeFragment, ref$ObjectRef2, ref$ObjectRef, ref$ObjectRef3, ref$ObjectRef4);
    }

    public static final void y3(AtomicBoolean atomicBoolean, SearchHomeFragment searchHomeFragment, Throwable th) {
        cr3.f(atomicBoolean, "$loadError");
        cr3.f(searchHomeFragment, "this$0");
        A3(atomicBoolean, searchHomeFragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z3(Ref$ObjectRef ref$ObjectRef, AtomicBoolean atomicBoolean, SearchHomeFragment searchHomeFragment, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, pc4 pc4Var) {
        cr3.f(ref$ObjectRef, "$bgComposition");
        cr3.f(atomicBoolean, "$loadError");
        cr3.f(searchHomeFragment, "this$0");
        cr3.f(ref$ObjectRef2, "$logoComposition");
        cr3.f(ref$ObjectRef3, "$bgSearch");
        cr3.f(ref$ObjectRef4, "$icSearch");
        ref$ObjectRef.element = pc4Var;
        B3(atomicBoolean, searchHomeFragment, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3, ref$ObjectRef4);
    }

    public final void D3() {
        ImageView imageView;
        HomeSearchTextViewSwitcher homeSearchTextViewSwitcher;
        ImageView imageView2;
        if (!FragmentKt.d(this)) {
            return;
        }
        e53 e53Var = this.g;
        ImageView imageView3 = null;
        if (e53Var != null) {
            imageView = e53Var.d;
        } else {
            imageView = null;
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = e3().d;
        cr3.e(lottieAnimationView, "binding.lottieBg");
        lottieAnimationView.setVisibility(8);
        LottieAnimationView lottieAnimationView2 = e3().e;
        cr3.e(lottieAnimationView2, "binding.lottieLogo");
        lottieAnimationView2.setVisibility(8);
        e3().f.setBackgroundResource(R.drawable.bg_home_search_edit);
        e53 e53Var2 = this.g;
        if (e53Var2 != null) {
            imageView3 = e53Var2.c;
        }
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        ImageView imageView4 = e3().b;
        cr3.e(imageView4, "binding.ivBg");
        imageView4.setVisibility(0);
        ImageView imageView5 = e3().c;
        cr3.e(imageView5, "binding.ivLogo");
        imageView5.setVisibility(0);
        hi6 hi6Var = (hi6) com.bumptech.glide.a.v(requireContext()).t(ContextCompat.getDrawable(requireContext(), R.drawable.splash_bg)).e();
        if (this.i) {
            this.i = false;
            hi6Var.Y0(yw1.j());
        }
        ((hi6) hi6Var.o0(true)).H0(e3().b);
        e53 e53Var3 = this.g;
        if (e53Var3 != null && (imageView2 = e53Var3.b) != null) {
            hk3.c(imageView2, ln.a(requireContext(), R.color.content_weak));
        }
        e53 e53Var4 = this.g;
        if (e53Var4 != null && (homeSearchTextViewSwitcher = e53Var4.e) != null) {
            G3(homeSearchTextViewSwitcher);
        }
        xg7.a.a(e3());
    }

    public final void E3(gh7 gh7Var) {
        zd0.d(k24.a(this), nn1.b(), null, new SearchHomeFragment$showPasteDownloadFragment$1(this, gh7Var, null), 2, null);
    }

    public final void F3(TextSwitcher textSwitcher) {
        View currentView = textSwitcher.getCurrentView();
        TextView textView = null;
        if (currentView != null) {
            if (!(currentView instanceof TextView)) {
                currentView = null;
            }
            TextView textView2 = (TextView) currentView;
            if (textView2 != null) {
                textView2.setTextColor(ContextCompat.getColor(requireContext(), R.color.lib_white_opacity60));
            }
        }
        View nextView = textSwitcher.getNextView();
        if (nextView != null) {
            if (nextView instanceof TextView) {
                textView = nextView;
            }
            TextView textView3 = textView;
            if (textView3 != null) {
                textView3.setTextColor(ContextCompat.getColor(requireContext(), R.color.lib_white_opacity60));
            }
        }
    }

    public final void G3(TextSwitcher textSwitcher) {
        View currentView = textSwitcher.getCurrentView();
        TextView textView = null;
        if (currentView != null) {
            if (!(currentView instanceof TextView)) {
                currentView = null;
            }
            TextView textView2 = (TextView) currentView;
            if (textView2 != null) {
                textView2.setTextColor(ContextCompat.getColor(requireContext(), R.color.content_soft));
            }
        }
        View nextView = textSwitcher.getNextView();
        if (nextView != null) {
            if (nextView instanceof TextView) {
                textView = nextView;
            }
            TextView textView3 = textView;
            if (textView3 != null) {
                textView3.setTextColor(ContextCompat.getColor(requireContext(), R.color.content_soft));
            }
        }
    }

    @Override // o.mr4
    public void Z1(Bundle bundle) {
        if (!isStateSaved() && bundle != null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putAll(bundle);
            setArguments(arguments);
        }
    }

    public final ls2 e3() {
        return (ls2) this.f.getValue();
    }

    public final wc3 f3() {
        wc3 wc3Var = this.m;
        if (wc3Var != null) {
            return wc3Var;
        }
        cr3.w("mixedListDelegate");
        return null;
    }

    public final RecyclerView g3() {
        return (RecyclerView) this.k.getValue();
    }

    public final Runnable h3() {
        return (Runnable) this.n.getValue();
    }

    public final SearchHomeViewModel i3() {
        return (SearchHomeViewModel) this.h.getValue();
    }

    public final void j3(HomeSearchView homeSearchView) {
        ImageView imageView;
        ImageView imageView2;
        homeSearchView.setOnClickListener(new View.OnClickListener() { // from class: o.fy6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchHomeFragment.k3(SearchHomeFragment.this, view);
            }
        });
        e53 e53Var = this.g;
        if (e53Var != null && (imageView2 = e53Var.c) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: o.gy6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchHomeFragment.l3(SearchHomeFragment.this, view);
                }
            });
        }
        e53 e53Var2 = this.g;
        if (e53Var2 != null && (imageView = e53Var2.d) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.hy6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchHomeFragment.m3(SearchHomeFragment.this, view);
                }
            });
        }
    }

    public final boolean o3(String str) {
        if (!cr3.a(str, "/download/youtube") && !cr3.a(str, "/download/music") && !cr3.a(str, "/download/sub") && !cr3.a(str, "/download/more")) {
            return false;
        }
        return true;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        if (bundle != null) {
            bundle.remove(this.l);
        }
        super.onCreate(bundle);
        u3();
        ((b) fb1.a(getContext())).B(this);
        this.j = kd8.b(requireContext());
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        RelativeLayout b2 = e3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        q18.a.removeCallbacks(h3());
        e3().d.l();
        e3().e.l();
        s3();
        this.g = null;
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        super.onResume();
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("trigger_tag");
        } else {
            str = null;
        }
        bo6.K().h("/search/default", reportPropertyBuilder.setProperty("trigger_tag", str));
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.remove("trigger_tag");
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.g = e53.a(e3().b());
        xg7.a.a(e3());
        q18.a.post(h3());
    }

    public final void p3(boolean z) {
        String e2;
        if (z && i3().i0()) {
            String hint = e3().f.getHint();
            SearchConst$SearchFrom searchConst$SearchFrom = SearchConst$SearchFrom.OUTSIDE_PRESET_WORD;
            String fromKey = searchConst$SearchFrom.getFromKey();
            SearchHistoryManager.d().a(hint);
            if (Config.c4() && (e2 = ts7.a.e(hint)) != null && e2.length() != 0) {
                fz8 fz8Var = fz8.a;
                Context requireContext = requireContext();
                cr3.e(requireContext, "requireContext()");
                if (!fz8Var.b(requireContext, e2, fromKey)) {
                    NavigationManager.W0(getContext(), e2, hint, false, fromKey);
                    return;
                }
            }
            NavigationManager.G0(requireContext(), e3().f.getHint(), SearchConst$SearchType.VIDEO.getTypeKey(), searchConst$SearchFrom.getFromKey());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("phoenix.intent.extra.SEARCH_TYPE", SearchConst$SearchType.VIDEO.getTypeKey());
        if (i3().i0()) {
            bundle.putString("phoenix.intent.extra.SEARCH_HOT_QUERY_SWITCH", e3().f.getHint());
        }
        STNavigator sTNavigator = STNavigator.a;
        Context requireContext2 = requireContext();
        cr3.e(requireContext2, "requireContext()");
        sTNavigator.a(requireContext2, "/search_hot_query", bundle, LaunchFlag.SINGLE_TOP);
    }

    public final void r3(j24 j24Var) {
        FlowKt.c(i3().k0(), j24Var, null, new vu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$observeAndLoadSocialist$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull List<gh7> list) {
                RecyclerView g3;
                RecyclerView g32;
                cr3.f(list, "it");
                g3 = SearchHomeFragment.this.g3();
                if (g3 != null) {
                    g3.setLayoutManager(new LinearLayoutManager(SearchHomeFragment.this.getContext(), 1, false));
                }
                g32 = SearchHomeFragment.this.g3();
                if (g32 != null) {
                    final SearchHomeFragment searchHomeFragment = SearchHomeFragment.this;
                    g32.setAdapter(new fh7(list, new vu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$observeAndLoadSocialist$1.1
                        {
                            super(1);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((gh7) obj);
                            return dd8.a;
                        }

                        public final void invoke(@NotNull gh7 gh7Var) {
                            cr3.f(gh7Var, "socialListItem");
                            SearchHomeFragment.this.E3(gh7Var);
                        }
                    }));
                }
                new ReportPropertyBuilder().setEventName("Exposure").setAction("social_media_download_entrance_exposure").reportEvent();
            }
        }, 2, null);
        i3().p0();
    }

    public final void s3() {
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        cr3.e(beginTransaction, "childFragmentManager.beginTransaction()");
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        cr3.e(fragments, "childFragmentManager.fragments");
        for (Fragment fragment : fragments) {
            if (fragment instanceof SocialPasteDownloadFragment) {
                beginTransaction.remove(fragment);
            }
        }
        beginTransaction.commitNowAllowingStateLoss();
    }

    public final void t3() {
        new ReportPropertyBuilder().setEventName("Exposure").setAction("homepage_theme_exposure").reportEvent();
    }

    public final void u3() {
        rx.c g = C2().g(B2(FragmentEvent.DESTROY));
        cr3.e(g, "lifecycle()\n      .compo…t(FragmentEvent.DESTROY))");
        ObservableKt.i(g, new vu2() { // from class: com.snaptube.premium.home.SearchHomeFragment$setupLifecycleObserver$1

            /* loaded from: classes4.dex */
            public /* synthetic */ class a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[FragmentEvent.values().length];
                    try {
                        iArr[FragmentEvent.RESUME.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[FragmentEvent.VISIBLE_TO_USER.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[FragmentEvent.PAUSE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[FragmentEvent.INVISIBLE_TO_USER.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    a = iArr;
                }
            }

            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((FragmentEvent) obj);
                return dd8.a;
            }

            public final void invoke(FragmentEvent fragmentEvent) {
                SearchHomeViewModel i3;
                SearchHomeViewModel i32;
                int i = fragmentEvent == null ? -1 : a.a[fragmentEvent.ordinal()];
                if (i == 1 || i == 2) {
                    i3 = SearchHomeFragment.this.i3();
                    i3.t0();
                } else if (i == 3 || i == 4) {
                    i32 = SearchHomeFragment.this.i3();
                    i32.u0();
                }
            }
        });
    }

    public final void v3(ResourceUrl resourceUrl) {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        yc4.w(requireContext(), resourceUrl.getBgHome()).d(new sd4() { // from class: o.ay6
            @Override // o.sd4
            public final void a(Object obj) {
                SearchHomeFragment.z3(Ref$ObjectRef.this, atomicBoolean, this, ref$ObjectRef2, ref$ObjectRef3, ref$ObjectRef4, (pc4) obj);
            }
        }).c(new sd4() { // from class: o.by6
            @Override // o.sd4
            public final void a(Object obj) {
                SearchHomeFragment.w3(atomicBoolean, this, (Throwable) obj);
            }
        });
        yc4.w(requireContext(), resourceUrl.getLabel()).d(new sd4() { // from class: o.cy6
            @Override // o.sd4
            public final void a(Object obj) {
                SearchHomeFragment.x3(Ref$ObjectRef.this, atomicBoolean, this, ref$ObjectRef, ref$ObjectRef3, ref$ObjectRef4, (pc4) obj);
            }
        }).c(new sd4() { // from class: o.dy6
            @Override // o.sd4
            public final void a(Object obj) {
                SearchHomeFragment.y3(atomicBoolean, this, (Throwable) obj);
            }
        });
        com.bumptech.glide.a.v(requireContext()).f().Q0(resourceUrl.getBgSearch()).E0(new d(ref$ObjectRef3, atomicBoolean, this, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef4));
        com.bumptech.glide.a.v(requireContext()).y(resourceUrl.getIcSearch()).E0(new e(ref$ObjectRef4, atomicBoolean, this, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3));
    }
}
