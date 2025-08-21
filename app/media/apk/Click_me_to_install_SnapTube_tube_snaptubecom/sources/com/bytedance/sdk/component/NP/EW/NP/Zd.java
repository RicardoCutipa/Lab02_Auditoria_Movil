package com.bytedance.sdk.component.NP.EW.NP;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
/* loaded from: classes.dex */
public class Zd implements Serializable, Comparable<Zd> {
    static final char[] EW = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset NP = Charset.forName("UTF-8");
    public static final Zd lc = EW(new byte[0]);
    final byte[] Zd;
    transient String bTk;
    transient int oA;

    public Zd(byte[] bArr) {
        this.Zd = bArr;
    }

    public static Zd EW(byte... bArr) {
        if (bArr != null) {
            return new Zd((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public String NP() {
        byte[] bArr = this.Zd;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = EW;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public byte[] Zd() {
        return (byte[]) this.Zd.clone();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Zd) {
            Zd zd = (Zd) obj;
            int lc2 = zd.lc();
            byte[] bArr = this.Zd;
            if (lc2 == bArr.length && zd.EW(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.oA;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.Zd);
        this.oA = hashCode;
        return hashCode;
    }

    public int lc() {
        return this.Zd.length;
    }

    public String toString() {
        if (this.Zd.length == 0) {
            return "[size=0]";
        }
        String EW2 = EW();
        int EW3 = EW(EW2, 64);
        if (EW3 == -1) {
            if (this.Zd.length <= 64) {
                return "[hex=" + NP() + "]";
            }
            return "[size=" + this.Zd.length + " hex=" + EW(0, 64).NP() + "…]";
        }
        String replace = EW2.substring(0, EW3).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (EW3 < EW2.length()) {
            return "[size=" + this.Zd.length + " text=" + replace + "…]";
        }
        return "[text=" + replace + "]";
    }

    public String EW() {
        String str = this.bTk;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.Zd, NP);
        this.bTk = str2;
        return str2;
    }

    public Zd EW(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.Zd;
            if (i2 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.Zd.length + ")");
            }
            int i3 = i2 - i;
            if (i3 >= 0) {
                if (i == 0 && i2 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, i3);
                return new Zd(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte EW(int i) {
        return this.Zd[i];
    }

    public boolean EW(int i, Zd zd, int i2, int i3) {
        return zd.EW(i2, this.Zd, i, i3);
    }

    public boolean EW(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.Zd;
            return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && seu.EW(bArr2, i, bArr, i2, i3);
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(Zd zd) {
        int lc2 = lc();
        int lc3 = zd.lc();
        int min = Math.min(lc2, lc3);
        for (int i = 0; i < min; i++) {
            int EW2 = EW(i) & 255;
            int EW3 = zd.EW(i) & 255;
            if (EW2 != EW3) {
                return EW2 < EW3 ? -1 : 1;
            }
        }
        if (lc2 == lc3) {
            return 0;
        }
        return lc2 < lc3 ? -1 : 1;
    }

    public static int EW(String str, int i) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            if (i3 == i) {
                return i2;
            }
            int codePointAt = str.codePointAt(i2);
            if ((Character.isISOControl(codePointAt) && codePointAt != 10 && codePointAt != 13) || codePointAt == 65533) {
                return -1;
            }
            i3++;
            i2 += Character.charCount(codePointAt);
        }
        return str.length();
    }
}
