package com.snaptube.mixed_list.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.view.LifecycleImageView;
/* loaded from: classes3.dex */
public class LifecycleRecyclerView extends RecyclerView {
    public LifecycleImageView.a a;

    public LifecycleRecyclerView(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LifecycleImageView.a aVar = this.a;
        if (aVar != null) {
            aVar.onAttachedToWindow();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LifecycleImageView.a aVar = this.a;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    public void setObserver(LifecycleImageView.a aVar) {
        this.a = aVar;
    }

    public LifecycleRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LifecycleRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
