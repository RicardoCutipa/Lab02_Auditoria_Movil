package o;

import androidx.lifecycle.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public final class fm3 {
    public final List a = new ArrayList();

    public final void a(ex3 ex3Var, vu2 vu2Var) {
        cr3.f(ex3Var, "clazz");
        cr3.f(vu2Var, "initializer");
        this.a.add(new ht8(bx3.a(ex3Var), vu2Var));
    }

    public final n.b b() {
        ht8[] ht8VarArr = (ht8[]) this.a.toArray(new ht8[0]);
        return new em3((ht8[]) Arrays.copyOf(ht8VarArr, ht8VarArr.length));
    }
}
