package o;

import com.mbridge.msdk.MBridgeConstans;
import o.qd0;
import okio.ByteString;
/* loaded from: classes5.dex */
public abstract class qe9 {
    public static final qd0.c a = new qd0.c();
    public static final int b = -1234567890;

    public static final boolean a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        cr3.f(bArr, "a");
        cr3.f(bArr2, "b");
        if (i3 > 0) {
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (bArr[i4 + i] != bArr2[i4 + i2]) {
                    return false;
                }
                if (i5 < i3) {
                    i4 = i5;
                } else {
                    return true;
                }
            }
        } else {
            return true;
        }
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) >= 0 && j2 <= j && j - j2 >= j3) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
    }

    public static final int c() {
        return b;
    }

    public static final qd0.c d() {
        return a;
    }

    public static final int e(ByteString byteString, int i) {
        cr3.f(byteString, "<this>");
        if (i == b) {
            return byteString.size();
        }
        return i;
    }

    public static final qd0.c f(qd0.c cVar) {
        cr3.f(cVar, "unsafeCursor");
        if (cVar == a) {
            return new qd0.c();
        }
        return cVar;
    }

    public static final int g(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public static final long h(long j) {
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public static final short i(short s) {
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    public static final String j(byte b2) {
        return wq7.s(new char[]{me9.f()[(b2 >> 4) & 15], me9.f()[b2 & 15]});
    }

    public static final String k(int i) {
        int i2 = 0;
        if (i == 0) {
            return MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        char[] cArr = {me9.f()[(i >> 28) & 15], me9.f()[(i >> 24) & 15], me9.f()[(i >> 20) & 15], me9.f()[(i >> 16) & 15], me9.f()[(i >> 12) & 15], me9.f()[(i >> 8) & 15], me9.f()[(i >> 4) & 15], me9.f()[i & 15]};
        while (i2 < 8 && cArr[i2] == '0') {
            i2++;
        }
        return wq7.t(cArr, i2, 8);
    }
}
