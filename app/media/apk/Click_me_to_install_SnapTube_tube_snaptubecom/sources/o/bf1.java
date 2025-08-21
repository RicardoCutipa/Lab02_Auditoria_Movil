package o;

import java.util.Arrays;
/* loaded from: classes2.dex */
public final class bf1 implements dg {
    public final boolean a;
    public final int b;
    public final byte[] c;
    public final cg[] d;
    public int e;
    public int f;
    public int g;
    public cg[] h;

    public bf1(boolean z, int i) {
        this(z, i, 0);
    }

    @Override // o.dg
    public synchronized void a(cg cgVar) {
        cg[] cgVarArr = this.d;
        cgVarArr[0] = cgVar;
        b(cgVarArr);
    }

    @Override // o.dg
    public synchronized cg allocate() {
        cg cgVar;
        try {
            this.f++;
            int i = this.g;
            if (i > 0) {
                cg[] cgVarArr = this.h;
                int i2 = i - 1;
                this.g = i2;
                cgVar = cgVarArr[i2];
                cgVarArr[i2] = null;
            } else {
                cgVar = new cg(new byte[this.b], 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return cgVar;
    }

    @Override // o.dg
    public synchronized void b(cg[] cgVarArr) {
        try {
            int i = this.g;
            int length = cgVarArr.length + i;
            cg[] cgVarArr2 = this.h;
            if (length >= cgVarArr2.length) {
                this.h = (cg[]) Arrays.copyOf(cgVarArr2, Math.max(cgVarArr2.length * 2, i + cgVarArr.length));
            }
            for (cg cgVar : cgVarArr) {
                cg[] cgVarArr3 = this.h;
                int i2 = this.g;
                this.g = i2 + 1;
                cgVarArr3[i2] = cgVar;
            }
            this.f -= cgVarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int c() {
        return this.f * this.b;
    }

    public synchronized void d() {
        if (this.a) {
            e(0);
        }
    }

    public synchronized void e(int i) {
        boolean z;
        if (i < this.e) {
            z = true;
        } else {
            z = false;
        }
        this.e = i;
        if (z) {
            trim();
        }
    }

    @Override // o.dg
    public int getIndividualAllocationLength() {
        return this.b;
    }

    @Override // o.dg
    public synchronized void trim() {
        try {
            int i = 0;
            int max = Math.max(0, ni8.l(this.e, this.b) - this.f);
            int i2 = this.g;
            if (max >= i2) {
                return;
            }
            if (this.c != null) {
                int i3 = i2 - 1;
                while (i <= i3) {
                    cg[] cgVarArr = this.h;
                    cg cgVar = cgVarArr[i];
                    byte[] bArr = cgVar.a;
                    byte[] bArr2 = this.c;
                    if (bArr == bArr2) {
                        i++;
                    } else {
                        cg cgVar2 = cgVarArr[i3];
                        if (cgVar2.a != bArr2) {
                            i3--;
                        } else {
                            cgVarArr[i] = cgVar2;
                            cgVarArr[i3] = cgVar;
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

    public bf1(boolean z, int i, int i2) {
        ju.a(i > 0);
        ju.a(i2 >= 0);
        this.a = z;
        this.b = i;
        this.g = i2;
        this.h = new cg[i2 + 100];
        if (i2 > 0) {
            this.c = new byte[i2 * i];
            for (int i3 = 0; i3 < i2; i3++) {
                this.h[i3] = new cg(this.c, i3 * i);
            }
        } else {
            this.c = null;
        }
        this.d = new cg[1];
    }
}
