package o;

import java.util.Map;
/* loaded from: classes5.dex */
public final class oz2 extends ij2 {
    public final a b;
    public int c;

    /* loaded from: classes5.dex */
    public static final class a {
        public transient Object[] a;
        public int b;
        public transient int c;

        public a() {
            b(32);
        }

        public static int a(Object obj, int i) {
            int identityHashCode = System.identityHashCode(obj);
            return ((identityHashCode << 1) - (identityHashCode << 8)) & (i - 1);
        }

        public static int c(int i, int i2) {
            int i3 = i + 2;
            if (i3 >= i2) {
                return 0;
            }
            return i3;
        }

        public final void b(int i) {
            int i2 = i * 2;
            this.c = i2 / 3;
            this.a = new Object[i2];
        }

        public final void d(int i) {
            int i2 = i * 2;
            Object[] objArr = this.a;
            int length = objArr.length;
            if (length == 1073741824) {
                if (this.c != 536870911) {
                    this.c = 536870911;
                    return;
                }
                throw new IllegalStateException("Capacity exhausted.");
            } else if (length < i2) {
                Object[] objArr2 = new Object[i2];
                this.c = i2 / 3;
                for (int i3 = 0; i3 < length; i3 += 2) {
                    Object obj = objArr[i3];
                    if (obj != null) {
                        int i4 = i3 + 1;
                        Object obj2 = objArr[i4];
                        objArr[i3] = null;
                        objArr[i4] = null;
                        int a = a(obj, i2);
                        while (objArr2[a] != null) {
                            a = c(a, i2);
                        }
                        objArr2[a] = obj;
                        objArr2[a + 1] = obj2;
                    }
                }
                this.a = objArr2;
            }
        }

        public boolean e(int i, Object obj, h69 h69Var, int i2) {
            Object[] objArr = this.a;
            int length = objArr.length;
            int a = a(obj, length);
            while (true) {
                Object obj2 = objArr[a];
                if (obj2 != null) {
                    if (obj2 == obj) {
                        if ((obj instanceof Map.Entry) && obj.getClass().getName().startsWith("java.util")) {
                            return true;
                        }
                        h69Var.b = h69Var.f.writeVarInt32(((Integer) objArr[a + 1]).intValue(), h69Var, h69Var.f.writeVarInt32(l49.c(i2, 6), h69Var, h69Var.b));
                        return false;
                    }
                    a = c(a, length);
                } else {
                    objArr[a] = obj;
                    objArr[a + 1] = Integer.valueOf(i);
                    int i3 = this.b + 1;
                    this.b = i3;
                    if (i3 >= this.c) {
                        d(length);
                    }
                    return true;
                }
            }
        }
    }

    public oz2(z66 z66Var) {
        super(z66Var);
        this.c = 0;
        this.b = new a();
    }

    @Override // o.xj5
    public void d(int i, Object obj, vu6 vu6Var, boolean z) {
        z66 z66Var = (z66) this.a;
        if (this.b.e(this.c, obj, z66Var, i)) {
            this.c++;
            z66Var.b = z66Var.f.writeVarInt32(l49.c(i, 3), z66Var, z66Var.b);
            vu6Var.writeTo(this, obj);
            z66Var.b = z66Var.f.writeVarInt32(l49.c(i, 4), z66Var, z66Var.b);
        }
    }
}
