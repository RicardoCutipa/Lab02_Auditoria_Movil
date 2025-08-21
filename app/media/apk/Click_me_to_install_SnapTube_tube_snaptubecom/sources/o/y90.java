package o;

import android.content.res.Resources;
/* loaded from: classes.dex */
public class y90 implements oj6 {
    public final oj6 a;
    public final Resources b;

    public y90(Resources resources, oj6 oj6Var) {
        this.b = (Resources) w16.d(resources);
        this.a = (oj6) w16.d(oj6Var);
    }

    @Override // o.oj6
    public jj6 a(Object obj, int i, int i2, pj5 pj5Var) {
        return k14.f(this.b, this.a.a(obj, i, i2, pj5Var));
    }

    @Override // o.oj6
    public boolean b(Object obj, pj5 pj5Var) {
        return this.a.b(obj, pj5Var);
    }
}
