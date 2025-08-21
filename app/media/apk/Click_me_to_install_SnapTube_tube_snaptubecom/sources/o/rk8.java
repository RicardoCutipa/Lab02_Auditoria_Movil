package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.dayuwuxian.safebox.adapter.viewholder.VaultSelectAllViewHolder;
/* loaded from: classes2.dex */
public final class rk8 extends BaseItemBinder {
    public final View.OnClickListener a;

    public rk8(View.OnClickListener onClickListener) {
        cr3.f(onClickListener, "clickListener");
        this.a = onClickListener;
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: a */
    public void convert(VaultSelectAllViewHolder vaultSelectAllViewHolder, sk8 sk8Var) {
        cr3.f(vaultSelectAllViewHolder, "holder");
        cr3.f(sk8Var, "data");
        vaultSelectAllViewHolder.O(sk8Var);
        vaultSelectAllViewHolder.P().d.setOnClickListener(this.a);
    }

    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    /* renamed from: b */
    public VaultSelectAllViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        h29 c = h29.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        cr3.e(c, "inflate(\n        LayoutI…nt,\n        false\n      )");
        return new VaultSelectAllViewHolder(c);
    }
}
