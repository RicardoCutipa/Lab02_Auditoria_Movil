package o;

import androidx.paging.LoadType;
/* loaded from: classes.dex */
public abstract class cl5 {
    public static final boolean a(ax2 ax2Var, ax2 ax2Var2, LoadType loadType) {
        cr3.f(ax2Var, "<this>");
        cr3.f(ax2Var2, "previous");
        cr3.f(loadType, "loadType");
        if (ax2Var.a() > ax2Var2.a()) {
            return true;
        }
        if (ax2Var.a() < ax2Var2.a()) {
            return false;
        }
        return x23.a(ax2Var.b(), ax2Var2.b(), loadType);
    }
}
