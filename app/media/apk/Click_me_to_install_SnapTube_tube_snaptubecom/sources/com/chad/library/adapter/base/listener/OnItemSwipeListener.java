package com.chad.library.adapter.base.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes2.dex */
public interface OnItemSwipeListener {
    void clearView(RecyclerView.a0 a0Var, int i);

    void onItemSwipeMoving(Canvas canvas, RecyclerView.a0 a0Var, float f, float f2, boolean z);

    void onItemSwipeStart(RecyclerView.a0 a0Var, int i);

    void onItemSwiped(RecyclerView.a0 a0Var, int i);
}
