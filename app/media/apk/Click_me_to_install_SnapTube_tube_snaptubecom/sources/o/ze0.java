package o;

import java.io.UnsupportedEncodingException;
/* loaded from: classes5.dex */
public final class ze0 {
    public static final byte[] c;
    public static final ze0 d;
    public final byte[] a;
    public volatile int b = 0;

    static {
        byte[] bArr = new byte[0];
        c = bArr;
        d = new ze0(bArr);
    }

    public ze0(byte[] bArr) {
        this.a = bArr;
    }

    public static boolean a(ze0 ze0Var, ze0 ze0Var2, boolean z) {
        int length = ze0Var.a.length;
        if (length != ze0Var2.a.length) {
            return false;
        }
        if (z) {
            int i = ze0Var.b;
            int i2 = ze0Var2.b;
            if (i != 0 && i2 != 0 && i != i2) {
                return false;
            }
        }
        byte[] bArr = ze0Var.a;
        byte[] bArr2 = ze0Var2.a;
        for (int i3 = 0; i3 < length; i3++) {
            if (bArr[i3] != bArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    public static String c(String str) {
        try {
            return new String(str.getBytes("ISO-8859-1"), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException("Java VM does not support a standard character set.", e);
        }
    }

    public int b() {
        return this.a.length;
    }

    public boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof ze0) || !a(this, (ze0) obj, false))) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.b;
        if (i == 0) {
            byte[] bArr = this.a;
            int length = bArr.length;
            for (byte b : bArr) {
                length = (length * 31) + b;
            }
            if (length == 0) {
                i = 1;
            } else {
                i = length;
            }
            this.b = i;
        }
        return i;
    }

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(b()));
    }
}
