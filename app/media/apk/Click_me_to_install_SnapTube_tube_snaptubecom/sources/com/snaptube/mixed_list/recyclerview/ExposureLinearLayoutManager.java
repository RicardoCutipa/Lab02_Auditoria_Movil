package com.snaptube.mixed_list.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import o.tb3;
import o.w04;
/* loaded from: classes3.dex */
public class ExposureLinearLayoutManager extends LinearLayoutManager implements tb3 {
    public w04 a;

    public ExposureLinearLayoutManager(Context context) {
        super(context);
    }

    @Override // o.tb3
    public void k(w04 w04Var) {
        this.a = w04Var;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        w04 w04Var = this.a;
        if (w04Var != null) {
            w04Var.z(xVar);
        }
    }

    public ExposureLinearLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
    }

    public ExposureLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
