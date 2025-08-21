package n1;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class u2 extends j2<Double> implements y4, RandomAccess {

    /* renamed from: b  reason: collision with root package name */
    public double[] f3085b;

    /* renamed from: c  reason: collision with root package name */
    public int f3086c;

    static {
        new u2(new double[0], 0).f2887a = false;
    }

    public u2() {
        this(new double[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        double doubleValue = ((Double) obj).doubleValue();
        h();
        if (i6 >= 0 && i6 <= (i7 = this.f3086c)) {
            double[] dArr = this.f3085b;
            if (i7 < dArr.length) {
                System.arraycopy(dArr, i6, dArr, i6 + 1, i7 - i6);
            } else {
                double[] dArr2 = new double[((i7 * 3) / 2) + 1];
                System.arraycopy(dArr, 0, dArr2, 0, i6);
                System.arraycopy(this.f3085b, i6, dArr2, i6 + 1, this.f3086c - i6);
                this.f3085b = dArr2;
            }
            this.f3085b[i6] = doubleValue;
            this.f3086c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    @Override // n1.j2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        h();
        Charset charset = l3.f2928a;
        collection.getClass();
        if (!(collection instanceof u2)) {
            return super.addAll(collection);
        }
        u2 u2Var = (u2) collection;
        int i6 = u2Var.f3086c;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f3086c;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            double[] dArr = this.f3085b;
            if (i8 > dArr.length) {
                this.f3085b = Arrays.copyOf(dArr, i8);
            }
            System.arraycopy(u2Var.f3085b, 0, this.f3085b, this.f3086c, u2Var.f3086c);
            this.f3086c = i8;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // n1.q3
    public final /* synthetic */ q3 c(int i6) {
        if (i6 >= this.f3086c) {
            return new u2(Arrays.copyOf(this.f3085b, i6), this.f3086c);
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
        if (!(obj instanceof u2)) {
            return super.equals(obj);
        }
        u2 u2Var = (u2) obj;
        if (this.f3086c != u2Var.f3086c) {
            return false;
        }
        double[] dArr = u2Var.f3085b;
        for (int i6 = 0; i6 < this.f3086c; i6++) {
            if (Double.doubleToLongBits(this.f3085b[i6]) != Double.doubleToLongBits(dArr[i6])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        j(i6);
        return Double.valueOf(this.f3085b[i6]);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f3086c; i7++) {
            i6 = (i6 * 31) + l3.a(Double.doubleToLongBits(this.f3085b[i7]));
        }
        return i6;
    }

    public final void i(double d2) {
        h();
        int i6 = this.f3086c;
        double[] dArr = this.f3085b;
        if (i6 == dArr.length) {
            double[] dArr2 = new double[((i6 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i6);
            this.f3085b = dArr2;
        }
        double[] dArr3 = this.f3085b;
        int i7 = this.f3086c;
        this.f3086c = i7 + 1;
        dArr3[i7] = d2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i6 = this.f3086c;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f3085b[i7] == doubleValue) {
                return i7;
            }
        }
        return -1;
    }

    public final void j(int i6) {
        if (i6 >= 0 && i6 < this.f3086c) {
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    public final String k(int i6) {
        int i7 = this.f3086c;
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
        for (int i6 = 0; i6 < this.f3086c; i6++) {
            if (obj.equals(Double.valueOf(this.f3085b[i6]))) {
                double[] dArr = this.f3085b;
                System.arraycopy(dArr, i6 + 1, dArr, i6, (this.f3086c - i6) - 1);
                this.f3086c--;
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
            double[] dArr = this.f3085b;
            System.arraycopy(dArr, i7, dArr, i6, this.f3086c - i7);
            this.f3086c -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i6, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        h();
        j(i6);
        double[] dArr = this.f3085b;
        double d2 = dArr[i6];
        dArr[i6] = doubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3086c;
    }

    public u2(double[] dArr, int i6) {
        this.f3085b = dArr;
        this.f3086c = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i6) {
        int i7;
        h();
        j(i6);
        double[] dArr = this.f3085b;
        double d2 = dArr[i6];
        if (i6 < this.f3086c - 1) {
            System.arraycopy(dArr, i6 + 1, dArr, i6, (i7 - i6) - 1);
        }
        this.f3086c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d2);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        i(((Double) obj).doubleValue());
        return true;
    }
}
