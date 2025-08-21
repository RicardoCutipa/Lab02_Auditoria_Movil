package o;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes5.dex */
public class ma8 {
    public static Collection a(Object obj) {
        if ((obj instanceof ix3) && !(obj instanceof jx3)) {
            q(obj, "kotlin.collections.MutableCollection");
        }
        return f(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof ix3) && !(obj instanceof kx3)) {
            q(obj, "kotlin.collections.MutableIterable");
        }
        return g(obj);
    }

    public static List c(Object obj) {
        if ((obj instanceof ix3) && !(obj instanceof lx3)) {
            q(obj, "kotlin.collections.MutableList");
        }
        return h(obj);
    }

    public static Map d(Object obj) {
        if ((obj instanceof ix3) && !(obj instanceof mx3)) {
            q(obj, "kotlin.collections.MutableMap");
        }
        return i(obj);
    }

    public static Object e(Object obj, int i) {
        if (obj != null && !k(obj, i)) {
            q(obj, "kotlin.jvm.functions.Function" + i);
        }
        return obj;
    }

    public static Collection f(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw p(e);
        }
    }

    public static Iterable g(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e) {
            throw p(e);
        }
    }

    public static List h(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            throw p(e);
        }
    }

    public static Map i(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            throw p(e);
        }
    }

    public static int j(Object obj) {
        if (obj instanceof vv2) {
            return ((vv2) obj).getArity();
        }
        if (obj instanceof tu2) {
            return 0;
        }
        if (obj instanceof vu2) {
            return 1;
        }
        if (obj instanceof jv2) {
            return 2;
        }
        if (obj instanceof lv2) {
            return 3;
        }
        if (obj instanceof nv2) {
            return 4;
        }
        if (obj instanceof pv2) {
            return 6;
        }
        return -1;
    }

    public static boolean k(Object obj, int i) {
        if ((obj instanceof mv2) && j(obj) == i) {
            return true;
        }
        return false;
    }

    public static boolean l(Object obj) {
        if ((obj instanceof List) && (!(obj instanceof ix3) || (obj instanceof lx3))) {
            return true;
        }
        return false;
    }

    public static boolean m(Object obj) {
        if ((obj instanceof Map) && (!(obj instanceof ix3) || (obj instanceof mx3))) {
            return true;
        }
        return false;
    }

    public static boolean n(Object obj) {
        if ((obj instanceof Set) && (!(obj instanceof ix3) || (obj instanceof qx3))) {
            return true;
        }
        return false;
    }

    public static Throwable o(Throwable th) {
        return cr3.n(th, ma8.class.getName());
    }

    public static ClassCastException p(ClassCastException classCastException) {
        throw ((ClassCastException) o(classCastException));
    }

    public static void q(Object obj, String str) {
        String name;
        if (obj == null) {
            name = "null";
        } else {
            name = obj.getClass().getName();
        }
        r(name + " cannot be cast to " + str);
    }

    public static void r(String str) {
        throw p(new ClassCastException(str));
    }
}
