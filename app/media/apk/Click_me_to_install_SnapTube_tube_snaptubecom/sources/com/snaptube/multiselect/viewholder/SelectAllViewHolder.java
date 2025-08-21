package com.snaptube.multiselect.viewholder;

import androidx.recyclerview.widget.BaseViewHolder;
import com.snaptube.multiselect.pojo.SelectAllStatus;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.cr3;
import o.h29;
import o.nf1;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/snaptube/multiselect/viewholder/SelectAllViewHolder;", "Landroidx/recyclerview/widget/BaseViewHolder;", "Lo/h29;", "selectAllItemBinding", "<init>", "(Lo/h29;)V", "Lcom/snaptube/multiselect/pojo/SelectAllStatus;", "selectAllStatus", "Lo/dd8;", "O", "(Lcom/snaptube/multiselect/pojo/SelectAllStatus;)V", "", "S", "()Z", "", "R", "(Lcom/snaptube/multiselect/pojo/SelectAllStatus;)I", SnaptubeNetworkAdapter.MODE, "P", "(I)V", "a", "Lo/h29;", "Q", "()Lo/h29;", "b", "I", "currentMode", c.a, "Lcom/snaptube/multiselect/pojo/SelectAllStatus;", "d", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class SelectAllViewHolder extends BaseViewHolder {
    public static final a d = new a(null);
    public final h29 a;
    public int b;
    public SelectAllStatus c;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SelectAllViewHolder(o.h29 r3) {
        /*
            r2 = this;
            java.lang.String r0 = "selectAllItemBinding"
            o.cr3.f(r3, r0)
            android.widget.LinearLayout r0 = r3.b()
            java.lang.String r1 = "selectAllItemBinding.root"
            o.cr3.e(r0, r1)
            r2.<init>(r0)
            r2.a = r3
            r3 = -1
            r2.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.multiselect.viewholder.SelectAllViewHolder.<init>(o.h29):void");
    }

    public final void O(SelectAllStatus selectAllStatus) {
        cr3.f(selectAllStatus, "selectAllStatus");
        this.c = selectAllStatus;
        int R = R(selectAllStatus);
        if (this.b != R) {
            P(R);
        }
    }

    public final void P(int i) {
        this.b = i;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.a.b.setImageResource(R.drawable.ic_check);
                    this.a.b.setImageTintList(null);
                    return;
                }
                return;
            }
            this.a.b.setImageResource(R.drawable.ic_check_selected);
            return;
        }
        this.a.b.setImageResource(R.drawable.ic_check_unselected);
    }

    public final h29 Q() {
        return this.a;
    }

    public final int R(SelectAllStatus selectAllStatus) {
        if (selectAllStatus.getSelectStMultiSelector().getSelectedPositions().size() == 0) {
            return 0;
        }
        if (selectAllStatus.getSelectStMultiSelector().getSelectedPositions().size() < selectAllStatus.getTotalCount()) {
            return 1;
        }
        return 2;
    }

    public final boolean S() {
        SelectAllStatus selectAllStatus = this.c;
        if (selectAllStatus == null) {
            return false;
        }
        cr3.c(selectAllStatus);
        if (this.b == R(selectAllStatus)) {
            return false;
        }
        return true;
    }
}
