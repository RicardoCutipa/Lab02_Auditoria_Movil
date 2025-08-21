package d;
/* compiled from: SparseArrayCompat.java */
/* loaded from: classes.dex */
public final class g<E> implements Cloneable {
    public static final Object e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public boolean f1113a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f1114b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f1115c;

    /* renamed from: d  reason: collision with root package name */
    public int f1116d;

    public g() {
        this(10);
    }

    public final void b() {
        int i6 = this.f1116d;
        int[] iArr = this.f1114b;
        Object[] objArr = this.f1115c;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != e) {
                if (i8 != i7) {
                    iArr[i7] = iArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f1113a = false;
        this.f1116d = i7;
    }

    public final int c() {
        if (this.f1113a) {
            b();
        }
        return this.f1116d;
    }

    public final Object clone() {
        try {
            g gVar = (g) super.clone();
            gVar.f1114b = (int[]) this.f1114b.clone();
            gVar.f1115c = (Object[]) this.f1115c.clone();
            return gVar;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public final E d(int i6) {
        if (this.f1113a) {
            b();
        }
        return (E) this.f1115c[i6];
    }

    public final String toString() {
        if (c() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f1116d * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f1116d; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            if (this.f1113a) {
                b();
            }
            sb.append(this.f1114b[i6]);
            sb.append('=');
            E d2 = d(i6);
            if (d2 != this) {
                sb.append(d2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public g(int i6) {
        this.f1113a = false;
        if (i6 == 0) {
            this.f1114b = u1.a.f4464a;
            this.f1115c = u1.a.f4465b;
        } else {
            int i7 = i6 * 4;
            int i8 = 4;
            while (true) {
                if (i8 >= 32) {
                    break;
                }
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
                i8++;
            }
            int i10 = i7 / 4;
            this.f1114b = new int[i10];
            this.f1115c = new Object[i10];
        }
        this.f1116d = 0;
    }
}
