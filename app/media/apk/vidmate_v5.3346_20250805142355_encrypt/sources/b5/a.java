package b5;

import java.util.Iterator;
/* compiled from: Progressions.kt */
/* loaded from: classes.dex */
public class a implements Iterable<Integer> {

    /* renamed from: a  reason: collision with root package name */
    public final int f333a;

    /* renamed from: b  reason: collision with root package name */
    public final int f334b;

    /* renamed from: c  reason: collision with root package name */
    public final int f335c;

    public a(int i6, int i7, int i8) {
        if (i8 != 0) {
            if (i8 != Integer.MIN_VALUE) {
                this.f333a = i6;
                if (i8 > 0) {
                    if (i6 < i7) {
                        int i9 = i7 % i8;
                        int i10 = i6 % i8;
                        int i11 = ((i9 < 0 ? i9 + i8 : i9) - (i10 < 0 ? i10 + i8 : i10)) % i8;
                        i7 -= i11 < 0 ? i11 + i8 : i11;
                    }
                } else if (i8 < 0) {
                    if (i6 > i7) {
                        int i12 = -i8;
                        int i13 = i6 % i12;
                        int i14 = i7 % i12;
                        int i15 = ((i13 < 0 ? i13 + i12 : i13) - (i14 < 0 ? i14 + i12 : i14)) % i12;
                        i7 += i15 < 0 ? i15 + i12 : i15;
                    }
                } else {
                    throw new IllegalArgumentException("Step is zero.");
                }
                this.f334b = i7;
                this.f335c = i8;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f333a != aVar.f333a || this.f334b != aVar.f334b || this.f335c != aVar.f335c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f333a * 31) + this.f334b) * 31) + this.f335c;
    }

    public boolean isEmpty() {
        if (this.f335c > 0) {
            if (this.f333a > this.f334b) {
                return true;
            }
        } else if (this.f333a < this.f334b) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<Integer> iterator() {
        return new b(this.f333a, this.f334b, this.f335c);
    }

    public String toString() {
        StringBuilder sb;
        int i6;
        if (this.f335c > 0) {
            sb = new StringBuilder();
            sb.append(this.f333a);
            sb.append("..");
            sb.append(this.f334b);
            sb.append(" step ");
            i6 = this.f335c;
        } else {
            sb = new StringBuilder();
            sb.append(this.f333a);
            sb.append(" downTo ");
            sb.append(this.f334b);
            sb.append(" step ");
            i6 = -this.f335c;
        }
        sb.append(i6);
        return sb.toString();
    }
}
