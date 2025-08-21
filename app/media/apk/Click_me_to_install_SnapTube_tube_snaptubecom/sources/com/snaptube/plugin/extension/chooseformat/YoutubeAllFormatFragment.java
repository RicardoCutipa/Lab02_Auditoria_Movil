package com.snaptube.plugin.extension.chooseformat;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import androidx.recyclerview.widget.s;
import com.ethanhua.skeleton.shimmerlayout.ShimmerLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.base.BaseFragment;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import com.snaptube.permission.a;
import com.snaptube.player_guide.f;
import com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment;
import com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleChoiceActivity;
import com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeSingleChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import com.snaptube.premium.LoginState;
import com.snaptube.premium.R;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.utils.RxBus;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.ab9;
import o.aq2;
import o.bb9;
import o.cn0;
import o.cr3;
import o.cz4;
import o.dd8;
import o.dq2;
import o.ej0;
import o.i14;
import o.ib7;
import o.ik3;
import o.k24;
import o.lo5;
import o.mt8;
import o.mv2;
import o.no5;
import o.pq2;
import o.q48;
import o.qr7;
import o.qs7;
import o.rd5;
import o.sp2;
import o.tp2;
import o.tu2;
import o.u3;
import o.um6;
import o.uv2;
import o.ve6;
import o.vu0;
import o.vu2;
import o.w3;
import o.wn0;
import o.wq7;
import o.yd7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u009f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001D\u0018\u00002\u00020\u0001:\u0001jB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J!\u0010\f\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0003J\u001d\u0010)\u001a\u00020\u00042\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&¢\u0006\u0004\b)\u0010*R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u000604R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010-\u001a\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010-\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010-\u001a\u0004\bO\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010-\u001a\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0016\u0010a\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u00109R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006k"}, d2 = {"Lcom/snaptube/plugin/extension/chooseformat/YoutubeAllFormatFragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Lo/dd8;", "m3", "n3", "o3", "", "url", "", "loginExpired", "t3", "(Ljava/lang/String;Z)V", "l3", "isAllFormatLoaded", "v3", "(Z)V", "w3", "f3", "r3", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "Ljava/lang/ref/WeakReference;", "Lo/u3;", "action", "s3", "(Ljava/lang/ref/WeakReference;)V", "Lo/pq2;", f.c, "Lo/i14;", "i3", "()Lo/pq2;", "rootBinding", "g", "Ljava/lang/ref/WeakReference;", "startDownloadAction", "Lcom/snaptube/plugin/extension/chooseformat/YoutubeAllFormatFragment$a;", h.a, "Lcom/snaptube/plugin/extension/chooseformat/YoutubeAllFormatFragment$a;", PubnativeInsightCrashModel.ERROR_ADAPTER, "i", "Z", "reportedExposure", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/YoutubeFormatViewModel;", "j", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/YoutubeFormatViewModel;", "selectedFormatViewModel", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewBinder;", CampaignEx.JSON_KEY_AD_K, "h3", "()Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewBinder;", "adRewardViewBinder", "com/snaptube/plugin/extension/chooseformat/YoutubeAllFormatFragment$e", "l", "Lcom/snaptube/plugin/extension/chooseformat/YoutubeAllFormatFragment$e;", "updateListener", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/YoutubeChooseFormatViewModel;", "m", "k3", "()Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/YoutubeChooseFormatViewModel;", "viewModel", "Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "n", "g3", "()Lcom/snaptube/premium/user/viewmodel/YtbUserAccountViewModel;", "accountViewModel", o.a, "Ljava/lang/Boolean;", "isBatchDownload", "Lo/ab9;", TtmlNode.TAG_P, "j3", "()Lo/ab9;", "singleContentUIViewModel", "Lo/qr7;", "q", "Lo/qr7;", "downloadCloseSubscription", CampaignEx.JSON_KEY_AD_R, "ytbLoginSubscription", "s", "isAllFormatLoadedAnimationEnd", "Landroid/os/Handler;", "t", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "u", "Ljava/lang/Runnable;", "updateFormatsRunnable", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nYoutubeAllFormatFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YoutubeAllFormatFragment.kt\ncom/snaptube/plugin/extension/chooseformat/YoutubeAllFormatFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,694:1\n84#2,6:695\n*S KotlinDebug\n*F\n+ 1 YoutubeAllFormatFragment.kt\ncom/snaptube/plugin/extension/chooseformat/YoutubeAllFormatFragment\n*L\n113#1:695,6\n*E\n"})
/* loaded from: classes3.dex */
public final class YoutubeAllFormatFragment extends BaseFragment {
    public WeakReference g;
    public boolean i;
    public YoutubeFormatViewModel j;

