package o;

import androidx.lifecycle.LiveData;
import kotlin.Pair;
/* loaded from: classes4.dex */
public final class tz6 extends gt8 {
    public final cz4 a;
    public final LiveData b;

    public tz6() {
        cz4 cz4Var = new cz4();
        this.a = cz4Var;
        this.b = cz4Var;
    }

    public final LiveData s() {
        return this.b;
    }

    public final void y(nh7 nh7Var, boolean z) {
        cr3.f(nh7Var, "socialSite");
        this.a.p(new Pair(nh7Var.b(), Boolean.valueOf(z)));
    }

    public final void t() {
    }
}
