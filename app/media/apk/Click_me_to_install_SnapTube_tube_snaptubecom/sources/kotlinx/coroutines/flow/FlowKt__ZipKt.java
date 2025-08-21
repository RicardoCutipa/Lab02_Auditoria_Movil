package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.CombineKt;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.lv2;
import o.mo2;
import o.tu2;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class FlowKt__ZipKt {

    /* loaded from: classes5.dex */
    public static final class a implements io2 {
        public final /* synthetic */ io2 a;
        public final /* synthetic */ io2 b;
        public final /* synthetic */ lv2 c;

        public a(io2 io2Var, io2 io2Var2, lv2 lv2Var) {
            this.a = io2Var;
            this.b = io2Var2;
            this.c = lv2Var;
        }

        @Override // o.io2
        public Object collect(jo2 jo2Var, Continuation continuation) {
            Object a = CombineKt.a(jo2Var, new io2[]{this.a, this.b}, FlowKt__ZipKt.a(), new FlowKt__ZipKt$combine$1$1(this.c, null), continuation);
            if (a == dr3.f()) {
                return a;
            }
            return dd8.a;
        }
    }

    public static final /* synthetic */ tu2 a() {
        return d();
    }

    public static final io2 b(io2 io2Var, io2 io2Var2, lv2 lv2Var) {
        return mo2.F(io2Var, io2Var2, lv2Var);
    }

    public static final io2 c(io2 io2Var, io2 io2Var2, lv2 lv2Var) {
        return new a(io2Var, io2Var2, lv2Var);
    }

    public static final tu2 d() {
        return new tu2() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$nullArrayFactory$1
            @Override // o.tu2
            @Nullable
            public final Void invoke() {
                return null;
            }
        };
    }
}
