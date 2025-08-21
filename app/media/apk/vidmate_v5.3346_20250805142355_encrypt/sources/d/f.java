package d;

import java.util.ConcurrentModificationException;
import java.util.Map;
/* compiled from: SimpleArrayMap.java */
/* loaded from: classes.dex */
public class f<K, V> {

    /* renamed from: d  reason: collision with root package name */
    public static Object[] f1107d;
    public static int e;

    /* renamed from: f  reason: collision with root package name */
    public static Object[] f1108f;

    /* renamed from: g  reason: collision with root package name */
    public static int f1109g;

    /* renamed from: a  reason: collision with root package name */
    public int[] f1110a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f1111b;

    /* renamed from: c  reason: collision with root package name */
    public int f1112c;

    public f() {
        this.f1110a = u1.a.f4464a;
        this.f1111b = u1.a.f4465b;
        this.f1112c = 0;
    }

    private void a(int i6) {
        if (i6 == 8) {
            synchronized (b.class) {
                Object[] objArr = f1108f;
                if (objArr != null) {
                    this.f1111b = objArr;
                    f1108f = (Object[]) objArr[0];
                    this.f1110a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f1109g--;
                    return;
                }
            }
        } else if (i6 == 4) {
            synchronized (b.class) {
                Object[] objArr2 = f1107d;
                if (objArr2 != null) {
                    this.f1111b = objArr2;
                    f1107d = (Object[]) objArr2[0];
                    this.f1110a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    e--;
                    return;
                }
            }
        }
        this.f1110a = new int[i6];
        this.f1111b = new Object[i6 << 1];
    }

