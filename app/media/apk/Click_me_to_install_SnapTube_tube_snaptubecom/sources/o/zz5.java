package o;

import kotlin.KotlinNothingValueException;
/* loaded from: classes5.dex */
public abstract class zz5 {
    public static final vk1 a(f1 f1Var, qz0 qz0Var, String str) {
        cr3.f(f1Var, "<this>");
        cr3.f(qz0Var, "decoder");
        vk1 c = f1Var.c(qz0Var, str);
        if (c != null) {
            return c;
        }
        g1.a(str, f1Var.e());
        throw new KotlinNothingValueException();
    }

    public static final t37 b(f1 f1Var, g32 g32Var, Object obj) {
        cr3.f(f1Var, "<this>");
        cr3.f(g32Var, "encoder");
        cr3.f(obj, "value");
        t37 d = f1Var.d(g32Var, obj);
        if (d != null) {
            return d;
        }
        g1.b(ve6.b(obj.getClass()), f1Var.e());
        throw new KotlinNothingValueException();
    }
}
