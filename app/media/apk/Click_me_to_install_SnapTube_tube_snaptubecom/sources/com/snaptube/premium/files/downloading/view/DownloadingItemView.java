package com.snaptube.premium.files.downloading.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.card.model.TaskCardModel;
import com.phoenix.view.button.StatefulImageView;
import com.phoenix.view.button.a;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.files.downloading.DownloadingHelper;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.snaptube.premium.files.view.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.d;
import kotlin.jvm.JvmOverloads;
import o.ca8;
import o.cr3;
import o.gi1;
import o.gn7;
import o.i14;
import o.jx7;
import o.kx7;
import o.l70;
import o.m40;
import o.mg5;
import o.nf1;
import o.ry7;
import o.tu2;
import o.u3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B'\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b!\u0010\u001cJ\u0011\u0010\"\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\"\u0010\u0016J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\rH\u0014¢\u0006\u0004\b1\u0010\u000fJ#\u00104\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001022\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b6\u0010,R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR \u0010O\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u0002020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lcom/snaptube/premium/files/downloading/view/DownloadingItemView;", "Landroid/widget/RelativeLayout;", "Lo/l70;", "Lo/m40;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lo/dd8;", "l", "()V", "Lcom/phoenix/view/button/a$a;", "actionListener", "setActionListener", "(Lcom/phoenix/view/button/a$a;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lcom/phoenix/view/button/StatefulImageView;", "getImageView", "()Lcom/phoenix/view/button/StatefulImageView;", "Landroid/widget/TextView;", "getSpeedView", "()Landroid/widget/TextView;", "getSizeView", "Landroid/widget/ProgressBar;", "getProgressView", "()Landroid/widget/ProgressBar;", "getStatusView", "getAnchorView", "Landroid/widget/ImageView;", "getDownloadIconView", "()Landroid/widget/ImageView;", "v", "onClick", "(Landroid/view/View;)V", "Lcom/phoenix/download/card/model/TaskCardModel;", "taskCardModel", "j", "(Lcom/phoenix/download/card/model/TaskCardModel;)V", "Lo/mg5;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, CampaignEx.JSON_KEY_AD_K, "(Lo/mg5;)V", "onDetachedFromWindow", "Lo/gn7;", "stataHandler", "m", "(Lo/gn7;Lcom/phoenix/download/card/model/TaskCardModel;)Lo/gn7;", "b", "Lo/kx7;", "a", "Lo/i14;", "getBinding", "()Lo/kx7;", "binding", "Lo/ry7;", "Lo/ry7;", "progressController", c.a, "Lo/mg5;", "onTaskCompleteListener", "Lo/jx7;", "d", "Lo/jx7;", "buttonSelector", "Lo/gi1;", "e", "Lo/gi1;", "defaultStateHandler", "", "Lcom/phoenix/download/DownloadInfo$Status;", f.c, "Ljava/util/Map;", "stateHandlerMap", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class DownloadingItemView extends RelativeLayout implements l70, m40, View.OnClickListener {
    public final i14 a;
    public final ry7 b;
    public mg5 c;
    public final jx7 d;
    public final gi1 e;
    public final Map f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadingItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    private final kx7 getBinding() {
        return (kx7) this.a.getValue();
    }

    private final void l() {
        getBinding().b().setVisibility(8);
    }

    public final void b(TaskCardModel taskCardModel) {
        Object tag = getBinding().c.getTag();
        if ((tag instanceof TaskCardModel) && ((TaskCardModel) tag).p().b().a == taskCardModel.p().b().a && getBinding().c.d0()) {
            return;
        }
        DownloadThumbView downloadThumbView = getBinding().c;
        cr3.e(downloadThumbView, "binding.cover");
        a.c(downloadThumbView, taskCardModel);
        getBinding().c.setTag(taskCardModel);
    }

    @Override // o.l70
    @Nullable
    public View getAnchorView() {
        return null;
    }

    @Override // o.l70
    @NotNull
    public ImageView getDownloadIconView() {
        ImageView imageView = getBinding().g;
        cr3.e(imageView, "binding.status");
        return imageView;
    }

    @Override // o.m40
    @NotNull
    public StatefulImageView getImageView() {
        StatefulImageView statefulImageView = getBinding().b;
        cr3.e(statefulImageView, "binding.actionView");
        return statefulImageView;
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

    public final void j(TaskCardModel taskCardModel) {
        cr3.f(taskCardModel, "taskCardModel");
        Integer num = (Integer) DownloadingHelper.a.i().get(taskCardModel.p().b().i);
        if (num != null && num.intValue() == 0) {
            m((gn7) this.f.get(DownloadInfo.Status.DOWNLOADING), taskCardModel);
        } else if (num != null && num.intValue() == 1) {
            m((gn7) this.f.get(DownloadInfo.Status.PENDING), taskCardModel);
        } else if (num != null && num.intValue() == 2) {
            m((gn7) this.f.get(DownloadInfo.Status.PAUSED), taskCardModel);
        } else if (num != null && num.intValue() == 3) {
            m((gn7) this.f.get(DownloadInfo.Status.FAILED), taskCardModel);
        } else {
            l();
        }
    }

    public final void k(mg5 mg5Var) {
        this.c = mg5Var;
    }

    public final gn7 m(gn7 gn7Var, TaskCardModel taskCardModel) {
        this.b.bind(this, taskCardModel.p());
        this.b.d(this.c);
        this.d.bind(this, taskCardModel.p());
        setTag(taskCardModel.e());
        getBinding().h.setText(taskCardModel.e().a(getBinding().h));
        b(taskCardModel);
        if (gn7Var != null) {
            gn7Var.a(taskCardModel);
        }
        return gn7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object obj;
        u3 c;
        CardViewModel cardViewModel = null;
        if (view != null) {
            obj = view.getTag();
        } else {
            obj = null;
        }
        if (obj instanceof CardViewModel) {
            cardViewModel = (CardViewModel) obj;
        }
        if (cardViewModel != null && (c = cardViewModel.c(this)) != null) {
            c.execute();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.r();
    }

    public final void setActionListener(@NotNull a.InterfaceC0349a interfaceC0349a) {
        cr3.f(interfaceC0349a, "actionListener");
        this.d.s(interfaceC0349a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadingItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ DownloadingItemView(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DownloadingItemView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.a = b.b(new tu2() { // from class: com.snaptube.premium.files.downloading.view.DownloadingItemView$binding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final kx7 invoke() {
                return kx7.a(View.inflate(context, R.layout.task_card_downloading_new, this));
            }
        });
        this.b = new ry7();
        this.d = new jx7();
        TextView textView = getBinding().f;
        cr3.e(textView, "binding.downloadSpeed");
        ProgressBar progressBar = getBinding().d;
        cr3.e(progressBar, "binding.downloadProgress");
        gi1 gi1Var = new gi1(context, textView, progressBar);
        this.e = gi1Var;
        this.f = d.j(ca8.a(DownloadInfo.Status.DOWNLOADING, new gi1.a()), ca8.a(DownloadInfo.Status.PENDING, new gi1.a()), ca8.a(DownloadInfo.Status.PAUSED, new gi1.c()), ca8.a(DownloadInfo.Status.FAILED, new gi1.b()));
    }
}
