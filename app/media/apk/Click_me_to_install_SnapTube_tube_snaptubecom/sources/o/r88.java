package o;

import java.util.Set;
/* loaded from: classes2.dex */
public final class r88 implements q88 {
    public final Set a;
    public final p88 b;
    public final u88 c;

    public r88(Set set, p88 p88Var, u88 u88Var) {
        this.a = set;
        this.b = p88Var;
        this.c = u88Var;
    }

    @Override // o.q88
    public n88 a(String str, Class cls, k32 k32Var, a88 a88Var) {
        if (this.a.contains(k32Var)) {
            return new t88(this.b, str, k32Var, a88Var, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", k32Var, this.a));
    }
}
