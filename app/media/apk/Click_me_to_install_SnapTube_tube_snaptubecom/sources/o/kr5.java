package o;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.SerializationException;
/* loaded from: classes5.dex */
public abstract class kr5 {
    public static final j37[] a = new j37[0];

    public static final Set a(j37 j37Var) {
        cr3.f(j37Var, "<this>");
        if (j37Var instanceof zf0) {
            return ((zf0) j37Var).a();
        }
        HashSet hashSet = new HashSet(j37Var.e());
        int e = j37Var.e();
        for (int i = 0; i < e; i++) {
            hashSet.add(j37Var.f(i));
        }
        return hashSet;
    }

    public static final j37[] b(List list) {
        list = (list == null || list.isEmpty()) ? null : null;
        if (list != null) {
            Object[] array = list.toArray(new j37[0]);
            cr3.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            j37[] j37VarArr = (j37[]) array;
            if (j37VarArr != null) {
                return j37VarArr;
            }
        }
        return a;
    }

    public static final ex3 c(vx3 vx3Var) {
        cr3.f(vx3Var, "<this>");
        fx3 b = vx3Var.b();
        if (b instanceof ex3) {
            return (ex3) b;
        }
        throw new IllegalStateException(("Only KClass supported as classifier, got " + b).toString());
    }

    public static final Void d(ex3 ex3Var) {
        cr3.f(ex3Var, "<this>");
        throw new SerializationException("Serializer for class '" + ex3Var.d() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }
}
