package o;

import androidx.paging.LoadType;
import o.uv8;
/* loaded from: classes.dex */
public abstract class x23 {
    public static final boolean a(uv8 uv8Var, uv8 uv8Var2, LoadType loadType) {
        cr3.f(uv8Var, "<this>");
        cr3.f(loadType, "loadType");
        if (uv8Var2 == null) {
            return true;
        }
        if ((uv8Var2 instanceof uv8.b) && (uv8Var instanceof uv8.a)) {
            return true;
        }
        if ((!(uv8Var instanceof uv8.b) || !(uv8Var2 instanceof uv8.a)) && (uv8Var.a() != uv8Var2.a() || uv8Var.b() != uv8Var2.b() || uv8Var2.e(loadType) > uv8Var.e(loadType))) {
            return true;
        }
        return false;
    }
}
