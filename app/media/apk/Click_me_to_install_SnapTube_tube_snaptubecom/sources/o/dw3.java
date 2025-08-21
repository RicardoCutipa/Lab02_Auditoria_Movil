package o;

import kotlinx.serialization.json.internal.WriteMode;
/* loaded from: classes5.dex */
public abstract class dw3 {
    public static final void a(nu3 nu3Var, rw3 rw3Var, t37 t37Var, Object obj) {
        cr3.f(nu3Var, "<this>");
        cr3.f(rw3Var, "writer");
        cr3.f(t37Var, "serializer");
        new up7(rw3Var, nu3Var, WriteMode.OBJ, new ev3[WriteMode.values().length]).n(t37Var, obj);
    }
}
