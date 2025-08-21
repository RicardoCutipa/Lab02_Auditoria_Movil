package o;

import java.util.Iterator;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
/* loaded from: classes5.dex */
public class g37 {

    /* loaded from: classes5.dex */
    public static final class a implements d37 {
        public final /* synthetic */ jv2 a;

        public a(jv2 jv2Var) {
            this.a = jv2Var;
        }

        @Override // o.d37
        public Iterator iterator() {
            return g37.a(this.a);
        }
    }

    public static Iterator a(jv2 jv2Var) {
        cr3.f(jv2Var, "block");
        e37 e37Var = new e37();
        e37Var.g(IntrinsicsKt__IntrinsicsJvmKt.b(jv2Var, e37Var, e37Var));
        return e37Var;
    }

    public static d37 b(jv2 jv2Var) {
        cr3.f(jv2Var, "block");
        return new a(jv2Var);
    }
}
