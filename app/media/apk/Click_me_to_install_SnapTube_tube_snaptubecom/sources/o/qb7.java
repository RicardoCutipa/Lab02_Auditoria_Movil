package o;
/* loaded from: classes.dex */
public final class qb7 implements lt7 {
    public final String a;
    public final Object[] b;

    public qb7(String str, Object[] objArr) {
        this.a = str;
        this.b = objArr;
    }

    public static void c(kt7 kt7Var, int i, Object obj) {
        long j;
        if (obj == null) {
            kt7Var.k0(i);
        } else if (obj instanceof byte[]) {
            kt7Var.f0(i, (byte[]) obj);
        } else if (obj instanceof Float) {
            kt7Var.i(i, ((Float) obj).floatValue());
        } else if (obj instanceof Double) {
            kt7Var.i(i, ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            kt7Var.c0(i, ((Long) obj).longValue());
        } else if (obj instanceof Integer) {
            kt7Var.c0(i, ((Integer) obj).intValue());
        } else if (obj instanceof Short) {
            kt7Var.c0(i, ((Short) obj).shortValue());
        } else if (obj instanceof Byte) {
            kt7Var.c0(i, ((Byte) obj).byteValue());
        } else if (obj instanceof String) {
            kt7Var.X(i, (String) obj);
        } else if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                j = 1;
            } else {
                j = 0;
            }
            kt7Var.c0(i, j);
        } else {
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
        }
    }

    public static void d(kt7 kt7Var, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            c(kt7Var, i, obj);
        }
    }

    @Override // o.lt7
    public String a() {
        return this.a;
    }

    @Override // o.lt7
    public void b(kt7 kt7Var) {
        d(kt7Var, this.b);
    }

    public qb7(String str) {
        this(str, null);
    }
}
