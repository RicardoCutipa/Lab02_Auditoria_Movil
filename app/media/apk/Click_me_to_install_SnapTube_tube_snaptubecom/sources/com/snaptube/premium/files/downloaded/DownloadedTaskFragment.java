package com.snaptube.premium.files.downloaded;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.base.BaseFragment;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.media.MediaFileScanner;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.files.FilesViewModel;
import com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder;
import com.snaptube.premium.files.downloaded.DownloadedTaskFragment;
import com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter;
import com.snaptube.premium.files.downloaded.select.DownloadedSelectFragment;
import com.snaptube.premium.files.downloading.DownloadingHelper;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.reyclerbin.DeleteHelper;
import com.snaptube.premium.view.rebacktop.FastScrollLinearLayoutManager;
import com.snaptube.premium.view.rebacktop.ReBackUpHelper;
import com.snaptube.premium.views.viewanimator.DestinationType;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import com.wandoujia.base.utils.RxBus;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.dd8;
import o.i14;
import o.ju4;
import o.k24;
import o.km7;
import o.ma8;
import o.mt8;
import o.mv2;
import o.nf1;
import o.nn1;
import o.nt8;
import o.p44;
import o.pn2;
import o.q18;
import o.q48;
import o.qr7;
import o.qt1;
import o.rd5;
import o.st1;
import o.tu2;
import o.ud1;
import o.uo2;
import o.uv2;
import o.ve6;
import o.vi2;
import o.vq2;
import o.vu0;
import o.vu2;
import o.xe5;
import o.xz0;
import o.y22;
import o.yp1;
import o.yt1;
import o.yv7;
import o.z51;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004\n\u0002\b\u0007*\u0004\u0081\u0001\u0085\u0001\u0018\u0000 \u0089\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u008a\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u001d\u0010\u0017\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0019\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u0005J\u001b\u0010%\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\u0004\b%\u0010&J+\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u0010\u0005J\u0019\u00104\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\t2\u0006\u00100\u001a\u00020-H\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010\u0005J\u000f\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\r\u0010>\u001a\u00020=¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020=¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\tH\u0016¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u0010\u0005J\u000f\u0010F\u001a\u00020\tH\u0016¢\u0006\u0004\bF\u0010\u0005J\u0015\u0010H\u001a\u00020\t2\u0006\u0010G\u001a\u00020=¢\u0006\u0004\bH\u0010IJ!\u0010M\u001a\u00020\t2\u0006\u0010J\u001a\u00020A2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010f\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010Q\u001a\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001b\u0010q\u001a\u00020m8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010Q\u001a\u0004\bo\u0010pR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010x\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010{\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010zR\u0016\u0010~\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0080\u0001\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010}R\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008b\u0001"}, d2 = {"Lcom/snaptube/premium/files/downloaded/DownloadedTaskFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/km7$b;", "Lo/xe5;", "<init>", "()V", "Lcom/snaptube/premium/files/pojo/DownloadData;", "Lcom/snaptube/premium/model/VideoMyThingsCardModel;", "downloadData", "Lo/dd8;", "a3", "(Lcom/snaptube/premium/files/pojo/DownloadData;)V", "q3", "k3", "m3", "n3", "t3", "o3", "x3", "y3", "", "", "pathList", "A3", "(Ljava/util/List;)V", "z3", "j3", "Lo/qr7;", "subscription", "c3", "(Lo/qr7;)V", "l3", "s3", "v3", "Landroidx/lifecycle/LiveData;", "Lcom/snaptube/premium/files/FilesViewModel$a;", "emptyValue", "d3", "(Landroidx/lifecycle/LiveData;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onCreate", "(Landroid/os/Bundle;)V", "I2", "(Landroid/view/View;)V", "m1", TtmlNode.TAG_P, "Lo/km7;", "S", "()Lo/km7;", "", "B3", "()I", "yOffset", "", "p3", "(I)Z", "onResume", "onPause", "onDestroy", "filterType", "e3", "(I)V", "login", "Landroid/content/Intent;", "actionAfterLogin", "M", "(ZLandroid/content/Intent;)V", "Lcom/snaptube/premium/files/downloaded/DownloadedTaskViewModel;", f.c, "Lo/i14;", "i3", "()Lcom/snaptube/premium/files/downloaded/DownloadedTaskViewModel;", "viewModel", "Lo/vq2;", "g", "f3", "()Lo/vq2;", "binding", "Lcom/snaptube/premium/files/downloaded/adapter/DownloadedTaskAdapter;", h.a, "Lcom/snaptube/premium/files/downloaded/adapter/DownloadedTaskAdapter;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lcom/snaptube/premium/view/rebacktop/FastScrollLinearLayoutManager;", "i", "Lcom/snaptube/premium/view/rebacktop/FastScrollLinearLayoutManager;", "smoothLinearLayoutManager", "Lo/xz0;", "j", "h3", "()Lo/xz0;", "subscriptions", "Lo/qt1;", CampaignEx.JSON_KEY_AD_K, "Lo/qt1;", "headMenuHelper", "l", "Landroidx/lifecycle/LiveData;", "Lo/st1;", "m", "g3", "()Lo/st1;", "itemAnimator", "Lo/ju4;", "n", "Lo/ju4;", "mixedListAdPreloadDelegate", o.a, "Lo/km7;", "multiSelector", "Lo/z51;", "Lo/z51;", "exceptionHandler", "q", "Z", "scrolling", CampaignEx.JSON_KEY_AD_R, "needUpdateData", "com/snaptube/premium/files/downloaded/DownloadedTaskFragment$downloadingTaskListener$1", "s", "Lcom/snaptube/premium/files/downloaded/DownloadedTaskFragment$downloadingTaskListener$1;", "downloadingTaskListener", "com/snaptube/premium/files/downloaded/DownloadedTaskFragment$d", "t", "Lcom/snaptube/premium/files/downloaded/DownloadedTaskFragment$d;", "scrollListener", "u", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadedTaskFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadedTaskFragment.kt\ncom/snaptube/premium/files/downloaded/DownloadedTaskFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 4 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,530:1\n56#2,10:531\n24#3:541\n49#4,4:542\n55#5,2:546\n58#5:549\n55#5,2:550\n58#5:553\n260#6:548\n260#6:552\n*S KotlinDebug\n*F\n+ 1 DownloadedTaskFragment.kt\ncom/snaptube/premium/files/downloaded/DownloadedTaskFragment\n*L\n81#1:531,10\n82#1:541\n101#1:542,4\n439#1:546,2\n439#1:549\n456#1:550,2\n456#1:553\n440#1:548\n457#1:552\n*E\n"})
/* loaded from: classes4.dex */
public final class DownloadedTaskFragment extends BaseFragment implements km7.b, xe5 {
    public static final a u = new a(null);
    public final i14 f;
    public final i14 g;
    public DownloadedTaskAdapter h;
    public FastScrollLinearLayoutManager i;
    public final i14 j;
    public qt1 k;
    public LiveData l;
    public final i14 m;
    public final ju4 n;

