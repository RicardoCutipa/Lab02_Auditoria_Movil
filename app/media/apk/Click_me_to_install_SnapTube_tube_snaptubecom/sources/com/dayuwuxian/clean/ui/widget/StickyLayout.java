package com.dayuwuxian.clean.ui.widget;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.nf1;
import o.uo7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\n\"\b\b\u0001\u0010\f*\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010%\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020'¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00106\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/dayuwuxian/clean/ui/widget/StickyLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "T", "Landroidx/recyclerview/widget/RecyclerView$a0;", "VH", "Landroidx/recyclerview/widget/n;", PubnativeInsightCrashModel.ERROR_ADAPTER, "Lo/dd8;", "setAdapter", "(Landroidx/recyclerview/widget/n;)V", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layoutManager", "setLayoutManager", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V", "Landroid/view/ViewGroup;", "getStickContainer", "()Landroid/view/ViewGroup;", "Lo/uo7;", "itemDecoration", "m0", "(Lo/uo7;)V", "n0", "()V", "", "changed", "left", VerticalAlignment.TOP, "right", VerticalAlignment.BOTTOM, "onLayout", "(ZIIII)V", "Landroid/os/Parcelable;", "getListState", "()Landroid/os/Parcelable;", "parcelable", "o0", "(Landroid/os/Parcelable;)V", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "z", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "A", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Landroid/widget/FrameLayout;", "B", "Landroid/widget/FrameLayout;", "mStickHeader", "C", "Lo/uo7;", "mStickSectionItemDecoration", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class StickyLayout extends ConstraintLayout {
    public RecyclerView A;
    public final FrameLayout B;
    public uo7 C;
    public final AttributeSet z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StickyLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    @Nullable
    public final AttributeSet getAttrs() {
        return this.z;
    }

    @Nullable
    public final Parcelable getListState() {
        RecyclerView.LayoutManager layoutManager = this.A.getLayoutManager();
        if (layoutManager != null) {
            return layoutManager.onSaveInstanceState();
        }
        return null;
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return this.A;
    }

    @NotNull
    public final ViewGroup getStickContainer() {
        return this.B;
    }

    public final void m0(uo7 uo7Var) {
        cr3.f(uo7Var, "itemDecoration");
        this.C = uo7Var;
        this.A.addItemDecoration(uo7Var);
    }

    public final void n0() {
        this.A.invalidate();
    }

    public final void o0(Parcelable parcelable) {
        cr3.f(parcelable, "parcelable");
        RecyclerView.LayoutManager layoutManager = this.A.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.onRestoreInstanceState(parcelable);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        uo7 uo7Var = this.C;
        if (uo7Var != null) {
            FrameLayout frameLayout = this.B;
            frameLayout.layout(frameLayout.getLeft(), uo7Var.k(), this.B.getRight(), uo7Var.k() + this.B.getHeight());
        }
    }

    public final <T, VH extends RecyclerView.a0> void setAdapter(@NotNull n nVar) {
        cr3.f(nVar, PubnativeInsightCrashModel.ERROR_ADAPTER);
        this.A.setAdapter(nVar);
    }

    public final void setLayoutManager(@NotNull RecyclerView.LayoutManager layoutManager) {
        cr3.f(layoutManager, "layoutManager");
        this.A.setLayoutManager(layoutManager);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StickyLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ StickyLayout(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StickyLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.z = attributeSet;
        this.A = new RecyclerView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.B = frameLayout;
        addView(this.A, new ConstraintLayout.b(-1, -1));
        addView(frameLayout, new ConstraintLayout.b(-1, -2));
    }
}
