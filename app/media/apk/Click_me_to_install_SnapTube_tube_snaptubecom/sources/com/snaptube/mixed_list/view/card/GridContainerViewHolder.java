package com.snaptube.mixed_list.view.card;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.trello.rxlifecycle.components.RxFragment;
import o.cr3;
import o.f0;
import o.gi7;
import o.jk1;
import o.vc3;
/* loaded from: classes3.dex */
public abstract class GridContainerViewHolder extends f0 {
    public final int s;
    public final int t;
    public final int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridContainerViewHolder(RxFragment rxFragment, View view, vc3 vc3Var, int i, int i2, int i3) {
        super(rxFragment, view, vc3Var, i2 != Integer.MAX_VALUE ? i2 * i : Integer.MAX_VALUE);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, "itemView");
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.s = i;
        this.t = i2;
        this.u = i3;
    }

    @Override // o.f0
    public void h0() {
        super.h0();
        final Context V = V();
        final int i = this.s;
        this.m.setLayoutManager(new GridLayoutManager(V, i) { // from class: com.snaptube.mixed_list.view.card.GridContainerViewHolder$initRecyclerView$layoutManager$1
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
                cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
                super.onLayoutChildren(sVar, xVar);
                GridContainerViewHolder.this.z();
            }
        });
        this.m.addItemDecoration(new gi7(this.s, jk1.b(V(), this.u)));
    }
}
