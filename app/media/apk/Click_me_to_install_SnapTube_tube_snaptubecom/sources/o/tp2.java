package o;

import androidx.recyclerview.widget.g;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.SingleFormatViewModel;
import java.util.List;
/* loaded from: classes3.dex */
public final class tp2 extends g.b {
    public final List a;
    public final List b;

    public tp2(List list, List list2) {
        cr3.f(list, "oldList");
        cr3.f(list2, "newList");
        this.a = list;
        this.b = list2;
    }

    @Override // androidx.recyclerview.widget.g.b
    public boolean areContentsTheSame(int i, int i2) {
        aq2 aq2Var = (aq2) this.a.get(i);
        aq2 aq2Var2 = (aq2) this.b.get(i2);
        if ((aq2Var instanceof SingleFormatViewModel) && (aq2Var2 instanceof SingleFormatViewModel)) {
            return true;
        }
        if (aq2Var.a() == 1) {
            cr3.d(aq2Var, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel");
            cr3.d(aq2Var2, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel");
            return cr3.a(((FormatViewModel) aq2Var).d(), ((FormatViewModel) aq2Var2).d());
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.g.b
    public boolean areItemsTheSame(int i, int i2) {
        aq2 aq2Var = (aq2) this.a.get(i);
        aq2 aq2Var2 = (aq2) this.b.get(i2);
        if (aq2Var.a() != aq2Var2.a()) {
            return false;
        }
        if ((aq2Var instanceof SingleFormatViewModel) && (aq2Var2 instanceof SingleFormatViewModel)) {
            SingleFormatViewModel singleFormatViewModel = (SingleFormatViewModel) aq2Var;
            SingleFormatViewModel singleFormatViewModel2 = (SingleFormatViewModel) aq2Var2;
            if (!cr3.a(singleFormatViewModel.p(), singleFormatViewModel2.p()) || !cr3.a(singleFormatViewModel.s(), singleFormatViewModel2.s())) {
                return false;
            }
            return true;
        } else if (aq2Var.a() != 1) {
            return true;
        } else {
            cr3.d(aq2Var, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel");
            FormatViewModel formatViewModel = (FormatViewModel) aq2Var;
            cr3.d(aq2Var2, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel");
            FormatViewModel formatViewModel2 = (FormatViewModel) aq2Var2;
            if (formatViewModel.b().getQuality() != formatViewModel2.b().getQuality() || !cr3.a(formatViewModel.b().getAlias(), formatViewModel2.b().getAlias())) {
                return false;
            }
            return true;
        }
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
