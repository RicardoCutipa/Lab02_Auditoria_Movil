package o;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import o.uj1;
/* loaded from: classes2.dex */
public final class hj1 {
    public final Context a;

    public hj1(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    public final Object a(uj1 uj1Var, Continuation continuation) {
        if (uj1Var instanceof uj1.a) {
            return new jf8(this.a, (uj1.a) uj1Var).a();
        }
        throw new NoWhenBranchMatchedException();
    }
}
