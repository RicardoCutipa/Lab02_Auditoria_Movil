package com.snaptube.premium.files.downloading.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.card.model.TaskCardModel;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.files.downloading.DownloadingHelper;
import com.snaptube.premium.files.downloading.view.DownloadingHeaderView;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.views.recyclerview.CardLayoutManager;
import com.snaptube.premium.views.recyclerview.CardRecyclerView;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ViewExtKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.d;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ca8;
import o.cr3;
import o.dd3;
import o.dd8;
import o.gi1;
import o.gn7;
import o.i14;
import o.jj5;
import o.kr6;
import o.l70;
import o.lr6;
import o.mg5;
import o.nf1;
import o.ns8;
import o.ry7;
import o.tu2;
import o.uu1;
import o.vi2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J;\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b!\u0010\"J9\u0010#\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b#\u0010$J'\u0010(\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\b\u0002\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\rH\u0014¢\u0006\u0004\b*\u0010\u0019J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00100J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b5\u00100J\u0011\u00106\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b6\u0010-J\u0011\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\r2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J-\u0010>\u001a\u00020\r2\u0014\u0010 \u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0018\u00010\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b>\u0010?J)\u0010D\u001a\u00020\r2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00100@2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0B¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020&¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020\r2\u0006\u0010H\u001a\u00020&¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\rH\u0014¢\u0006\u0004\bK\u0010\u0019J\r\u0010L\u001a\u00020\r¢\u0006\u0004\bL\u0010\u0019R\u001b\u0010R\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR \u0010o\u001a\u000e\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020\u001b0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010r\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010u\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lcom/snaptube/premium/files/downloading/view/DownloadingHeaderView;", "Landroid/widget/RelativeLayout;", "Lo/mg5;", "Lo/l70;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "index", "Lo/dd8;", "E", "(I)V", "", "taskId", "w", "(J)V", "Lo/jj5;", "optional", "q", "(Lo/jj5;)V", "v", "()V", TtmlNode.TAG_P, "Lo/gn7;", "stataHandler", "", "Lcom/snaptube/premium/files/pojo/DownloadData;", "Lcom/phoenix/download/card/model/TaskCardModel;", "dataList", "C", "(Lo/gn7;Ljava/util/List;Lo/jj5;)Lo/gn7;", "B", "(Lo/gn7;Ljava/util/List;Lo/jj5;)V", "downloadData", "", "firstTask", "m", "(Lcom/snaptube/premium/files/pojo/DownloadData;Z)V", "onFinishInflate", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroid/widget/TextView;", "getSpeedView", "()Landroid/widget/TextView;", "getSizeView", "Landroid/widget/ProgressBar;", "getProgressView", "()Landroid/widget/ProgressBar;", "getStatusView", "getAnchorView", "Landroid/widget/ImageView;", "getDownloadIconView", "()Landroid/widget/ImageView;", "Lcom/snaptube/taskManager/datasets/TaskInfo;", "taskInfo", "n", "(Lcom/snaptube/taskManager/datasets/TaskInfo;)V", "l", "(Ljava/util/List;Lo/jj5;)V", "", "taskIds", "Lkotlin/Function0;", "action", "D", "(Ljava/util/Set;Lo/tu2;)V", "u", "()Z", "visible", "z", "(Z)V", "onDetachedFromWindow", SnapAdConstants.KEY_Y, "Lo/ns8;", "a", "Lo/i14;", "getBinding", "()Lo/ns8;", "binding", "Lo/uu1;", "b", "Lo/uu1;", "cardAdapter", "Lo/lr6;", c.a, "Lo/lr6;", "topRightAnimator", "Lo/kr6;", "d", "Lo/kr6;", "bottomLeftAnimator", "Lo/ry7;", "e", "Lo/ry7;", "progressController", "", f.c, "Ljava/util/List;", DbParams.KEY_CHANNEL_RESULT, "Lo/gi1;", "g", "Lo/gi1;", "defaultStateHandler", "", "Lcom/phoenix/download/DownloadInfo$Status;", h.a, "Ljava/util/Map;", "stateHandlerMap", "i", "Z", "isVisible", "j", "I", "viewMaxHeight", "Landroid/animation/ValueAnimator;", CampaignEx.JSON_KEY_AD_K, "Landroid/animation/ValueAnimator;", "valueAnimator", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDownloadingHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadingHeaderView.kt\ncom/snaptube/premium/files/downloading/view/DownloadingHeaderView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,258:1\n1855#2,2:259\n*S KotlinDebug\n*F\n+ 1 DownloadingHeaderView.kt\ncom/snaptube/premium/files/downloading/view/DownloadingHeaderView\n*L\n115#1:259,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DownloadingHeaderView extends RelativeLayout implements mg5, l70 {
    public final i14 a;
    public final uu1 b;
    public final lr6 c;
    public final kr6 d;
    public final ry7 e;
    public List f;
    public final gi1 g;
    public final Map h;
    public boolean i;
    public final int j;
    public ValueAnimator k;

    /* loaded from: classes4.dex */
    public static final class a extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean b;

        public a(boolean z) {
            this.b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            super.onAnimationEnd(animator);
            ViewExtKt.g(DownloadingHeaderView.this, this.b);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadingHeaderView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    public static final void A(DownloadingHeaderView downloadingHeaderView, ValueAnimator valueAnimator) {
        cr3.f(downloadingHeaderView, "this$0");
        cr3.f(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        downloadingHeaderView.getLayoutParams().height = intValue;
        downloadingHeaderView.requestLayout();
        downloadingHeaderView.setAlpha(intValue / downloadingHeaderView.j);
    }

    private final ns8 getBinding() {
        return (ns8) this.a.getValue();
    }

    public static /* synthetic */ void t(DownloadingHeaderView downloadingHeaderView, jj5 jj5Var, int i, Object obj) {
        if ((i & 1) != 0) {
            jj5Var = null;
        }
        downloadingHeaderView.q(jj5Var);
    }

    public static final void x(DownloadingHeaderView downloadingHeaderView, View view) {
        cr3.f(downloadingHeaderView, "this$0");
        downloadingHeaderView.v();
        vi2.g();
    }

    public final void B(gn7 gn7Var, List list, jj5 jj5Var) {
        if (list.isEmpty()) {
            p();
            return;
        }
        DownloadData downloadData = (DownloadData) list.get(0);
        getBinding().c.setVisibility(0);
        m(downloadData, true);
        if (gn7Var != null) {
            gn7Var.a((TaskCardModel) downloadData.d());
        }
        this.b.i(list, jj5Var);
    }

    public final gn7 C(gn7 gn7Var, List list, jj5 jj5Var) {
        if (list.isEmpty()) {
            p();
        } else {
            B(gn7Var, list, jj5Var);
        }
        return gn7Var;
    }

    public final void D(Set set, tu2 tu2Var) {
        cr3.f(set, "taskIds");
        cr3.f(tu2Var, "action");
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            w(((Number) it2.next()).longValue());
        }
        tu2Var.invoke();
    }

    public final void E(int i) {
        if (i == 0) {
            getBinding().c.setItemAnimator(this.c);
        } else {
            getBinding().c.setItemAnimator(this.d);
        }
    }

    @Override // o.l70
    @Nullable
    public View getAnchorView() {
        return null;
    }

    @Override // o.l70
    @Nullable
    public ImageView getDownloadIconView() {
        return null;
    }

    @Override // o.l70
    @NotNull
    public ProgressBar getProgressView() {
        ProgressBar progressBar = getBinding().d;
        cr3.e(progressBar, "binding.downloadProgress");
        return progressBar;
    }

    @Override // o.l70
    @NotNull
    public TextView getSizeView() {
        TextView textView = getBinding().e;
        cr3.e(textView, "binding.downloadSize");
        return textView;
    }

    @Override // o.l70
    @NotNull
    public TextView getSpeedView() {
        TextView textView = getBinding().f;
        cr3.e(textView, "binding.downloadSpeed");
        return textView;
    }

    @Override // o.l70
    @Nullable
    public TextView getStatusView() {
        return null;
    }

    @Override // com.wandoujia.mvc.BaseView
    @NotNull
    public View getView() {
        return this;
    }

    public final void l(List list, jj5 jj5Var) {
        List list2;
        DownloadingHelper downloadingHelper = DownloadingHelper.a;
        if (list == null) {
            list2 = Collections.emptyList();
            cr3.e(list2, "emptyList()");
        } else {
            list2 = list;
        }
        List g = downloadingHelper.g(list2);
        this.f.clear();
        if (list != null && !list.isEmpty()) {
            if (jj5Var != null) {
                this.f.addAll(g);
            } else {
                this.f = g;
            }
            q(jj5Var);
            return;
        }
        p();
    }

    public final void m(DownloadData downloadData, boolean z) {
        TaskCardModel taskCardModel;
        Object d = downloadData.d();
        if (d instanceof TaskCardModel) {
            taskCardModel = (TaskCardModel) d;
        } else {
            taskCardModel = null;
        }
        if (taskCardModel != null && z) {
            this.e.d(this);
            this.e.bind(this, taskCardModel.p());
            getBinding().h.setText(taskCardModel.e().a(getBinding().h));
        }
    }

    @Override // o.mg5
    public void n(TaskInfo taskInfo) {
        cr3.f(taskInfo, "taskInfo");
        w(taskInfo.a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        CardRecyclerView cardRecyclerView = getBinding().c;
        CardRecyclerView cardRecyclerView2 = getBinding().c;
        cr3.e(cardRecyclerView2, "binding.coverContainer");
        cardRecyclerView.setLayoutManager(new CardLayoutManager(cardRecyclerView2, 0, 2, null));
        getBinding().c.setItemAnimator(this.c);
        getBinding().c.setAdapter(this.b);
        getBinding().b.setOnClickListener(new View.OnClickListener() { // from class: o.yu1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadingHeaderView.x(DownloadingHeaderView.this, view);
            }
        });
    }

    public final void p() {
        getBinding().i.setText(R.string.downloading);
    }

    public final void q(jj5 jj5Var) {
        if (this.f.isEmpty()) {
            p();
            return;
        }
        getBinding().b().setVisibility(0);
        getBinding().d.setVisibility(0);
        getBinding().i.setText(getContext().getString(R.string.downloading_number, Integer.valueOf(this.f.size())));
        Integer num = (Integer) DownloadingHelper.a.i().get(((TaskCardModel) ((DownloadData) this.f.get(0)).d()).p().b().i);
        if (num != null && num.intValue() == 0) {
            C((gn7) this.h.get(DownloadInfo.Status.DOWNLOADING), this.f, jj5Var);
        } else if (num != null && num.intValue() == 1) {
            C((gn7) this.h.get(DownloadInfo.Status.PENDING), this.f, jj5Var);
        } else if (num != null && num.intValue() == 2) {
            C((gn7) this.h.get(DownloadInfo.Status.PAUSED), this.f, jj5Var);
        } else if (num != null && num.intValue() == 3) {
            C((gn7) this.h.get(DownloadInfo.Status.FAILED), this.f, jj5Var);
        } else {
            p();
        }
    }

    public final boolean u() {
        return this.f.isEmpty();
    }

    public final void v() {
        STNavigator sTNavigator = STNavigator.a;
        Context context = getContext();
        cr3.e(context, "context");
        dd3.a.a(sTNavigator, context, "/files_downloading", null, LaunchFlag.SINGLE_TASK, 4, null);
    }

    public final void w(long j) {
        if (!DownloadingHelper.a.o(this.f, j)) {
            return;
        }
        if (this.f.size() <= 1) {
            t(this, null, 1, null);
            return;
        }
        getBinding().i.setText(getContext().getString(R.string.downloading_number, Integer.valueOf(this.f.size())));
        m((DownloadData) this.f.get(0), true);
        this.b.l(j, new vu2() { // from class: com.snaptube.premium.files.downloading.view.DownloadingHeaderView$onDownloadRemove$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return dd8.a;
            }

            public final void invoke(int i) {
                DownloadingHeaderView.this.E(i);
            }
        });
    }

    public final void y() {
        if (this.i) {
            vi2.h();
        }
    }

    public final void z(boolean z) {
        int i;
        boolean z2 = this.i;
        if (z2 == z) {
            return;
        }
        if (z2) {
            vi2.h();
        }
        this.i = z;
        int height = getHeight();
        if (z) {
            i = this.j;
        } else {
            i = 0;
        }
        ViewExtKt.g(this, true);
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(height, i);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.xu1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DownloadingHeaderView.A(DownloadingHeaderView.this, valueAnimator2);
            }
        });
        ofInt.addListener(new a(z));
        ofInt.setDuration(300L);
        ofInt.start();
        this.k = ofInt;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadingHeaderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ DownloadingHeaderView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadingHeaderView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.a = b.b(new tu2() { // from class: com.snaptube.premium.files.downloading.view.DownloadingHeaderView$binding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ns8 invoke() {
                return ns8.c(LayoutInflater.from(context), this);
            }
        });
        this.b = new uu1();
        this.c = new lr6();
        this.d = new kr6();
        this.e = new ry7();
        this.f = new ArrayList();
        TextView textView = getBinding().f;
        cr3.e(textView, "binding.downloadSpeed");
        ProgressBar progressBar = getBinding().d;
        cr3.e(progressBar, "binding.downloadProgress");
        gi1 gi1Var = new gi1(context, textView, progressBar);
        this.g = gi1Var;
        this.h = d.j(ca8.a(DownloadInfo.Status.DOWNLOADING, new gi1.a()), ca8.a(DownloadInfo.Status.PENDING, new gi1.a()), ca8.a(DownloadInfo.Status.PAUSED, new gi1.c()), ca8.a(DownloadInfo.Status.FAILED, new gi1.b()));
        this.j = context.getResources().getDimensionPixelOffset(R.dimen.files_downloading_head_view_height);
    }
}
