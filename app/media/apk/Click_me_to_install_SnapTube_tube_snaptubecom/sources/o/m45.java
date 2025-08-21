package o;

import android.os.Bundle;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel;
/* loaded from: classes3.dex */
public final class m45 extends qp1 {
    @Override // o.qp1
    public int d(Bundle bundle) {
        eu2 eu2Var = eu2.a;
        String pos = ChooseFormatAdRewardViewModel.j.f(bundle).pos();
        cr3.e(pos, "param.getRewardAdPos().pos()");
        return eu2Var.g(pos);
    }

    @Override // o.qp1
    public String e(Bundle bundle) {
        return "NewFrequency";
    }

    @Override // o.qp1
    public void h(Bundle bundle) {
        if (bundle != null && n(bundle)) {
            eu2 eu2Var = eu2.a;
            ChooseFormatAdRewardViewModel.a aVar = ChooseFormatAdRewardViewModel.j;
            String pos = aVar.f(bundle).pos();
            cr3.e(pos, "param.getRewardAdPos().pos()");
            if (!bundle.containsKey("key_is_installed_guide")) {
                bundle = aVar.c(bundle, false);
            }
            eu2Var.h(pos, bundle);
        }
    }

    @Override // o.qp1
    public void i(Bundle bundle, long j) {
        eu2 eu2Var = eu2.a;
        String pos = ChooseFormatAdRewardViewModel.j.f(bundle).pos();
        cr3.e(pos, "param.getRewardAdPos().pos()");
        eu2Var.j(pos, j);
    }

    @Override // o.qp1
    public void j(Bundle bundle, int i) {
        if (bundle != null && n(bundle)) {
            eu2 eu2Var = eu2.a;
            String pos = ChooseFormatAdRewardViewModel.j.f(bundle).pos();
            cr3.e(pos, "param.getRewardAdPos().pos()");
            eu2Var.i(pos);
        }
    }

    public final boolean m(Bundle bundle) {
        String str;
        if (bundle != null) {
            str = cn0.j(bundle);
        } else {
            str = null;
        }
        return z06.a(str);
    }

    public final boolean n(Bundle bundle) {
        if (!cr3.a(cn0.p(bundle), Boolean.TRUE) && !m(bundle)) {
            return false;
        }
        return true;
    }
}