    /* renamed from: o  reason: collision with root package name */
    public Boolean f395o;
    public qr7 q;
    public qr7 r;
    public boolean s;
    public final i14 f = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$rootBinding$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final pq2 invoke() {
            return pq2.c(YoutubeAllFormatFragment.this.getLayoutInflater());
        }
    });
    public final a h = new a(this, new ArrayList());
    public final i14 k = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$adRewardViewBinder$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ChooseFormatAdRewardViewBinder invoke() {
            return new ChooseFormatAdRewardViewBinder(YoutubeAllFormatFragment.this.getArguments());
        }
    });
    public final e l = new e();
    public final i14 m = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$viewModel$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final YoutubeChooseFormatViewModel invoke() {
            List n;
            List c2;
            List o2;
            Bundle arguments = YoutubeAllFormatFragment.this.getArguments();
            String str = (arguments == null || (o2 = cn0.o(arguments)) == null) ? null : (String) CollectionsKt___CollectionsKt.b0(o2, 0);
            Bundle arguments2 = YoutubeAllFormatFragment.this.getArguments();
            String str2 = (arguments2 == null || (c2 = cn0.c(arguments2)) == null) ? null : (String) CollectionsKt___CollectionsKt.b0(c2, 0);
            Bundle arguments3 = YoutubeAllFormatFragment.this.getArguments();
            String str3 = (arguments3 == null || (n = cn0.n(arguments3)) == null) ? null : (String) CollectionsKt___CollectionsKt.b0(n, 0);
            Bundle arguments4 = YoutubeAllFormatFragment.this.getArguments();
            Long f = arguments4 != null ? cn0.f(arguments4) : null;
            Bundle arguments5 = YoutubeAllFormatFragment.this.getArguments();
            String j = arguments5 != null ? cn0.j(arguments5) : null;
            Bundle arguments6 = YoutubeAllFormatFragment.this.getArguments();
            return new YoutubeChooseFormatViewModel(str, str2, str3, f, j, arguments6 != null ? cn0.g(arguments6) : null);
        }
    });
    public final i14 n = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(YtbUserAccountViewModel.class), new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 p = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$singleContentUIViewModel$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ab9 invoke() {
            YoutubeAllFormatFragment.e eVar;
            YoutubeAllFormatFragment.e eVar2;
            Boolean p;
            Long f;
            Bundle arguments = YoutubeAllFormatFragment.this.getArguments();
            List o2 = arguments != null ? cn0.o(arguments) : null;
            Bundle arguments2 = YoutubeAllFormatFragment.this.getArguments();
            List n = arguments2 != null ? cn0.n(arguments2) : null;
            Bundle arguments3 = YoutubeAllFormatFragment.this.getArguments();
            List c2 = arguments3 != null ? cn0.c(arguments3) : null;
            Bundle arguments4 = YoutubeAllFormatFragment.this.getArguments();
            long longValue = (arguments4 == null || (f = cn0.f(arguments4)) == null) ? 0L : f.longValue();
            Bundle arguments5 = YoutubeAllFormatFragment.this.getArguments();
            boolean booleanValue = (arguments5 == null || (p = cn0.p(arguments5)) == null) ? false : p.booleanValue();
            YoutubeAllFormatFragment.this.f395o = Boolean.valueOf(booleanValue);
            if (booleanValue) {
                eVar = YoutubeAllFormatFragment.this.l;
                return new YoutubeBatchChooseFormatViewModel(o2, n, c2, longValue, eVar, 1);
            }
            YoutubeAllFormatFragment youtubeAllFormatFragment = YoutubeAllFormatFragment.this;
            cz4 A = youtubeAllFormatFragment.k3().A();
            String str = o2 != null ? (String) o2.get(0) : null;
            eVar2 = YoutubeAllFormatFragment.this.l;
            return new YoutubeSingleChooseFormatViewModel(youtubeAllFormatFragment, A, str, longValue, eVar2, 1);
        }
    });
    public final Handler t = new Handler(Looper.getMainLooper());
    public final Runnable u = new Runnable() { // from class: o.q89
        @Override // java.lang.Runnable
        public final void run() {
            YoutubeAllFormatFragment.u3(YoutubeAllFormatFragment.this);
        }
    };

    /* loaded from: classes3.dex */
    public final class a extends RecyclerView.Adapter {
        public final List a;
        public final /* synthetic */ YoutubeAllFormatFragment b;

        /* renamed from: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public final class C0391a extends e {
            public final TextView b;
            public final /* synthetic */ a c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0391a(a aVar, View view) {
                super(aVar, view);
                cr3.f(view, "item");
                this.c = aVar;
                View findViewById = view.findViewById(R.id.type_name);
                cr3.e(findViewById, "item.findViewById(R.id.type_name)");
                this.b = (TextView) findViewById;
            }

            @Override // com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment.a.e
            public void O(aq2 aq2Var) {
                cr3.f(aq2Var, "viewModel");
                this.b.setText(this.itemView.getResources().getString(((ej0) aq2Var).b()));
            }
        }

        /* loaded from: classes3.dex */
        public final class b extends e {
            public final /* synthetic */ a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar, View view) {
                super(aVar, view);
                cr3.f(view, "item");
                this.b = aVar;
            }

            @Override // com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment.a.e
            public void O(aq2 aq2Var) {
                cr3.f(aq2Var, "viewModel");
            }
        }

        /* loaded from: classes3.dex */
        public final class c extends e {
            public final View b;
            public final SwitchCompat c;
            public final TextView d;
            public final /* synthetic */ a e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(a aVar, View view) {
                super(aVar, view);
                cr3.f(view, "item");
                this.e = aVar;
                View findViewById = view.findViewById(R.id.remember_container);
                cr3.e(findViewById, "item.findViewById(R.id.remember_container)");
                this.b = findViewById;
                View findViewById2 = view.findViewById(R.id.remember_switch);
                cr3.e(findViewById2, "item.findViewById(R.id.remember_switch)");
                SwitchCompat switchCompat = (SwitchCompat) findViewById2;
                this.c = switchCompat;
                View findViewById3 = view.findViewById(R.id.remember_tip);
                cr3.e(findViewById3, "item.findViewById(R.id.remember_tip)");
                this.d = (TextView) findViewById3;
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.r89
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        YoutubeAllFormatFragment.a.c.R(YoutubeAllFormatFragment.a.c.this, view2);
                    }
                });
                switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o.s89
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        YoutubeAllFormatFragment.a.c.S(YoutubeAllFormatFragment.a.c.this, compoundButton, z);
                    }
                });
            }

            public static final void R(c cVar, View view) {
                cr3.f(cVar, "this$0");
                SwitchCompat switchCompat = cVar.c;
                switchCompat.setChecked(!switchCompat.isChecked());
            }

            public static final void S(c cVar, CompoundButton compoundButton, boolean z) {
                cr3.f(cVar, "this$0");
                cVar.U(z);
            }

            @Override // com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment.a.e
            public void O(aq2 aq2Var) {
                cr3.f(aq2Var, "viewModel");
                this.c.setChecked(YoutubeFormatUtils.a.A());
                this.d.setEnabled(!((Boolean) this.e.b.h3().h().d0().getValue()).booleanValue());
                this.b.setEnabled(!((Boolean) this.e.b.h3().h().d0().getValue()).booleanValue());
                this.c.setEnabled(!((Boolean) this.e.b.h3().h().d0().getValue()).booleanValue());
            }

            public final void U(boolean z) {
                YoutubeFormatUtils.a.T(z);
                wn0.o(z);
            }
        }

        /* loaded from: classes3.dex */
        public final class d extends e {
            public final ImageView b;
            public final TextView c;
            public final TextView d;
            public final TextView e;
            public final TextView f;
            public final ImageView g;
            public YoutubeFormatViewModel h;
            public final /* synthetic */ a i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(a aVar, View view) {
                super(aVar, view);
                cr3.f(view, "item");
                this.i = aVar;
                View findViewById = view.findViewById(R.id.type_icon);
                cr3.e(findViewById, "item.findViewById(R.id.type_icon)");
                this.b = (ImageView) findViewById;
                View findViewById2 = view.findViewById(R.id.title);
                cr3.e(findViewById2, "item.findViewById(R.id.title)");
                this.c = (TextView) findViewById2;
                View findViewById3 = view.findViewById(R.id.label);
                cr3.e(findViewById3, "item.findViewById(R.id.label)");
                this.d = (TextView) findViewById3;
                View findViewById4 = view.findViewById(R.id.info);
                cr3.e(findViewById4, "item.findViewById(R.id.info)");
                this.e = (TextView) findViewById4;
                View findViewById5 = view.findViewById(R.id.size);
                cr3.e(findViewById5, "item.findViewById(R.id.size)");
                this.f = (TextView) findViewById5;
                View findViewById6 = view.findViewById(R.id.check);
                cr3.e(findViewById6, "item.findViewById(R.id.check)");
                this.g = (ImageView) findViewById6;
                view.setOnClickListener(new View.OnClickListener() { // from class: o.t89
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        YoutubeAllFormatFragment.a.d.Q(YoutubeAllFormatFragment.a.d.this, view2);
                    }
                });
            }

            public static final void Q(d dVar, View view) {
                cr3.f(dVar, "this$0");
                dVar.R();
            }

            @Override // com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment.a.e
            public void O(aq2 aq2Var) {
                YoutubeFormatViewModel youtubeFormatViewModel;
                int i;
                int i2;
                cr3.f(aq2Var, "viewModel");
                this.itemView.setEnabled(!((Boolean) this.i.b.h3().h().d0().getValue()).booleanValue());
                this.c.setEnabled(!((Boolean) this.i.b.h3().h().d0().getValue()).booleanValue());
                if (aq2Var instanceof YoutubeFormatViewModel) {
                    youtubeFormatViewModel = (YoutubeFormatViewModel) aq2Var;
                } else {
                    youtubeFormatViewModel = null;
                }
                this.h = youtubeFormatViewModel;
                if (youtubeFormatViewModel != null) {
                    YoutubeAllFormatFragment youtubeAllFormatFragment = this.i.b;
                    youtubeFormatViewModel.E(1);
                    ImageView imageView = this.b;
                    int s = youtubeFormatViewModel.s();
                    if (((Boolean) youtubeAllFormatFragment.h3().h().d0().getValue()).booleanValue()) {
                        i = R.color.content_weak;
                    } else {
                        i = R.color.content_soft;
                    }
                    ik3.b(imageView, s, i);
                    YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
                    String t = YoutubeFormatUtils.t(youtubeFormatUtils, youtubeFormatViewModel.u(), null, 2, null);
                    String o2 = youtubeFormatUtils.o(youtubeFormatViewModel);
                    String t2 = YoutubeFormatUtils.t(youtubeFormatUtils, youtubeFormatViewModel.t(), null, 2, null);
                    YoutubeCodec j = sp2.j(youtubeFormatViewModel.r());
                    if (!youtubeFormatUtils.y(j) && wq7.A(youtubeFormatViewModel.d())) {
                        o2 = dq2.u(j);
                        t = "";
                        t2 = "";
                    }
                    this.c.setText(o2);
                    this.d.setEnabled(!((Boolean) youtubeAllFormatFragment.h3().h().d0().getValue()).booleanValue());
                    this.d.setText(t);
                    TextView textView = this.d;
                    int i3 = 0;
                    if (!TextUtils.isEmpty(t)) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    textView.setVisibility(i2);
                    this.e.setText(t2);
                    TextView textView2 = this.e;
                    if (!(!TextUtils.isEmpty(t2))) {
                        i3 = 8;
                    }
                    textView2.setVisibility(i3);
                    String d = youtubeFormatViewModel.d();
                    if (TextUtils.isEmpty(d)) {
                        this.f.setVisibility(8);
                    } else {
                        this.f.setText(d);
                    }
                    this.g.setSelected(youtubeFormatViewModel.z());
                    if (youtubeFormatViewModel.z()) {
                        youtubeAllFormatFragment.j = youtubeFormatViewModel;
                    }
                }
            }

            public final void R() {
                YoutubeFormatViewModel youtubeFormatViewModel = this.h;
                if (youtubeFormatViewModel != null) {
                    YoutubeAllFormatFragment youtubeAllFormatFragment = this.i.b;
                    YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
                    youtubeFormatUtils.K(true);
                    if (!youtubeFormatViewModel.z()) {
                        youtubeAllFormatFragment.h.j(youtubeFormatViewModel);
                        youtubeAllFormatFragment.j = youtubeFormatViewModel;
                        youtubeFormatUtils.L(youtubeFormatViewModel);
                    }
                }
            }
        }

        /* loaded from: classes3.dex */
        public abstract class e extends RecyclerView.a0 {
            public final /* synthetic */ a a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(a aVar, View view) {
                super(view);
                cr3.f(view, "item");
                this.a = aVar;
            }

            public abstract void O(aq2 aq2Var);
        }

        /* loaded from: classes3.dex */
        public final class f extends e {
            public final View b;
            public final /* synthetic */ a c;

            /* renamed from: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$a$f$a  reason: collision with other inner class name */
            /* loaded from: classes3.dex */
            public static final class View$OnAttachStateChangeListenerC0392a implements View.OnAttachStateChangeListener {
                public final /* synthetic */ ShimmerLayout a;

                public View$OnAttachStateChangeListenerC0392a(ShimmerLayout shimmerLayout) {
                    this.a = shimmerLayout;
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    cr3.f(view, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    cr3.f(view, "v");
                    this.a.p();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(a aVar, View view) {
                super(aVar, view);
                cr3.f(view, "item");
                this.c = aVar;
                this.b = view;
                cr3.d(view, "null cannot be cast to non-null type com.ethanhua.skeleton.shimmerlayout.ShimmerLayout");
                ShimmerLayout shimmerLayout = (ShimmerLayout) view;
                shimmerLayout.addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC0392a(shimmerLayout));
            }

            @Override // com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment.a.e
            public void O(aq2 aq2Var) {
                cr3.f(aq2Var, "viewModel");
                View view = this.b;
                cr3.d(view, "null cannot be cast to non-null type com.ethanhua.skeleton.shimmerlayout.ShimmerLayout");
                yd7.a.e((ShimmerLayout) view);
            }
        }

        /* loaded from: classes3.dex */
        public final class g extends e {
            public final ImageView b;
            public final TextView c;
            public final TextView d;
            public final /* synthetic */ a e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(a aVar, View view) {
                super(aVar, view);
                cr3.f(view, "item");
                this.e = aVar;
                View findViewById = view.findViewById(R.id.iv_caption);
                cr3.e(findViewById, "item.findViewById(R.id.iv_caption)");
                this.b = (ImageView) findViewById;
                View findViewById2 = view.findViewById(R.id.tv_content);
                cr3.e(findViewById2, "item.findViewById(R.id.tv_content)");
                this.c = (TextView) findViewById2;
                View findViewById3 = view.findViewById(R.id.tv_title);
                cr3.e(findViewById3, "item.findViewById(R.id.tv_title)");
                this.d = (TextView) findViewById3;
            }

            public static final void Q(qs7 qs7Var, YoutubeAllFormatFragment youtubeAllFormatFragment, View view) {
                boolean z;
                Format b;
                Boolean bool;
                cr3.f(qs7Var, "$subtitlesViewModel");
                cr3.f(youtubeAllFormatFragment, "this$0");
                Integer b2 = qs7Var.b();
                if (b2 != null && 4 == b2.intValue()) {
                    return;
                }
                SubtitleChoiceActivity.a aVar = SubtitleChoiceActivity.i;
                Context context = youtubeAllFormatFragment.getContext();
                VideoInfo j = youtubeAllFormatFragment.j3().j();
                YoutubeFormatViewModel youtubeFormatViewModel = youtubeAllFormatFragment.j;
                if (youtubeFormatViewModel != null && (b = youtubeFormatViewModel.b()) != null) {
                    VideoInfo j2 = youtubeAllFormatFragment.j3().j();
                    if (j2 != null) {
                        bool = Boolean.valueOf(com.snaptube.premium.extractor.data.a.c(j2, b));
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        z = bool.booleanValue();
                        aVar.a(context, j, z);
                    }
                }
                z = false;
                aVar.a(context, j, z);
            }

            @Override // com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment.a.e
            public void O(aq2 aq2Var) {
                boolean z;
                cr3.f(aq2Var, "viewModel");
                final qs7 qs7Var = (qs7) aq2Var;
                View view = this.itemView;
                final YoutubeAllFormatFragment youtubeAllFormatFragment = this.e.b;
                view.setOnClickListener(new View.OnClickListener() { // from class: o.u89
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        YoutubeAllFormatFragment.a.g.Q(qs7.this, youtubeAllFormatFragment, view2);
                    }
                });
                Integer b = qs7Var.b();
                if (b == null || 4 != b.intValue()) {
                    z = true;
                } else {
                    z = false;
                }
                S(z);
                this.c.setText(R(qs7Var));
            }

            public final String R(qs7 qs7Var) {
                Integer b = qs7Var.b();
                if (b != null && b.intValue() == 3) {
                    String string = this.e.b.getString(R.string.no_subtitles);
                    cr3.e(string, "getString(com.wandoujia.…se.R.string.no_subtitles)");
                    return string;
                } else if (b != null && b.intValue() == 2) {
                    return SubtitleManager.a.f(qs7Var.c());
                } else {
                    if (b == null || b.intValue() != 1) {
                        return "";
                    }
                    if (qs7Var.c() == null) {
                        return "";
                    }
                    SubtitleManager subtitleManager = SubtitleManager.a;
                    Set p = subtitleManager.p();
                    if (p == null) {
                        p = subtitleManager.m();
                    }
                    if (p == null || p.isEmpty()) {
                        return "";
                    }
                    List h = subtitleManager.h(qs7Var.c(), p, new ArrayList());
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    for (Object obj : h) {
                        int i2 = i + 1;
                        if (i < 0) {
                            vu0.s();
                        }
                        String d = ((Subtitle) obj).d();
                        if (d != null) {
                            arrayList.add(d);
                        }
                        i = i2;
                    }
                    return CollectionsKt___CollectionsKt.i0(arrayList, "/", null, null, 0, null, null, 62, null);
                }
            }

            public final void S(boolean z) {
                this.b.setEnabled(z);
                this.c.setEnabled(z);
                this.d.setEnabled(z);
            }
        }

        public a(YoutubeAllFormatFragment youtubeAllFormatFragment, List list) {
            cr3.f(list, "formats");
            this.b = youtubeAllFormatFragment;
            this.a = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return ((aq2) this.a.get(i)).a();
        }

        public final void j(YoutubeFormatViewModel youtubeFormatViewModel) {
            String str;
            ArrayList<Number> arrayList = new ArrayList();
            List list = this.a;
            YoutubeAllFormatFragment youtubeAllFormatFragment = this.b;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                aq2 aq2Var = (aq2) obj;
                if (aq2Var instanceof YoutubeFormatViewModel) {
                    YoutubeFormatViewModel youtubeFormatViewModel2 = youtubeAllFormatFragment.j;
                    if (youtubeFormatViewModel2 != null) {
                        str = youtubeFormatViewModel2.r();
                    } else {
                        str = null;
                    }
                    YoutubeFormatViewModel youtubeFormatViewModel3 = (YoutubeFormatViewModel) aq2Var;
                    if (TextUtils.equals(str, youtubeFormatViewModel3.r())) {
                        arrayList.add(Integer.valueOf(i));
                    }
                    boolean equals = TextUtils.equals(youtubeFormatViewModel.r(), youtubeFormatViewModel3.r());
                    youtubeFormatViewModel3.F(equals);
                    if (equals) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                if (aq2Var instanceof qs7) {
                    YoutubeFormatUtils.a.b0((qs7) aq2Var, (VideoInfo) youtubeAllFormatFragment.k3().A().f(), youtubeFormatViewModel);
                    arrayList.add(Integer.valueOf(i));
                }
                i = i2;
            }
            this.b.i3().b.setSelected(k());
            for (Number number : arrayList) {
                notifyItemChanged(number.intValue());
            }
        }

        public final boolean k() {
            Object obj;
            boolean z;
            Iterator it2 = this.a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    aq2 aq2Var = (aq2) obj;
                    if (aq2Var instanceof YoutubeFormatViewModel) {
                        z = ((YoutubeFormatViewModel) aq2Var).z();
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            aq2 aq2Var2 = (aq2) obj;
            if (aq2Var2 != null) {
                this.b.j = (YoutubeFormatViewModel) aq2Var2;
            }
            if (aq2Var2 == null) {
                return false;
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: l */
        public void onBindViewHolder(e eVar, int i) {
            cr3.f(eVar, "holder");
            eVar.O((aq2) this.a.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: m */
        public e onCreateViewHolder(ViewGroup viewGroup, int i) {
            cr3.f(viewGroup, "parent");
            if (i != 0) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_all_list_item, viewGroup, false);
                                cr3.e(inflate, "from(parent.context)\n   …list_item, parent, false)");
                                return new d(this, inflate);
                            }
                            View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_choose_format_all_list_item_skeleton_loading, viewGroup, false);
                            cr3.e(inflate2, "from(parent.context)\n   …n_loading, parent, false)");
                            return new f(this, inflate2);
                        }
                        View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_subtitles, viewGroup, false);
                        cr3.e(inflate3, "from(parent.context).inf…subtitles, parent, false)");
                        return new g(this, inflate3);
                    }
                    View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_all_footer, viewGroup, false);
                    cr3.e(inflate4, "from(parent.context)\n   …ll_footer, parent, false)");
                    return new c(this, inflate4);
                }
                View inflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_sample_list_divider, viewGroup, false);
                cr3.e(inflate5, "from(parent.context)\n   …t_divider, parent, false)");
                return new b(this, inflate5);
            }
            View inflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_sample_list_title, viewGroup, false);
            cr3.e(inflate6, "from(parent.context)\n   …ist_title, parent, false)");
            return new C0391a(this, inflate6);
        }

        public final void n(List list, boolean z) {
            if (list != null) {
                YoutubeAllFormatFragment youtubeAllFormatFragment = this.b;
                if (!youtubeAllFormatFragment.s) {
                    g.e b2 = androidx.recyclerview.widget.g.b(new tp2(this.a, list));
                    cr3.e(b2, "calculateDiff(FormatDiffCallback(formats, it))");
                    this.a.clear();
                    this.a.addAll(list);
                    youtubeAllFormatFragment.i3().b.setSelected(k());
                    b2.c(this);
                    if (z) {
                        youtubeAllFormatFragment.t.removeCallbacks(youtubeAllFormatFragment.u);
                        youtubeAllFormatFragment.t.postDelayed(youtubeAllFormatFragment.u, 500L);
                        return;
                    }
                    return;
                }
                this.a.clear();
                this.a.addAll(list);
                youtubeAllFormatFragment.i3().b.setSelected(k());
                notifyDataSetChanged();
            }
        }

        public final void o() {
            int i = 0;
            for (Object obj : this.a) {
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                aq2 aq2Var = (aq2) obj;
                if (aq2Var instanceof qs7) {
                    ((qs7) aq2Var).d(1);
                    notifyItemChanged(i);
                }
                i = i2;
            }
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoginState.values().length];
            try {
                iArr[LoginState.NOT_LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginState.LOGIN_INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes3.dex */
    public static final class c extends ib7 {
        public c() {
        }

        @Override // o.ib7
        public void d() {
            if (no5.g()) {
                YoutubeAllFormatFragment.this.r3();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class d implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public d(vu2 vu2Var) {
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

    /* loaded from: classes3.dex */
    public static final class e implements bb9 {
        public e() {
        }

        @Override // o.bb9
        public void a(boolean z) {
            YoutubeAllFormatFragment.this.v3(z);
        }

        @Override // o.bb9
        public void b() {
            YoutubeAllFormatFragment.this.h.notifyDataSetChanged();
        }
    }

    private final void f3() {
        if (!no5.g()) {
            lo5.a().f(this, new a.C0382a().g(no5.e()).h(new c()).d(1).e(R.string.allow_files_access_to_save_downloaded_files).b(true).i(NativeAdPresenter.DOWNLOAD).a());
            return;
        }
        r3();
    }

    private final YtbUserAccountViewModel g3() {
        return (YtbUserAccountViewModel) this.n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChooseFormatAdRewardViewBinder h3() {
        return (ChooseFormatAdRewardViewBinder) this.k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final pq2 i3() {
        return (pq2) this.f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ab9 j3() {
        return (ab9) this.p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l3() {
        w3();
        f3();
    }

    private final void m3() {
        i3().c.setLayoutManager(new LinearLayoutManager(getContext()));
        i3().c.setAdapter(this.h);
        RecyclerView.ItemAnimator itemAnimator = i3().c.getItemAnimator();
        if (itemAnimator != null && (itemAnimator instanceof s)) {
            ((s) itemAnimator).W(false);
        }
        i3().b.setEnabled(true);
        i3().b.setSelected(false);
        ChooseFormatAdRewardViewBinder h3 = h3();
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        DownloadButton downloadButton = i3().b;
        cr3.e(downloadButton, "rootBinding.downloadButton");
        h3.q(requireContext, this, downloadButton).n(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$initView$2
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m112invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m112invoke() {
                YoutubeAllFormatFragment.this.o3();
            }
        }).r(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$initView$3
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Boolean invoke() {
                return Boolean.valueOf(!YoutubeAllFormatFragment.this.h.k());
            }
        }).p(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$initView$4
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m113invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m113invoke() {
                q48.l(YoutubeAllFormatFragment.this.getContext(), R.string.select_format_toast);
            }
        }).j(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$initView$5
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final VideoInfo invoke() {
                YoutubeFormatViewModel youtubeFormatViewModel = YoutubeAllFormatFragment.this.j;
                if (youtubeFormatViewModel != null) {
                    return youtubeFormatViewModel.q();
                }
                return null;
            }
        }).i(new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$initView$6
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Format invoke() {
                YoutubeFormatViewModel youtubeFormatViewModel = YoutubeAllFormatFragment.this.j;
                if (youtubeFormatViewModel != null) {
                    return youtubeFormatViewModel.b();
                }
                return null;
            }
        });
        YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
        youtubeFormatUtils.F();
        youtubeFormatUtils.b();
        k3().b();
        k3().g();
        j3().b();
        j3().g();
        this.h.n(j3().h(), false);
    }

    private final void n3() {
        getLifecycle().a(h3().h());
        ChooseFormatAdRewardViewBinder h3 = h3();
        DownloadButton downloadButton = i3().b;
        cr3.e(downloadButton, "rootBinding.downloadButton");
        h3.m(this, downloadButton);
        DownloadButton downloadButton2 = i3().b;
        cr3.e(downloadButton2, "rootBinding.downloadButton");
        h3.k(this, downloadButton2, this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o3() {
        String str;
        List o2;
        if (this.j != null) {
            if (!cr3.a(this.f395o, Boolean.TRUE)) {
                Bundle arguments = getArguments();
                if (arguments != null && (o2 = cn0.o(arguments)) != null) {
                    str = (String) o2.get(0);
                } else {
                    str = null;
                }
                if (k3().D(str)) {
                    DialogHelper.Companion companion = DialogHelper.a;
                    Context requireContext = requireContext();
                    cr3.e(requireContext, "requireContext()");
                    YoutubeChooseFormatViewModel k3 = k3();
                    String string = getString(R.string.the_video_may_be_unplayable);
                    cr3.e(string, "getString(com.wandoujia.…_video_may_be_unplayable)");
                    companion.p(requireContext, k3.y(string));
                    return;
                } else if (k3().E(str)) {
                    DialogHelper.Companion companion2 = DialogHelper.a;
                    Context requireContext2 = requireContext();
                    cr3.e(requireContext2, "requireContext()");
                    YoutubeChooseFormatViewModel k32 = k3();
                    String string2 = getString(R.string.the_video_may_be_unplayable);
                    cr3.e(string2, "getString(com.wandoujia.…_video_may_be_unplayable)");
                    companion2.q(requireContext2, k32.y(string2));
                    return;
                } else if (k3().C(str)) {
                    int i = b.a[YtbLoginStatusHelper.a.b().ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            t3(str, true);
                            return;
                        }
                    } else {
                        t3(str, false);
                        return;
                    }
                }
            }
            l3();
        }
    }

    public static final void p3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void q3(Throwable th) {
        ProductionEnv.logException("RxjavaExecuteException", th);
    }

    private final void t3(String str, boolean z) {
        DialogHelper.Companion companion = DialogHelper.a;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        DialogHelper.Companion.s(companion, requireContext, str, 0, false, new YoutubeAllFormatFragment$showLogin$1(this), new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$showLogin$2
            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m116invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m116invoke() {
                RxBus.d().f(1246);
            }
        }, z, "youtube_download", 12, null);
    }

    public static final void u3(YoutubeAllFormatFragment youtubeAllFormatFragment) {
        cr3.f(youtubeAllFormatFragment, "this$0");
        youtubeAllFormatFragment.s = true;
        youtubeAllFormatFragment.h.n(youtubeAllFormatFragment.j3().h(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v3(boolean z) {
        List h;
        if (!cr3.a(this.f395o, Boolean.TRUE) && (h = j3().h()) != null) {
            this.h.n(h, z);
        }
    }

    private final void w3() {
        YoutubeFormatViewModel youtubeFormatViewModel;
        YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
        youtubeFormatUtils.L(null);
        if (youtubeFormatUtils.A() && (youtubeFormatViewModel = this.j) != null) {
            if (youtubeFormatUtils.z()) {
                youtubeFormatUtils.L(youtubeFormatViewModel);
                youtubeFormatUtils.a0(0, youtubeFormatViewModel);
                youtubeFormatUtils.K(false);
            }
            SubtitleManager.a.x(youtubeFormatViewModel.b());
        }
    }

    public final YoutubeChooseFormatViewModel k3() {
        return (YoutubeChooseFormatViewModel) this.m.getValue();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g3().S().i(this, new d(new vu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$onCreate$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                if (num != null) {
                    YoutubeAllFormatFragment.this.k3().F(null);
                }
            }
        }));
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        return i3().b();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        k3().d();
        k3().c();
        j3().d();
        j3().c();
        qr7 qr7Var = this.q;
        if (qr7Var != null) {
            um6.a(qr7Var);
        }
        qr7 qr7Var2 = this.r;
        if (qr7Var2 != null) {
            um6.a(qr7Var2);
        }
        super.onDestroy();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        k3().e();
        j3().e();
        super.onPause();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        j3().f();
        k3().f();
        i3().b.setSelected(this.h.k());
        if (!this.i) {
            this.i = true;
            wn0.n(getArguments(), this.f395o);
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        rx.c g = RxBus.d().c(1245, 1272).g(RxBus.f);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$onViewCreated$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull RxBus.d dVar) {
                cr3.f(dVar, NotificationCompat.CATEGORY_EVENT);
                int i = dVar.a;
                if (i != 1245) {
                    if (i != 1272) {
                        return;
                    }
                    YoutubeAllFormatFragment.this.h.o();
                    return;
                }
                FragmentActivity activity = YoutubeAllFormatFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        };
        this.q = g.s0(new w3() { // from class: o.o89
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeAllFormatFragment.p3(vu2.this, obj);
            }
        }, new w3() { // from class: o.p89
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeAllFormatFragment.q3((Throwable) obj);
            }
        });
        m3();
        n3();
    }

    public final void r3() {
        final Bundle arguments;
        u3 u3Var;
        WeakReference weakReference = this.g;
        if (weakReference != null && (u3Var = (u3) weakReference.get()) != null) {
            u3Var.execute();
        }
        final YoutubeFormatViewModel youtubeFormatViewModel = this.j;
        if (youtubeFormatViewModel != null && (arguments = getArguments()) != null) {
            cr3.e(arguments, "arguments ?: return@run");
            arguments.putInt("downloadEventCode", 1245);
            final FragmentActivity activity = getActivity();
            if (activity != null) {
                cr3.e(activity, "it");
                youtubeFormatViewModel.A(activity, k24.a(this), arguments, new vu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$realDownload$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Boolean) obj).booleanValue());
                        return dd8.a;
                    }

                    public final void invoke(boolean z) {
                        if (z) {
                            Lifecycle lifecycle = YoutubeAllFormatFragment.this.getLifecycle();
                            cr3.e(lifecycle, "lifecycle");
                            final FragmentActivity fragmentActivity = activity;
                            LifecycleKtxKt.b(lifecycle, new tu2() { // from class: com.snaptube.plugin.extension.chooseformat.YoutubeAllFormatFragment$realDownload$1$1$1.1
                                {
                                    super(0);
                                }

                                @Override // o.tu2
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m114invoke();
                                    return dd8.a;
                                }

                                /* renamed from: invoke  reason: collision with other method in class */
                                public final void m114invoke() {
                                    FragmentActivity.this.finish();
                                }
                            });
                            Map i = cn0.i(arguments);
                            Object obj = i != null ? i.get("start_download_page_from") : null;
                            String str = obj instanceof String ? (String) obj : null;
                            FragmentActivity fragmentActivity2 = activity;
                            cr3.e(fragmentActivity2, "it");
                            StartDownloadEvent startDownloadEvent = new StartDownloadEvent(LifecycleKtxKt.d(fragmentActivity2), youtubeFormatViewModel.o(), str, youtubeFormatViewModel.y(), youtubeFormatViewModel.b(), arguments);
                            ProductionEnv.d("StartDownload", "SingleAllFormatActivity - " + startDownloadEvent);
                            RxBus.d().g(1134, startDownloadEvent);
                            RxBus.d().f(1246);
                            YoutubeFormatUtils.a.L(null);
                        }
                    }
                });
            }
        }
    }

    public final void s3(WeakReference weakReference) {
        this.g = weakReference;
    }
}
