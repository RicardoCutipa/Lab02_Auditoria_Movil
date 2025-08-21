package com.intercom.input.gallery.adapter;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes2.dex */
public class EndlessRecyclerScrollListener extends RecyclerView.q {
    @NonNull
    private final EndlessScrollListener endlessScrollListener;
    @NonNull
    private final LinearLayoutManager layoutManager;
    private int maxCount = Integer.MIN_VALUE;

    public EndlessRecyclerScrollListener(@NonNull LinearLayoutManager linearLayoutManager, @NonNull EndlessScrollListener endlessScrollListener) {
        this.layoutManager = linearLayoutManager;
        this.endlessScrollListener = endlessScrollListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        int childCount = recyclerView.getChildCount();
        int itemCount = this.layoutManager.getItemCount();
        if (itemCount - childCount <= this.layoutManager.findFirstVisibleItemPosition() && itemCount < this.maxCount) {
            this.endlessScrollListener.onLoadMore();
        }
    }

    public void setMaxCount(int i) {
        this.maxCount = i;
    }
}