    public static void c(int[] iArr, Object[] objArr, int i6) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (f1109g < 10) {
                    objArr[0] = f1108f;
                    objArr[1] = iArr;
                    for (int i7 = (i6 << 1) - 1; i7 >= 2; i7--) {
                        objArr[i7] = null;
                    }
                    f1108f = objArr;
                    f1109g++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (b.class) {
                if (e < 10) {
                    objArr[0] = f1107d;
                    objArr[1] = iArr;
                    for (int i8 = (i6 << 1) - 1; i8 >= 2; i8--) {
                        objArr[i8] = null;
                    }
                    f1107d = objArr;
                    e++;
                }
            }
        }
    }

    public final void b(int i6) {
        int i7 = this.f1112c;
        int[] iArr = this.f1110a;
        if (iArr.length < i6) {
            Object[] objArr = this.f1111b;
            a(i6);
            if (this.f1112c > 0) {
                System.arraycopy(iArr, 0, this.f1110a, 0, i7);
                System.arraycopy(objArr, 0, this.f1111b, 0, i7 << 1);
            }
            c(iArr, objArr, i7);
        }
        if (this.f1112c == i7) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public final void clear() {
        int i6 = this.f1112c;
        if (i6 > 0) {
            int[] iArr = this.f1110a;
            Object[] objArr = this.f1111b;
            this.f1110a = u1.a.f4464a;
            this.f1111b = u1.a.f4465b;
            this.f1112c = 0;
            c(iArr, objArr, i6);
        }
        if (this.f1112c <= 0) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public final boolean containsKey(Object obj) {
        if (e(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsValue(Object obj) {
        if (g(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final int d(int i6, Object obj) {
        int i7 = this.f1112c;
        if (i7 == 0) {
            return -1;
        }
        try {
            int j6 = u1.a.j(this.f1110a, i7, i6);
            if (j6 < 0) {
                return j6;
            }
            if (obj.equals(this.f1111b[j6 << 1])) {
                return j6;
            }
            int i8 = j6 + 1;
            while (i8 < i7 && this.f1110a[i8] == i6) {
                if (obj.equals(this.f1111b[i8 << 1])) {
                    return i8;
                }
                i8++;
            }
            for (int i9 = j6 - 1; i9 >= 0 && this.f1110a[i9] == i6; i9--) {
                if (obj.equals(this.f1111b[i9 << 1])) {
                    return i9;
                }
            }
            return ~i8;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int e(Object obj) {
        if (obj == null) {
            return f();
        }
        return d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f1112c != fVar.f1112c) {
                return false;
            }
            for (int i6 = 0; i6 < this.f1112c; i6++) {
                try {
                    Object obj2 = this.f1111b[i6 << 1];
                    V i7 = i(i6);
                    Object obj3 = fVar.get(obj2);
                    if (i7 == null) {
                        if (obj3 != null || !fVar.containsKey(obj2)) {
                            return false;
                        }
                    } else if (!i7.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f1112c != map.size()) {
                return false;
            }
            for (int i8 = 0; i8 < this.f1112c; i8++) {
                try {
                    Object obj4 = this.f1111b[i8 << 1];
                    V i9 = i(i8);
                    Object obj5 = map.get(obj4);
                    if (i9 == null) {
                        if (obj5 != null || !map.containsKey(obj4)) {
                            return false;
                        }
                    } else if (!i9.equals(obj5)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f() {
        int i6 = this.f1112c;
        if (i6 == 0) {
            return -1;
        }
        try {
            int j6 = u1.a.j(this.f1110a, i6, 0);
            if (j6 < 0) {
                return j6;
            }
            if (this.f1111b[j6 << 1] == null) {
                return j6;
            }
            int i7 = j6 + 1;
            while (i7 < i6 && this.f1110a[i7] == 0) {
                if (this.f1111b[i7 << 1] == null) {
                    return i7;
                }
                i7++;
            }
            for (int i8 = j6 - 1; i8 >= 0 && this.f1110a[i8] == 0; i8--) {
                if (this.f1111b[i8 << 1] == null) {
                    return i8;
                }
            }
            return ~i7;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int g(Object obj) {
        int i6 = this.f1112c * 2;
        Object[] objArr = this.f1111b;
        if (obj == null) {
            for (int i7 = 1; i7 < i6; i7 += 2) {
                if (objArr[i7] == null) {
                    return i7 >> 1;
                }
            }
            return -1;
        }
        for (int i8 = 1; i8 < i6; i8 += 2) {
            if (obj.equals(objArr[i8])) {
                return i8 >> 1;
            }
        }
        return -1;
    }

    public final V get(Object obj) {
        int e6 = e(obj);
        if (e6 >= 0) {
            return (V) this.f1111b[(e6 << 1) + 1];
        }
        return null;
    }

    public final V h(int i6) {
        Object[] objArr = this.f1111b;
        int i7 = i6 << 1;
        V v5 = (V) objArr[i7 + 1];
        int i8 = this.f1112c;
        int i9 = 0;
        if (i8 <= 1) {
            c(this.f1110a, objArr, i8);
            this.f1110a = u1.a.f4464a;
            this.f1111b = u1.a.f4465b;
        } else {
            int i10 = i8 - 1;
            int[] iArr = this.f1110a;
            int i11 = 8;
            if (iArr.length > 8 && i8 < iArr.length / 3) {
                if (i8 > 8) {
                    i11 = i8 + (i8 >> 1);
                }
                a(i11);
                if (i8 == this.f1112c) {
                    if (i6 > 0) {
                        System.arraycopy(iArr, 0, this.f1110a, 0, i6);
                        System.arraycopy(objArr, 0, this.f1111b, 0, i7);
                    }
                    if (i6 < i10) {
                        int i12 = i6 + 1;
                        int i13 = i10 - i6;
                        System.arraycopy(iArr, i12, this.f1110a, i6, i13);
                        System.arraycopy(objArr, i12 << 1, this.f1111b, i7, i13 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i6 < i10) {
                    int i14 = i6 + 1;
                    int i15 = i10 - i6;
                    System.arraycopy(iArr, i14, iArr, i6, i15);
                    Object[] objArr2 = this.f1111b;
                    System.arraycopy(objArr2, i14 << 1, objArr2, i7, i15 << 1);
                }
                Object[] objArr3 = this.f1111b;
                int i16 = i10 << 1;
                objArr3[i16] = null;
                objArr3[i16 + 1] = null;
            }
            i9 = i10;
        }
        if (i8 == this.f1112c) {
            this.f1112c = i9;
            return v5;
        }
        throw new ConcurrentModificationException();
    }

    public final int hashCode() {
        int hashCode;
        int[] iArr = this.f1110a;
        Object[] objArr = this.f1111b;
        int i6 = this.f1112c;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            Object obj = objArr[i7];
            int i10 = iArr[i8];
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            i9 += hashCode ^ i10;
            i8++;
            i7 += 2;
        }
        return i9;
    }

    public final V i(int i6) {
        return (V) this.f1111b[(i6 << 1) + 1];
    }

    public final boolean isEmpty() {
        if (this.f1112c <= 0) {
            return true;
        }
        return false;
    }

    public final V put(K k6, V v5) {
        int i6;
        int d2;
        int i7 = this.f1112c;
        if (k6 == null) {
            d2 = f();
            i6 = 0;
        } else {
            int hashCode = k6.hashCode();
            i6 = hashCode;
            d2 = d(hashCode, k6);
        }
        if (d2 >= 0) {
            int i8 = (d2 << 1) + 1;
            Object[] objArr = this.f1111b;
            V v6 = (V) objArr[i8];
            objArr[i8] = v5;
            return v6;
        }
        int i9 = ~d2;
        int[] iArr = this.f1110a;
        if (i7 >= iArr.length) {
            int i10 = 4;
            if (i7 >= 8) {
                i10 = (i7 >> 1) + i7;
            } else if (i7 >= 4) {
                i10 = 8;
            }
            Object[] objArr2 = this.f1111b;
            a(i10);
            if (i7 == this.f1112c) {
                int[] iArr2 = this.f1110a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f1111b, 0, objArr2.length);
                }
                c(iArr, objArr2, i7);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i9 < i7) {
            int[] iArr3 = this.f1110a;
            int i11 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i11, i7 - i9);
            Object[] objArr3 = this.f1111b;
            System.arraycopy(objArr3, i9 << 1, objArr3, i11 << 1, (this.f1112c - i9) << 1);
        }
        int i12 = this.f1112c;
        if (i7 == i12) {
            int[] iArr4 = this.f1110a;
            if (i9 < iArr4.length) {
                iArr4[i9] = i6;
                Object[] objArr4 = this.f1111b;
                int i13 = i9 << 1;
                objArr4[i13] = k6;
                objArr4[i13 + 1] = v5;
                this.f1112c = i12 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final V remove(Object obj) {
        int e6 = e(obj);
        if (e6 >= 0) {
            return h(e6);
        }
        return null;
    }

    public final int size() {
        return this.f1112c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1112c * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f1112c; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object obj = this.f1111b[i6 << 1];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V i7 = i(i6);
            if (i7 != this) {
                sb.append(i7);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public f(int i6) {
        if (i6 == 0) {
            this.f1110a = u1.a.f4464a;
            this.f1111b = u1.a.f4465b;
        } else {
            a(i6);
        }
        this.f1112c = 0;
    }
}
