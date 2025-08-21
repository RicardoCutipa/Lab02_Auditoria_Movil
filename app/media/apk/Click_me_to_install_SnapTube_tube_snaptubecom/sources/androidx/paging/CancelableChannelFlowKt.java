package androidx.paging;

import o.cr3;
import o.io2;
import o.it3;
import o.jv2;
/* loaded from: classes.dex */
public abstract class CancelableChannelFlowKt {
    public static final io2 a(it3 it3Var, jv2 jv2Var) {
        cr3.f(it3Var, "controller");
        cr3.f(jv2Var, "block");
        return SimpleChannelFlowKt.a(new CancelableChannelFlowKt$cancelableChannelFlow$1(it3Var, jv2Var, null));
    }
}
