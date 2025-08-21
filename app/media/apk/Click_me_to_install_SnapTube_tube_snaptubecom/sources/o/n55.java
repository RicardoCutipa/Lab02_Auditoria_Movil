package o;

import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class n55 implements c88 {
    public static final n55 c = new n55();

    @Override // o.c88
    public Object a(i88 i88Var, ek3 ek3Var, Continuation continuation) {
        if (ek3Var instanceof rs7) {
            i88Var.onSuccess(((rs7) ek3Var).a());
        } else if (ek3Var instanceof k42) {
            i88Var.onError(ek3Var.a());
        }
        return dd8.a;
    }

    public String toString() {
        return "coil.transition.NoneTransition";
    }
}
