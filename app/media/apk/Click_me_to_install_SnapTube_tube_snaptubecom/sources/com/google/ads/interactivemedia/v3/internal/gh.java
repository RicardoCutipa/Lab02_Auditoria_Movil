package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.ArrayDeque;
/* loaded from: classes2.dex */
class gh {
    private final byte[] a = new byte[8];
    private final ArrayDeque<gf> b = new ArrayDeque<>();
    private final gm c = new gm();
    private gg d;
    private int e;
    private int f;
    private long g;

    private long b(fr frVar) throws IOException, InterruptedException {
        frVar.a();
        while (true) {
            frVar.c(this.a, 0, 4);
            int a = gm.a(this.a[0]);
            if (a != -1 && a <= 4) {
                int a2 = (int) gm.a(this.a, a, false);
                if (this.d.b(a2)) {
                    frVar.b(a);
                    return a2;
                }
            }
            frVar.b(1);
        }
    }

    private static String c(fr frVar, int i) throws IOException, InterruptedException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        frVar.b(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    public void a(gg ggVar) {
        this.d = ggVar;
    }

    public void a() {
        this.e = 0;
        this.b.clear();
        this.c.a();
    }

    public boolean a(fr frVar) throws IOException, InterruptedException {
        long j;
        int i;
        qi.a(this.d);
        while (true) {
            if (!this.b.isEmpty()) {
                long c = frVar.c();
                j = this.b.peek().b;
                if (c >= j) {
                    gg ggVar = this.d;
                    i = this.b.pop().a;
                    ggVar.c(i);
                    return true;
                }
            }
            if (this.e == 0) {
                long a = this.c.a(frVar, true, false, 4);
                if (a == -2) {
                    a = b(frVar);
                }
                if (a == -1) {
                    return false;
                }
                this.f = (int) a;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.c.a(frVar, false, true, 8);
                this.e = 2;
            }
            int a2 = this.d.a(this.f);
            if (a2 != 0) {
                if (a2 == 1) {
                    long c2 = frVar.c();
                    this.b.push(new gf(this.f, this.g + c2, (byte) 0));
                    this.d.a(this.f, c2, this.g);
                    this.e = 0;
                    return true;
                } else if (a2 == 2) {
                    long j2 = this.g;
                    if (j2 <= 8) {
                        this.d.a(this.f, a(frVar, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    long j3 = this.g;
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("Invalid integer size: ");
                    sb.append(j3);
                    throw new ca(sb.toString());
                } else if (a2 == 3) {
                    long j4 = this.g;
                    if (j4 <= 2147483647L) {
                        this.d.a(this.f, c(frVar, (int) j4));
                        this.e = 0;
                        return true;
                    }
                    long j5 = this.g;
                    StringBuilder sb2 = new StringBuilder(41);
                    sb2.append("String element size: ");
                    sb2.append(j5);
                    throw new ca(sb2.toString());
                } else if (a2 == 4) {
                    this.d.a(this.f, (int) this.g, frVar);
                    this.e = 0;
                    return true;
                } else if (a2 == 5) {
                    long j6 = this.g;
                    if (j6 != 4 && j6 != 8) {
                        long j7 = this.g;
                        StringBuilder sb3 = new StringBuilder(40);
                        sb3.append("Invalid float size: ");
                        sb3.append(j7);
                        throw new ca(sb3.toString());
                    }
                    this.d.a(this.f, b(frVar, (int) j6));
                    this.e = 0;
                    return true;
                } else {
                    StringBuilder sb4 = new StringBuilder(32);
                    sb4.append("Invalid element type ");
                    sb4.append(a2);
                    throw new ca(sb4.toString());
                }
            }
            frVar.b((int) this.g);
            this.e = 0;
        }
    }

    private double b(fr frVar, int i) throws IOException, InterruptedException {
        long a = a(frVar, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) a);
        }
        return Double.longBitsToDouble(a);
    }

    private long a(fr frVar, int i) throws IOException, InterruptedException {
        frVar.b(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.a[i2] & 255);
        }
        return j;
    }
}
