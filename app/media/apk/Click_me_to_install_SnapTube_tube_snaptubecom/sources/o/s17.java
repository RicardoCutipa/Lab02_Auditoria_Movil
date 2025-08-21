package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.snaptube.multiselect.pojo.SelectAllStatus;
import com.snaptube.multiselect.viewholder.SelectAllViewHolder;
/* loaded from: classes3.dex */
public final class s17 extends BaseItemBinder {
    public final View.OnClickListener a;

    public s17(View.OnClickListener onClickListener) {
        cr3.f(onClickListener, "cl");
        this.a = onClickListener;
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: a */
    public void convert(SelectAllViewHolder selectAllViewHolder, SelectAllStatus selectAllStatus) {
        cr3.f(selectAllViewHolder, "holder");
        cr3.f(selectAllStatus, "data");
        selectAllViewHolder.O(selectAllStatus);
        selectAllViewHolder.Q().d.setOnClickListener(this.a);
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: b */
    public SelectAllViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        h29 c = h29.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        cr3.e(c, "inflate(\n        LayoutI…nt,\n        false\n      )");
        return new SelectAllViewHolder(c);
    }
}
