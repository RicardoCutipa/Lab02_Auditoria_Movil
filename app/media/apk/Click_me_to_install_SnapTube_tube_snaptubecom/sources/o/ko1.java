package o;

import androidx.paging.DiffingChangePayload;
/* loaded from: classes.dex */
public final class ko1 {
    public static final ko1 a = new ko1();

    public final void a(c44 c44Var, int i, int i2, int i3, int i4, Object obj) {
        int i5 = i - i3;
        if (i5 > 0) {
            c44Var.onChanged(i3, i5, obj);
        }
        int i6 = i4 - i2;
        if (i6 > 0) {
            c44Var.onChanged(i2, i6, obj);
        }
    }

    public final void b(c44 c44Var, fc5 fc5Var, fc5 fc5Var2) {
        cr3.f(c44Var, "callback");
        cr3.f(fc5Var, "oldList");
        cr3.f(fc5Var2, "newList");
        int max = Math.max(fc5Var.c(), fc5Var2.c());
        int min = Math.min(fc5Var.c() + fc5Var.b(), fc5Var2.c() + fc5Var2.b());
        int i = min - max;
        if (i > 0) {
            c44Var.onRemoved(max, i);
            c44Var.onInserted(max, i);
        }
        int min2 = Math.min(max, min);
        int max2 = Math.max(max, min);
        a(c44Var, min2, max2, tb6.g(fc5Var.c(), fc5Var2.a()), tb6.g(fc5Var.c() + fc5Var.b(), fc5Var2.a()), DiffingChangePayload.ITEM_TO_PLACEHOLDER);
        a(c44Var, min2, max2, tb6.g(fc5Var2.c(), fc5Var.a()), tb6.g(fc5Var2.c() + fc5Var2.b(), fc5Var.a()), DiffingChangePayload.PLACEHOLDER_TO_ITEM);
        int a2 = fc5Var2.a() - fc5Var.a();
        if (a2 > 0) {
            c44Var.onInserted(fc5Var.a(), a2);
        } else if (a2 < 0) {
            c44Var.onRemoved(fc5Var.a() + a2, -a2);
        }
    }
}
