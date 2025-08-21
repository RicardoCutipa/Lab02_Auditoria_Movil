package com.snaptube.premium.reyclerbin.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.reyclerbin.adapter.a;
import o.cr3;
/* loaded from: classes4.dex */
public final class c extends RecyclerView.a0 {
    public final View a;
    public final TextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View view) {
        super(view);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.a = view;
        View findViewById = view.findViewById(R.id.tv_title);
        cr3.e(findViewById, "view.findViewById(R.id.tv_title)");
        this.b = (TextView) findViewById;
    }

    public final void O(a.c cVar) {
        if (cVar != null) {
            this.b.setText(cVar.b());
        }
    }

    public final View getView() {
        return this.a;
    }
}
