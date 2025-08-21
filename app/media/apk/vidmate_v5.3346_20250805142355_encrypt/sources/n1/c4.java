package n1;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class c4 extends j2<Long> implements n3, y4, RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public static final c4 f2768d;

    /* renamed from: b  reason: collision with root package name */
    public long[] f2769b;

    /* renamed from: c  reason: collision with root package name */
    public int f2770c;

    static {
        c4 c4Var = new c4(new long[0], 0);
        f2768d = c4Var;
        c4Var.f2887a = false;
    }

    public c4() {
        this(new long[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        long longValue = ((Long) obj).longValue();
        h();
        if (i6 >= 0 && i6 <= (i7 = this.f2770c)) {
            long[] jArr = this.f2769b;
            if (i7 < jArr.length) {
                System.arraycopy(jArr, i6, jArr, i6 + 1, i7 - i6);
            } else {
                long[] jArr2 = new long[((i7 * 3) / 2) + 1];
                System.arraycopy(jArr, 0, jArr2, 0, i6);
                System.arraycopy(this.f2769b, i6, jArr2, i6 + 1, this.f2770c - i6);
                this.f2769b = jArr2;
            }
            this.f2769b[i6] = longValue;
            this.f2770c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    @Override // n1.j2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        h();
        Charset charset = l3.f2928a;
        collection.getClass();
        if (!(collection instanceof c4)) {
            return super.addAll(collection);
        }
        c4 c4Var = (c4) collection;
        int i6 = c4Var.f2770c;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f2770c;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            long[] jArr = this.f2769b;
            if (i8 > jArr.length) {
                this.f2769b = Arrays.copyOf(jArr, i8);
            }
            System.arraycopy(c4Var.f2769b, 0, this.f2769b, this.f2770c, c4Var.f2770c);
            this.f2770c = i8;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // n1.q3
    public final q3<Long> c(int i6) {
        if (i6 >= this.f2770c) {
            return new c4(Arrays.copyOf(this.f2769b, i6), this.f2770c);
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
        if (!(obj instanceof c4)) {
            return super.equals(obj);
        }
        c4 c4Var = (c4) obj;
        if (this.f2770c != c4Var.f2770c) {
            return false;
        }
        long[] jArr = c4Var.f2769b;
        for (int i6 = 0; i6 < this.f2770c; i6++) {
            if (this.f2769b[i6] != jArr[i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        j(i6);
        return Long.valueOf(this.f2769b[i6]);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.f2770c; i7++) {
            i6 = (i6 * 31) + l3.a(this.f2769b[i7]);
        }
        return i6;
    }

    public final void i(long j6) {
        h();
        int i6 = this.f2770c;
        long[] jArr = this.f2769b;
        if (i6 == jArr.length) {
            long[] jArr2 = new long[((i6 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i6);
            this.f2769b = jArr2;
        }
        long[] jArr3 = this.f2769b;
        int i7 = this.f2770c;
        this.f2770c = i7 + 1;
        jArr3[i7] = j6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i6 = this.f2770c;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f2769b[i7] == longValue) {
                return i7;
            }
        }
        return -1;
    }

    public final void j(int i6) {
        if (i6 >= 0 && i6 < this.f2770c) {
            return;
        }
        throw new IndexOutOfBoundsException(k(i6));
    }

    public final String k(int i6) {
        int i7 = this.f2770c;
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
        for (int i6 = 0; i6 < this.f2770c; i6++) {
            if (obj.equals(Long.valueOf(this.f2769b[i6]))) {
                long[] jArr = this.f2769b;
                System.arraycopy(jArr, i6 + 1, jArr, i6, (this.f2770c - i6) - 1);
                this.f2770c--;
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
            long[] jArr = this.f2769b;
            System.arraycopy(jArr, i7, jArr, i6, this.f2770c - i7);
            this.f2770c -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i6, Object obj) {
        long longValue = ((Long) obj).longValue();
        h();
        j(i6);
        long[] jArr = this.f2769b;
        long j6 = jArr[i6];
        jArr[i6] = longValue;
        return Long.valueOf(j6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2770c;
    }

    public c4(long[] jArr, int i6) {
        this.f2769b = jArr;
        this.f2770c = i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i6) {
        int i7;
        h();
        j(i6);
        long[] jArr = this.f2769b;
        long j6 = jArr[i6];
        if (i6 < this.f2770c - 1) {
            System.arraycopy(jArr, i6 + 1, jArr, i6, (i7 - i6) - 1);
        }
        this.f2770c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j6);
    }

    @Override // n1.j2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        i(((Long) obj).longValue());
        return true;
    }
}
