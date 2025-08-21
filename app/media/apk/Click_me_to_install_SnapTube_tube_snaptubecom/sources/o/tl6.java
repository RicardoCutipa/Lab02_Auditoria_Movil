package o;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class tl6 implements lt7, kt7 {
    public static final TreeMap i = new TreeMap();
    public volatile String a;
    public final long[] b;
    public final double[] c;
    public final String[] d;
    public final byte[][] e;
    public final int[] f;
    public final int g;
    public int h;

    public tl6(int i2) {
        this.g = i2;
        int i3 = i2 + 1;
        this.f = new int[i3];
        this.b = new long[i3];
        this.c = new double[i3];
        this.d = new String[i3];
        this.e = new byte[i3];
    }

    public static tl6 c(String str, int i2) {
        TreeMap treeMap = i;
        synchronized (treeMap) {
            try {
                Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i2));
                if (ceilingEntry != null) {
                    treeMap.remove(ceilingEntry.getKey());
                    tl6 tl6Var = (tl6) ceilingEntry.getValue();
                    tl6Var.d(str, i2);
                    return tl6Var;
                }
                tl6 tl6Var2 = new tl6(i2);
                tl6Var2.d(str, i2);
                return tl6Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void f() {
        TreeMap treeMap = i;
        if (treeMap.size() > 15) {
            int size = treeMap.size() - 10;
            Iterator it2 = treeMap.descendingKeySet().iterator();
            while (true) {
                int i2 = size - 1;
                if (size > 0) {
                    it2.next();
                    it2.remove();
                    size = i2;
                } else {
                    return;
                }
            }
        }
    }

    @Override // o.kt7
    public void X(int i2, String str) {
        this.f[i2] = 4;
        this.d[i2] = str;
    }

    @Override // o.lt7
    public String a() {
        return this.a;
    }

    @Override // o.lt7
    public void b(kt7 kt7Var) {
        for (int i2 = 1; i2 <= this.h; i2++) {
            int i3 = this.f[i2];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                kt7Var.f0(i2, this.e[i2]);
                            }
                        } else {
                            kt7Var.X(i2, this.d[i2]);
                        }
                    } else {
                        kt7Var.i(i2, this.c[i2]);
                    }
                } else {
                    kt7Var.c0(i2, this.b[i2]);
                }
            } else {
                kt7Var.k0(i2);
            }
        }
    }

    @Override // o.kt7
    public void c0(int i2, long j) {
        this.f[i2] = 2;
        this.b[i2] = j;
    }

    public void d(String str, int i2) {
        this.a = str;
        this.h = i2;
    }

    @Override // o.kt7
    public void f0(int i2, byte[] bArr) {
        this.f[i2] = 5;
        this.e[i2] = bArr;
    }

    @Override // o.kt7
    public void i(int i2, double d) {
        this.f[i2] = 3;
        this.c[i2] = d;
    }

    @Override // o.kt7
    public void k0(int i2) {
        this.f[i2] = 1;
    }

    public void release() {
        TreeMap treeMap = i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.g), this);
            f();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
