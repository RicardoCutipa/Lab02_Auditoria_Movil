package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;
/* loaded from: classes2.dex */
public class sf {
    private final boolean a;
    private final int b;
    private final byte[] c;
    private final se[] d;
    private int e;
    private int f;
    private int g;
    private se[] h;

    public sf(boolean z, int i) {
        this(true, 65536, 0);
    }

    public synchronized se a() {
        se seVar;
        try {
            this.f++;
            int i = this.g;
            if (i > 0) {
                se[] seVarArr = this.h;
                int i2 = i - 1;
                this.g = i2;
                seVar = seVarArr[i2];
                seVarArr[i2] = null;
            } else {
                seVar = new se(new byte[this.b], 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return seVar;
    }

    public synchronized void b() {
        try {
            int i = 0;
            int max = Math.max(0, vf.a(this.e, this.b) - this.f);
            int i2 = this.g;
            if (max >= i2) {
                return;
            }
            if (this.c != null) {
                int i3 = i2 - 1;
                while (i <= i3) {
                    se[] seVarArr = this.h;
                    se seVar = seVarArr[i];
                    byte[] bArr = seVar.a;
                    byte[] bArr2 = this.c;
                    if (bArr == bArr2) {
                        i++;
                    } else {
                        se seVar2 = seVarArr[i3];
                        if (seVar2.a != bArr2) {
                            i3--;
                        } else {
                            seVarArr[i] = seVar2;
                            seVarArr[i3] = seVar;
                            i3--;
                            i++;
                        }
                    }
                }
                max = Math.max(max, i);
                if (max >= this.g) {
                    return;
                }
            }
            Arrays.fill(this.h, max, this.g, (Object) null);
            this.g = max;
        } catch (Throwable th) {
            throw th;
        }
    }

    public int c() {
        return this.b;
    }

    public synchronized void d() {
        if (this.a) {
            a(0);
        }
    }

    public synchronized int e() {
        return this.f * this.b;
    }

    public sf(boolean z, int i, int i2) {
        qi.b(i > 0);
        qi.b(true);
        this.a = z;
        this.b = i;
        this.g = 0;
        this.h = new se[100];
        this.c = null;
        this.d = new se[1];
    }

    public synchronized void a(se seVar) {
        se[] seVarArr = this.d;
        seVarArr[0] = seVar;
        a(seVarArr);
    }

    public synchronized void a(se[] seVarArr) {
        try {
            int i = this.g;
            int length = seVarArr.length + i;
            se[] seVarArr2 = this.h;
            if (length >= seVarArr2.length) {
                this.h = (se[]) Arrays.copyOf(seVarArr2, Math.max(seVarArr2.length << 1, i + seVarArr.length));
            }
            for (se seVar : seVarArr) {
                se[] seVarArr3 = this.h;
                int i2 = this.g;
                this.g = i2 + 1;
                seVarArr3[i2] = seVar;
            }
            this.f -= seVarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(int i) {
        boolean z = i < this.e;
        this.e = i;
        if (z) {
            b();
        }
    }
}
