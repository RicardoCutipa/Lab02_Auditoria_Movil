package org.mozilla.classfile;

import o.a31;
import o.la8;
/* loaded from: classes5.dex */
public final class a {
    public int a;
    public int b;
    public int c;
    public int[] d;
    public int[] e;
    public boolean f;
    public boolean g;

    public a(int i, int i2, int i3, int[] iArr) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        int[] iArr2 = new int[iArr.length];
        this.d = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        this.e = new int[0];
        this.f = false;
        this.g = false;
    }

    public static boolean j(int[] iArr, int[] iArr2, int i, a31 a31Var) {
        boolean z = false;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int j = la8.j(i3, iArr2[i2], a31Var);
            iArr[i2] = j;
            if (i3 != j) {
                z = true;
            }
        }
        return z;
    }

    public int a() {
        return this.c;
    }

    public int b() {
        return this.a;
    }

    public int[] c() {
        int[] iArr = this.d;
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public int[] d() {
        int[] iArr = this.e;
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public int e() {
        return this.b;
    }

    public int[] f() {
        int length = this.d.length - 1;
        while (length >= 0) {
            int[] iArr = this.d;
            if (iArr[length] != 0 || la8.i(iArr[length - 1])) {
                break;
            }
            length--;
        }
        int i = length + 1;
        int i2 = 0;
        int i3 = i;
        for (int i4 = 0; i4 < i; i4++) {
            if (la8.i(this.d[i4])) {
                i3--;
            }
        }
        int[] iArr2 = new int[i3];
        int i5 = 0;
        while (i2 < i3) {
            int[] iArr3 = this.d;
            iArr2[i2] = iArr3[i5];
            if (la8.i(iArr3[i5])) {
                i5++;
            }
            i2++;
            i5++;
        }
        return iArr2;
    }

    public boolean g() {
        return this.g;
    }

    public boolean h() {
        return this.f;
    }

    public boolean i(int[] iArr, int i, int[] iArr2, int i2, a31 a31Var) {
        if (!this.f) {
            System.arraycopy(iArr, 0, this.d, 0, i);
            int[] iArr3 = new int[i2];
            this.e = iArr3;
            System.arraycopy(iArr2, 0, iArr3, 0, i2);
            this.f = true;
            return true;
        }
        int[] iArr4 = this.d;
        if (iArr4.length == i && this.e.length == i2) {
            boolean j = j(iArr4, iArr, i, a31Var);
            boolean j2 = j(this.e, iArr2, i2, a31Var);
            if (j || j2) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("bad merge attempt");
    }

    public void k(boolean z) {
        this.g = z;
    }

    public void l(boolean z) {
        this.f = z;
    }

    public String toString() {
        return "sb " + this.a;
    }
}