    /* renamed from: o  reason: collision with root package name */
    public final km7 f431o;
    public final z51 p;
    public boolean q;
    public boolean r;
    public final DownloadedTaskFragment$downloadingTaskListener$1 s;
    public final d t;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends RecyclerView.l {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            cr3.f(rect, "outRect");
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(recyclerView, "parent");
            cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
            super.getItemOffsets(rect, view, recyclerView, xVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null && childAdapterPosition + 1 == adapter.getItemCount() && DownloadedTaskFragment.this.p3(0)) {
                rect.bottom = pn2.a(96.0f);
            } else {
                rect.bottom = 0;
            }
        }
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
    public static final class d extends RecyclerView.q {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            boolean z;
            cr3.f(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            ProductionEnv.debugLog("DownloadedTaskFragment", "onScrollStateChanged...newState = " + i);
            DownloadedTaskFragment downloadedTaskFragment = DownloadedTaskFragment.this;
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            downloadedTaskFragment.q = z;
            if (!DownloadedTaskFragment.this.q && DownloadedTaskFragment.this.r) {
                ProductionEnv.debugLog("DownloadedTaskFragment", "onScrollStateChanged...updateDownloadPageList ");
                DownloadedTaskFragment.this.i3().P0(false, false);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends kotlin.coroutines.a implements z51 {
        public e(z51.a aVar) {
            super(aVar);
        }

        @Override // o.z51
        public void handleException(CoroutineContext coroutineContext, Throwable th) {
            ProductionEnv.errorLog("DownloadedTaskFragment", "协程异常：" + th);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.snaptube.premium.files.downloaded.DownloadedTaskFragment$downloadingTaskListener$1] */
    public DownloadedTaskFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.f = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(DownloadedTaskViewModel.class), new tu2() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$special$$inlined$viewModels$default$3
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
        this.g = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$special$$inlined$viewBinding$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final vq2 invoke() {
                Object invoke = vq2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
                if (invoke != null) {
                    return (vq2) invoke;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentDownloadedTaskBinding");
            }
        });
        this.j = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$subscriptions$2
            @Override // o.tu2
            @NotNull
            public final xz0 invoke() {
                return new xz0();
            }
        });
        this.m = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$itemAnimator$2
            @Override // o.tu2
            @NotNull
            public final st1 invoke() {
                return new st1(new LinearInterpolator());
            }
        });
        this.n = new ju4();
        this.f431o = new km7();
        this.p = new e(z51.t0);
        this.s = new TaskMessageCenter.c() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$downloadingTaskListener$1

            /* loaded from: classes4.dex */
            public /* synthetic */ class a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[TaskInfo.TaskStatus.values().length];
                    try {
                        iArr[TaskInfo.TaskStatus.PENDING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[TaskInfo.TaskStatus.FINISH.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[TaskInfo.TaskStatus.ERROR.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            @Override // com.snaptube.taskManager.TaskMessageCenter.c, com.snaptube.taskManager.TaskMessageCenter.d
            public void f(List list) {
                cr3.f(list, "taskIds");
                DownloadedTaskViewModel.K0(DownloadedTaskFragment.this.i3(), list, null, 2, null);
            }

            @Override // com.snaptube.taskManager.TaskMessageCenter.c, com.snaptube.taskManager.TaskMessageCenter.d
            public void i(TaskInfo taskInfo) {
                int i;
                cr3.f(taskInfo, "taskInfo");
                if (!yp1.a.m(taskInfo)) {
                    return;
                }
                TaskInfo.TaskStatus taskStatus = taskInfo.i;
                if (taskStatus == null) {
                    i = -1;
                } else {
                    i = a.a[taskStatus.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && taskInfo.o0) {
                            vi2.b("video_to_audio_failed");
                            return;
                        }
                        return;
                    }
                    if (taskInfo.o0) {
                        DownloadedTaskViewModel i3 = DownloadedTaskFragment.this.i3();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Long.valueOf(taskInfo.a));
                        DownloadedTaskViewModel.K0(i3, arrayList, null, 2, null);
                        vi2.b("video_to_audio_succeed");
                    }
                    zd0.d(k24.a(DownloadedTaskFragment.this), nn1.b(), null, new DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$3(taskInfo, DownloadedTaskFragment.this, null), 2, null);
                } else if (taskInfo.o0) {
                    zd0.d(k24.a(DownloadedTaskFragment.this), nn1.b(), null, new DownloadedTaskFragment$downloadingTaskListener$1$onTaskStatusChanged$1(taskInfo, DownloadedTaskFragment.this, null), 2, null);
                }
            }
        };
        this.t = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a3(final DownloadData downloadData) {
        FilesViewModel.a aVar;
        LiveData liveData = this.l;
        if (liveData != null && (aVar = (FilesViewModel.a) liveData.f()) != null && !aVar.e()) {
            i3().n0(downloadData);
        } else {
            f3().e.postDelayed(new Runnable() { // from class: o.ju1
                @Override // java.lang.Runnable
                public final void run() {
                    DownloadedTaskFragment.b3(DownloadedTaskFragment.this, downloadData);
                }
            }, 300L);
        }
    }

    public static final void b3(DownloadedTaskFragment downloadedTaskFragment, DownloadData downloadData) {
        cr3.f(downloadedTaskFragment, "this$0");
        cr3.f(downloadData, "$downloadData");
        downloadedTaskFragment.i3().n0(downloadData);
    }

    private final void c3(qr7 qr7Var) {
        h3().a(qr7Var);
    }

    private final xz0 h3() {
        return (xz0) this.j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j3() {
        ProgressBar progressBar = f3().c;
        cr3.e(progressBar, "binding.downloadedPbLoading");
        ViewExtKt.g(progressBar, false);
    }

    private final void k3() {
        if (this.h == null) {
            RecyclerView recyclerView = f3().e;
            cr3.e(recyclerView, "binding.recyclerView");
            this.h = new DownloadedTaskAdapter(this, this, recyclerView, false, 8, null);
            this.i = new FastScrollLinearLayoutManager(getContext());
            RecyclerView recyclerView2 = f3().e;
            AppCompatImageButton b2 = f3().b.b();
            FastScrollLinearLayoutManager fastScrollLinearLayoutManager = this.i;
            BaseLoadMoreModule baseLoadMoreModule = null;
            if (fastScrollLinearLayoutManager == null) {
                cr3.w("smoothLinearLayoutManager");
                fastScrollLinearLayoutManager = null;
            }
            ReBackUpHelper.a(recyclerView2, b2, fastScrollLinearLayoutManager, getViewLifecycleOwner());
            f3().e.addItemDecoration(new b());
            f3().e.setHasFixedSize(true);
            f3().e.setItemAnimator(null);
            f3().e.setAdapter(this.h);
            DownloadedTaskAdapter downloadedTaskAdapter = this.h;
            if (downloadedTaskAdapter != null) {
                baseLoadMoreModule = downloadedTaskAdapter.getLoadMoreModule();
            }
            if (baseLoadMoreModule != null) {
                baseLoadMoreModule.setEnableLoadMore(false);
            }
            f3().e.addOnScrollListener(this.t);
        }
    }

    private final void n3() {
        i3().x0().i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$initObserver$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((yt1) obj);
                return dd8.a;
            }

            public final void invoke(yt1 yt1Var) {
                DownloadedTaskAdapter downloadedTaskAdapter;
                vq2 f3;
                vq2 f32;
                st1 g3;
                ud1 a2;
                DownloadedTaskFragment.this.j3();
                if (!yt1Var.b().isEmpty()) {
                    if (!DownloadedTaskFragment.this.q) {
                        DownloadedTaskFragment.this.r = false;
                        ProductionEnv.debugLog("DownloadedTaskFragment", "initObserver...setDownloadedList");
                        downloadedTaskAdapter = DownloadedTaskFragment.this.h;
                        if (downloadedTaskAdapter != null) {
                            downloadedTaskAdapter.c0(yt1Var.b());
                        }
                        if (yt1Var.a() == null || !((a2 = yt1Var.a()) == null || a2.b())) {
                            f3 = DownloadedTaskFragment.this.f3();
                            if (f3.e.getItemAnimator() == null) {
                                f32 = DownloadedTaskFragment.this.f3();
                                RecyclerView recyclerView = f32.e;
                                g3 = DownloadedTaskFragment.this.g3();
                                recyclerView.setItemAnimator(g3);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ProductionEnv.debugLog("DownloadedTaskFragment", "initObserver...scrolling ");
                    DownloadedTaskFragment.this.r = true;
                    return;
                }
                RxBus.d().g(1248, Boolean.TRUE);
            }
        }));
    }

    private final void o3() {
        h3().b();
        x3();
        y3();
    }

    public static final void r3(DownloadedTaskFragment downloadedTaskFragment) {
        Context context;
        cr3.f(downloadedTaskFragment, "this$0");
        if (FragmentKt.d(downloadedTaskFragment) && (context = downloadedTaskFragment.getContext()) != null) {
            STNavigator.a.a(context, "/files_downloading", downloadedTaskFragment.getArguments(), LaunchFlag.SINGLE_TASK);
            Bundle arguments = downloadedTaskFragment.getArguments();
            if (arguments != null) {
                arguments.remove("extra.L.task_status");
            }
        }
    }

    private final void s3() {
        PhoenixApplication.J().y(this.s);
    }

    public static final void u3(yt1 yt1Var) {
        cr3.f(yt1Var, "it");
        vi2.i(yt1Var.b());
    }

    private final void v3() {
        rx.c.K(new Callable() { // from class: o.mu1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer w3;
                w3 = DownloadedTaskFragment.w3();
                return w3;
            }
        }).x0(q18.b).v0(new y22());
    }

    public static final Integer w3() {
        return Integer.valueOf(TaskInfoDBUtils.i0());
    }

    private final void z3() {
        ProgressBar progressBar = f3().c;
        cr3.e(progressBar, "binding.downloadedPbLoading");
        ViewExtKt.g(progressBar, true);
    }

    public final void A3(List list) {
        DownloadedTaskAdapter downloadedTaskAdapter;
        DownloadedItemViewHolder H;
        View e1;
        if (list.size() == 1 && (downloadedTaskAdapter = this.h) != null && (H = downloadedTaskAdapter.H((String) list.get(0))) != null) {
            Activity a2 = yv7.a(requireContext());
            if (yv7.c(a2) && (a2 instanceof uo2) && (e1 = ((uo2) a2).e1(DestinationType.LOCK)) != null) {
                DownloadThumbView downloadThumbView = H.getBinding().d;
                cr3.e(downloadThumbView, "viewHolder.binding.iconLayout");
                ViewAnimatorHelper.t(a2, downloadThumbView, e1, "", H.getBinding().d.getCoverBitmap(), null, 32, null);
            }
        }
    }

    public final int B3() {
        RecyclerView recyclerView = f3().e;
        cr3.e(recyclerView, "binding.recyclerView");
        int childCount = recyclerView.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            cr3.e(childAt, "getChildAt(index)");
            if (childAt.getVisibility() == 0 && childAt.getHeight() > 0) {
                i++;
            }
        }
        return i;
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        k3();
        m3();
        n3();
        o3();
        l3();
        z3();
        q3();
    }

    @Override // o.xe5
    public void M(boolean z, Intent intent) {
        if (PhoenixApplication.B().b().r().d()) {
            v3();
        }
    }

    @Override // o.km7.b
    public km7 S() {
        return this.f431o;
    }

    public final void d3(LiveData liveData) {
        cr3.f(liveData, "emptyValue");
        this.l = liveData;
    }

    public final void e3(int i) {
        DownloadedTaskAdapter downloadedTaskAdapter = this.h;
        if (downloadedTaskAdapter != null) {
            downloadedTaskAdapter.F(i);
        }
    }

    public final vq2 f3() {
        return (vq2) this.g.getValue();
    }

    public final st1 g3() {
        return (st1) this.m.getValue();
    }

    public final DownloadedTaskViewModel i3() {
        return (DownloadedTaskViewModel) this.f.getValue();
    }

    public final void l3() {
        PhoenixApplication.J().y(this.s);
        PhoenixApplication.J().x(this.s);
    }

    @Override // o.km7.a
    public void m1() {
        int i;
        FragmentManager supportFragmentManager;
        List j;
        List j2;
        DownloadedTaskAdapter downloadedTaskAdapter = this.h;
        int i2 = 0;
        if (downloadedTaskAdapter != null) {
            i = downloadedTaskAdapter.K();
        } else {
            i = 0;
        }
        if (i <= 0) {
            q48.l(getContext(), R.string.tip_download_files);
            return;
        }
        this.f431o.setSelectable(false);
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            DownloadedSelectFragment.a aVar = DownloadedSelectFragment.f432o;
            DownloadedTaskAdapter downloadedTaskAdapter2 = this.h;
            if (downloadedTaskAdapter2 == null || (j = downloadedTaskAdapter2.O()) == null) {
                j = vu0.j();
            }
            DownloadedTaskAdapter downloadedTaskAdapter3 = this.h;
            if (downloadedTaskAdapter3 == null || (j2 = downloadedTaskAdapter3.N()) == null) {
                j2 = vu0.j();
            }
            DownloadedTaskAdapter downloadedTaskAdapter4 = this.h;
            if (downloadedTaskAdapter4 != null) {
                i2 = downloadedTaskAdapter4.G();
            }
            aVar.b(supportFragmentManager, j, j2, i2);
        }
        this.f431o.clearSelections();
    }

    public final void m3() {
        if (this.k == null) {
            ConstraintLayout constraintLayout = f3().d;
            cr3.e(constraintLayout, "binding.downloadedTitleView");
            this.k = new qt1(this, constraintLayout);
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i3().s0();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        FrameLayout b2 = f3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        h3().b();
        s3();
        super.onDestroy();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.n.a(f3().e);
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProductionEnv.debugLog("DownloadedTaskFragment", "onPause...");
        i3().L0();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        DownloadedTaskAdapter downloadedTaskAdapter = this.h;
        if (downloadedTaskAdapter != null && downloadedTaskAdapter.getItemCount() == 1) {
            f3().e.requestLayout();
        }
        ProductionEnv.debugLog("DownloadedTaskFragment", "onResume...");
        PhoenixApplication.D().B(MediaFileScanner.From.FILES_ACTIVITY_START);
        t3();
        RxBus.d().f(1268);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        List list;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        ju4 ju4Var = this.n;
        RecyclerView recyclerView = f3().e;
        DownloadedTaskAdapter downloadedTaskAdapter = this.h;
        if (downloadedTaskAdapter != null) {
            list = downloadedTaskAdapter.L();
        } else {
            list = null;
        }
        ju4Var.b(recyclerView, list);
    }

    @Override // o.km7.a
    public void p() {
    }

    public final boolean p3(int i) {
        int i2;
        List<Object> data;
        DownloadedTaskAdapter downloadedTaskAdapter = this.h;
        if (downloadedTaskAdapter != null && (data = downloadedTaskAdapter.getData()) != null && data.isEmpty()) {
            return false;
        }
        RecyclerView recyclerView = f3().e;
        cr3.e(recyclerView, "binding.recyclerView");
        int childCount = recyclerView.getChildCount();
        int i3 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = recyclerView.getChildAt(i4);
            cr3.e(childAt, "getChildAt(index)");
            if (childAt.getVisibility() == 0) {
                int height = childAt.getHeight();
                if (height == 0) {
                    height = pn2.a(96.0f);
                }
                i3 += height;
            }
        }
        if (i3 > f3().e.getHeight() - i) {
            return true;
        }
        View childAt2 = f3().e.getChildAt(0);
        if (childAt2 != null) {
            i2 = childAt2.getTop();
        } else {
            i2 = 0;
        }
        if (i2 < 0) {
            return true;
        }
        return false;
    }

    public final void q3() {
        Serializable serializable;
        Bundle arguments = getArguments();
        TaskInfo.TaskStatus taskStatus = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("extra.L.task_status");
        } else {
            serializable = null;
        }
        if (serializable instanceof TaskInfo.TaskStatus) {
            taskStatus = (TaskInfo.TaskStatus) serializable;
        }
        if (DownloadingHelper.a.k(taskStatus)) {
            RxBus.d().f(1254);
            View view = getView();
            if (view != null) {
                view.postDelayed(new Runnable() { // from class: o.lu1
                    @Override // java.lang.Runnable
                    public final void run() {
                        DownloadedTaskFragment.r3(DownloadedTaskFragment.this);
                    }
                }, 500L);
            }
        }
    }

    public final void t3() {
        p44.c(i3().x0(), this, new rd5() { // from class: o.ku1
            @Override // o.rd5
            public final void onChanged(Object obj) {
                DownloadedTaskFragment.u3((yt1) obj);
            }
        });
    }

    public final void x3() {
        rx.c g = RxBus.d().c(1137).g(RxBus.f);
        cr3.e(g, "getInstance().filter(\n  …s.OBSERVE_ON_MAIN_THREAD)");
        c3(ObservableKt.i(g, new vu2() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$setupAddRecordEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                Object obj = dVar.d;
                cr3.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                Object obj2 = dVar.e;
                cr3.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Long>");
                List list = (List) obj2;
                ProductionEnv.debugLog("DownloadedTaskFragment", "setupAddRecordEvent...EVENT_ADD_DELETE_RECORD " + list);
                DownloadedTaskFragment.this.i3().J0(list, (List) obj);
            }
        }));
    }

    public final void y3() {
        rx.c g = RxBus.d().c(1125, 1256, 1257, 1021).g(RxBus.f);
        cr3.e(g, "getInstance().filter(\n  …s.OBSERVE_ON_MAIN_THREAD)");
        c3(ObservableKt.i(g, new vu2() { // from class: com.snaptube.premium.files.downloaded.DownloadedTaskFragment$setupRefreshListEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                DownloadedTaskAdapter downloadedTaskAdapter;
                Object obj;
                ProductionEnv.debugLog("DownloadedTaskFragment", "setupRefreshListEvent...viewModel.loadData");
                int i = dVar.a;
                if (i == 1021) {
                    if (dVar.d instanceof Long) {
                        downloadedTaskAdapter = DownloadedTaskFragment.this.h;
                        if (downloadedTaskAdapter != null) {
                            Object obj2 = dVar.d;
                            cr3.d(obj2, "null cannot be cast to non-null type kotlin.Long");
                            downloadedTaskAdapter.X(((Long) obj2).longValue());
                        }
                        DownloadedTaskViewModel i3 = DownloadedTaskFragment.this.i3();
                        Object obj3 = dVar.d;
                        cr3.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                        i3.I0(((Long) obj3).longValue());
                        return;
                    }
                    return;
                }
                if (i != 1125) {
                    if (i == 1256) {
                        DownloadedTaskFragment.this.i3().E0();
                        return;
                    } else if (i == 1257 && (obj = dVar.d) != null) {
                        List list = ma8.l(obj) ? obj : null;
                        if (list == null) {
                            return;
                        }
                        DownloadedTaskFragment.this.i3().o0(list, true);
                        DeleteHelper.a.d().clear();
                        return;
                    } else {
                        return;
                    }
                }
                Object obj4 = dVar.d;
                if (obj4 != null) {
                    if (!(obj4 instanceof Boolean)) {
                        obj4 = null;
                    }
                    Boolean bool = (Boolean) obj4;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        Object obj5 = dVar.e;
                        if (obj5 != null) {
                            if (!(obj5 instanceof List)) {
                                obj5 = null;
                            }
                            List list2 = (List) obj5;
                            if (list2 == null) {
                                return;
                            }
                            if (booleanValue) {
                                DownloadedTaskFragment.this.A3(list2);
                                DownloadedTaskViewModel.K0(DownloadedTaskFragment.this.i3(), null, list2, 1, null);
                                return;
                            }
                            DownloadedTaskFragment.this.i3().E0();
                        }
                    }
                }
            }
        }));
    }
}
