package androidx.paging;

import o.cr3;
import o.io2;
import o.lv2;
import o.mo2;
/* loaded from: classes.dex */
public abstract class FlowExtKt {
    public static final Object a = new Object();

    public static final io2 b(io2 io2Var, lv2 lv2Var) {
        cr3.f(io2Var, "<this>");
        cr3.f(lv2Var, "operation");
        return mo2.E(new FlowExtKt$simpleRunningReduce$1(io2Var, lv2Var, null));
    }

    public static final io2 c(io2 io2Var, Object obj, lv2 lv2Var) {
        cr3.f(io2Var, "<this>");
        cr3.f(lv2Var, "operation");
        return mo2.E(new FlowExtKt$simpleScan$1(obj, io2Var, lv2Var, null));
    }

    public static final io2 d(io2 io2Var, lv2 lv2Var) {
        cr3.f(io2Var, "<this>");
        cr3.f(lv2Var, "transform");
        return SimpleChannelFlowKt.a(new FlowExtKt$simpleTransformLatest$1(io2Var, lv2Var, null));
    }
}
