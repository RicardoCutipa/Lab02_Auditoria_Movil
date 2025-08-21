package com.snaptube.plugin.extension.nonlifecycle;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.permission.a;
import com.snaptube.plugin.extension.chooseformat.SingleAllFormatActivity;
import com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment;
import com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager;
import com.snaptube.plugin.extension.ins.view.DownloadButton;
import com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatFragment;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewBinder;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeSingleChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.StartDownloadEvent;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import com.snaptube.premium.LoginState;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.controller.BaseSpaceTipDialogHelper;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.utils.LifecycleKtxKt;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.ab9;
import o.ai;
import o.aq2;
import o.bb9;
import o.cn0;
import o.cr3;
import o.dd8;
import o.do0;
import o.dq2;
import o.ej0;
import o.i14;
import o.ib7;
import o.ik3;
import o.k24;
import o.kt8;
import o.lo5;
import o.m03;
import o.nf1;
import o.no5;
import o.o24;
import o.pu6;
import o.qr7;
import o.sp2;
import o.tu2;
import o.u3;
import o.um6;
import o.vu0;
import o.vu2;
import o.w3;
import o.wn0;
import o.wq7;
import o.wu0;
import o.xn0;
import o.yh;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002Et\u0018\u0000 |2\u00020\u0001:\u0002}~B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J!\u0010\u000f\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0003J!\u0010\u0018\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020-2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u0010\u0003R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0018\u0010A\u001a\u00060>R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010K\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0016\u0010R\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010MR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010MR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010:\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010:\u001a\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010h\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010eR\u0016\u0010j\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010MR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001e\u0010s\u001a\n\u0012\u0004\u0012\u00020p\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010{\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010z¨\u0006\u007f"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/YoutubeContentUIFragment;", "Lcom/snaptube/plugin/extension/chooseformat/lifecycle/LifecycleFragment;", "<init>", "()V", "Lo/dd8;", "u3", "r3", "F3", "G3", "y3", "x3", "", "url", "", "loginExpired", "E3", "(Ljava/lang/String;Z)V", "q3", "H3", "k3", "l3", "Landroid/content/Context;", "context", "isFromPermissionRequest", "z3", "(Landroid/content/Context;Z)V", "", "needSpace", "t3", "(J)Z", "Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatViewModel;", "n3", "()Lcom/snaptube/plugin/extension/nonlifecycle/root/ChooseFormatViewModel;", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/YoutubeFormatViewModel;", GuardianManager.MODEL, "D3", "(Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/YoutubeFormatViewModel;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lo/o24;", "B2", "()Lo/o24;", "onResume", "onDestroyView", "Lo/xn0;", com.snaptube.player_guide.c.a, "Lo/i14;", "o3", "()Lo/xn0;", "rootBinding", "Lcom/snaptube/plugin/extension/nonlifecycle/YoutubeContentUIFragment$b;", "d", "Lcom/snaptube/plugin/extension/nonlifecycle/YoutubeContentUIFragment$b;", PubnativeInsightCrashModel.ERROR_ADAPTER, "e", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/YoutubeFormatViewModel;", "selectedFormatViewModel", "com/snaptube/plugin/extension/nonlifecycle/YoutubeContentUIFragment$g", com.snaptube.player_guide.f.c, "Lcom/snaptube/plugin/extension/nonlifecycle/YoutubeContentUIFragment$g;", "updateListener", "g", "Ljava/lang/Boolean;", "isBatchDownload", h.a, "Z", "isFirstAnimShow", "i", "isAnimRunning", "j", "isNeedNotifyData", "", CampaignEx.JSON_KEY_AD_K, "I", "downloadCount", "l", "rememberTempChoice", "Lo/ab9;", "m", "p3", "()Lo/ab9;", "singleContentUIViewModel", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewBinder;", "n", "m3", "()Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/ChooseFormatAdRewardViewBinder;", "adRewardViewBinder", "Lo/qr7;", o.a, "Lo/qr7;", "downloadCloseSubscription", TtmlNode.TAG_P, "ytbLoginSubscription", "q", "reportedExposure", "Lcom/snaptube/premium/controller/BaseSpaceTipDialogHelper;", CampaignEx.JSON_KEY_AD_R, "Lcom/snaptube/premium/controller/BaseSpaceTipDialogHelper;", "baseSpaceTipDialogHelper", "", "Lo/aq2;", "s", "Ljava/util/List;", "pendingFormatList", "com/snaptube/plugin/extension/nonlifecycle/YoutubeContentUIFragment$f", "t", "Lcom/snaptube/plugin/extension/nonlifecycle/YoutubeContentUIFragment$f;", "firstAnimRunnable", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", "u", "Lcom/snaptube/plugin/extension/ins/view/DownloadButton;", "tvDownload", "v", "a", "b", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nYoutubeContentUIFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YoutubeContentUIFragment.kt\ncom/snaptube/plugin/extension/nonlifecycle/YoutubeContentUIFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,715:1\n262#2,2:716\n262#2,2:718\n1#3:720\n1549#4:721\n1620#4,3:722\n*S KotlinDebug\n*F\n+ 1 YoutubeContentUIFragment.kt\ncom/snaptube/plugin/extension/nonlifecycle/YoutubeContentUIFragment\n*L\n206#1:716,2\n211#1:718,2\n448#1:721\n448#1:722,3\n*E\n"})
/* loaded from: classes3.dex */
public final class YoutubeContentUIFragment extends LifecycleFragment {
    public static final a v = new a(null);
    public YoutubeFormatViewModel e;
    public Boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean l;

    /* renamed from: o  reason: collision with root package name */
    public qr7 f399o;
    public qr7 p;
    public boolean q;
    public BaseSpaceTipDialogHelper r;
    public List s;
    public DownloadButton u;
    public final i14 c = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$rootBinding$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final xn0 invoke() {
            return xn0.c(YoutubeContentUIFragment.this.getLayoutInflater());
        }
    });
    public final b d = new b(this, new ArrayList());
    public final g f = new g();
    public int k = 1;
    public final i14 m = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$singleContentUIViewModel$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ab9 invoke() {
            YoutubeContentUIFragment.g gVar;
            ChooseFormatViewModel n3;
            YoutubeContentUIFragment.g gVar2;
            Boolean p;
            Long f2;
            Bundle arguments = YoutubeContentUIFragment.this.getArguments();
            List o2 = arguments != null ? cn0.o(arguments) : null;
            Bundle arguments2 = YoutubeContentUIFragment.this.getArguments();
            List n = arguments2 != null ? cn0.n(arguments2) : null;
            Bundle arguments3 = YoutubeContentUIFragment.this.getArguments();
            List c2 = arguments3 != null ? cn0.c(arguments3) : null;
            Bundle arguments4 = YoutubeContentUIFragment.this.getArguments();
            long longValue = (arguments4 == null || (f2 = cn0.f(arguments4)) == null) ? 0L : f2.longValue();
            Bundle arguments5 = YoutubeContentUIFragment.this.getArguments();
            boolean booleanValue = (arguments5 == null || (p = cn0.p(arguments5)) == null) ? false : p.booleanValue();
            YoutubeContentUIFragment.this.g = Boolean.valueOf(booleanValue);
            YoutubeContentUIFragment.this.k = o2 != null ? o2.size() : 1;
            if (booleanValue) {
                gVar = YoutubeContentUIFragment.this.f;
                return new YoutubeBatchChooseFormatViewModel(o2, n, c2, longValue, gVar, 0);
            }
            YoutubeContentUIFragment youtubeContentUIFragment = YoutubeContentUIFragment.this;
            n3 = youtubeContentUIFragment.n3();
            LiveData G = n3 != null ? n3.G() : null;
            String str = o2 != null ? (String) o2.get(0) : null;
            gVar2 = YoutubeContentUIFragment.this.f;
            return new YoutubeSingleChooseFormatViewModel(youtubeContentUIFragment, G, str, longValue, gVar2, 0);
        }
    });
    public final i14 n = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$adRewardViewBinder$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ChooseFormatAdRewardViewBinder invoke() {
            return new ChooseFormatAdRewardViewBinder(YoutubeContentUIFragment.this.getArguments());
        }
    });
    public final f t = new f();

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
        public final /* synthetic */ YoutubeContentUIFragment b;

        /* loaded from: classes3.dex */
        public final class a extends c {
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

            @Override // com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment.b.c
            public void O(aq2 aq2Var) {
                cr3.f(aq2Var, "viewModel");
                this.b.setText(this.itemView.getResources().getString(((ej0) aq2Var).b()));
            }
        }

        /* renamed from: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$b$b  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public final class C0394b extends c {
            public final ImageView b;
            public final TextView c;
            public final TextView d;
            public final ImageView e;
            public ValueAnimator f;
            public final a g;
            public YoutubeFormatViewModel h;
            public final /* synthetic */ b i;

            /* renamed from: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$b$b$a */
            /* loaded from: classes3.dex */
            public static final class a implements Animator.AnimatorListener {
                public a() {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    cr3.f(animator, "animation");
                    C0394b.this.X();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    cr3.f(animator, "animation");
                    C0394b.this.X();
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
            public C0394b(b bVar, View view) {
                super(bVar, view);
                cr3.f(view, "item");
                this.i = bVar;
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
                this.g = new a();
                view.setOnClickListener(new View.OnClickListener() { // from class: o.k99
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        YoutubeContentUIFragment.b.C0394b.S(YoutubeContentUIFragment.b.C0394b.this, view2);
                    }
                });
            }

            public static final void S(C0394b c0394b, View view) {
                cr3.f(c0394b, "this$0");
                c0394b.W();
            }

            private final void W() {
                YoutubeFormatViewModel youtubeFormatViewModel = this.h;
                if (youtubeFormatViewModel != null) {
                    YoutubeContentUIFragment youtubeContentUIFragment = this.i.b;
                    YoutubeFormatUtils.a.K(true);
                    if (!youtubeFormatViewModel.z()) {
                        youtubeContentUIFragment.h = true;
                        youtubeContentUIFragment.d.k(youtubeFormatViewModel.r());
                        youtubeContentUIFragment.D3(youtubeFormatViewModel);
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void X() {
                this.i.b.o3().e.removeCallbacks(this.i.b.t);
                this.i.b.i = false;
                if (this.i.b.j) {
                    RecyclerView recyclerView = this.i.b.o3().e;
                    final b bVar = this.i;
                    final YoutubeContentUIFragment youtubeContentUIFragment = bVar.b;
                    recyclerView.post(new Runnable() { // from class: o.l99
                        @Override // java.lang.Runnable
                        public final void run() {
                            YoutubeContentUIFragment.b.C0394b.Y(YoutubeContentUIFragment.this, bVar);
                        }
                    });
                    this.i.b.j = false;
                }
                ValueAnimator valueAnimator = this.f;
                if (valueAnimator != null) {
                    valueAnimator.removeListener(this.g);
                }
            }

            public static final void Y(YoutubeContentUIFragment youtubeContentUIFragment, b bVar) {
                cr3.f(youtubeContentUIFragment, "this$0");
                cr3.f(bVar, "this$1");
                List list = youtubeContentUIFragment.s;
                if (list != null) {
                    bVar.r(list);
                }
            }

            public static final void a0(YoutubeContentUIFragment youtubeContentUIFragment, ValueAnimator valueAnimator, Ref$IntRef ref$IntRef, C0394b c0394b, ValueAnimator valueAnimator2) {
                cr3.f(youtubeContentUIFragment, "this$0");
                cr3.f(ref$IntRef, "$preAnimatedValue");
                cr3.f(c0394b, "this$1");
                cr3.f(valueAnimator2, "animation");
                boolean z = false;
                if (!FragmentKt.d(youtubeContentUIFragment)) {
                    youtubeContentUIFragment.i = false;
                    valueAnimator.cancel();
                    return;
                }
                Object animatedValue = valueAnimator2.getAnimatedValue();
                cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                if (ref$IntRef.element != intValue) {
                    View view = c0394b.itemView;
                    if (intValue != 0) {
                        z = true;
                    }
                    view.setPressed(z);
                    ref$IntRef.element = intValue;
                }
            }

            @Override // com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment.b.c
            public void O(aq2 aq2Var) {
                YoutubeFormatViewModel youtubeFormatViewModel;
                int i;
                String v;
                cr3.f(aq2Var, "viewModel");
                this.itemView.setEnabled(!((Boolean) this.i.b.m3().h().d0().getValue()).booleanValue());
                this.c.setEnabled(!((Boolean) this.i.b.m3().h().d0().getValue()).booleanValue());
                if (aq2Var instanceof YoutubeFormatViewModel) {
                    youtubeFormatViewModel = (YoutubeFormatViewModel) aq2Var;
                } else {
                    youtubeFormatViewModel = null;
                }
                this.h = youtubeFormatViewModel;
                if (youtubeFormatViewModel != null) {
                    YoutubeContentUIFragment youtubeContentUIFragment = this.i.b;
                    youtubeFormatViewModel.E(0);
                    ImageView imageView = this.b;
                    int s = youtubeFormatViewModel.s();
                    if (((Boolean) youtubeContentUIFragment.m3().h().d0().getValue()).booleanValue()) {
                        i = R.color.content_weak;
                    } else {
                        i = R.color.content_soft;
                    }
                    ik3.b(imageView, s, i);
                    String d = youtubeFormatViewModel.d();
                    String r = youtubeFormatViewModel.r();
                    YoutubeCodec j = sp2.j(r);
                    TextView textView = this.c;
                    YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
                    if (!youtubeFormatUtils.y(j) && wq7.A(d)) {
                        v = dq2.u(j);
                    } else if (youtubeFormatUtils.M(r)) {
                        v = dq2.a(j);
                    } else {
                        v = dq2.v(j);
                    }
                    textView.setText(v);
                    if (TextUtils.isEmpty(d)) {
                        this.d.setVisibility(8);
                    } else {
                        this.d.setText(d);
                    }
                    this.e.setSelected(youtubeFormatViewModel.z());
                    if (youtubeFormatViewModel.z()) {
                        youtubeContentUIFragment.e = youtubeFormatViewModel;
                    }
                }
            }

            public final void V() {
                ValueAnimator valueAnimator = this.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }

            public final void Z() {
                final Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = -1;
                final ValueAnimator ofInt = ValueAnimator.ofInt(1, 0, 1, 0);
                final YoutubeContentUIFragment youtubeContentUIFragment = this.i.b;
                ofInt.setDuration(1000L);
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.j99
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        YoutubeContentUIFragment.b.C0394b.a0(YoutubeContentUIFragment.this, ofInt, ref$IntRef, this, valueAnimator);
                    }
                });
                ofInt.addListener(this.g);
                ofInt.start();
                this.f = ofInt;
            }
        }

        /* loaded from: classes3.dex */
        public abstract class c extends RecyclerView.a0 {
            public final /* synthetic */ b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, View view) {
                super(view);
                cr3.f(view, "item");
                this.a = bVar;
            }

            public abstract void O(aq2 aq2Var);
        }

        public b(YoutubeContentUIFragment youtubeContentUIFragment, List list) {
            cr3.f(list, "formats");
            this.b = youtubeContentUIFragment;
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

        public final void k(String str) {
            DownloadButton downloadButton;
            ArrayList<Number> arrayList = new ArrayList();
            List list = this.a;
            YoutubeContentUIFragment youtubeContentUIFragment = this.b;
            Iterator it2 = list.iterator();
            int i = 0;
            while (true) {
                downloadButton = null;
                String str2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                aq2 aq2Var = (aq2) next;
                if (aq2Var instanceof YoutubeFormatViewModel) {
                    YoutubeFormatViewModel youtubeFormatViewModel = youtubeContentUIFragment.e;
                    if (youtubeFormatViewModel != null) {
                        str2 = youtubeFormatViewModel.r();
                    }
                    YoutubeFormatViewModel youtubeFormatViewModel2 = (YoutubeFormatViewModel) aq2Var;
                    if (TextUtils.equals(str2, youtubeFormatViewModel2.r())) {
                        arrayList.add(Integer.valueOf(i));
                    }
                    boolean equals = TextUtils.equals(str, youtubeFormatViewModel2.r());
                    youtubeFormatViewModel2.F(equals);
                    if (equals) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                i = i2;
            }
            DownloadButton downloadButton2 = this.b.u;
            if (downloadButton2 == null) {
                cr3.w("tvDownload");
            } else {
                downloadButton = downloadButton2;
            }
            downloadButton.setSelected(l());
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
            if (obj == null) {
                return false;
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: m */
        public void onBindViewHolder(c cVar, int i) {
            cr3.f(cVar, "holder");
            cVar.O((aq2) this.a.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: n */
        public void onBindViewHolder(c cVar, int i, List list) {
            Boolean bool;
            cr3.f(cVar, "holder");
            cr3.f(list, "payloads");
            super.onBindViewHolder(cVar, i, list);
            if ((cVar instanceof C0394b) && (!list.isEmpty())) {
                Object obj = list.get(0);
                if (obj instanceof Boolean) {
                    bool = (Boolean) obj;
                } else {
                    bool = null;
                }
                if (cr3.a(bool, Boolean.TRUE)) {
                    ((C0394b) cVar).Z();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: o */
        public c onCreateViewHolder(ViewGroup viewGroup, int i) {
            cr3.f(viewGroup, "parent");
            if (i == 0) {
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_sample_list_title, viewGroup, false);
                cr3.e(inflate, "from(parent.context)\n   …ist_title, parent, false)");
                return new a(this, inflate);
            }
            View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.choose_format_sample_list_item, viewGroup, false);
            cr3.e(inflate2, "from(parent.context)\n   …list_item, parent, false)");
            return new C0394b(this, inflate2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: p */
        public void onViewDetachedFromWindow(c cVar) {
            cr3.f(cVar, "holder");
            super.onViewDetachedFromWindow(cVar);
            if (cVar instanceof C0394b) {
                ((C0394b) cVar).V();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: q */
        public void onViewRecycled(c cVar) {
            cr3.f(cVar, "holder");
            super.onViewRecycled(cVar);
            if (cVar instanceof C0394b) {
                ((C0394b) cVar).V();
            }
        }

        public final void r(List list) {
            Object obj;
            String str;
            DownloadButton downloadButton = null;
            this.b.s = null;
            this.a.clear();
            this.a.addAll(list);
            if (this.b.e != null && !this.b.l) {
                List list2 = this.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (obj2 instanceof YoutubeFormatViewModel) {
                        arrayList.add(obj2);
                    }
                }
                YoutubeContentUIFragment youtubeContentUIFragment = this.b;
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        String r = ((YoutubeFormatViewModel) obj).r();
                        YoutubeFormatViewModel youtubeFormatViewModel = youtubeContentUIFragment.e;
                        if (youtubeFormatViewModel != null) {
                            str = youtubeFormatViewModel.r();
                        } else {
                            str = null;
                        }
                        if (cr3.a(r, str)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                YoutubeFormatViewModel youtubeFormatViewModel2 = (YoutubeFormatViewModel) obj;
                if (youtubeFormatViewModel2 != null) {
                    YoutubeContentUIFragment youtubeContentUIFragment2 = this.b;
                    youtubeFormatViewModel2.F(true);
                    youtubeContentUIFragment2.D3(youtubeFormatViewModel2);
                }
            }
            DownloadButton downloadButton2 = this.b.u;
            if (downloadButton2 == null) {
                cr3.w("tvDownload");
            } else {
                downloadButton = downloadButton2;
            }
            downloadButton.setSelected(l());
            this.b.d.notifyDataSetChanged();
        }

        public final void s() {
            if (!this.b.i) {
                this.b.i = true;
                Boolean bool = Boolean.TRUE;
                notifyItemChanged(1, bool);
                if (this.b.d.getItemCount() > 4) {
                    notifyItemChanged(4, bool);
                }
            }
        }

        public final void t(List list) {
            if (list != null) {
                YoutubeContentUIFragment youtubeContentUIFragment = this.b;
                if (youtubeContentUIFragment.d.getItemCount() > 1 && !youtubeContentUIFragment.h && !youtubeContentUIFragment.d.l()) {
                    youtubeContentUIFragment.o3().e.postDelayed(youtubeContentUIFragment.t, 500L);
                }
                if (youtubeContentUIFragment.i) {
                    youtubeContentUIFragment.j = true;
                    youtubeContentUIFragment.s = list;
                    return;
                }
                r(list);
            }
        }
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class c {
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
    public static final class d extends ib7 {
        public d() {
        }

        @Override // o.ib7
        public void d() {
            if (no5.c()) {
                m03.b0().m();
                YoutubeContentUIFragment youtubeContentUIFragment = YoutubeContentUIFragment.this;
                youtubeContentUIFragment.z3(youtubeContentUIFragment.getContext(), true);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class e extends ib7 {
        public e() {
        }

        @Override // o.ib7
        public void d() {
            if (no5.b()) {
                m03.b0().m();
                YoutubeContentUIFragment youtubeContentUIFragment = YoutubeContentUIFragment.this;
                youtubeContentUIFragment.z3(youtubeContentUIFragment.getContext(), true);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!YoutubeContentUIFragment.this.h && !YoutubeContentUIFragment.this.i) {
                if (!FragmentKt.d(YoutubeContentUIFragment.this)) {
                    YoutubeContentUIFragment.this.i = false;
                    YoutubeContentUIFragment.this.h = false;
                    return;
                }
                YoutubeContentUIFragment.this.h = true;
                YoutubeContentUIFragment.this.d.s();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class g implements bb9 {
        public g() {
        }

        @Override // o.bb9
        public void a(boolean z) {
            YoutubeContentUIFragment.this.G3();
        }

        @Override // o.bb9
        public void b() {
            if (YoutubeContentUIFragment.this.i) {
                YoutubeContentUIFragment.this.j = true;
            } else {
                YoutubeContentUIFragment.this.d.notifyDataSetChanged();
            }
        }
    }

    public static final Boolean A3(YoutubeContentUIFragment youtubeContentUIFragment) {
        boolean z;
        long j;
        cr3.f(youtubeContentUIFragment, "this$0");
        if (cr3.a(youtubeContentUIFragment.g, Boolean.FALSE)) {
            YoutubeFormatViewModel youtubeFormatViewModel = youtubeContentUIFragment.e;
            if (youtubeFormatViewModel != null) {
                j = youtubeFormatViewModel.x();
            } else {
                j = 0;
            }
            if (!youtubeContentUIFragment.t3(j)) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }

    public static final void B3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void C3(Throwable th) {
        ProductionEnv.errorLog("YoutubeContentUIFragment", th.toString());
    }

    private final void F3() {
        u3 u3Var;
        this.l = true;
        this.h = true;
        YoutubeFormatUtils.a.L(this.e);
        ChooseFormatFragment chooseFormatFragment = (ChooseFormatFragment) getParentFragment();
        SingleAllFormatActivity.a aVar = SingleAllFormatActivity.i;
        ExtractException extractException = null;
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
                ChooseFormatViewModel n3 = n3();
                if (n3 != null) {
                    extractException = n3.z();
                }
                arguments.putSerializable("video_extract_info", extractException);
                a2.replaceExtras(arguments);
            }
            a2.putExtra("key.host_type", "host_type_youtube");
            NavigationManager.q1(context, a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChooseFormatAdRewardViewBinder m3() {
        return (ChooseFormatAdRewardViewBinder) this.n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChooseFormatViewModel n3() {
        LifecycleFragment lifecycleFragment;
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
        if (chooseFormatViewModel != null) {
            List<FormatWrap> f2 = YoutubeChooseFormatViewModel.p.f();
            ArrayList arrayList = new ArrayList(wu0.t(f2, 10));
            for (FormatWrap formatWrap : f2) {
                arrayList.add(formatWrap.getFormat());
            }
            chooseFormatViewModel.Q(arrayList);
        }
        return chooseFormatViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final xn0 o3() {
        return (xn0) this.c.getValue();
    }

    private final void r3() {
        DownloadButton downloadButton;
        View view;
        YoutubeFormatUtils.a.K(false);
        DownloadButton downloadButton2 = null;
        if (getParentFragment() == null) {
            downloadButton = o3().d;
            cr3.e(downloadButton, "initView$lambda$3");
            downloadButton.setVisibility(0);
            cr3.e(downloadButton, "{\n      rootBinding.down…ible = true\n      }\n    }");
        } else {
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null && (view = parentFragment.getView()) != null) {
                downloadButton = (DownloadButton) view.findViewById(R.id.download_button);
            } else {
                downloadButton = null;
            }
            if (downloadButton == null) {
                downloadButton = o3().d;
                cr3.e(downloadButton, "initView$lambda$4");
                downloadButton.setVisibility(0);
                cr3.e(downloadButton, "rootBinding.downloadButt…sVisible = true\n        }");
            }
        }
        this.u = downloadButton;
        o3().e.setLayoutManager(new LinearLayoutManager(getContext()));
        o3().e.setAdapter(this.d);
        o3().h.setOnClickListener(new View.OnClickListener() { // from class: o.g99
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YoutubeContentUIFragment.s3(YoutubeContentUIFragment.this, view2);
            }
        });
        ChooseFormatAdRewardViewBinder m3 = m3();
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        DownloadButton downloadButton3 = this.u;
        if (downloadButton3 == null) {
            cr3.w("tvDownload");
        } else {
            downloadButton2 = downloadButton3;
        }
        m3.q(requireContext, this, downloadButton2).n(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$initView$4
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m120invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m120invoke() {
                YoutubeContentUIFragment.this.x3();
            }
        }).r(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$initView$5
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Boolean invoke() {
                return Boolean.valueOf(!YoutubeContentUIFragment.this.d.l());
            }
        }).p(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$initView$6
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m121invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m121invoke() {
                YoutubeContentUIFragment.this.d.s();
            }
        }).j(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$initView$7
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final VideoInfo invoke() {
                YoutubeFormatViewModel youtubeFormatViewModel = YoutubeContentUIFragment.this.e;
                if (youtubeFormatViewModel != null) {
                    return youtubeFormatViewModel.q();
                }
                return null;
            }
        }).i(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$initView$8
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final Format invoke() {
                YoutubeFormatViewModel youtubeFormatViewModel = YoutubeContentUIFragment.this.e;
                if (youtubeFormatViewModel != null) {
                    return youtubeFormatViewModel.b();
                }
                return null;
            }
        });
        this.d.t(p3().h());
    }

    public static final void s3(YoutubeContentUIFragment youtubeContentUIFragment, View view) {
        cr3.f(youtubeContentUIFragment, "this$0");
        youtubeContentUIFragment.F3();
    }

    private final void u3() {
        rx.c g2 = RxBus.d().c(1246).g(RxBus.f);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$observe$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
                r2 = r1.this$0.n3();
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(@org.jetbrains.annotations.NotNull com.wandoujia.base.utils.RxBus.d r2) {
                /*
                    r1 = this;
                    java.lang.String r0 = "event"
                    o.cr3.f(r2, r0)
                    int r2 = r2.a
                    r0 = 1246(0x4de, float:1.746E-42)
                    if (r2 != r0) goto L16
                    com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment r2 = com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment.this
                    com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel r2 = com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment.L2(r2)
                    if (r2 == 0) goto L16
                    r2.w()
                L16:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$observe$1.invoke(com.wandoujia.base.utils.RxBus$d):void");
            }
        };
        this.f399o = g2.s0(new w3() { // from class: o.h99
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeContentUIFragment.v3(vu2.this, obj);
            }
        }, new w3() { // from class: o.i99
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeContentUIFragment.w3((Throwable) obj);
            }
        });
        ChooseFormatAdRewardViewBinder m3 = m3();
        DownloadButton downloadButton = this.u;
        DownloadButton downloadButton2 = null;
        if (downloadButton == null) {
            cr3.w("tvDownload");
            downloadButton = null;
        }
        m3.m(this, downloadButton);
        DownloadButton downloadButton3 = this.u;
        if (downloadButton3 == null) {
            cr3.w("tvDownload");
        } else {
            downloadButton2 = downloadButton3;
        }
        m3.k(this, downloadButton2, this.d);
    }

    public static final void v3(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void w3(Throwable th) {
        ProductionEnv.logException("RxjavaExecuteException", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x3() {
        String str;
        List o2;
        if (getActivity() == null) {
            return;
        }
        if (!cr3.a(this.g, Boolean.TRUE) && n3() != null) {
            Bundle arguments = getArguments();
            if (arguments != null && (o2 = cn0.o(arguments)) != null) {
                str = (String) o2.get(0);
            } else {
                str = null;
            }
            ChooseFormatViewModel n3 = n3();
            cr3.c(n3);
            if (n3.L(str)) {
                DialogHelper.Companion companion = DialogHelper.a;
                Context requireContext = requireContext();
                cr3.e(requireContext, "requireContext()");
                String string = getString(R.string.the_video_may_be_unplayable);
                cr3.e(string, "getString(com.wandoujia.…_video_may_be_unplayable)");
                companion.p(requireContext, n3.A(string));
                return;
            } else if (n3.M(str)) {
                DialogHelper.Companion companion2 = DialogHelper.a;
                Context requireContext2 = requireContext();
                cr3.e(requireContext2, "requireContext()");
                String string2 = getString(R.string.the_video_may_be_unplayable);
                cr3.e(string2, "getString(com.wandoujia.…_video_may_be_unplayable)");
                companion2.q(requireContext2, n3.A(string2));
                return;
            } else if (n3.K(str)) {
                int i = c.a[YtbLoginStatusHelper.a.b().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        E3(str, true);
                        return;
                    }
                } else {
                    E3(str, false);
                    return;
                }
            }
        }
        q3();
    }

    private final void y3() {
        if (cr3.a(this.g, Boolean.TRUE)) {
            this.d.t(p3().k());
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment
    public o24 B2() {
        return p3();
    }

    public final void D3(YoutubeFormatViewModel youtubeFormatViewModel) {
        this.e = youtubeFormatViewModel;
        YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
        youtubeFormatUtils.L(youtubeFormatViewModel);
        youtubeFormatUtils.J(youtubeFormatViewModel);
    }

    public final void E3(String str, boolean z) {
        DialogHelper.Companion companion = DialogHelper.a;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        DialogHelper.Companion.s(companion, requireContext, str, 0, false, new YoutubeContentUIFragment$showLogin$1(this), new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$showLogin$2
            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m123invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m123invoke() {
                RxBus.d().f(1246);
            }
        }, z, "youtube_download", 12, null);
    }

    public final void G3() {
        List h;
        if (!cr3.a(this.g, Boolean.TRUE) && (h = p3().h()) != null) {
            this.d.t(h);
        }
    }

    public final void H3() {
        YoutubeFormatViewModel youtubeFormatViewModel;
        YoutubeFormatUtils youtubeFormatUtils = YoutubeFormatUtils.a;
        if (youtubeFormatUtils.A() && (youtubeFormatViewModel = this.e) != null) {
            if (youtubeFormatUtils.z()) {
                youtubeFormatUtils.a0(1, youtubeFormatViewModel);
                youtubeFormatUtils.K(false);
            }
            SubtitleManager.a.x(youtubeFormatViewModel.b());
        }
        youtubeFormatUtils.L(null);
    }

    public final void k3() {
        if (!no5.c()) {
            lo5.a().f(this, new a.C0382a().g("android.permission.WRITE_EXTERNAL_STORAGE").h(new d()).c(0).d(1).b(true).i(NativeAdPresenter.DOWNLOAD).a());
            return;
        }
        z3(getContext(), false);
    }

    public final void l3() {
        if (!no5.b()) {
            lo5.a().f(this, new a.C0382a().g("android.permission.MANAGE_EXTERNAL_STORAGE").h(new e()).c(0).d(1).e(R.string.allow_files_access_to_save_downloaded_files).b(true).i(NativeAdPresenter.DOWNLOAD).a());
            return;
        }
        z3(getContext(), false);
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProductionEnv.d("YoutubeContentUIFragment", "onCreate " + this);
        getLifecycle().a(m3().h());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        return o3().b();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (!this.l) {
            YoutubeFormatUtils.a.L(null);
        }
        SubtitleManager.a.y(null);
        o3().e.removeCallbacks(this.t);
        qr7 qr7Var = this.f399o;
        if (qr7Var != null) {
            um6.a(qr7Var);
        }
        qr7 qr7Var2 = this.p;
        if (qr7Var2 != null) {
            um6.a(qr7Var2);
        }
        super.onDestroyView();
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        LiveData G;
        List o2;
        super.onResume();
        y3();
        if (this.l) {
            this.l = false;
        }
        if (!this.q) {
            this.q = true;
            Bundle arguments = getArguments();
            VideoInfo videoInfo = null;
            if (arguments != null && (o2 = cn0.o(arguments)) != null) {
                str = (String) o2.get(0);
            } else {
                str = null;
            }
            Bundle arguments2 = getArguments();
            ChooseFormatViewModel n3 = n3();
            if (n3 != null && (G = n3.G()) != null) {
                videoInfo = (VideoInfo) G.f();
            }
            wn0.k(str, arguments2, videoInfo, this.g);
        }
    }

    @Override // com.snaptube.plugin.extension.chooseformat.lifecycle.LifecycleFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        r3();
        u3();
    }

    public final ab9 p3() {
        return (ab9) this.m.getValue();
    }

    public final void q3() {
        H3();
        if (ai.c()) {
            l3();
        } else {
            k3();
        }
    }

    public final boolean t3(long j) {
        return com.phoenix.download.b.d(j);
    }

    public final void z3(final Context context, final boolean z) {
        rx.c W = rx.c.K(new Callable() { // from class: o.d99
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean A3;
                A3 = YoutubeContentUIFragment.A3(YoutubeContentUIFragment.this);
                return A3;
            }
        }).x0(pu6.d()).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$realDownload$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }

            public final void invoke(Boolean bool) {
                u3 I2;
                BaseSpaceTipDialogHelper baseSpaceTipDialogHelper;
                BaseSpaceTipDialogHelper baseSpaceTipDialogHelper2;
                cr3.e(bool, "showCleanDialog");
                if (bool.booleanValue()) {
                    baseSpaceTipDialogHelper = YoutubeContentUIFragment.this.r;
                    if (baseSpaceTipDialogHelper == null) {
                        YoutubeContentUIFragment.this.r = new BaseSpaceTipDialogHelper(YoutubeContentUIFragment.this);
                    }
                    baseSpaceTipDialogHelper2 = YoutubeContentUIFragment.this.r;
                    if (baseSpaceTipDialogHelper2 != null) {
                        baseSpaceTipDialogHelper2.C("single_download");
                        return;
                    }
                    return;
                }
                ChooseFormatFragment chooseFormatFragment = (ChooseFormatFragment) YoutubeContentUIFragment.this.getParentFragment();
                if (chooseFormatFragment != null && (I2 = chooseFormatFragment.I2()) != null) {
                    I2.execute();
                }
                final YoutubeFormatViewModel youtubeFormatViewModel = YoutubeContentUIFragment.this.e;
                if (youtubeFormatViewModel != null) {
                    final YoutubeContentUIFragment youtubeContentUIFragment = YoutubeContentUIFragment.this;
                    final Context context2 = context;
                    final boolean z2 = z;
                    final Bundle arguments = youtubeContentUIFragment.getArguments();
                    if (arguments == null) {
                        return;
                    }
                    cr3.e(arguments, "arguments ?: return@run");
                    arguments.putInt("downloadEventCode", 1246);
                    if (context2 != null) {
                        youtubeFormatViewModel.A(context2, k24.a(youtubeContentUIFragment), arguments, new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.YoutubeContentUIFragment$realDownload$2$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // o.vu2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke(((Boolean) obj).booleanValue());
                                return dd8.a;
                            }

                            public final void invoke(boolean z3) {
                                ChooseFormatViewModel n3;
                                if (z3) {
                                    n3 = YoutubeContentUIFragment.this.n3();
                                    if (n3 != null) {
                                        do0.a(n3, context2, z2);
                                    }
                                    Map i = cn0.i(arguments);
                                    Object obj = i != null ? i.get("start_download_page_from") : null;
                                    StartDownloadEvent startDownloadEvent = new StartDownloadEvent(LifecycleKtxKt.d(context2), youtubeFormatViewModel.o(), obj instanceof String ? (String) obj : null, youtubeFormatViewModel.q(), youtubeFormatViewModel.b(), arguments);
                                    ProductionEnv.d("StartDownload", "YoutubeContentUIFragment - " + startDownloadEvent);
                                    RxBus.d().g(1134, startDownloadEvent);
                                }
                            }
                        });
                    }
                }
            }
        };
        W.s0(new w3() { // from class: o.e99
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeContentUIFragment.B3(vu2.this, obj);
            }
        }, new w3() { // from class: o.f99
            @Override // o.w3
            public final void call(Object obj) {
                YoutubeContentUIFragment.C3((Throwable) obj);
            }
        });
    }
}
