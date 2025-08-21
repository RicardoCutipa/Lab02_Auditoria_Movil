package com.dayuwuxian.safebox.adapter.viewholder;

import androidx.recyclerview.widget.BaseViewHolder;
import com.snaptube.premium.base.ui.R$drawable;
import kotlin.Metadata;
import o.cr3;
import o.h29;
import o.sk8;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/dayuwuxian/safebox/adapter/viewholder/VaultSelectAllViewHolder;", "Landroidx/recyclerview/widget/BaseViewHolder;", "Lo/h29;", "selectAllItemBinding", "<init>", "(Lo/h29;)V", "Lo/sk8;", "vaultSelectAllStatus", "Lo/dd8;", "O", "(Lo/sk8;)V", "a", "Lo/h29;", "P", "()Lo/h29;", "safebox_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class VaultSelectAllViewHolder extends BaseViewHolder {
    public final h29 a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VaultSelectAllViewHolder(o.h29 r3) {
        /*
            r2 = this;
            java.lang.String r0 = "selectAllItemBinding"
            o.cr3.f(r3, r0)
            android.widget.LinearLayout r0 = r3.b()
            java.lang.String r1 = "selectAllItemBinding.root"
            o.cr3.e(r0, r1)
            r2.<init>(r0)
            r2.a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.safebox.adapter.viewholder.VaultSelectAllViewHolder.<init>(o.h29):void");
    }

    public final void O(sk8 sk8Var) {
        cr3.f(sk8Var, "vaultSelectAllStatus");
        if (sk8Var.a().getSelectedPositions().size() == 0) {
            this.a.b.setImageResource(R$drawable.ic_check_unselected);
        } else if (sk8Var.a().getSelectedPositions().size() < sk8Var.b()) {
            this.a.b.setImageResource(R$drawable.ic_check_selected);
        } else {
            this.a.b.setImageResource(R$drawable.ic_check);
            this.a.b.setImageTintList(null);
        }
    }

    public final h29 P() {
        return this.a;
    }
}
