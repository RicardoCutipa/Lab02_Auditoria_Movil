package o;

import android.os.Bundle;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel;
/* loaded from: classes3.dex */
public final class rp1 {
    public static final rp1 a = new rp1();
    public static final m45 b;
    public static final w06 c;
    public static final j80 d;

    static {
        m45 m45Var = new m45();
        b = m45Var;
        c = new w06(m45Var);
        d = new j80(m45Var);
    }

    public final int a(Bundle bundle) {
        return c(bundle).d(bundle);
    }

    public final String b(Bundle bundle) {
        return c(bundle).e(bundle);
    }

    public final qp1 c(Bundle bundle) {
        boolean z;
        if (g(bundle)) {
            return b;
        }
        if (bundle != null) {
            z = cr3.a(cn0.p(bundle), Boolean.TRUE);
        } else {
            z = false;
        }
        if (z) {
            return d;
        }
        return c;
    }

    public final void d(Bundle bundle) {
        c(bundle).h(bundle);
    }

    public final void e(Bundle bundle, long j) {
        c(bundle).i(bundle, j);
    }

    public final void f(Bundle bundle, int i) {
        c(bundle).j(bundle, i);
    }

    public final boolean g(Bundle bundle) {
        eu2 eu2Var = eu2.a;
        String pos = ChooseFormatAdRewardViewModel.j.f(bundle).pos();
        cr3.e(pos, "this.getRewardAdPos().pos()");
        return eu2Var.m(pos, bundle);
    }
}
