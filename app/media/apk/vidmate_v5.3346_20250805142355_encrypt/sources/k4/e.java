package k4;
/* compiled from: OpenHashSet.java */
/* loaded from: classes.dex */
public final class e<T> {

    /* renamed from: a  reason: collision with root package name */
    public int f2175a;

    /* renamed from: b  reason: collision with root package name */
    public int f2176b;

    /* renamed from: c  reason: collision with root package name */
    public int f2177c;

    /* renamed from: d  reason: collision with root package name */
    public T[] f2178d;

    public e() {
        int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
        this.f2175a = numberOfLeadingZeros - 1;
        this.f2177c = (int) (numberOfLeadingZeros * 0.75f);
        this.f2178d = (T[]) new Object[numberOfLeadingZeros];
    }

    public final void a(Object obj) {
        T t6;
        Object obj2;
        Object[] objArr = this.f2178d;
        int i6 = this.f2175a;
        int hashCode = obj.hashCode() * (-1640531527);
        int i7 = (hashCode ^ (hashCode >>> 16)) & i6;
        Object obj3 = objArr[i7];
        if (obj3 != null) {
            if (obj3.equals(obj)) {
                return;
            }
            do {
                i7 = (i7 + 1) & i6;
                obj2 = objArr[i7];
                if (obj2 == null) {
                }
            } while (!obj2.equals(obj));
            return;
        }
        objArr[i7] = obj;
        int i8 = this.f2176b + 1;
        this.f2176b = i8;
        if (i8 >= this.f2177c) {
            T[] tArr = this.f2178d;
            int length = tArr.length;
            int i9 = length << 1;
            int i10 = i9 - 1;
            T[] tArr2 = (T[]) new Object[i9];
            while (true) {
                int i11 = i8 - 1;
                if (i8 != 0) {
                    do {
                        length--;
                        t6 = tArr[length];
                    } while (t6 == null);
                    int hashCode2 = t6.hashCode() * (-1640531527);
                    int i12 = (hashCode2 ^ (hashCode2 >>> 16)) & i10;
                    if (tArr2[i12] != null) {
                        do {
                            i12 = (i12 + 1) & i10;
                        } while (tArr2[i12] != null);
                    }
                    tArr2[i12] = tArr[length];
                    i8 = i11;
                } else {
                    this.f2175a = i10;
                    this.f2177c = (int) (i9 * 0.75f);
                    this.f2178d = tArr2;
                    return;
                }
            }
        }
    }

    public final void b(int i6, int i7, Object[] objArr) {
        int i8;
        Object obj;
        this.f2176b--;
        while (true) {
            int i9 = i6 + 1;
            while (true) {
                i8 = i9 & i7;
                obj = objArr[i8];
                if (obj == null) {
                    objArr[i6] = null;
                    return;
                }
                int hashCode = obj.hashCode() * (-1640531527);
                int i10 = (hashCode ^ (hashCode >>> 16)) & i7;
                if (i6 <= i8) {
                    if (i6 < i10 && i10 <= i8) {
                        i9 = i8 + 1;
                    }
                } else {
                    if (i6 >= i10 && i10 > i8) {
                        break;
                    }
                    i9 = i8 + 1;
                }
            }
            objArr[i6] = obj;
            i6 = i8;
        }
    }
}
