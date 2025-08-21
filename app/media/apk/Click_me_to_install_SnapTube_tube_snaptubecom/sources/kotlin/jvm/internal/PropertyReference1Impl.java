package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import o.cp0;
import o.ex3;
import o.gx3;
/* loaded from: classes5.dex */
public class PropertyReference1Impl extends PropertyReference1 {
    public PropertyReference1Impl(gx3 gx3Var, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((cp0) gx3Var).c(), str, str2, !(gx3Var instanceof ex3) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference1
    public Object get(Object obj) {
        getGetter();
        throw null;
    }

    @SinceKotlin(version = "1.4")
    public PropertyReference1Impl(Class cls, String str, String str2, int i) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i);
    }

    @SinceKotlin(version = "1.4")
    public PropertyReference1Impl(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
