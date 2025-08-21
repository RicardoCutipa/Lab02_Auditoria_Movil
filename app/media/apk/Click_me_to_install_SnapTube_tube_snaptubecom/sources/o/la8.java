package o;

import io.intercom.android.sdk.models.carousel.VerticalAlignment;
import io.intercom.android.sdk.views.holder.AttributeType;
import net.pubnative.library.request.PubnativeRequest;
import org.mozilla.classfile.ClassFileWriter;
/* loaded from: classes5.dex */
public abstract class la8 {
    public static final int a(int i) {
        return ((i & 65535) << 8) | 7;
    }

    public static final int b(String str, a31 a31Var) {
        return a(a31Var.a(str));
    }

    public static final int c(int i) {
        return ((i & 65535) << 8) | 8;
    }

    public static final int d(String str, a31 a31Var) {
        if (str.length() == 1) {
            char charAt = str.charAt(0);
            if (charAt != 'F') {
                if (charAt != 'S' && charAt != 'Z' && charAt != 'I') {
                    if (charAt != 'J') {
                        switch (charAt) {
                            case 'B':
                            case 'C':
                                break;
                            case 'D':
                                return 3;
                            default:
                                throw new IllegalArgumentException("bad type");
                        }
                    } else {
                        return 4;
                    }
                }
                return 1;
            }
            return 2;
        }
        return b(str, a31Var);
    }

    public static Class e(String str) {
        try {
            return Class.forName(str.replace('/', '.'));
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static final int f(int i) {
        return i >>> 8;
    }

    public static final String g(int i, a31 a31Var) {
        if (h(i) == 7) {
            return (String) a31Var.l(f(i));
        }
        throw new IllegalArgumentException("expecting object type");
    }

    public static final int h(int i) {
        return i & 255;
    }

    public static boolean i(int i) {
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public static int j(int i, int i2, a31 a31Var) {
        boolean z;
        int h = h(i);
        int h2 = h(i2);
        boolean z2 = true;
        if (h == 7) {
            z = true;
        } else {
            z = false;
        }
        if (h2 != 7) {
            z2 = false;
        }
        if (i != i2 && (!z || i2 != 5)) {
            if (h == 0 || h2 == 0) {
                return 0;
            }
            if (i == 5 && z2) {
                return i2;
            }
            if (z && z2) {
                String g = g(i, a31Var);
                String g2 = g(i2, a31Var);
                String str = (String) a31Var.l(2);
                String str2 = (String) a31Var.l(4);
                if (g.equals(str)) {
                    g = str2;
                }
                if (g2.equals(str)) {
                    g2 = str2;
                }
                Class<?> e = e(g);
                Class<?> e2 = e(g2);
                if (e.isAssignableFrom(e2)) {
                    return i;
                }
                if (e2.isAssignableFrom(e)) {
                    return i2;
                }
                if (!e2.isInterface() && !e.isInterface()) {
                    for (Class<? super Object> superclass = e2.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
                        if (superclass.isAssignableFrom(e)) {
                            return b(ClassFileWriter.m0(superclass.getName()), a31Var);
                        }
                    }
                } else {
                    return b("java/lang/Object", a31Var);
                }
            }
            throw new IllegalArgumentException("bad merge attempt between " + k(i, a31Var) + " and " + k(i2, a31Var));
        }
        return i;
    }

    public static String k(int i, a31 a31Var) {
        int h = h(i);
        switch (h) {
            case 0:
                return VerticalAlignment.TOP;
            case 1:
                return "int";
            case 2:
                return AttributeType.FLOAT;
            case 3:
                return "double";
            case 4:
                return PubnativeRequest.Parameters.LONG;
            case 5:
                return "null";
            case 6:
                return "uninitialized_this";
            default:
                if (h == 7) {
                    return g(i, a31Var);
                }
                if (h == 8) {
                    return "uninitialized";
                }
                throw new IllegalArgumentException("bad type");
        }
    }
}
