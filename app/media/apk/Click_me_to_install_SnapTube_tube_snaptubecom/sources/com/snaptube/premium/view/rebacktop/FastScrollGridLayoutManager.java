package com.snaptube.premium.view.rebacktop;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import o.hf3;
import o.vd2;
/* loaded from: classes4.dex */
public class FastScrollGridLayoutManager extends GridLayoutManager implements hf3 {
    public boolean a;
    public vd2 b;

    public FastScrollGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        t(context);
    }

    @Override // o.hf3
    public void f(boolean z) {
        this.a = z;
    }

    public final void s(int i) {
        this.b.p(i);
        startSmoothScroll(this.b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i) {
        if (this.a) {
            s(i);
        } else {
            super.smoothScrollToPosition(recyclerView, xVar, i);
        }
    }

    public final void t(Context context) {
        this.b = new vd2(context);
    }

    public FastScrollGridLayoutManager(Context context, int i) {
        super(context, i);
        t(context);
    }
}
