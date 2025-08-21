package o;

import java.nio.ByteBuffer;
/* loaded from: classes4.dex */
public final class fj9 {
    public static byte[] a(byte[] bArr) {
        boolean z;
        if (bArr != null) {
            z = true;
        } else {
            z = false;
        }
        cj9.c(z);
        cj9.c(true);
        int length = bArr.length % 16;
        if (length == 0) {
            return (byte[]) bArr.clone();
        }
        return b(bArr, (16 - length) + bArr.length);
    }

    public static byte[] b(byte[] bArr, int i) {
        boolean z;
        boolean z2 = true;
        if (bArr != null) {
            z = true;
        } else {
            z = false;
        }
        cj9.c(z);
        if (i < 0) {
            z2 = false;
        }
        cj9.c(z2);
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(i, bArr.length));
        return bArr2;
    }

    public static byte[] c(byte[] bArr, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (bArr != null) {
            z = true;
        } else {
            z = false;
        }
        cj9.c(z);
        if (i >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        cj9.c(z2);
        if (i2 < 0) {
            z3 = false;
        }
        cj9.c(z3);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public static byte[] d(byte[]... bArr) {
        int i = 0;
        for (byte[] bArr2 : bArr) {
            i += bArr2.length;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        for (byte[] bArr3 : bArr) {
            allocate.put(bArr3);
        }
        return allocate.array();
    }
}
