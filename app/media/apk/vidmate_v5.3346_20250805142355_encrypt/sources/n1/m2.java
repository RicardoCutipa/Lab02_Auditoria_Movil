package n1;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class m2 extends j2<Boolean> implements y4, RandomAccess {

    /* renamed from: b  reason: collision with root package name */
    public boolean[] f2944b;

    /* renamed from: c  reason: collision with root package name */
    public int f2945c;

    static {
        new m2(new boolean[0], 0).f2887a = false;
    }

    public m2() {
        this(new boolean[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        h();
        if (i6 >= 0 && i6 <= (i7 = this.f2945c)) {
            boolean[] zArr = this.f2944b;
            if (i7 < zArr.length) {
                System.arraycopy(zArr, i6, zArr, i6 + 1, i7 - i6);
            } else {
                boolean[] zArr2 = new boolean[((i7 * 3) / 2) + 1];
                System.arraycopy(zArr, 0, zArr2, 0, i6);
                System.arraycopy(this.f2944b, i6, zArr2, i6 + 1, this.f2945c - i6);
                this.f2944b = zArr2;
            }
            this.f2944b[i6] = booleanValue;
            this.f2945c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    @Override // n1.j2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        h();
        Charset charset = l3.f2928a;
        collection.getClass();
        if (!(collection instanceof m2)) {
            return super.addAll(collection);
        }
        m2 m2Var = (m2) collection;
        int i6 = m2Var.f2945c;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f2945c;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            boolean[] zArr = this.f2944b;
            if (i8 > zArr.length) {
                this.f2944b = Arrays.copyOf(zArr, i8);
            }
            System.arraycopy(m2Var.f2944b, 0, this.f2944b, this.f2945c, m2Var.f2945c);
            this.f2945c = i8;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // n1.q3
    public final /* synthetic */ q3 c(int i6) {
        if (i6 >= this.f2945c) {
            return new m2(Arrays.copyOf(this.f2944b, i6), this.f2945c);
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
        if (!(obj instanceof m2)) {
            return super.equals(obj);
        }
        m2 m2Var = (m2) obj;
        if (this.f2945c != m2Var.f2945c) {
            return false;
        }
        boolean[] zArr = m2Var.f2944b;
        for (int i6 = 0; i6 < this.f2945c; i6++) {
            if (this.f2944b[i6] != zArr[i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        j(i6);
        return Boolean.valueOf(this.f2944b[i6]);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6;
        int i7 = 1;
        for (int i8 = 0; i8 < this.f2945c; i8++) {
            int i9 = i7 * 31;
            boolean z5 = this.f2944b[i8];
            Charset charset = l3.f2928a;
            if (z5) {
                i6 = 1231;
            } else {
                i6 = 1237;
            }
            i7 = i9 + i6;
        }
        return i7;
    }

    public final void i(boolean z5) {
        h();
        int i6 = this.f2945c;
        boolean[] zArr = this.f2944b;
        if (i6 == zArr.length) {
            boolean[] zArr2 = new boolean[((i6 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i6);
            this.f2944b = zArr2;
        }
        boolean[] zArr3 = this.f2944b;
        int i7 = this.f2945c;
        this.f2945c = i7 + 1;
        zArr3[i7] = z5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i6 = this.f2945c;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f2944b[i7] == booleanValue) {
                return i7;
            }
        }
        return -1;
    }

    public final void j(int i6) {
        if (i6 >= 0 && i6 < this.f2945c) {
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    public final String k(int i6) {
        int i7 = this.f2945c;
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
        for (int i6 = 0; i6 < this.f2945c; i6++) {
            if (obj.equals(Boolean.valueOf(this.f2944b[i6]))) {
                boolean[] zArr = this.f2944b;
                System.arraycopy(zArr, i6 + 1, zArr, i6, (this.f2945c - i6) - 1);
                this.f2945c--;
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
            boolean[] zArr = this.f2944b;
            System.arraycopy(zArr, i7, zArr, i6, this.f2945c - i7);
            this.f2945c -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i6, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        h();
        j(i6);
        boolean[] zArr = this.f2944b;
        boolean z5 = zArr[i6];
        zArr[i6] = booleanValue;
        return Boolean.valueOf(z5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2945c;
    }

    public m2(boolean[] zArr, int i6) {
        this.f2944b = zArr;
        this.f2945c = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i6) {
        int i7;
        h();
        j(i6);
        boolean[] zArr = this.f2944b;
        boolean z5 = zArr[i6];
        if (i6 < this.f2945c - 1) {
            System.arraycopy(zArr, i6 + 1, zArr, i6, (i7 - i6) - 1);
        }
        this.f2945c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z5);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        i(((Boolean) obj).booleanValue());
        return true;
    }
}
