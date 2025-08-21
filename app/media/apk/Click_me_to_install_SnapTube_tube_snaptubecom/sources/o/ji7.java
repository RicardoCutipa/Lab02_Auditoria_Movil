package o;

import androidx.annotation.Nullable;
/* loaded from: classes.dex */
public class ji7<E> implements Cloneable {
    private static final Object e = new Object();
    private boolean a;
    private int[] b;
    private Object[] c;
    private int d;

    public ji7() {
        this(10);
    }

    private void f() {
        int i = this.d;
        int[] iArr = this.b;
        Object[] objArr = this.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != e) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.a = false;
        this.d = i2;
    }

    public void a(int i, E e2) {
        int i2 = this.d;
        if (i2 != 0 && i <= this.b[i2 - 1]) {
            m(i, e2);
            return;
        }
        if (this.a && i2 >= this.b.length) {
            f();
        }
        int i3 = this.d;
        if (i3 >= this.b.length) {
            int e3 = n31.e(i3 + 1);
            int[] iArr = new int[e3];
            Object[] objArr = new Object[e3];
            int[] iArr2 = this.b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.b = iArr;
            this.c = objArr;
        }
        this.b[i3] = i;
        this.c[i3] = e2;
        this.d = i3 + 1;
    }

    public void b() {
        int i = this.d;
        Object[] objArr = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
        this.a = false;
    }

    /* renamed from: c */
    public ji7<E> clone() {
        try {
            ji7<E> ji7Var = (ji7) super.clone();
            ji7Var.b = (int[]) this.b.clone();
            ji7Var.c = (Object[]) this.c.clone();
            return ji7Var;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public boolean e(E e2) {
        if (j(e2) >= 0) {
            return true;
        }
        return false;
    }

    @Nullable
    public E g(int i) {
        return h(i, null);
    }

    public E h(int i, E e2) {
        E e3;
        int a = n31.a(this.b, this.d, i);
        if (a >= 0 && (e3 = (E) this.c[a]) != e) {
            return e3;
        }
        return e2;
    }

    public int i(int i) {
        if (this.a) {
            f();
        }
        return n31.a(this.b, this.d, i);
    }

    public int j(E e2) {
        if (this.a) {
            f();
        }
        for (int i = 0; i < this.d; i++) {
            if (this.c[i] == e2) {
                return i;
            }
        }
        return -1;
    }

    public boolean k() {
        if (q() == 0) {
            return true;
        }
        return false;
    }

    public int l(int i) {
        if (this.a) {
            f();
        }
        return this.b[i];
    }

    public void m(int i, E e2) {
        int a = n31.a(this.b, this.d, i);
        if (a >= 0) {
            this.c[a] = e2;
            return;
        }
        int i2 = ~a;
        int i3 = this.d;
        if (i2 < i3) {
            Object[] objArr = this.c;
            if (objArr[i2] == e) {
                this.b[i2] = i;
                objArr[i2] = e2;
                return;
            }
        }
        if (this.a && i3 >= this.b.length) {
            f();
            i2 = ~n31.a(this.b, this.d, i);
        }
        int i4 = this.d;
        if (i4 >= this.b.length) {
            int e3 = n31.e(i4 + 1);
            int[] iArr = new int[e3];
            Object[] objArr2 = new Object[e3];
            int[] iArr2 = this.b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.b = iArr;
            this.c = objArr2;
        }
        int i5 = this.d;
        if (i5 - i2 != 0) {
            int[] iArr3 = this.b;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr4 = this.c;
            System.arraycopy(objArr4, i2, objArr4, i6, this.d - i2);
        }
        this.b[i2] = i;
        this.c[i2] = e2;
        this.d++;
    }

    public void n(int i) {
        int a = n31.a(this.b, this.d, i);
        if (a >= 0) {
            Object[] objArr = this.c;
            Object obj = objArr[a];
            Object obj2 = e;
            if (obj != obj2) {
                objArr[a] = obj2;
                this.a = true;
            }
        }
    }

    public void o(int i) {
        Object[] objArr = this.c;
        Object obj = objArr[i];
        Object obj2 = e;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.a = true;
        }
    }

    @Nullable
    public E p(int i, E e2) {
        int i2 = i(i);
        if (i2 >= 0) {
            Object[] objArr = this.c;
            E e3 = (E) objArr[i2];
            objArr[i2] = e2;
            return e3;
        }
        return null;
    }

    public int q() {
        if (this.a) {
            f();
        }
        return this.d;
    }

    public E r(int i) {
        if (this.a) {
            f();
        }
        return (E) this.c[i];
    }

    public String toString() {
        if (q() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        for (int i = 0; i < this.d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(l(i));
            sb.append('=');
            E r = r(i);
            if (r != this) {
                sb.append(r);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public ji7(int i) {
        this.a = false;
        if (i == 0) {
            this.b = n31.a;
            this.c = n31.c;
            return;
        }
        int e2 = n31.e(i);
        this.b = new int[e2];
        this.c = new Object[e2];
    }
}
