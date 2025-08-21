package n1;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class g5 {

    /* renamed from: a  reason: collision with root package name */
    public static final Class<?> f2836a;

    /* renamed from: b  reason: collision with root package name */
    public static final p5<?, ?> f2837b;

    /* renamed from: c  reason: collision with root package name */
    public static final p5<?, ?> f2838c;

    /* renamed from: d  reason: collision with root package name */
    public static final r5 f2839d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f2836a = cls;
        f2837b = g(false);
        f2838c = g(true);
        f2839d = new r5();
    }

    public static int A(List<Integer> list) {
        int i6;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof j3) {
            j3 j3Var = (j3) list;
            i6 = 0;
            while (i7 < size) {
                j3Var.j(i7);
                i6 += s2.b0(j3Var.f2889b[i7]);
                i7++;
            }
        } else {
            i6 = 0;
            while (i7 < size) {
                i6 += s2.b0(list.get(i7).intValue());
                i7++;
            }
        }
        return i6;
    }

    public static void B(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    long longValue = ((Long) list.get(i9)).longValue();
                    i8 += s2.Z((longValue >> 63) ^ (longValue << 1));
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    s2 s2Var = t2Var.f3069a;
                    long longValue2 = ((Long) list.get(i7)).longValue();
                    s2Var.H((longValue2 >> 63) ^ (longValue2 << 1));
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                s2 s2Var2 = t2Var.f3069a;
                long longValue3 = ((Long) list.get(i7)).longValue();
                s2Var2.B(i6, (longValue3 >> 63) ^ (longValue3 << 1));
                i7++;
            }
        }
    }

    public static int C(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s2.X(i6) * size) + D(list);
    }

    public static int D(List<Integer> list) {
        int i6;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof j3) {
            j3 j3Var = (j3) list;
            i6 = 0;
            while (i7 < size) {
                j3Var.j(i7);
                i6 += s2.g0(j3Var.f2889b[i7]);
                i7++;
            }
        } else {
            i6 = 0;
            while (i7 < size) {
                i6 += s2.g0(list.get(i7).intValue());
                i7++;
            }
        }
        return i6;
    }

    public static void E(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).longValue();
                    Logger logger = s2.f3056b;
                    i8 += 8;
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.U(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.T(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
        }
    }

    public static int F(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s2.X(i6) * size) + G(list);
    }

    public static int G(List<Integer> list) {
        int i6;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof j3) {
            j3 j3Var = (j3) list;
            i6 = 0;
            while (i7 < size) {
                j3Var.j(i7);
                int i8 = j3Var.f2889b[i7];
                i6 += s2.g0((i8 >> 31) ^ (i8 << 1));
                i7++;
            }
        } else {
            i6 = 0;
            while (i7 < size) {
                int intValue = list.get(i7).intValue();
                i6 += s2.g0((intValue >> 31) ^ (intValue << 1));
                i7++;
            }
        }
        return i6;
    }

    public static void H(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).longValue();
                    Logger logger = s2.f3056b;
                    i8 += 8;
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.U(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.T(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
        }
    }

    public static int I(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return s2.j0(i6) * size;
    }

    public static int J(List<?> list) {
        return list.size() << 2;
    }

    public static void K(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += s2.b0(((Integer) list.get(i9)).intValue());
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.z(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.M(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static int L(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return s2.e0(i6) * size;
    }

    public static int M(List<?> list) {
        return list.size() << 3;
    }

    public static void N(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += s2.g0(((Integer) list.get(i9)).intValue());
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.L(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.S(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static int O(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return s2.P(i6) * size;
    }

    public static int P(List<?> list) {
        return list.size();
    }

    public static void Q(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += s2.g0((intValue >> 31) ^ (intValue << 1));
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    s2 s2Var = t2Var.f3069a;
                    int intValue2 = ((Integer) list.get(i7)).intValue();
                    s2Var.L((intValue2 >> 31) ^ (intValue2 << 1));
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                s2 s2Var2 = t2Var.f3069a;
                int intValue3 = ((Integer) list.get(i7)).intValue();
                s2Var2.S(i6, (intValue3 >> 31) ^ (intValue3 << 1));
                i7++;
            }
        }
    }

    public static void R(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Integer) list.get(i9)).intValue();
                    Logger logger = s2.f3056b;
                    i8 += 4;
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.W(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.a0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void S(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Integer) list.get(i9)).intValue();
                    Logger logger = s2.f3056b;
                    i8 += 4;
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.W(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.a0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void T(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += s2.b0(((Integer) list.get(i9)).intValue());
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.z(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.M(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void U(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Boolean) list.get(i9)).booleanValue();
                    Logger logger = s2.f3056b;
                    i8++;
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.y(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : (byte) 0);
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.G(i6, ((Boolean) list.get(i7)).booleanValue());
                i7++;
            }
        }
    }

    public static int a(int i6, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (s2.X(i6) * list.size()) + d(list);
    }

    public static int b(int i6, List<?> list, e5 e5Var) {
        int g02;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int X = s2.X(i6) * size;
        for (int i7 = 0; i7 < size; i7++) {
            Object obj = list.get(i7);
            if (obj instanceof x3) {
                g02 = s2.x((x3) obj);
            } else {
                f2 f2Var = (f2) ((n4) obj);
                int k6 = f2Var.k();
                if (k6 == -1) {
                    k6 = e5Var.j(f2Var);
                    f2Var.l(k6);
                }
                g02 = s2.g0(k6) + k6;
            }
            X += g02;
        }
        return X;
    }

    public static int c(int i6, e5 e5Var, Object obj) {
        if (obj instanceof x3) {
            int X = s2.X(i6);
            int a6 = ((x3) obj).a();
            return s2.g0(a6) + a6 + X;
        }
        int X2 = s2.X(i6);
        f2 f2Var = (f2) ((n4) obj);
        int k6 = f2Var.k();
        if (k6 == -1) {
            k6 = e5Var.j(f2Var);
            f2Var.l(k6);
        }
        return s2.g0(k6) + k6 + X2;
    }

    public static int d(List<Long> list) {
        int i6;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c4) {
            c4 c4Var = (c4) list;
            i6 = 0;
            while (i7 < size) {
                c4Var.j(i7);
                i6 += s2.Z(c4Var.f2769b[i7]);
                i7++;
            }
        } else {
            i6 = 0;
            while (i7 < size) {
                i6 += s2.Z(list.get(i7).longValue());
                i7++;
            }
        }
        return i6;
    }

    public static int e(List list, int i6) {
        int K;
        int K2;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        int X = s2.X(i6) * size;
        if (list instanceof z3) {
            z3 z3Var = (z3) list;
            while (i7 < size) {
                Object g6 = z3Var.g(i7);
                if (g6 instanceof o2) {
                    int n6 = ((o2) g6).n();
                    K2 = s2.g0(n6) + n6;
                } else {
                    K2 = s2.K((String) g6);
                }
                X += K2;
                i7++;
            }
        } else {
            while (i7 < size) {
                Object obj = list.get(i7);
                if (obj instanceof o2) {
                    int n7 = ((o2) obj).n();
                    K = s2.g0(n7) + n7;
                } else {
                    K = s2.K((String) obj);
                }
                X += K;
                i7++;
            }
        }
        return X;
    }

    public static Object f(int i6, q3 q3Var, m3 m3Var, o5 o5Var, p5 p5Var) {
        if (m3Var == null) {
            return o5Var;
        }
        if (q3Var instanceof RandomAccess) {
            int size = q3Var.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                int intValue = ((Integer) q3Var.get(i8)).intValue();
                if (m3Var.c(intValue)) {
                    if (i8 != i7) {
                        q3Var.set(i7, Integer.valueOf(intValue));
                    }
                    i7++;
                } else {
                    if (o5Var == null) {
                        o5Var = p5Var.a();
                    }
                    p5Var.b(i6, intValue, o5Var);
                }
            }
            if (i7 != size) {
                q3Var.subList(i7, size).clear();
            }
        } else {
            Iterator<E> it = q3Var.iterator();
            while (it.hasNext()) {
                int intValue2 = ((Integer) it.next()).intValue();
                if (!m3Var.c(intValue2)) {
                    if (o5Var == null) {
                        o5Var = p5Var.a();
                    }
                    p5Var.b(i6, intValue2, o5Var);
                    it.remove();
                }
            }
        }
        return o5Var;
    }

    public static p5<?, ?> g(boolean z5) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (p5) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z5));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void h(int i6, List list, t2 t2Var) {
        if (list != null && !list.isEmpty()) {
            t2Var.getClass();
            int i7 = 0;
            if (list instanceof z3) {
                z3 z3Var = (z3) list;
                while (i7 < list.size()) {
                    Object g6 = z3Var.g(i7);
                    if (g6 instanceof String) {
                        t2Var.f3069a.C(i6, (String) g6);
                    } else {
                        t2Var.f3069a.D(i6, (o2) g6);
                    }
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                t2Var.f3069a.C(i6, (String) list.get(i7));
                i7++;
            }
        }
    }

    public static void i(int i6, List list, t2 t2Var, e5 e5Var) {
        if (list != null && !list.isEmpty()) {
            t2Var.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                t2Var.g(i6, e5Var, list.get(i7));
            }
        }
    }

    public static void j(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Double) list.get(i9)).doubleValue();
                    Logger logger = s2.f3056b;
                    i8 += 8;
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    s2 s2Var = t2Var.f3069a;
                    double doubleValue = ((Double) list.get(i7)).doubleValue();
                    s2Var.getClass();
                    s2Var.U(Double.doubleToRawLongBits(doubleValue));
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                s2 s2Var2 = t2Var.f3069a;
                double doubleValue2 = ((Double) list.get(i7)).doubleValue();
                s2Var2.getClass();
                s2Var2.T(i6, Double.doubleToRawLongBits(doubleValue2));
                i7++;
            }
        }
    }

    public static <T, FT extends a3<FT>> void k(x2<FT> x2Var, T t6, T t7) {
        y2<FT> b6 = x2Var.b(t7);
        if (!b6.f3167a.isEmpty()) {
            y2<FT> f6 = x2Var.f(t6);
            f6.getClass();
            for (int i6 = 0; i6 < b6.f3167a.e(); i6++) {
                f6.g(b6.f3167a.d(i6));
            }
            for (Map.Entry<FT, Object> entry : b6.f3167a.g()) {
                f6.g(entry);
            }
        }
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static int m(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s2.X(i6) * size) + o(list);
    }

    public static int n(int i6, List<n4> list, e5 e5Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            i7 += s2.R(i6, list.get(i8), e5Var);
        }
        return i7;
    }

    public static int o(List<Long> list) {
        int i6;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c4) {
            c4 c4Var = (c4) list;
            i6 = 0;
            while (i7 < size) {
                c4Var.j(i7);
                i6 += s2.Z(c4Var.f2769b[i7]);
                i7++;
            }
        } else {
            i6 = 0;
            while (i7 < size) {
                i6 += s2.Z(list.get(i7).longValue());
                i7++;
            }
        }
        return i6;
    }

    public static int p(List list, int i6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int X = s2.X(i6) * size;
        for (int i7 = 0; i7 < list.size(); i7++) {
            int n6 = ((o2) list.get(i7)).n();
            X += s2.g0(n6) + n6;
        }
        return X;
    }

    public static void q(int i6, List list, t2 t2Var) {
        if (list != null && !list.isEmpty()) {
            t2Var.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                t2Var.f3069a.D(i6, (o2) list.get(i7));
            }
        }
    }

    public static void r(int i6, List list, t2 t2Var, e5 e5Var) {
        if (list != null && !list.isEmpty()) {
            t2Var.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                t2Var.k(i6, e5Var, list.get(i7));
            }
        }
    }

    public static void s(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Float) list.get(i9)).floatValue();
                    Logger logger = s2.f3056b;
                    i8 += 4;
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    s2 s2Var = t2Var.f3069a;
                    float floatValue = ((Float) list.get(i7)).floatValue();
                    s2Var.getClass();
                    s2Var.W(Float.floatToRawIntBits(floatValue));
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                s2 s2Var2 = t2Var.f3069a;
                float floatValue2 = ((Float) list.get(i7)).floatValue();
                s2Var2.getClass();
                s2Var2.a0(i6, Float.floatToRawIntBits(floatValue2));
                i7++;
            }
        }
    }

    public static int t(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s2.X(i6) * size) + u(list);
    }

    public static int u(List<Long> list) {
        int i6;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c4) {
            c4 c4Var = (c4) list;
            i6 = 0;
            while (i7 < size) {
                c4Var.j(i7);
                long j6 = c4Var.f2769b[i7];
                i6 += s2.Z((j6 >> 63) ^ (j6 << 1));
                i7++;
            }
        } else {
            i6 = 0;
            while (i7 < size) {
                long longValue = list.get(i7).longValue();
                i6 += s2.Z((longValue >> 63) ^ (longValue << 1));
                i7++;
            }
        }
        return i6;
    }

    public static void v(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += s2.Z(((Long) list.get(i9)).longValue());
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.H(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.B(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
        }
    }

    public static int w(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s2.X(i6) * size) + x(list);
    }

    public static int x(List<Integer> list) {
        int i6;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof j3) {
            j3 j3Var = (j3) list;
            i6 = 0;
            while (i7 < size) {
                j3Var.j(i7);
                i6 += s2.b0(j3Var.f2889b[i7]);
                i7++;
            }
        } else {
            i6 = 0;
            while (i7 < size) {
                i6 += s2.b0(list.get(i7).intValue());
                i7++;
            }
        }
        return i6;
    }

    public static void y(int i6, List list, t2 t2Var, boolean z5) {
        if (list != null && !list.isEmpty()) {
            int i7 = 0;
            if (z5) {
                t2Var.f3069a.A(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += s2.Z(((Long) list.get(i9)).longValue());
                }
                t2Var.f3069a.L(i8);
                while (i7 < list.size()) {
                    t2Var.f3069a.H(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            t2Var.getClass();
            while (i7 < list.size()) {
                t2Var.f3069a.B(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
        }
    }

    public static int z(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (s2.X(i6) * size) + A(list);
    }
}
