package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import o.cp0;
import o.ex3;
import o.gx3;
/* loaded from: classes5.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i, gx3 gx3Var, String str, String str2) {
        super(i, CallableReference.NO_RECEIVER, ((cp0) gx3Var).c(), str, str2, !(gx3Var instanceof ex3) ? 1 : 0);
    }

    @SinceKotlin(version = "1.4")
    public FunctionReferenceImpl(int i, Class cls, String str, String str2, int i2) {
        super(i, CallableReference.NO_RECEIVER, cls, str, str2, i2);
    }

    @SinceKotlin(version = "1.4")
    public FunctionReferenceImpl(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(i, obj, cls, str, str2, i2);
    }
}
