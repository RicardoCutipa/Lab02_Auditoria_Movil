package kotlinx.serialization.descriptors;

import kotlin.collections.ArraysKt___ArraysKt;
import o.cr3;
import o.cr7;
import o.dd8;
import o.gp0;
import o.j37;
import o.o37;
import o.r36;
import o.v36;
import o.vu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class SerialDescriptorsKt {
    public static final j37 a(String str, r36 r36Var) {
        cr3.f(str, "serialName");
        cr3.f(r36Var, "kind");
        if (!wq7.A(str)) {
            return v36.a(str, r36Var);
        }
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static final j37 b(String str, j37[] j37VarArr, vu2 vu2Var) {
        cr3.f(str, "serialName");
        cr3.f(j37VarArr, "typeParameters");
        cr3.f(vu2Var, "builderAction");
        if (!wq7.A(str)) {
            gp0 gp0Var = new gp0(str);
            vu2Var.invoke(gp0Var);
            return new SerialDescriptorImpl(str, cr7.a.a, gp0Var.f().size(), ArraysKt___ArraysKt.T(j37VarArr), gp0Var);
        }
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static final j37 c(String str, o37 o37Var, j37[] j37VarArr, vu2 vu2Var) {
        cr3.f(str, "serialName");
        cr3.f(o37Var, "kind");
        cr3.f(j37VarArr, "typeParameters");
        cr3.f(vu2Var, "builder");
        if (!wq7.A(str)) {
            if (!cr3.a(o37Var, cr7.a.a)) {
                gp0 gp0Var = new gp0(str);
                vu2Var.invoke(gp0Var);
                return new SerialDescriptorImpl(str, o37Var, gp0Var.f().size(), ArraysKt___ArraysKt.T(j37VarArr), gp0Var);
            }
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead".toString());
        }
        throw new IllegalArgumentException("Blank serial names are prohibited".toString());
    }

    public static /* synthetic */ j37 d(String str, o37 o37Var, j37[] j37VarArr, vu2 vu2Var, int i, Object obj) {
        if ((i & 8) != 0) {
            vu2Var = new vu2() { // from class: kotlinx.serialization.descriptors.SerialDescriptorsKt$buildSerialDescriptor$1
                public final void invoke(@NotNull gp0 gp0Var) {
                    cr3.f(gp0Var, "$this$null");
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((gp0) obj2);
                    return dd8.a;
                }
            };
        }
        return c(str, o37Var, j37VarArr, vu2Var);
    }
}
