package com.google.ads.interactivemedia.v3.internal;

import androidx.core.view.MotionEventCompat;
/* loaded from: classes2.dex */
public final class us {
    public byte[] a;
    private int b;
    private int c;
    private int d;

    public us() {
        this.a = vf.f;
    }

    private final void f() {
        boolean z;
        int i;
        int i2 = this.b;
        if (i2 >= 0 && (i2 < (i = this.d) || (i2 == i && this.c == 0))) {
            z = true;
        } else {
            z = false;
        }
        qi.c(z);
    }

    public final void a(byte[] bArr, int i) {
        this.a = bArr;
        this.b = 0;
        this.c = 0;
        this.d = i;
    }

    public final int b() {
        return (this.b << 3) + this.c;
    }

    public final void c() {
        int i = this.c + 1;
        this.c = i;
        if (i == 8) {
            this.c = 0;
            this.b++;
        }
        f();
    }

    public final boolean d() {
        boolean z;
        if ((this.a[this.b] & (128 >> this.c)) != 0) {
            z = true;
        } else {
            z = false;
        }
        c();
        return z;
    }

    public final void e() {
        if (this.c == 0) {
            return;
        }
        this.c = 0;
        this.b++;
        f();
    }

    public final void b(int i) {
        int i2 = i / 8;
        int i3 = this.b + i2;
        this.b = i3;
        int i4 = this.c + (i - (i2 << 3));
        this.c = i4;
        if (i4 > 7) {
            this.b = i3 + 1;
            this.c = i4 - 8;
        }
        f();
    }

    public us(byte[] bArr) {
        this(bArr, bArr.length);
    }

    private us(byte[] bArr, int i) {
        this.a = bArr;
        this.d = i;
    }

    public final int a() {
        return ((this.d - this.b) << 3) - this.c;
    }

    public final int c(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.c += i;
        int i3 = 0;
        while (true) {
            i2 = this.c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.c = i4;
            byte[] bArr = this.a;
            int i5 = this.b;
            this.b = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.a;
        int i6 = this.b;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.c = 0;
            this.b = i6 + 1;
        }
        f();
        return i7;
    }

    public final void a(int i) {
        int i2 = i / 8;
        this.b = i2;
        this.c = i - (i2 << 3);
        f();
    }

    public final void a(byte[] bArr, int i, int i2) {
        int i3 = i2 >> 3;
        for (int i4 = 0; i4 < i3; i4++) {
            byte[] bArr2 = this.a;
            int i5 = this.b;
            int i6 = i5 + 1;
            this.b = i6;
            byte b = bArr2[i5];
            int i7 = this.c;
            byte b2 = (byte) (b << i7);
            bArr[i4] = b2;
            bArr[i4] = (byte) (((255 & bArr2[i6]) >> (8 - i7)) | b2);
        }
        int i8 = i2 & 7;
        if (i8 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i3] & (255 >> i8));
        bArr[i3] = b3;
        int i9 = this.c;
        if (i9 + i8 > 8) {
            byte[] bArr3 = this.a;
            int i10 = this.b;
            this.b = i10 + 1;
            bArr[i3] = (byte) (b3 | ((bArr3[i10] & 255) << i9));
            this.c = i9 - 8;
        }
        int i11 = this.c + i8;
        this.c = i11;
        byte[] bArr4 = this.a;
        int i12 = this.b;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i8))) | bArr[i3]);
        if (i11 == 8) {
            this.c = 0;
            this.b = i12 + 1;
        }
        f();
    }

    public final void a(int i, int i2) {
        int i3 = i & 16383;
        int min = Math.min(8 - this.c, 14);
        int i4 = this.c;
        int i5 = (8 - i4) - min;
        int i6 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i4) | ((1 << i5) - 1);
        byte[] bArr = this.a;
        int i7 = this.b;
        byte b = (byte) (i6 & bArr[i7]);
        bArr[i7] = b;
        int i8 = 14 - min;
        bArr[i7] = (byte) (b | ((i3 >>> i8) << i5));
        int i9 = i7 + 1;
        while (i8 > 8) {
            this.a[i9] = (byte) (i3 >>> (i8 - 8));
            i8 -= 8;
            i9++;
        }
        int i10 = 8 - i8;
        byte[] bArr2 = this.a;
        byte b2 = (byte) (bArr2[i9] & ((1 << i10) - 1));
        bArr2[i9] = b2;
        bArr2[i9] = (byte) (((i3 & ((1 << i8) - 1)) << i10) | b2);
        b(14);
        f();
    }
}
