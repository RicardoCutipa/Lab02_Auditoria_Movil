package androidx.databinding;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class c implements Cloneable {
    public List a = new ArrayList();
    public long b = 0;
    public long[] c;
    public int d;
    public final a e;

    /* loaded from: classes.dex */
    public static abstract class a {
        public abstract void a(Object obj, Object obj2, int i, Object obj3);
    }

    public c(a aVar) {
        this.e = aVar;
    }

    public synchronized void a(Object obj) {
        try {
            if (obj != null) {
                int lastIndexOf = this.a.lastIndexOf(obj);
                if (lastIndexOf >= 0) {
                    if (c(lastIndexOf)) {
                    }
                }
                this.a.add(obj);
            } else {
                throw new IllegalArgumentException("callback cannot be null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public synchronized c clone() {
        c cVar;
        CloneNotSupportedException e;
        try {
            cVar = (c) super.clone();
        } catch (CloneNotSupportedException e2) {
            cVar = null;
            e = e2;
        }
        try {
            cVar.b = 0L;
            cVar.c = null;
            cVar.d = 0;
            cVar.a = new ArrayList();
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                if (!c(i)) {
                    cVar.a.add(this.a.get(i));
                }
            }
        } catch (CloneNotSupportedException e3) {
            e = e3;
            e.printStackTrace();
            return cVar;
        }
        return cVar;
    }

    public final boolean c(int i) {
        int i2;
        if (i < 64) {
            if (((1 << i) & this.b) != 0) {
                return true;
            }
            return false;
        }
        long[] jArr = this.c;
        if (jArr == null || (i2 = (i / 64) - 1) >= jArr.length) {
            return false;
        }
        if (((1 << (i % 64)) & jArr[i2]) != 0) {
            return true;
        }
        return false;
    }

    public synchronized void e(Object obj, int i, Object obj2) {
        try {
            this.d++;
            h(obj, i, obj2);
            int i2 = this.d - 1;
            this.d = i2;
            if (i2 == 0) {
                long[] jArr = this.c;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j = this.c[length];
                        if (j != 0) {
                            k((length + 1) * 64, j);
                            this.c[length] = 0;
                        }
                    }
                }
                long j2 = this.b;
                if (j2 != 0) {
                    k(0, j2);
                    this.b = 0L;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f(Object obj, int i, Object obj2, int i2, int i3, long j) {
        long j2 = 1;
        while (i2 < i3) {
            if ((j & j2) == 0) {
                this.e.a(this.a.get(i2), obj, i, obj2);
            }
            j2 <<= 1;
            i2++;
        }
    }

    public final void g(Object obj, int i, Object obj2) {
        f(obj, i, obj2, 0, Math.min(64, this.a.size()), this.b);
    }

    public final void h(Object obj, int i, Object obj2) {
        int length;
        int size = this.a.size();
        long[] jArr = this.c;
        if (jArr == null) {
            length = -1;
        } else {
            length = jArr.length - 1;
        }
        i(obj, i, obj2, length);
        f(obj, i, obj2, (length + 2) * 64, size, 0L);
    }

    public final void i(Object obj, int i, Object obj2, int i2) {
        if (i2 < 0) {
            g(obj, i, obj2);
            return;
        }
        long j = this.c[i2];
        int i3 = (i2 + 1) * 64;
        int min = Math.min(this.a.size(), i3 + 64);
        i(obj, i, obj2, i2 - 1);
        f(obj, i, obj2, i3, min, j);
    }

    public synchronized void j(Object obj) {
        try {
            if (this.d == 0) {
                this.a.remove(obj);
            } else {
                int lastIndexOf = this.a.lastIndexOf(obj);
                if (lastIndexOf >= 0) {
                    l(lastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void k(int i, long j) {
        long j2 = Long.MIN_VALUE;
        for (int i2 = i + 63; i2 >= i; i2--) {
            if ((j & j2) != 0) {
                this.a.remove(i2);
            }
            j2 >>>= 1;
        }
    }

    public final void l(int i) {
        if (i < 64) {
            this.b = (1 << i) | this.b;
            return;
        }
        int i2 = (i / 64) - 1;
        long[] jArr = this.c;
        if (jArr == null) {
            this.c = new long[this.a.size() / 64];
        } else if (jArr.length <= i2) {
            long[] jArr2 = new long[this.a.size() / 64];
            long[] jArr3 = this.c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.c = jArr2;
        }
        long j = 1 << (i % 64);
        long[] jArr4 = this.c;
        jArr4[i2] = j | jArr4[i2];
    }
}
