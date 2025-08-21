package com.snaptube.plugin.extension.nonlifecycle;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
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
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.ethanhua.skeleton.shimmerlayout.ShimmerLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.permission.a;
import com.snaptube.player_guide.f;
import com.snaptube.plugin.extension.chooseformat.SingleAllFormatActivity;
import com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.BatchChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleContentUIViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.aq2;
import o.c61;
import o.cc7;
import o.cn0;
import o.cr3;
import o.dd8;
import o.ej0;
import o.i14;
import o.ib7;
import o.ik3;
import o.k24;
import o.k80;
import o.kt8;
import o.lo5;
import o.nf1;
import o.no5;
import o.o24;
import o.og8;
import o.oy2;
import o.q48;
import o.tp2;
import o.tu2;
import o.u3;
import o.vu0;
import o.vu2;
import o.wn0;
import o.xc7;
import o.yd7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b*\u0004\u0088\u0001\u0092\u0001\b&\u0018\u0000 \u009b\u00012\u00020\u0001:\u0004\u009c\u0001\u009d\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J)\u0010\u0015\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\bH&¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\bH&¢\u0006\u0004\b\"\u0010\u000bJ\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0004¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0004¢\u0006\u0004\b/\u0010\u0003J\r\u00100\u001a\u00020\u0004¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010!R\"\u00109\u001a\u0002028\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010I\u001a\u0004\u0018\u00010B8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010M\u001a\u0004\u0018\u00010B8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bJ\u0010D\u001a\u0004\bK\u0010F\"\u0004\bL\u0010HR$\u0010Q\u001a\u0004\u0018\u00010B8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bN\u0010D\u001a\u0004\bO\u0010F\"\u0004\bP\u0010HR$\u0010X\u001a\u0004\u0018\u00010\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010\\\u001a\u0004\u0018\u00010\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bY\u0010S\u001a\u0004\bZ\u0010U\"\u0004\b[\u0010WR\u0018\u0010`\u001a\u00060]R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010fR\u0016\u0010o\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010fR\u0016\u0010q\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010fR\u0016\u0010s\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010fR\u0016\u0010u\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010fR\u0018\u0010x\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u001e\u0010}\u001a\n\u0012\u0004\u0012\u00020z\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010fR\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R!\u0010\u0091\u0001\u001a\u00030\u008c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R!\u0010\u009a\u0001\u001a\u00030\u0096\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u008e\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009e\u0001"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment;", "Lcom/snaptube/plugin/extension/chooseformat/lifecycle/LifecycleFragment;", "<init>", "()V", "Lo/dd8;", "o3", "d3", "B3", "", "isAllFormatLoaded", "E3", "(Z)V", "show", "C3", "p3", "F3", "Landroid/content/Context;", "context", "Lo/c61;", "scope", "isFromPermissionRequest", "s3", "(Landroid/content/Context;Lo/c61;Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "l3", "k3", "()Z", "q3", "", "i3", "()Ljava/lang/String;", "z3", "onResume", "onDestroyView", "Lo/o24;", "B2", "()Lo/o24;", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatViewModel;", "f3", "()Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatViewModel;", "r3", "n3", "m3", "Landroidx/recyclerview/widget/RecyclerView;", com.snaptube.player_guide.c.a, "Landroidx/recyclerview/widget/RecyclerView;", "g3", "()Landroidx/recyclerview/widget/RecyclerView;", "u3", "(Landroidx/recyclerview/widget/RecyclerView;)V", "formatListview", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", "d", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", "j3", "()Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", "x3", "(Lcom/snaptube/plugin/extension/ins/view/DownloadButton;)V", "tvDownload", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "getTvMoreFormats", "()Landroid/widget/TextView;", "y3", "(Landroid/widget/TextView;)V", "tvMoreFormats", f.c, "getTvDownloadAsLabel", "setTvDownloadAsLabel", "tvDownloadAsLabel", "g", "getTvAll", "w3", "tvAll", h.a, "Landroid/view/View;", "getDividerLine", "()Landroid/view/View;", "t3", "(Landroid/view/View;)V", "dividerLine", "i", "getIvArrow", "v3", "ivArrow", "Lcom/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment$b;", "j", "Lcom/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment$b;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/SingleFormatViewModel;", CampaignEx.JSON_KEY_AD_K, "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/SingleFormatViewModel;", "selectedFormatViewModel", "l", "Z", "isBatchDownload", "", "m", "I", "downloadCount", "n", "reportedExposure", o.a, "rememberTempChoice", TtmlNode.TAG_P, "isFirstAnimShow", "q", "isAnimRunning", CampaignEx.JSON_KEY_AD_R, "isNeedNotifyData", "s", "Ljava/lang/String;", "sourceHost", "", "Lo/aq2;", "t", "Ljava/util/List;", "pendingFormatList", "u", "isAllFormatLoadedAnimationEnd", "Ljava/lang/Runnable;", "v", "Ljava/lang/Runnable;", "updateFormatsRunnable", "Landroid/os/Handler;", "w", "Landroid/os/Handler;", "handler", "com/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment$e", SnapAdConstants.KEY_X, "Lcom/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment$e;", "updateListener", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/SingleContentUIViewModel;", SnapAdConstants.KEY_Y, "Lo/i14;", "h3", "()Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/SingleContentUIViewModel;", "singleContentUIViewModel", "com/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment$d", "z", "Lcom/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment$d;", "firstAnimRunnable", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewBinder;", "A", "e3", "()Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewBinder;", "adRewardViewBinder", "B", "a", "b", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseSingleContentUIFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSingleContentUIFragment.kt\ncom/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,705:1\n1#2:706\n262#3,2:707\n262#3,2:709\n262#3,2:711\n262#3,2:713\n*S KotlinDebug\n*F\n+ 1 BaseSingleContentUIFragment.kt\ncom/snaptube/plugin/extension/nonlifecycle/BaseSingleContentUIFragment\n*L\n295#1:707,2\n296#1:709,2\n297#1:711,2\n298#1:713,2\n*E\n"})
/* loaded from: classes3.dex */
public abstract class BaseSingleContentUIFragment extends LifecycleFragment {
    public static final a B = new a(null);
    public RecyclerView c;
    public DownloadButton d;
    public TextView e;
    public TextView f;
    public TextView g;
    public View h;
    public View i;
    public SingleFormatViewModel k;
    public boolean l;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f398o;
    public boolean p;
    public boolean q;
    public boolean r;
    public String s;
    public List t;
    public boolean u;
    public final b j = new b(this, new ArrayList());
    public int m = 1;
    public final Runnable v = new Runnable() { // from class: o.v60
        @Override // java.lang.Runnable
        public final void run() {
            BaseSingleContentUIFragment.D3(BaseSingleContentUIFragment.this);
        }
    };
    public final Handler w = new Handler(Looper.getMainLooper());
    public final e x = new e();
    public final i14 y = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment$singleContentUIViewModel$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final SingleContentUIViewModel invoke() {
            boolean z;
            BaseSingleContentUIFragment.e eVar;
            BaseSingleContentUIFragment.e eVar2;
            Boolean p;
            Bundle arguments = BaseSingleContentUIFragment.this.getArguments();
            List o2 = arguments != null ? cn0.o(arguments) : null;
            Bundle arguments2 = BaseSingleContentUIFragment.this.getArguments();
            List c2 = arguments2 != null ? cn0.c(arguments2) : null;
            Bundle arguments3 = BaseSingleContentUIFragment.this.getArguments();
            List n = arguments3 != null ? cn0.n(arguments3) : null;
            Bundle arguments4 = BaseSingleContentUIFragment.this.getArguments();
            Long f = arguments4 != null ? cn0.f(arguments4) : null;
            BaseSingleContentUIFragment.this.s = (o2 == null || !(o2.isEmpty() ^ true)) ? null : og8.g((String) o2.get(0));
            BaseSingleContentUIFragment baseSingleContentUIFragment = BaseSingleContentUIFragment.this;
            Bundle arguments5 = baseSingleContentUIFragment.getArguments();
            baseSingleContentUIFragment.l = (arguments5 == null || (p = cn0.p(arguments5)) == null) ? false : p.booleanValue();
            BaseSingleContentUIFragment.this.m = o2 != null ? o2.size() : 1;
            z = BaseSingleContentUIFragment.this.l;
            if (!z) {
                BaseSingleContentUIFragment baseSingleContentUIFragment2 = BaseSingleContentUIFragment.this;
                ChooseFormatViewModel f3 = baseSingleContentUIFragment2.f3();
                String str = o2 != null ? (String) o2.get(0) : null;
                eVar2 = BaseSingleContentUIFragment.this.x;
                return new SingleChooseFormatViewModel(baseSingleContentUIFragment2, f3, str, f, eVar2);
            }
            ChooseFormatViewModel f32 = BaseSingleContentUIFragment.this.f3();
            eVar = BaseSingleContentUIFragment.this.x;
            return new BatchChooseFormatViewModel(f32, o2, c2, n, f, eVar);
        }
    });
    public final d z = new d();
    public final i14 A = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment$adRewardViewBinder$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ChooseFormatAdRewardViewBinder invoke() {
            return new ChooseFormatAdRewardViewBinder(BaseSingleContentUIFragment.this.getArguments());
        }
    });

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public final class b extends RecyclerView.Adapter {
        public final List a;
        public final /* synthetic */ BaseSingleContentUIFragment b;

        /* loaded from: classes3.dex */
        public final class a extends e {
            public final TextView b;
            public final /* synthetic */ b c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, View view) {
                super(bVar, view);
                cr3.f(view, "item");
                this.c = bVar;
                View findViewById = view.findViewById(R.id.type_name);
                cr3.e(findViewById, "item.findViewById(R.id.type_name)");
                this.b = (TextView) findViewById;
            }

            @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment.b.e
            public void O(aq2 aq2Var) {
                cr3.f(aq2Var, "viewModel");
                this.b.setText(this.itemView.getResources().getString(((ej0) aq2Var).b()));
            }
        }

        /* renamed from: com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment$b$b  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public final class C0393b extends e {
            public final /* synthetic */ b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0393b(b bVar, View view) {
                super(bVar, view);
                cr3.f(view, "item");
                this.b = bVar;
            }

            @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment.b.e
            public void O(aq2 aq2Var) {
                cr3.f(aq2Var, "viewModel");
            }
        }

        /* loaded from: classes3.dex */
        public final class c extends e {
            public final View b;
            public final SwitchCompat c;
            public final /* synthetic */ b d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, View view) {
                super(bVar, view);
                cr3.f(view, "item");
                this.d = bVar;
                View findViewById = view.findViewById(R.id.remember_container);
                cr3.e(findViewById, "item.findViewById(R.id.remember_container)");
                this.b = findViewById;
                View findViewById2 = view.findViewById(R.id.remember_switch);
                cr3.e(findViewById2, "item.findViewById(R.id.remember_switch)");
                SwitchCompat switchCompat = (SwitchCompat) findViewById2;
                this.c = switchCompat;
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.x60
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BaseSingleContentUIFragment.b.c.R(BaseSingleContentUIFragment.b.c.this, view2);
                    }
                });
                switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o.y60
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        BaseSingleContentUIFragment.b.c.S(BaseSingleContentUIFragment.b.c.this, compoundButton, z);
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

            private final void U(boolean z) {
                cc7.a.v(this.d.b.s, z);
            }

            @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment.b.e
            public void O(aq2 aq2Var) {
                cr3.f(aq2Var, "viewModel");
                this.c.setChecked(cc7.a.o(this.d.b.s));
            }
        }

        /* loaded from: classes3.dex */
        public final class d extends e {
            public final ImageView b;
            public final TextView c;
            public final TextView d;
            public final ImageView e;
            public final TextView f;
            public final TextView g;
            public ValueAnimator h;
            public final a i;
            public SingleFormatViewModel j;
            public final /* synthetic */ b k;

            /* loaded from: classes3.dex */
            public static final class a implements Animator.AnimatorListener {
                public a() {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    cr3.f(animator, "animation");
                    d.this.X();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    cr3.f(animator, "animation");
                    d.this.X();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    cr3.f(animator, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    cr3.f(animator, "animation");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(b bVar, View view) {
                super(bVar, view);
                cr3.f(view, "item");
                this.k = bVar;
                View findViewById = view.findViewById(R.id.type_icon);
                cr3.e(findViewById, "item.findViewById(R.id.type_icon)");
                this.b = (ImageView) findViewById;
                View findViewById2 = view.findViewById(R.id.title);
                cr3.e(findViewById2, "item.findViewById(R.id.title)");
                this.c = (TextView) findViewById2;
                View findViewById3 = view.findViewById(R.id.size);
                cr3.e(findViewById3, "item.findViewById(R.id.size)");
                this.d = (TextView) findViewById3;
                View findViewById4 = view.findViewById(R.id.check);
                cr3.e(findViewById4, "item.findViewById(R.id.check)");
                this.e = (ImageView) findViewById4;
                this.f = (TextView) view.findViewById(R.id.info);
                this.g = (TextView) view.findViewById(R.id.label);
                this.i = new a();
                view.setOnClickListener(new View.OnClickListener() { // from class: o.a70
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BaseSingleContentUIFragment.b.d.S(BaseSingleContentUIFragment.b.d.this, view2);
                    }
                });
            }

            public static final void S(d dVar, View view) {
                cr3.f(dVar, "this$0");
                dVar.W();
            }

            private final void W() {
                SingleFormatViewModel singleFormatViewModel = this.j;
                if (singleFormatViewModel != null) {
                    BaseSingleContentUIFragment baseSingleContentUIFragment = this.k.b;
                    cc7 cc7Var = cc7.a;
                    cc7Var.s(true);
                    baseSingleContentUIFragment.p = true;
                    if (!singleFormatViewModel.v()) {
                        baseSingleContentUIFragment.j.k(getLayoutPosition());
                        baseSingleContentUIFragment.k = singleFormatViewModel;
                        cc7Var.t(baseSingleContentUIFragment.s, singleFormatViewModel);
                    }
                }
            }

            public static final void Y(BaseSingleContentUIFragment baseSingleContentUIFragment, b bVar) {
                cr3.f(baseSingleContentUIFragment, "this$0");
                cr3.f(bVar, "this$1");
                List list = baseSingleContentUIFragment.t;
                if (list != null) {
                    bVar.r(list, true);
                }
            }

            public static final void a0(BaseSingleContentUIFragment baseSingleContentUIFragment, ValueAnimator valueAnimator, Ref$IntRef ref$IntRef, d dVar, ValueAnimator valueAnimator2) {
                cr3.f(baseSingleContentUIFragment, "this$0");
                cr3.f(ref$IntRef, "$preAnimatedValue");
                cr3.f(dVar, "this$1");
                cr3.f(valueAnimator2, "animation");
                boolean z = false;
                if (!FragmentKt.d(baseSingleContentUIFragment)) {
                    baseSingleContentUIFragment.q = false;
                    valueAnimator.cancel();
                    return;
                }
                Object animatedValue = valueAnimator2.getAnimatedValue();
                cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                if (ref$IntRef.element != intValue) {
                    View view = dVar.itemView;
                    if (intValue != 0) {
                        z = true;
                    }
                    view.setPressed(z);
                    ref$IntRef.element = intValue;
                }
            }

            @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment.b.e
            public void O(aq2 aq2Var) {
                SingleFormatViewModel singleFormatViewModel;
                int i;
                TextView textView;
                TextView textView2;
                cr3.f(aq2Var, "viewModel");
                this.itemView.setEnabled(!((Boolean) this.k.b.e3().h().d0().getValue()).booleanValue());
                this.c.setEnabled(!((Boolean) this.k.b.e3().h().d0().getValue()).booleanValue());
                if (aq2Var instanceof SingleFormatViewModel) {
                    singleFormatViewModel = (SingleFormatViewModel) aq2Var;
                } else {
                    singleFormatViewModel = null;
                }
                this.j = singleFormatViewModel;
                if (singleFormatViewModel != null) {
                    BaseSingleContentUIFragment baseSingleContentUIFragment = this.k.b;
                    ImageView imageView = this.b;
                    int q = singleFormatViewModel.q();
                    if (((Boolean) baseSingleContentUIFragment.e3().h().d0().getValue()).booleanValue()) {
                        i = R.color.content_weak;
                    } else {
                        i = R.color.content_main;
                    }
                    ik3.b(imageView, q, i);
                    this.c.setText(singleFormatViewModel.s());
                    String d = singleFormatViewModel.d();
                    int i2 = 0;
                    if (TextUtils.isEmpty(d)) {
                        this.d.setVisibility(8);
                    } else {
                        this.d.setVisibility(0);
                        this.d.setText(d);
                    }
                    String l = singleFormatViewModel.l();
                    if (l != null && (textView2 = this.f) != null) {
                        textView2.setText(l);
                    }
                    TextView textView3 = this.f;
                    if (textView3 != null) {
                        ViewExtKt.g(textView3, !TextUtils.isEmpty(l));
                    }
                    String m = singleFormatViewModel.m();
                    if (m != null && (textView = this.g) != null) {
                        textView.setText(m);
                    }
                    TextView textView4 = this.g;
                    if (textView4 != null) {
                        if (!(!TextUtils.isEmpty(m))) {
                            i2 = 8;
                        }
                        textView4.setVisibility(i2);
                    }
                    this.e.setSelected(singleFormatViewModel.v());
                    if (singleFormatViewModel.v()) {
                        baseSingleContentUIFragment.k = singleFormatViewModel;
                    }
                }
            }

            public final void V() {
                ValueAnimator valueAnimator = this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }

            public final void X() {
                this.k.b.g3().removeCallbacks(this.k.b.z);
                this.k.b.q = false;
                if (this.k.b.r) {
                    RecyclerView g3 = this.k.b.g3();
                    final b bVar = this.k;
                    final BaseSingleContentUIFragment baseSingleContentUIFragment = bVar.b;
                    g3.post(new Runnable() { // from class: o.b70
                        @Override // java.lang.Runnable
                        public final void run() {
                            BaseSingleContentUIFragment.b.d.Y(BaseSingleContentUIFragment.this, bVar);
                        }
                    });
                    this.k.b.r = false;
                }
                ValueAnimator valueAnimator = this.h;
                if (valueAnimator != null) {
                    valueAnimator.removeListener(this.i);
                }
            }

            public final void Z() {
                final Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = -1;
                final ValueAnimator ofInt = ValueAnimator.ofInt(1, 0, 1, 0);
                final BaseSingleContentUIFragment baseSingleContentUIFragment = this.k.b;
                ofInt.setDuration(1000L);
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.z60
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        BaseSingleContentUIFragment.b.d.a0(BaseSingleContentUIFragment.this, ofInt, ref$IntRef, this, valueAnimator);
                    }
                });
                ofInt.addListener(this.i);
                ofInt.start();
                this.h = ofInt;
            }
        }

        /* loaded from: classes3.dex */
        public abstract class e extends RecyclerView.a0 {
            public final /* synthetic */ b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(b bVar, View view) {
                super(view);
                cr3.f(view, "item");
                this.a = bVar;
            }

            public abstract void O(aq2 aq2Var);
        }

        /* loaded from: classes3.dex */
        public final class f extends e {
            public final View b;
            public final /* synthetic */ b c;

            /* loaded from: classes3.dex */
            public static final class a implements View.OnAttachStateChangeListener {
                public final /* synthetic */ ShimmerLayout a;

                public a(ShimmerLayout shimmerLayout) {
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
            public f(b bVar, View view) {
                super(bVar, view);
                cr3.f(view, "item");
                this.c = bVar;
                this.b = view;
                cr3.d(view, "null cannot be cast to non-null type com.ethanhua.skeleton.shimmerlayout.ShimmerLayout");
                ShimmerLayout shimmerLayout = (ShimmerLayout) view;
                shimmerLayout.addOnAttachStateChangeListener(new a(shimmerLayout));
            }

            @Override // com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment.b.e
            public void O(aq2 aq2Var) {
                cr3.f(aq2Var, "viewModel");
                View view = this.b;
                cr3.d(view, "null cannot be cast to non-null type com.ethanhua.skeleton.shimmerlayout.ShimmerLayout");
                yd7.a.e((ShimmerLayout) view);
            }
        }

        public b(BaseSingleContentUIFragment baseSingleContentUIFragment, List list) {
            cr3.f(list, "formats");
            this.b = baseSingleContentUIFragment;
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

        public final void k(int i) {
            String str;
            boolean z;
            Format b;
            ArrayList<Number> arrayList = new ArrayList();
            List list = this.a;
            BaseSingleContentUIFragment baseSingleContentUIFragment = this.b;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    vu0.s();
                }
                aq2 aq2Var = (aq2) obj;
                if (aq2Var instanceof SingleFormatViewModel) {
                    SingleFormatViewModel singleFormatViewModel = baseSingleContentUIFragment.k;
                    if (singleFormatViewModel != null && (b = singleFormatViewModel.b()) != null) {
                        str = b.getTag();
                    } else {
                        str = null;
                    }
                    SingleFormatViewModel singleFormatViewModel2 = (SingleFormatViewModel) aq2Var;
                    if (TextUtils.equals(str, singleFormatViewModel2.b().getTag())) {
                        arrayList.add(Integer.valueOf(i2));
                    }
                    if (i == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    singleFormatViewModel2.A(z);
                    if (z) {
                        arrayList.add(Integer.valueOf(i2));
                    }
                }
                i2 = i3;
            }
            this.b.j3().setSelected(l());
            for (Number number : arrayList) {
                notifyItemChanged(number.intValue());
            }
        }

        public final boolean l() {
            Object obj;
            boolean z;
            Iterator it2 = this.a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    aq2 aq2Var = (aq2) obj;
                    if (aq2Var instanceof SingleFormatViewModel) {
                        z = ((SingleFormatViewModel) aq2Var).v();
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
            if (!this.b.k3() && aq2Var2 != null) {
                this.b.k = (SingleFormatViewModel) aq2Var2;
            }
            if (aq2Var2 == null) {
                return false;
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: m */
        public void onBindViewHolder(e eVar, int i) {
            cr3.f(eVar, "holder");
            eVar.O((aq2) this.a.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: n */
        public void onBindViewHolder(e eVar, int i, List list) {
            Boolean bool;
            cr3.f(eVar, "holder");
            cr3.f(list, "payloads");
            super.onBindViewHolder(eVar, i, list);
            if ((eVar instanceof d) && (!list.isEmpty())) {
                Object obj = list.get(0);
                if (obj instanceof Boolean) {
                    bool = (Boolean) obj;
                } else {
                    bool = null;
                }
                if (cr3.a(bool, Boolean.TRUE)) {
                    ((d) eVar).Z();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: o */
        public e onCreateViewHolder(ViewGroup viewGroup, int i) {
            int i2;
            cr3.f(viewGroup, "parent");
            if (i != 0) {
                if (i != 5) {
                    if (i != 2) {
                        if (i != 3) {
                            if (this.b.k3()) {
                                i2 = R.layout.choose_format_sample_list_item;
                            } else {
                                i2 = R.layout.choose_format_all_list_item;
                            }
                            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false);
                            cr3.e(inflate, "from(parent.context)\n   …ate(resId, parent, false)");
                            return new d(this, inflate);
                        }
                        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_all_footer, viewGroup, false);
                        cr3.e(inflate2, "from(parent.context)\n   …ll_footer, parent, false)");
                        return new c(this, inflate2);
                    }
                    View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_sample_list_divider, viewGroup, false);
                    cr3.e(inflate3, "from(parent.context)\n   …t_divider, parent, false)");
                    return new C0393b(this, inflate3);
                }
                View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_choose_format_all_list_item_skeleton_loading, viewGroup, false);
                cr3.e(inflate4, "from(parent.context)\n   …n_loading, parent, false)");
                return new f(this, inflate4);
            }
            View inflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_sample_list_title, viewGroup, false);
            cr3.e(inflate5, "from(parent.context)\n   …ist_title, parent, false)");
            return new a(this, inflate5);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: p */
        public void onViewDetachedFromWindow(e eVar) {
            cr3.f(eVar, "holder");
            super.onViewDetachedFromWindow(eVar);
            if (eVar instanceof d) {
                ((d) eVar).V();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: q */
        public void onViewRecycled(e eVar) {
            cr3.f(eVar, "holder");
            super.onViewRecycled(eVar);
            if (eVar instanceof d) {
                ((d) eVar).V();
            }
        }

        public final void r(List list, boolean z) {
            this.b.t = null;
            if (!this.b.u && this.b.m3()) {
                g.e b = g.b(new tp2(this.a, list));
                cr3.e(b, "calculateDiff(FormatDiffCallback(formats, it))");
                this.a.clear();
                this.a.addAll(list);
                this.b.j3().setSelected(l());
                b.c(this);
                if (z) {
                    cc7.a.t(this.b.s, this.b.k);
                    this.b.w.removeCallbacks(this.b.v);
                    this.b.w.postDelayed(this.b.v, 800L);
                    return;
                }
                return;
            }
            this.a.clear();
            this.a.addAll(list);
            this.b.j3().setSelected(l());
            notifyDataSetChanged();
        }

        public final void s() {
            int i;
            Integer f2;
            if (!this.b.k3()) {
                q48.l(this.b.getContext(), R.string.select_format_toast);
            } else if (!this.b.q) {
                this.b.q = true;
                Iterator it2 = this.a.iterator();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i = -1;
                    if (it2.hasNext()) {
                        if (((aq2) it2.next()) instanceof SingleFormatViewModel) {
                            break;
                        }
                        i3++;
                    } else {
                        i3 = -1;
                        break;
                    }
                }
                if (i3 >= 0 && i3 < this.a.size()) {
                    notifyItemChanged(i3, Boolean.TRUE);
                    Object obj = this.a.get(i3);
                    cr3.d(obj, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel");
                    Integer f3 = ((SingleFormatViewModel) obj).r().f();
                    if (f3 == null || f3.intValue() != 1) {
                        return;
                    }
                    Iterator it3 = this.a.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        aq2 aq2Var = (aq2) it3.next();
                        if ((aq2Var instanceof SingleFormatViewModel) && (f2 = ((SingleFormatViewModel) aq2Var).r().f()) != null && f2.intValue() == 2) {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                    if (i >= 0 && i < this.a.size()) {
                        notifyItemChanged(i, Boolean.TRUE);
                    }
                }
            }
        }

        public final void t(List list, boolean z) {
            if (list != null) {
                BaseSingleContentUIFragment baseSingleContentUIFragment = this.b;
                if (baseSingleContentUIFragment.k3() && baseSingleContentUIFragment.j.getItemCount() > 1 && !baseSingleContentUIFragment.p && !baseSingleContentUIFragment.j.l()) {
                    baseSingleContentUIFragment.g3().postDelayed(baseSingleContentUIFragment.z, 500L);
                }
                if (baseSingleContentUIFragment.q) {
                    baseSingleContentUIFragment.r = true;
                    baseSingleContentUIFragment.t = list;
                    return;
                }
                r(list, z);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class c extends ib7 {
        public c() {
        }

        @Override // o.ib7
        public void d() {
            if (no5.g()) {
                BaseSingleContentUIFragment baseSingleContentUIFragment = BaseSingleContentUIFragment.this;
                baseSingleContentUIFragment.s3(baseSingleContentUIFragment.getActivity(), oy2.a, true);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!BaseSingleContentUIFragment.this.p && !BaseSingleContentUIFragment.this.q) {
                if (!FragmentKt.d(BaseSingleContentUIFragment.this)) {
                    BaseSingleContentUIFragment.this.q = false;
                    BaseSingleContentUIFragment.this.p = false;
                    return;
                }
                BaseSingleContentUIFragment.this.p = true;
                BaseSingleContentUIFragment.this.j.s();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class e implements xc7, k80 {
        public e() {
        }

        @Override // o.xc7
        public void a(boolean z) {
            BaseSingleContentUIFragment.this.E3(z);
        }

        @Override // o.xc7
        public void b() {
        }

        @Override // o.k80
        public void c() {
            BaseSingleContentUIFragment.this.E3(true);
        }
    }

    public static final void A3(BaseSingleContentUIFragment baseSingleContentUIFragment, View view) {
        cr3.f(baseSingleContentUIFragment, "this$0");
        baseSingleContentUIFragment.B3();
    }

    public static final void D3(BaseSingleContentUIFragment baseSingleContentUIFragment) {
        cr3.f(baseSingleContentUIFragment, "this$0");
        baseSingleContentUIFragment.u = true;
        baseSingleContentUIFragment.j.t(baseSingleContentUIFragment.h3().q(), true);
    }

    private final void d3() {
        Format format;
        SingleFormatViewModel singleFormatViewModel = this.k;
        if (singleFormatViewModel != null) {
            format = singleFormatViewModel.b();
        } else {
            format = null;
        }
        ProductionEnv.d("BaseSingleContentUIFragment", "doDownload - " + format);
        if (getActivity() == null) {
            return;
        }
        if (!no5.g()) {
            lo5.a().f(this, new a.C0382a().g(no5.e()).h(new c()).d(1).b(true).i(NativeAdPresenter.DOWNLOAD).a());
            return;
        }
        s3(getActivity(), k24.a(this), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChooseFormatAdRewardViewBinder e3() {
        return (ChooseFormatAdRewardViewBinder) this.A.getValue();
    }

    private final void o3() {
        ChooseFormatAdRewardViewBinder e3 = e3();
        e3.m(this, j3());
        e3.k(this, j3(), this.j);
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment
    public o24 B2() {
        return h3();
    }

    public final void B3() {
        u3 u3Var;
        this.f398o = true;
        this.p = true;
        cc7 cc7Var = cc7.a;
        cc7Var.b(this.s, f3());
        cc7Var.t(this.s, this.k);
        ChooseFormatFragment chooseFormatFragment = (ChooseFormatFragment) getParentFragment();
        SingleAllFormatActivity.a aVar = SingleAllFormatActivity.i;
        if (chooseFormatFragment != null) {
            u3Var = chooseFormatFragment.I2();
        } else {
            u3Var = null;
        }
        aVar.b(u3Var);
        Context context = getContext();
        if (context != null) {
            Intent a2 = aVar.a(context, cn0.j(getArguments()));
            Bundle arguments = getArguments();
            if (arguments != null) {
                a2.replaceExtras(arguments);
            }
            a2.putExtra("key.host_type", "host_type_other");
            NavigationManager.q1(context, a2);
        }
    }

    public final void C3(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.h;
        int i4 = 8;
        if (view != null) {
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            view.setVisibility(i3);
        }
        TextView textView = this.e;
        if (textView != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
        }
        View view2 = this.i;
        if (view2 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view2.setVisibility(i);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            if (z) {
                i4 = 0;
            }
            textView2.setVisibility(i4);
        }
    }

    public final void E3(boolean z) {
        List k = h3().k();
        if (k != null && !k.isEmpty()) {
            g3().setVisibility(0);
            RecyclerView.Adapter adapter = g3().getAdapter();
            if (adapter != null) {
                cr3.d(adapter, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment.FormatAdapter");
                ((b) adapter).t(k, z);
            }
        } else {
            g3().setVisibility(8);
        }
        if (!h3().l()) {
            cc7.a.b(this.s, null);
        }
        C3(h3().l());
    }

    public final void F3() {
        SingleFormatViewModel singleFormatViewModel;
        cc7 cc7Var = cc7.a;
        if (cc7Var.o(this.s) && (singleFormatViewModel = this.k) != null && (cc7Var.l(this.s) == null || cc7Var.k())) {
            cc7Var.w(this.s, singleFormatViewModel.b());
            cc7Var.s(false);
        }
        cc7Var.h(this.s);
    }

    public final ChooseFormatViewModel f3() {
        LifecycleFragment lifecycleFragment;
        if (k3()) {
            Fragment parentFragment = getParentFragment();
            ChooseFormatViewModel chooseFormatViewModel = null;
            if (parentFragment instanceof LifecycleFragment) {
                lifecycleFragment = (LifecycleFragment) parentFragment;
            } else {
                lifecycleFragment = null;
            }
            if (lifecycleFragment != null) {
                o24 a2 = kt8.a(lifecycleFragment);
                if (a2 instanceof ChooseFormatViewModel) {
                    chooseFormatViewModel = (ChooseFormatViewModel) a2;
                }
            }
            cc7.a.b(this.s, chooseFormatViewModel);
            return chooseFormatViewModel;
        }
        return cc7.a.i(this.s);
    }

    public final RecyclerView g3() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            return recyclerView;
        }
        cr3.w("formatListview");
        return null;
    }

    public final SingleContentUIViewModel h3() {
        return (SingleContentUIViewModel) this.y.getValue();
    }

    public final String i3() {
        return this.s;
    }

    public final DownloadButton j3() {
        DownloadButton downloadButton = this.d;
        if (downloadButton != null) {
            return downloadButton;
        }
        cr3.w("tvDownload");
        return null;
    }

    public abstract boolean k3();

    public abstract void l3();

    public boolean m3() {
        return false;
    }

    public final void n3() {
        this.j.notifyDataSetChanged();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getLifecycle().a(e3().h());
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        cc7 cc7Var = cc7.a;
        cc7Var.b(this.s, null);
        if (!k3() || !this.f398o) {
            cc7Var.h(this.s);
        }
        g3().removeCallbacks(this.z);
        this.w.removeCallbacks(this.v);
        super.onDestroyView();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        LiveData G;
        List o2;
        super.onResume();
        if (this.f398o) {
            this.f398o = false;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            ((ChooseFormatFragment) parentFragment).Q3();
        }
        if (!this.n) {
            this.n = true;
            Bundle arguments = getArguments();
            VideoInfo videoInfo = null;
            if (arguments != null && (o2 = cn0.o(arguments)) != null) {
                str = (String) o2.get(0);
            } else {
                str = null;
            }
            Bundle arguments2 = getArguments();
            ChooseFormatViewModel f3 = f3();
            if (f3 != null && (G = f3.G()) != null) {
                videoInfo = (VideoInfo) G.f();
            }
            wn0.k(str, arguments2, videoInfo, Boolean.valueOf(this.l));
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        z3();
        o3();
    }

    public final void p3() {
        F3();
        d3();
    }

    public abstract void q3(boolean z);

    public final void r3() {
        this.j.t(h3().q(), true);
    }

    public final void s3(final Context context, c61 c61Var, final boolean z) {
        final Bundle arguments;
        u3 I2;
        ChooseFormatFragment chooseFormatFragment = (ChooseFormatFragment) getParentFragment();
        if (chooseFormatFragment != null && (I2 = chooseFormatFragment.I2()) != null) {
            I2.execute();
        }
        final SingleFormatViewModel singleFormatViewModel = this.k;
        if (singleFormatViewModel != null && (arguments = getArguments()) != null) {
            cr3.e(arguments, "arguments ?: return@run");
            arguments.putInt("downloadEventCode", 1246);
            if (context != null) {
                singleFormatViewModel.w(context, c61Var, arguments, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment$realDownload$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Boolean) obj).booleanValue());
                        return dd8.a;
                    }

                    public final void invoke(boolean z2) {
                        if (z2) {
                            cc7.a.h(BaseSingleContentUIFragment.this.s);
                            BaseSingleContentUIFragment.this.q3(z);
                            BaseSingleContentUIFragment.this.e3().o();
                            StartDownloadAdViewModel.y(arguments);
                            Map i = cn0.i(arguments);
                            Object obj = i != null ? i.get("start_download_page_from") : null;
                            StartDownloadEvent startDownloadEvent = new StartDownloadEvent(LifecycleKtxKt.d(context), singleFormatViewModel.n(), obj instanceof String ? (String) obj : null, singleFormatViewModel.o(), singleFormatViewModel.b(), arguments);
                            ProductionEnv.d("StartDownload", "YoutubeFormatViewModel - " + startDownloadEvent);
                            RxBus.d().g(1134, startDownloadEvent);
                        }
                    }
                });
            }
        }
    }

    public final void t3(View view) {
        this.h = view;
    }

    public final void u3(RecyclerView recyclerView) {
        cr3.f(recyclerView, "<set-?>");
        this.c = recyclerView;
    }

    public final void v3(View view) {
        this.i = view;
    }

    public final void w3(TextView textView) {
        this.g = textView;
    }

    public final void x3(DownloadButton downloadButton) {
        cr3.f(downloadButton, "<set-?>");
        this.d = downloadButton;
    }

    public final void y3(TextView textView) {
        this.e = textView;
    }

    public void z3() {
        l3();
        g3().setLayoutManager(new LinearLayoutManager(getContext()));
        g3().setAdapter(this.j);
        TextView textView = this.e;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: o.w60
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseSingleContentUIFragment.A3(BaseSingleContentUIFragment.this, view);
                }
            });
        }
        ChooseFormatAdRewardViewBinder e3 = e3();
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        e3.q(requireContext, this, j3()).n(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment$setupView$2
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m118invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m118invoke() {
                BaseSingleContentUIFragment.this.p3();
            }
        }).r(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment$setupView$3
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Boolean invoke() {
                return Boolean.valueOf(!BaseSingleContentUIFragment.this.j.l());
            }
        }).p(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment$setupView$4
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m119invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m119invoke() {
                BaseSingleContentUIFragment.this.j.s();
            }
        }).j(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment$setupView$5
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final VideoInfo invoke() {
                SingleFormatViewModel singleFormatViewModel = BaseSingleContentUIFragment.this.k;
                if (singleFormatViewModel != null) {
                    return singleFormatViewModel.o();
                }
                return null;
            }
        }).i(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.BaseSingleContentUIFragment$setupView$6
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Format invoke() {
                SingleFormatViewModel singleFormatViewModel = BaseSingleContentUIFragment.this.k;
                if (singleFormatViewModel != null) {
                    return singleFormatViewModel.b();
                }
                return null;
            }
        });
        if (this.l && this.m > 1) {
            TextView textView2 = this.f;
            if (textView2 != null) {
                Resources resources = getResources();
                int i = this.m;
                textView2.setText(resources.getQuantityString(R.plurals.download_videos_as, i, Integer.valueOf(i)));
                return;
            }
            return;
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setText(getString(R.string.download_as));
        }
    }
}
