package com.chad.library.adapter.base.listener;

import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes2.dex */
public interface OnItemDragListener {
    void onItemDragEnd(RecyclerView.a0 a0Var, int i);

    void onItemDragMoving(RecyclerView.a0 a0Var, int i, RecyclerView.a0 a0Var2, int i2);

    void onItemDragStart(RecyclerView.a0 a0Var, int i);
}
