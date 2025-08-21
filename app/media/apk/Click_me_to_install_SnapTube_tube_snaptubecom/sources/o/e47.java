package o;

import java.util.List;
/* loaded from: classes5.dex */
public abstract class e47 {
    public e47() {
    }

    public static /* synthetic */ ux3 c(e47 e47Var, ex3 ex3Var, List list, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                list = vu0.j();
            }
            return e47Var.b(ex3Var, list);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
    }

    public abstract void a(g47 g47Var);

    public abstract ux3 b(ex3 ex3Var, List list);

    public abstract vk1 d(ex3 ex3Var, String str);

    public abstract t37 e(ex3 ex3Var, Object obj);

    public /* synthetic */ e47(nf1 nf1Var) {
        this();
    }
}
