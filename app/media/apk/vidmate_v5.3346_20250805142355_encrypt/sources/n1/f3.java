package n1;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class f3 extends j2<Float> implements y4, RandomAccess {

    /* renamed from: b  reason: collision with root package name */
    public float[] f2808b;

    /* renamed from: c  reason: collision with root package name */
    public int f2809c;

    static {
        new f3(new float[0], 0).f2887a = false;
    }

    public f3() {
        this(new float[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        float floatValue = ((Float) obj).floatValue();
        h();
        if (i6 >= 0 && i6 <= (i7 = this.f2809c)) {
            float[] fArr = this.f2808b;
            if (i7 < fArr.length) {
                System.arraycopy(fArr, i6, fArr, i6 + 1, i7 - i6);
            } else {
                float[] fArr2 = new float[((i7 * 3) / 2) + 1];
                System.arraycopy(fArr, 0, fArr2, 0, i6);
                System.arraycopy(this.f2808b, i6, fArr2, i6 + 1, this.f2809c - i6);
                this.f2808b = fArr2;
            }
            this.f2808b[i6] = floatValue;
            this.f2809c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    @Override // n1.j2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        h();
        Charset charset = l3.f2928a;
        collection.getClass();
        if (!(collection instanceof f3)) {
            return super.addAll(collection);
        }
        f3 f3Var = (f3) collection;
        int i6 = f3Var.f2809c;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f2809c;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            float[] fArr = this.f2808b;
            if (i8 > fArr.length) {
                this.f2808b = Arrays.copyOf(fArr, i8);
            }
            System.arraycopy(f3Var.f2808b, 0, this.f2808b, this.f2809c, f3Var.f2809c);
            this.f2809c = i8;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // n1.q3
    public final /* synthetic */ q3 c(int i6) {
        if (i6 >= this.f2809c) {
            return new f3(Arrays.copyOf(this.f2808b, i6), this.f2809c);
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
        if (!(obj instanceof f3)) {
            return super.equals(obj);
        }
        f3 f3Var = (f3) obj;
        if (this.f2809c != f3Var.f2809c) {
            return false;
        }
        float[] fArr = f3Var.f2808b;
        for (int i6 = 0; i6 < this.f2809c; i6++) {
            if (Float.floatToIntBits(this.f2808b[i6]) != Float.floatToIntBits(fArr[i6])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        j(i6);
        return Float.valueOf(this.f2808b[i6]);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f2809c; i7++) {
            i6 = (i6 * 31) + Float.floatToIntBits(this.f2808b[i7]);
        }
        return i6;
    }

    public final void i(float f6) {
        h();
        int i6 = this.f2809c;
        float[] fArr = this.f2808b;
        if (i6 == fArr.length) {
            float[] fArr2 = new float[((i6 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i6);
            this.f2808b = fArr2;
        }
        float[] fArr3 = this.f2808b;
        int i7 = this.f2809c;
        this.f2809c = i7 + 1;
        fArr3[i7] = f6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i6 = this.f2809c;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f2808b[i7] == floatValue) {
                return i7;
            }
        }
        return -1;
    }

    public final void j(int i6) {
        if (i6 >= 0 && i6 < this.f2809c) {
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    public final String k(int i6) {
        int i7 = this.f2809c;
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
        for (int i6 = 0; i6 < this.f2809c; i6++) {
            if (obj.equals(Float.valueOf(this.f2808b[i6]))) {
                float[] fArr = this.f2808b;
                System.arraycopy(fArr, i6 + 1, fArr, i6, (this.f2809c - i6) - 1);
                this.f2809c--;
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
            float[] fArr = this.f2808b;
            System.arraycopy(fArr, i7, fArr, i6, this.f2809c - i7);
            this.f2809c -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i6, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        h();
        j(i6);
        float[] fArr = this.f2808b;
        float f6 = fArr[i6];
        fArr[i6] = floatValue;
        return Float.valueOf(f6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2809c;
    }

    public f3(float[] fArr, int i6) {
        this.f2808b = fArr;
        this.f2809c = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i6) {
        int i7;
        h();
        j(i6);
        float[] fArr = this.f2808b;
        float f6 = fArr[i6];
        if (i6 < this.f2809c - 1) {
            System.arraycopy(fArr, i6 + 1, fArr, i6, (i7 - i6) - 1);
        }
        this.f2809c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f6);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        i(((Float) obj).floatValue());
        return true;
    }
}
