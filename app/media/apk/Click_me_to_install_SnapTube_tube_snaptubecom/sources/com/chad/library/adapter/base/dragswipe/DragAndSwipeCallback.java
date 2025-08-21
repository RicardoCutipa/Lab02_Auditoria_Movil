package com.chad.library.adapter.base.dragswipe;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;
import com.chad.library.R$id;
import com.chad.library.adapter.base.module.BaseDraggableModule;
/* loaded from: classes2.dex */
public class DragAndSwipeCallback extends k.e {
    private BaseDraggableModule mDraggableModule;
    private float mMoveThreshold = 0.1f;
    private float mSwipeThreshold = 0.7f;
    private int mDragMoveFlags = 15;
    private int mSwipeMoveFlags = 32;

    public DragAndSwipeCallback(BaseDraggableModule baseDraggableModule) {
        this.mDraggableModule = baseDraggableModule;
    }

    private boolean isViewCreateByAdapter(@NonNull RecyclerView.a0 a0Var) {
        int itemViewType = a0Var.getItemViewType();
        if (itemViewType != 268435729 && itemViewType != 268436002 && itemViewType != 268436275 && itemViewType != 268436821) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.k.e
    public void clearView(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
        super.clearView(recyclerView, a0Var);
        if (isViewCreateByAdapter(a0Var)) {
            return;
        }
        View view = a0Var.itemView;
        int i = R$id.BaseQuickAdapter_dragging_support;
        if (view.getTag(i) != null && ((Boolean) a0Var.itemView.getTag(i)).booleanValue()) {
            BaseDraggableModule baseDraggableModule = this.mDraggableModule;
            if (baseDraggableModule != null) {
                baseDraggableModule.onItemDragEnd(a0Var);
            }
            a0Var.itemView.setTag(i, Boolean.FALSE);
        }
        View view2 = a0Var.itemView;
        int i2 = R$id.BaseQuickAdapter_swiping_support;
        if (view2.getTag(i2) != null && ((Boolean) a0Var.itemView.getTag(i2)).booleanValue()) {
            BaseDraggableModule baseDraggableModule2 = this.mDraggableModule;
            if (baseDraggableModule2 != null) {
                baseDraggableModule2.onItemSwipeClear(a0Var);
            }
            a0Var.itemView.setTag(i2, Boolean.FALSE);
        }
    }

    @Override // androidx.recyclerview.widget.k.e
    public float getMoveThreshold(@NonNull RecyclerView.a0 a0Var) {
        return this.mMoveThreshold;
    }

    @Override // androidx.recyclerview.widget.k.e
    public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
        if (isViewCreateByAdapter(a0Var)) {
            return k.e.makeMovementFlags(0, 0);
        }
        return k.e.makeMovementFlags(this.mDragMoveFlags, this.mSwipeMoveFlags);
    }

    @Override // androidx.recyclerview.widget.k.e
    public float getSwipeThreshold(@NonNull RecyclerView.a0 a0Var) {
        return this.mSwipeThreshold;
    }

    @Override // androidx.recyclerview.widget.k.e
    public boolean isItemViewSwipeEnabled() {
        BaseDraggableModule baseDraggableModule = this.mDraggableModule;
        if (baseDraggableModule != null) {
            return baseDraggableModule.isSwipeEnabled();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.k.e
    public boolean isLongPressDragEnabled() {
        BaseDraggableModule baseDraggableModule = this.mDraggableModule;
        if (baseDraggableModule == null || !baseDraggableModule.isDragEnabled() || this.mDraggableModule.hasToggleView()) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.k.e
    public void onChildDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, float f, float f2, int i, boolean z) {
        super.onChildDrawOver(canvas, recyclerView, a0Var, f, f2, i, z);
        if (i == 1 && !isViewCreateByAdapter(a0Var)) {
            View view = a0Var.itemView;
            canvas.save();
            if (f > 0.0f) {
                canvas.clipRect(view.getLeft(), view.getTop(), view.getLeft() + f, view.getBottom());
                canvas.translate(view.getLeft(), view.getTop());
            } else {
                canvas.clipRect(view.getRight() + f, view.getTop(), view.getRight(), view.getBottom());
                canvas.translate(view.getRight() + f, view.getTop());
            }
            BaseDraggableModule baseDraggableModule = this.mDraggableModule;
            if (baseDraggableModule != null) {
                baseDraggableModule.onItemSwiping(canvas, a0Var, f, f2, z);
            }
            canvas.restore();
        }
    }

    @Override // androidx.recyclerview.widget.k.e
    public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.a0 a0Var2) {
        if (a0Var.getItemViewType() == a0Var2.getItemViewType()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.k.e
    public void onMoved(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, int i, @NonNull RecyclerView.a0 a0Var2, int i2, int i3, int i4) {
        super.onMoved(recyclerView, a0Var, i, a0Var2, i2, i3, i4);
        BaseDraggableModule baseDraggableModule = this.mDraggableModule;
        if (baseDraggableModule != null) {
            baseDraggableModule.onItemDragMoving(a0Var, a0Var2);
        }
    }

    @Override // androidx.recyclerview.widget.k.e
    public void onSelectedChanged(RecyclerView.a0 a0Var, int i) {
        if (i == 2 && !isViewCreateByAdapter(a0Var)) {
            BaseDraggableModule baseDraggableModule = this.mDraggableModule;
            if (baseDraggableModule != null) {
                baseDraggableModule.onItemDragStart(a0Var);
            }
            a0Var.itemView.setTag(R$id.BaseQuickAdapter_dragging_support, Boolean.TRUE);
        } else if (i == 1 && !isViewCreateByAdapter(a0Var)) {
            BaseDraggableModule baseDraggableModule2 = this.mDraggableModule;
            if (baseDraggableModule2 != null) {
                baseDraggableModule2.onItemSwipeStart(a0Var);
            }
            a0Var.itemView.setTag(R$id.BaseQuickAdapter_swiping_support, Boolean.TRUE);
        }
        super.onSelectedChanged(a0Var, i);
    }

    @Override // androidx.recyclerview.widget.k.e
    public void onSwiped(@NonNull RecyclerView.a0 a0Var, int i) {
        BaseDraggableModule baseDraggableModule;
        if (!isViewCreateByAdapter(a0Var) && (baseDraggableModule = this.mDraggableModule) != null) {
            baseDraggableModule.onItemSwiped(a0Var);
        }
    }

    public void setDragMoveFlags(int i) {
        this.mDragMoveFlags = i;
    }

    public void setMoveThreshold(float f) {
        this.mMoveThreshold = f;
    }

    public void setSwipeMoveFlags(int i) {
        this.mSwipeMoveFlags = i;
    }

    public void setSwipeThreshold(float f) {
        this.mSwipeThreshold = f;
    }
}
