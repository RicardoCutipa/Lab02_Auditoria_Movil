package o;

import java.util.List;
import kotlin.Pair;
/* loaded from: classes.dex */
public abstract class c {
    public static final Object a(yy0 yy0Var, Object obj) {
        cr3.f(yy0Var, "<this>");
        cr3.f(obj, "data");
        List d = yy0Var.d();
        int size = d.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                Pair pair = (Pair) d.get(i);
                bi4 bi4Var = (bi4) pair.component1();
                if (((Class) pair.component2()).isAssignableFrom(obj.getClass()) && bi4Var.a(obj)) {
                    obj = bi4Var.b(obj);
                }
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return obj;
    }

    public static final me1 b(yy0 yy0Var, Object obj, ud0 ud0Var, String str) {
        Object obj2;
        cr3.f(yy0Var, "<this>");
        cr3.f(obj, "data");
        cr3.f(ud0Var, "source");
        List a = yy0Var.a();
        int size = a.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                obj2 = a.get(i);
                if (((me1) obj2).a(ud0Var, str)) {
                    break;
                } else if (i2 > size) {
                    break;
                } else {
                    i = i2;
                }
            }
        }
        obj2 = null;
        me1 me1Var = (me1) obj2;
        if (me1Var != null) {
            return me1Var;
        }
        throw new IllegalStateException(cr3.o("Unable to decode data. No decoder supports: ", obj).toString());
    }

    public static final vg2 c(yy0 yy0Var, Object obj) {
        Object obj2;
        cr3.f(yy0Var, "<this>");
        cr3.f(obj, "data");
        List b = yy0Var.b();
        int size = b.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                obj2 = b.get(i);
                Pair pair = (Pair) obj2;
                vg2 vg2Var = (vg2) pair.component1();
                if (((Class) pair.component2()).isAssignableFrom(obj.getClass()) && vg2Var.a(obj)) {
                    break;
                } else if (i2 > size) {
                    break;
                } else {
                    i = i2;
                }
            }
        }
        obj2 = null;
        Pair pair2 = (Pair) obj2;
        if (pair2 != null) {
            return (vg2) pair2.getFirst();
        }
        throw new IllegalStateException(cr3.o("Unable to fetch data. No fetcher supports: ", obj).toString());
    }
}
