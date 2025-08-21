package o;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
/* loaded from: classes5.dex */
public class ut extends tt {
    public static List c(Object[] objArr) {
        cr3.f(objArr, "<this>");
        List a = vt.a(objArr);
        cr3.e(a, "asList(...)");
        return a;
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        cr3.f(bArr, "<this>");
        cr3.f(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    public static Object[] e(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        cr3.f(objArr, "<this>");
        cr3.f(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
        return objArr2;
    }

    public static /* synthetic */ byte[] f(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        return d(bArr, bArr2, i, i2, i3);
    }

    public static /* synthetic */ Object[] g(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        return e(objArr, objArr2, i, i2, i3);
    }

    public static byte[] h(byte[] bArr, int i, int i2) {
        cr3.f(bArr, "<this>");
        st.b(i2, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i2);
        cr3.e(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static Object[] i(Object[] objArr, int i, int i2) {
        cr3.f(objArr, "<this>");
        st.b(i2, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i, i2);
        cr3.e(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static void j(int[] iArr, int i, int i2, int i3) {
        cr3.f(iArr, "<this>");
        Arrays.fill(iArr, i2, i3, i);
    }

    public static void k(Object[] objArr, Object obj, int i, int i2) {
        cr3.f(objArr, "<this>");
        Arrays.fill(objArr, i, i2, obj);
    }

    public static /* synthetic */ void l(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        k(objArr, obj, i, i2);
    }

    public static final void m(Object[] objArr) {
        cr3.f(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr);
        }
    }

    public static final void n(Object[] objArr, Comparator comparator) {
        cr3.f(objArr, "<this>");
        cr3.f(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }
}
