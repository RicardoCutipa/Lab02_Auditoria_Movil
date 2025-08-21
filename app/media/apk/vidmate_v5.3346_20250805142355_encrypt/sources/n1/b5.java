package n1;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class b5<E> extends j2<E> implements RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public static final b5<Object> f2751d;

    /* renamed from: b  reason: collision with root package name */
    public E[] f2752b;

    /* renamed from: c  reason: collision with root package name */
    public int f2753c;

    static {
        b5<Object> b5Var = new b5<>(0, new Object[0]);
        f2751d = b5Var;
        b5Var.f2887a = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b5(int i6, Object[] objArr) {
        this.f2752b = objArr;
        this.f2753c = i6;
    }

    @Override // n1.j2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        h();
        int i6 = this.f2753c;
        E[] eArr = this.f2752b;
        if (i6 == eArr.length) {
            this.f2752b = (E[]) Arrays.copyOf(eArr, ((i6 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f2752b;
        int i7 = this.f2753c;
        this.f2753c = i7 + 1;
        eArr2[i7] = e;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // n1.q3
    public final /* synthetic */ q3 c(int i6) {
        if (i6 >= this.f2753c) {
            return new b5(this.f2753c, Arrays.copyOf(this.f2752b, i6));
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i6) {
        i(i6);
        return this.f2752b[i6];
    }

    public final void i(int i6) {
        if (i6 >= 0 && i6 < this.f2753c) {
            return;
        }
        throw new IndexOutOfBoundsException(j(i6));
    }

    public final String j(int i6) {
        int i7 = this.f2753c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i6);
        sb.append(", Size:");
        sb.append(i7);
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i6) {
        int i7;
        h();
        i(i6);
        E[] eArr = this.f2752b;
        E e = eArr[i6];
        if (i6 < this.f2753c - 1) {
            System.arraycopy(eArr, i6 + 1, eArr, i6, (i7 - i6) - 1);
        }
        this.f2753c--;
        ((AbstractList) this).modCount++;
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i6, E e) {
        h();
        i(i6);
        E[] eArr = this.f2752b;
        E e6 = eArr[i6];
        eArr[i6] = e;
        ((AbstractList) this).modCount++;
        return e6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2753c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, E e) {
        int i7;
        h();
        if (i6 >= 0 && i6 <= (i7 = this.f2753c)) {
            E[] eArr = this.f2752b;
            if (i7 < eArr.length) {
                System.arraycopy(eArr, i6, eArr, i6 + 1, i7 - i6);
            } else {
                E[] eArr2 = (E[]) new Object[((i7 * 3) / 2) + 1];
                System.arraycopy(eArr, 0, eArr2, 0, i6);
                System.arraycopy(this.f2752b, i6, eArr2, i6 + 1, this.f2753c - i6);
                this.f2752b = eArr2;
            }
            this.f2752b[i6] = e;
            this.f2753c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(j(i6));
    }
}
