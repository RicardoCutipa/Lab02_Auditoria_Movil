package o;

import java.io.File;
import o.vm1;
/* loaded from: classes.dex */
public class hc1 implements vm1.b {
    public final h32 a;
    public final Object b;
    public final pj5 c;

    public hc1(h32 h32Var, Object obj, pj5 pj5Var) {
        this.a = h32Var;
        this.b = obj;
        this.c = pj5Var;
    }

    @Override // o.vm1.b
    public boolean a(File file) {
        return this.a.b(this.b, file, this.c);
    }
}
