package com.snaptube.premium.files.binder.viewholder;

import android.app.Activity;
import android.view.View;
import com.chad.library.adapter.base.viewholder.multiselect.BaseSwappingHolder;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.phoenix.download.card.model.TaskCardModel;
import com.phoenix.view.button.a;
import com.snaptube.mixed_list.view.ItemViewWrapper;
import com.snaptube.premium.activity.VaultActivity;
import com.snaptube.premium.files.binder.viewholder.DownloadingViewHolder;
import com.snaptube.premium.files.downloading.view.DownloadingItemView;
import kotlin.Metadata;
import o.cr3;
import o.ey4;
import o.km7;
import o.mg5;
import o.on5;
import o.st1;
import o.u3;
import o.vi2;
import o.vv7;
import o.yk6;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010\u001aR\u0018\u0010%\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/snaptube/premium/files/binder/viewholder/DownloadingViewHolder;", "Lcom/chad/library/adapter/base/viewholder/multiselect/BaseSwappingHolder;", "Lo/ey4;", "Lo/st1$a;", "Landroid/view/View;", "itemView", "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "multiSelector", "<init>", "(Landroid/view/View;Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;)V", "Lo/km7$a;", "callback", "Lo/dd8;", "W", "(Lo/km7$a;)V", "Z", "()V", "", "L", "()Ljava/lang/Object;", "any", "t", "(Ljava/lang/Object;)V", "", "isActivated", "setActivated", "(Z)V", "Lcom/phoenix/download/card/model/TaskCardModel;", "taskCardModel", "Lo/mg5;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "U", "(Lo/km7$a;Lcom/phoenix/download/card/model/TaskCardModel;Lo/mg5;)V", "enter", "A", "a", "Ljava/lang/Object;", "animateTag", "Lcom/snaptube/premium/files/downloading/view/DownloadingItemView;", "b", "Lcom/snaptube/premium/files/downloading/view/DownloadingItemView;", "contentCardView", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class DownloadingViewHolder extends BaseSwappingHolder implements ey4, st1.a {
    public Object a;
    public DownloadingItemView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadingViewHolder(View view, MultiSelector multiSelector) {
        super(view, multiSelector);
        DownloadingItemView downloadingItemView;
        cr3.f(view, "itemView");
        cr3.f(multiSelector, "multiSelector");
        if (view instanceof ItemViewWrapper) {
            View originView = ((ItemViewWrapper) view).getOriginView();
            cr3.d(originView, "null cannot be cast to non-null type com.snaptube.premium.files.downloading.view.DownloadingItemView");
            downloadingItemView = (DownloadingItemView) originView;
        } else {
            downloadingItemView = (DownloadingItemView) view;
        }
        this.b = downloadingItemView;
    }

    public static final void V(u3 u3Var) {
        if (u3Var instanceof on5) {
            vi2.d("click_myfiles_downloading_pause");
        } else if (u3Var instanceof yk6) {
            vi2.d("click_myfiles_downloading_continue");
        }
    }

    private final void W(final km7.a aVar) {
        if (this.itemView instanceof ItemViewWrapper) {
            this.b.getImageView().setOnLongClickListener(new View.OnLongClickListener() { // from class: o.sv1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean X;
                    X = DownloadingViewHolder.X(DownloadingViewHolder.this, aVar, view);
                    return X;
                }
            });
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: o.tv1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DownloadingViewHolder.Y(DownloadingViewHolder.this, aVar, view);
                }
            });
        }
        setSelectionModeBackgroundDrawable(null);
    }

    public static final boolean X(DownloadingViewHolder downloadingViewHolder, km7.a aVar, View view) {
        cr3.f(downloadingViewHolder, "this$0");
        cr3.f(aVar, "$callback");
        Activity i = vv7.i(view.getContext());
        if (!downloadingViewHolder.getMultiSelector().isSelectable() && !(i instanceof VaultActivity)) {
            downloadingViewHolder.getMultiSelector().setSelectable(true);
            downloadingViewHolder.getMultiSelector().setSelected(downloadingViewHolder, true);
            aVar.m1();
        }
        return true;
    }

    public static final void Y(DownloadingViewHolder downloadingViewHolder, km7.a aVar, View view) {
        cr3.f(downloadingViewHolder, "this$0");
        cr3.f(aVar, "$callback");
        if (downloadingViewHolder.getMultiSelector().isSelectable()) {
            downloadingViewHolder.getMultiSelector().tapSelection(downloadingViewHolder);
            aVar.p();
        }
    }

    private final void Z() {
        View view = this.itemView;
        if (view instanceof ItemViewWrapper) {
            cr3.d(view, "null cannot be cast to non-null type com.snaptube.mixed_list.view.ItemViewWrapper");
            ((ItemViewWrapper) view).setInterceptTouchEvent(getMultiSelector().isSelectable());
        }
    }

    @Override // o.ey4
    public void A(boolean z) {
        View view = this.itemView;
        if (view instanceof ItemViewWrapper) {
            cr3.d(view, "null cannot be cast to non-null type com.snaptube.mixed_list.view.ItemViewWrapper");
            ItemViewWrapper itemViewWrapper = (ItemViewWrapper) view;
            if (z) {
                itemViewWrapper.c();
            } else {
                itemViewWrapper.d();
            }
        }
    }

    @Override // o.st1.a
    public Object L() {
        return this.a;
    }

    public final void U(km7.a aVar, TaskCardModel taskCardModel, mg5 mg5Var) {
        cr3.f(aVar, "callback");
        if (taskCardModel != null) {
            this.b.k(mg5Var);
            this.b.j(taskCardModel);
            W(aVar);
            this.b.setActionListener(new a.InterfaceC0349a() { // from class: o.rv1
                @Override // com.phoenix.view.button.a.InterfaceC0349a
                public final void a(u3 u3Var) {
                    DownloadingViewHolder.V(u3Var);
                }
            });
        }
    }

    @Override // com.chad.library.adapter.base.viewholder.multiselect.SwappingHolder, com.chad.library.adapter.base.viewholder.multiselect.SelectableHolder
    public void setActivated(boolean z) {
        super.setActivated(z);
        Z();
    }

    @Override // o.st1.a
    public void t(Object obj) {
        this.a = obj;
    }
}
