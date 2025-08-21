package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.sequences.SequencesKt__SequencesKt;
import o.cr3;
import o.d37;
import o.di4;
import o.g57;
import o.h57;
import o.jt;
import o.lp3;
import o.pp3;
import o.pq7;
import o.ql3;
import o.tb6;
import o.tu2;
import o.ut;
import o.uu0;
import o.vu0;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class ArraysKt___ArraysKt extends ut {

    /* loaded from: classes5.dex */
    public static final class a implements d37 {
        public final /* synthetic */ Object[] a;

        public a(Object[] objArr) {
            this.a = objArr;
        }

        @Override // o.d37
        public Iterator iterator() {
            return jt.a(this.a);
        }
    }

    public static int A(Object[] objArr) {
        cr3.f(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Object B(Object[] objArr, int i) {
        cr3.f(objArr, "<this>");
        if (i >= 0 && i <= A(objArr)) {
            return objArr[i];
        }
        return null;
    }

    public static final int C(byte[] bArr, byte b) {
        cr3.f(bArr, "<this>");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (b == bArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final int D(int[] iArr, int i) {
        cr3.f(iArr, "<this>");
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int E(long[] jArr, long j) {
        cr3.f(jArr, "<this>");
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (j == jArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static int F(Object[] objArr, Object obj) {
        cr3.f(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (cr3.a(obj, objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final int G(short[] sArr, short s) {
        cr3.f(sArr, "<this>");
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (s == sArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final Appendable H(byte[] bArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var) {
        cr3.f(bArr, "<this>");
        cr3.f(appendable, "buffer");
        cr3.f(charSequence, "separator");
        cr3.f(charSequence2, "prefix");
        cr3.f(charSequence3, "postfix");
        cr3.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (vu2Var != null) {
                appendable.append((CharSequence) vu2Var.invoke(Byte.valueOf(b)));
            } else {
                appendable.append(String.valueOf((int) b));
            }
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final Appendable I(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var) {
        cr3.f(objArr, "<this>");
        cr3.f(appendable, "buffer");
        cr3.f(charSequence, "separator");
        cr3.f(charSequence2, "prefix");
        cr3.f(charSequence3, "postfix");
        cr3.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            pq7.a(appendable, obj, vu2Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String J(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var) {
        cr3.f(bArr, "<this>");
        cr3.f(charSequence, "separator");
        cr3.f(charSequence2, "prefix");
        cr3.f(charSequence3, "postfix");
        cr3.f(charSequence4, "truncated");
        String sb = ((StringBuilder) H(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, vu2Var)).toString();
        cr3.e(sb, "toString(...)");
        return sb;
    }

    public static final String K(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var) {
        cr3.f(objArr, "<this>");
        cr3.f(charSequence, "separator");
        cr3.f(charSequence2, "prefix");
        cr3.f(charSequence3, "postfix");
        cr3.f(charSequence4, "truncated");
        String sb = ((StringBuilder) I(objArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, vu2Var)).toString();
        cr3.e(sb, "toString(...)");
        return sb;
    }

    public static /* synthetic */ String L(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var, int i2, Object obj) {
        CharSequence charSequence5;
        int i3;
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence6 = "";
        if ((i2 & 2) != 0) {
            charSequence5 = "";
        } else {
            charSequence5 = charSequence2;
        }
        if ((i2 & 4) == 0) {
            charSequence6 = charSequence3;
        }
        if ((i2 & 8) != 0) {
            i3 = -1;
        } else {
            i3 = i;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            vu2Var = null;
        }
        return J(bArr, charSequence, charSequence5, charSequence6, i3, charSequence7, vu2Var);
    }

    public static /* synthetic */ String M(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vu2 vu2Var, int i2, Object obj) {
        CharSequence charSequence5;
        int i3;
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence6 = "";
        if ((i2 & 2) != 0) {
            charSequence5 = "";
        } else {
            charSequence5 = charSequence2;
        }
        if ((i2 & 4) == 0) {
            charSequence6 = charSequence3;
        }
        if ((i2 & 8) != 0) {
            i3 = -1;
        } else {
            i3 = i;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            vu2Var = null;
        }
        return K(objArr, charSequence, charSequence5, charSequence6, i3, charSequence7, vu2Var);
    }

    public static Integer N(int[] iArr) {
        cr3.f(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        lp3 it2 = new pp3(1, y(iArr)).iterator();
        while (it2.hasNext()) {
            int i2 = iArr[it2.a()];
            if (i < i2) {
                i = i2;
            }
        }
        return Integer.valueOf(i);
    }

    public static Integer O(int[] iArr) {
        cr3.f(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        lp3 it2 = new pp3(1, y(iArr)).iterator();
        while (it2.hasNext()) {
            int i2 = iArr[it2.a()];
            if (i > i2) {
                i = i2;
            }
        }
        return Integer.valueOf(i);
    }

    public static char P(char[] cArr) {
        cr3.f(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            if (length == 1) {
                return cArr[0];
            }
            throw new IllegalArgumentException("Array has more than one element.");
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object Q(Object[] objArr) {
        cr3.f(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static final List R(Object[] objArr, int i) {
        cr3.f(objArr, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return vu0.j();
            }
            int length = objArr.length;
            if (i >= length) {
                return T(objArr);
            }
            if (i == 1) {
                return uu0.d(objArr[length - 1]);
            }
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = length - i; i2 < length; i2++) {
                arrayList.add(objArr[i2]);
            }
            return arrayList;
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final Collection S(Object[] objArr, Collection collection) {
        cr3.f(objArr, "<this>");
        cr3.f(collection, "destination");
        for (Object obj : objArr) {
            collection.add(obj);
        }
        return collection;
    }

    public static List T(Object[] objArr) {
        cr3.f(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                return V(objArr);
            }
            return uu0.d(objArr[0]);
        }
        return vu0.j();
    }

    public static List U(int[] iArr) {
        cr3.f(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List V(Object[] objArr) {
        cr3.f(objArr, "<this>");
        return new ArrayList(vu0.g(objArr));
    }

    public static final Set W(Object[] objArr) {
        cr3.f(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                return (Set) S(objArr, new LinkedHashSet(di4.d(objArr.length)));
            }
            return g57.d(objArr[0]);
        }
        return h57.e();
    }

    public static Iterable X(final Object[] objArr) {
        cr3.f(objArr, "<this>");
        return new ql3(new tu2() { // from class: kotlin.collections.ArraysKt___ArraysKt$withIndex$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Iterator<Object> invoke() {
                return jt.a(objArr);
            }
        });
    }

    public static d37 o(Object[] objArr) {
        cr3.f(objArr, "<this>");
        if (objArr.length == 0) {
            return SequencesKt__SequencesKt.e();
        }
        return new a(objArr);
    }

    public static boolean p(byte[] bArr, byte b) {
        cr3.f(bArr, "<this>");
        if (C(bArr, b) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean q(int[] iArr, int i) {
        cr3.f(iArr, "<this>");
        if (D(iArr, i) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean r(long[] jArr, long j) {
        cr3.f(jArr, "<this>");
        if (E(jArr, j) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean s(Object[] objArr, Object obj) {
        cr3.f(objArr, "<this>");
        if (F(objArr, obj) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean t(short[] sArr, short s) {
        cr3.f(sArr, "<this>");
        if (G(sArr, s) >= 0) {
            return true;
        }
        return false;
    }

    public static List u(Object[] objArr, int i) {
        cr3.f(objArr, "<this>");
        if (i >= 0) {
            return R(objArr, tb6.c(objArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static List v(Object[] objArr) {
        cr3.f(objArr, "<this>");
        return (List) w(objArr, new ArrayList());
    }

    public static final Collection w(Object[] objArr, Collection collection) {
        cr3.f(objArr, "<this>");
        cr3.f(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static Object x(Object[] objArr) {
        cr3.f(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int y(int[] iArr) {
        cr3.f(iArr, "<this>");
        return iArr.length - 1;
    }

    public static int z(long[] jArr) {
        cr3.f(jArr, "<this>");
        return jArr.length - 1;
    }
}
