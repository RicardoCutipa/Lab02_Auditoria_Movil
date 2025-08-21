package o;

import coil.size.Size;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public interface vg2 {

    /* loaded from: classes.dex */
    public static final class a {
        public static boolean a(vg2 vg2Var, Object obj) {
            cr3.f(vg2Var, "this");
            cr3.f(obj, "data");
            return true;
        }
    }

    boolean a(Object obj);

    Object b(ma0 ma0Var, Object obj, Size size, rj5 rj5Var, Continuation continuation);

    String c(Object obj);
}
