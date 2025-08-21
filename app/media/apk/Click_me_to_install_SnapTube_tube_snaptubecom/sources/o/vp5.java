package o;

import androidx.recyclerview.widget.g;
import com.dayuwuxian.clean.bean.PhotoInfo;
import java.util.List;
/* loaded from: classes2.dex */
public final class vp5 extends g.b {
    public final List a;
    public final List b;

    public vp5(List list, List list2) {
        cr3.f(list, "oldDataList");
        cr3.f(list2, "newDataList");
        this.a = list;
        this.b = list2;
    }

    @Override // androidx.recyclerview.widget.g.b
    public boolean areContentsTheSame(int i, int i2) {
        return cr3.a(this.a.get(i), this.b.get(i2));
    }

    @Override // androidx.recyclerview.widget.g.b
    public boolean areItemsTheSame(int i, int i2) {
        return cr3.a(((PhotoInfo) this.a.get(i)).getUri(), ((PhotoInfo) this.b.get(i2)).getUri());
    }

    @Override // androidx.recyclerview.widget.g.b
    public int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.g.b
    public int getOldListSize() {
        return this.a.size();
    }
}
