package n1;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class j3 extends j2<Integer> implements o3, y4, RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public static final j3 f2888d;

    /* renamed from: b  reason: collision with root package name */
    public int[] f2889b;

    /* renamed from: c  reason: collision with root package name */
    public int f2890c;

    static {
        j3 j3Var = new j3(new int[0], 0);
        f2888d = j3Var;
        j3Var.f2887a = false;
    }

    public j3() {
        this(new int[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        int intValue = ((Integer) obj).intValue();
        h();
        if (i6 >= 0 && i6 <= (i7 = this.f2890c)) {
            int[] iArr = this.f2889b;
            if (i7 < iArr.length) {
                System.arraycopy(iArr, i6, iArr, i6 + 1, i7 - i6);
            } else {
                int[] iArr2 = new int[((i7 * 3) / 2) + 1];
                System.arraycopy(iArr, 0, iArr2, 0, i6);
                System.arraycopy(this.f2889b, i6, iArr2, i6 + 1, this.f2890c - i6);
                this.f2889b = iArr2;
            }
            this.f2889b[i6] = intValue;
            this.f2890c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    @Override // n1.j2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        h();
        Charset charset = l3.f2928a;
        collection.getClass();
        if (!(collection instanceof j3)) {
            return super.addAll(collection);
        }
        j3 j3Var = (j3) collection;
        int i6 = j3Var.f2890c;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f2890c;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            int[] iArr = this.f2889b;
            if (i8 > iArr.length) {
                this.f2889b = Arrays.copyOf(iArr, i8);
            }
            System.arraycopy(j3Var.f2889b, 0, this.f2889b, this.f2890c, j3Var.f2890c);
            this.f2890c = i8;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // n1.q3
    public final q3<Integer> c(int i6) {
        if (i6 >= this.f2890c) {
            return new j3(Arrays.copyOf(this.f2889b, i6), this.f2890c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // n1.j2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3)) {
            return super.equals(obj);
        }
        j3 j3Var = (j3) obj;
        if (this.f2890c != j3Var.f2890c) {
            return false;
        }
        int[] iArr = j3Var.f2889b;
        for (int i6 = 0; i6 < this.f2890c; i6++) {
            if (this.f2889b[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        j(i6);
        return Integer.valueOf(this.f2889b[i6]);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f2890c; i7++) {
            i6 = (i6 * 31) + this.f2889b[i7];
        }
        return i6;
    }

    public final void i(int i6) {
        h();
        int i7 = this.f2890c;
        int[] iArr = this.f2889b;
        if (i7 == iArr.length) {
            int[] iArr2 = new int[((i7 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            this.f2889b = iArr2;
        }
        int[] iArr3 = this.f2889b;
        int i8 = this.f2890c;
        this.f2890c = i8 + 1;
        iArr3[i8] = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.f2890c;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f2889b[i7] == intValue) {
                return i7;
            }
        }
        return -1;
    }

    public final void j(int i6) {
        if (i6 >= 0 && i6 < this.f2890c) {
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    public final String k(int i6) {
        int i7 = this.f2890c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i6);
        sb.append(", Size:");
        sb.append(i7);
        return sb.toString();
    }

    @Override // n1.j2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        h();
        for (int i6 = 0; i6 < this.f2890c; i6++) {
            if (obj.equals(Integer.valueOf(this.f2889b[i6]))) {
                int[] iArr = this.f2889b;
                System.arraycopy(iArr, i6 + 1, iArr, i6, (this.f2890c - i6) - 1);
                this.f2890c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i6, int i7) {
        h();
        if (i7 >= i6) {
            int[] iArr = this.f2889b;
            System.arraycopy(iArr, i7, iArr, i6, this.f2890c - i7);
            this.f2890c -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i6, Object obj) {
        int intValue = ((Integer) obj).intValue();
        h();
        j(i6);
        int[] iArr = this.f2889b;
        int i7 = iArr[i6];
        iArr[i6] = intValue;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2890c;
    }

    public j3(int[] iArr, int i6) {
        this.f2889b = iArr;
        this.f2890c = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i6) {
        int i7;
        h();
        j(i6);
        int[] iArr = this.f2889b;
        int i8 = iArr[i6];
        if (i6 < this.f2890c - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (i7 - i6) - 1);
        }
        this.f2890c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i8);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        i(((Integer) obj).intValue());
        return true;
    }
}
