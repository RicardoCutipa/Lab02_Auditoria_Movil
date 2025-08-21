package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* loaded from: classes2.dex */
class afp {
    private ahc a;
    private byte[] b;
    private final int c = 239;

    public afp(int i) {
        a();
    }

    public void a() {
        byte[] bArr = new byte[this.c];
        this.b = bArr;
        this.a = ahc.a(bArr, 0, bArr.length);
    }

    public byte[] b() throws IOException {
        int a = this.a.a();
        if (a >= 0) {
            if (a == 0) {
                return this.b;
            }
            byte[] bArr = this.b;
            int length = bArr.length - a;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            return bArr2;
        }
        throw new IOException();
    }

    public void a(int i, long j) throws IOException {
        ahc ahcVar = this.a;
        ahcVar.a(i, 0);
        while (((-128) & j) != 0) {
            ahcVar.a((byte) ((((int) j) & 127) | 128));
            j >>>= 7;
        }
        ahcVar.a((byte) j);
    }

    public void a(int i, String str) throws IOException {
        ahc ahcVar = this.a;
        ahcVar.a(i, 2);
        ahcVar.a(str);
    }
}
