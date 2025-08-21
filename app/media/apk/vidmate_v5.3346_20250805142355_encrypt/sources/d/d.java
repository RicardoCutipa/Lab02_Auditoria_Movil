package d;

import d.e;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
/* compiled from: ArraySet.java */
/* loaded from: classes.dex */
public final class d<E> implements Collection<E>, Set<E> {
    public static final int[] e = new int[0];

    /* renamed from: f  reason: collision with root package name */
    public static final Object[] f1084f = new Object[0];

    /* renamed from: g  reason: collision with root package name */
    public static Object[] f1085g;

    /* renamed from: h  reason: collision with root package name */
    public static int f1086h;

    /* renamed from: i  reason: collision with root package name */
    public static Object[] f1087i;

    /* renamed from: j  reason: collision with root package name */
    public static int f1088j;

    /* renamed from: a  reason: collision with root package name */
    public int[] f1089a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f1090b;

    /* renamed from: c  reason: collision with root package name */
    public int f1091c;

    /* renamed from: d  reason: collision with root package name */
    public c f1092d;

    public d() {
        this(0);
    }

    public static void i(int[] iArr, Object[] objArr, int i6) {
        if (iArr.length == 8) {
            synchronized (d.class) {
                if (f1088j < 10) {
                    objArr[0] = f1087i;
                    objArr[1] = iArr;
                    for (int i7 = i6 - 1; i7 >= 2; i7--) {
                        objArr[i7] = null;
                    }
                    f1087i = objArr;
                    f1088j++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (d.class) {
                if (f1086h < 10) {
                    objArr[0] = f1085g;
                    objArr[1] = iArr;
                    for (int i8 = i6 - 1; i8 >= 2; i8--) {
                        objArr[i8] = null;
                    }
                    f1085g = objArr;
                    f1086h++;
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E e6) {
        int i6;
        int j6;
        if (e6 == null) {
            j6 = k();
            i6 = 0;
        } else {
            int hashCode = e6.hashCode();
            i6 = hashCode;
            j6 = j(hashCode, e6);
        }
        if (j6 >= 0) {
            return false;
        }
        int i7 = ~j6;
        int i8 = this.f1091c;
        int[] iArr = this.f1089a;
        if (i8 >= iArr.length) {
            int i9 = 4;
            if (i8 >= 8) {
                i9 = (i8 >> 1) + i8;
            } else if (i8 >= 4) {
                i9 = 8;
            }
            Object[] objArr = this.f1090b;
            h(i9);
            int[] iArr2 = this.f1089a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f1090b, 0, objArr.length);
            }
            i(iArr, objArr, this.f1091c);
        }
        int i10 = this.f1091c;
        if (i7 < i10) {
            int[] iArr3 = this.f1089a;
            int i11 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i11, i10 - i7);
            Object[] objArr2 = this.f1090b;
            System.arraycopy(objArr2, i7, objArr2, i11, this.f1091c - i7);
        }
        this.f1089a[i7] = i6;
        this.f1090b[i7] = e6;
        this.f1091c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.f1091c;
        int[] iArr = this.f1089a;
        boolean z5 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f1090b;
            h(size);
            int i6 = this.f1091c;
            if (i6 > 0) {
                System.arraycopy(iArr, 0, this.f1089a, 0, i6);
                System.arraycopy(objArr, 0, this.f1090b, 0, this.f1091c);
            }
            i(iArr, objArr, this.f1091c);
        }
        for (E e6 : collection) {
            z5 |= add(e6);
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i6 = this.f1091c;
        if (i6 != 0) {
            i(this.f1089a, this.f1090b, i6);
            this.f1089a = e;
            this.f1090b = f1084f;
            this.f1091c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f1091c != set.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f1091c; i6++) {
                try {
                    if (!set.contains(this.f1090b[i6])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final void h(int i6) {
        if (i6 == 8) {
            synchronized (d.class) {
                Object[] objArr = f1087i;
                if (objArr != null) {
                    this.f1090b = objArr;
                    f1087i = (Object[]) objArr[0];
                    this.f1089a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f1088j--;
                    return;
                }
            }
        } else if (i6 == 4) {
            synchronized (d.class) {
                Object[] objArr2 = f1085g;
                if (objArr2 != null) {
                    this.f1090b = objArr2;
                    f1085g = (Object[]) objArr2[0];
                    this.f1089a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f1086h--;
                    return;
                }
            }
        }
        this.f1089a = new int[i6];
        this.f1090b = new Object[i6];
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f1089a;
        int i6 = this.f1091c;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += iArr[i8];
        }
        return i7;
    }

    public final int indexOf(Object obj) {
        if (obj == null) {
            return k();
        }
        return j(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.f1091c <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        if (this.f1092d == null) {
            this.f1092d = new c(this);
        }
        c cVar = this.f1092d;
        if (cVar.f1094b == null) {
            cVar.f1094b = new e.c();
        }
        return (Iterator<E>) cVar.f1094b.iterator();
    }

    public final int j(int i6, Object obj) {
        int i7 = this.f1091c;
        if (i7 == 0) {
            return -1;
        }
        int j6 = u1.a.j(this.f1089a, i7, i6);
        if (j6 < 0) {
            return j6;
        }
        if (obj.equals(this.f1090b[j6])) {
            return j6;
        }
        int i8 = j6 + 1;
        while (i8 < i7 && this.f1089a[i8] == i6) {
            if (obj.equals(this.f1090b[i8])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = j6 - 1; i9 >= 0 && this.f1089a[i9] == i6; i9--) {
            if (obj.equals(this.f1090b[i9])) {
                return i9;
            }
        }
        return ~i8;
    }

    public final int k() {
        int i6 = this.f1091c;
        if (i6 == 0) {
            return -1;
        }
        int j6 = u1.a.j(this.f1089a, i6, 0);
        if (j6 < 0) {
            return j6;
        }
        if (this.f1090b[j6] == null) {
            return j6;
        }
        int i7 = j6 + 1;
        while (i7 < i6 && this.f1089a[i7] == 0) {
            if (this.f1090b[i7] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = j6 - 1; i8 >= 0 && this.f1089a[i8] == 0; i8--) {
            if (this.f1090b[i8] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    public final void l(int i6) {
        Object[] objArr = this.f1090b;
        Object obj = objArr[i6];
        int i7 = this.f1091c;
        if (i7 <= 1) {
            i(this.f1089a, objArr, i7);
            this.f1089a = e;
            this.f1090b = f1084f;
            this.f1091c = 0;
            return;
        }
        int[] iArr = this.f1089a;
        int i8 = 8;
        if (iArr.length > 8 && i7 < iArr.length / 3) {
            if (i7 > 8) {
                i8 = i7 + (i7 >> 1);
            }
            h(i8);
            this.f1091c--;
            if (i6 > 0) {
                System.arraycopy(iArr, 0, this.f1089a, 0, i6);
                System.arraycopy(objArr, 0, this.f1090b, 0, i6);
            }
            int i9 = this.f1091c;
            if (i6 < i9) {
                int i10 = i6 + 1;
                System.arraycopy(iArr, i10, this.f1089a, i6, i9 - i6);
                System.arraycopy(objArr, i10, this.f1090b, i6, this.f1091c - i6);
                return;
            }
            return;
        }
        int i11 = i7 - 1;
        this.f1091c = i11;
        if (i6 < i11) {
            int i12 = i6 + 1;
            System.arraycopy(iArr, i12, iArr, i6, i11 - i6);
            Object[] objArr2 = this.f1090b;
            System.arraycopy(objArr2, i12, objArr2, i6, this.f1091c - i6);
        }
        this.f1090b[this.f1091c] = null;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            l(indexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            z5 |= remove(it.next());
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<?> collection) {
        boolean z5 = false;
        for (int i6 = this.f1091c - 1; i6 >= 0; i6--) {
            if (!collection.contains(this.f1090b[i6])) {
                l(i6);
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f1091c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i6 = this.f1091c;
        Object[] objArr = new Object[i6];
        System.arraycopy(this.f1090b, 0, objArr, 0, i6);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1091c * 14);
        sb.append('{');
        for (int i6 = 0; i6 < this.f1091c; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object obj = this.f1090b[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public d(int i6) {
        if (i6 == 0) {
            this.f1089a = e;
            this.f1090b = f1084f;
        } else {
            h(i6);
        }
        this.f1091c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f1091c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f1091c));
        }
        System.arraycopy(this.f1090b, 0, tArr, 0, this.f1091c);
        int length = tArr.length;
        int i6 = this.f1091c;
        if (length > i6) {
            tArr[i6] = null;
        }
        return tArr;
    }
}
