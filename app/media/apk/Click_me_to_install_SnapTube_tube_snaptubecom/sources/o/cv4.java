package o;

import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public interface cv4 {

    /* loaded from: classes.dex */
    public static class a {
        public final yx3 a;
        public final List b;
        public final qc1 c;

        public a(yx3 yx3Var, qc1 qc1Var) {
            this(yx3Var, Collections.emptyList(), qc1Var);
        }

        public a(yx3 yx3Var, List list, qc1 qc1Var) {
            this.a = (yx3) w16.d(yx3Var);
            this.b = (List) w16.d(list);
            this.c = (qc1) w16.d(qc1Var);
        }
    }

    boolean a(Object obj);

    a b(Object obj, int i, int i2, pj5 pj5Var);
}
