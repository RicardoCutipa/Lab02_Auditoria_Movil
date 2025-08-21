package com.bytedance.sdk.component.NP.EW.NP;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class EW implements NP, lc, Cloneable, ByteChannel {
    private static final byte[] lc = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    oA EW;
    long NP;

    public boolean EW() {
        return this.NP == 0;
    }

    public byte NP() {
        long j = this.NP;
        if (j != 0) {
            oA oAVar = this.EW;
            int i = oAVar.NP;
            int i2 = oAVar.lc;
            int i3 = i + 1;
            byte b = oAVar.EW[i];
            this.NP = j - 1;
            if (i3 == i2) {
                this.EW = oAVar.NP();
                bTk.EW(oAVar);
            } else {
                oAVar.NP = i3;
            }
            return b;
        }
        throw new IllegalStateException("size == 0");
    }

    /* renamed from: Zd */
    public EW clone() {
        EW ew = new EW();
        if (this.NP == 0) {
            return ew;
        }
        oA EW = this.EW.EW();
        ew.EW = EW;
        EW.oIF = EW;
        EW.bTk = EW;
        oA oAVar = this.EW;
        while (true) {
            oAVar = oAVar.bTk;
            if (oAVar != this.EW) {
                ew.EW.oIF.EW(oAVar.EW());
            } else {
                ew.NP = this.NP;
                return ew;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EW)) {
            return false;
        }
        EW ew = (EW) obj;
        long j = this.NP;
        if (j != ew.NP) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        oA oAVar = this.EW;
        oA oAVar2 = ew.EW;
        int i = oAVar.NP;
        int i2 = oAVar2.NP;
        while (j2 < this.NP) {
            long min = Math.min(oAVar.lc - i, oAVar2.lc - i2);
            int i3 = 0;
            while (i3 < min) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (oAVar.EW[i] != oAVar2.EW[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == oAVar.lc) {
                oAVar = oAVar.bTk;
                i = oAVar.NP;
            }
            if (i2 == oAVar2.lc) {
                oAVar2 = oAVar2.bTk;
                i2 = oAVar2.NP;
            }
            j2 += min;
        }
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        oA oAVar = this.EW;
        if (oAVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oAVar.lc;
            for (int i3 = oAVar.NP; i3 < i2; i3++) {
                i = (i * 31) + oAVar.EW[i3];
            }
            oAVar = oAVar.bTk;
        } while (oAVar != this.EW);
        return i;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public String lc() {
        try {
            return EW(this.NP, seu.EW);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final Zd oA() {
        long j = this.NP;
        if (j <= 2147483647L) {
            return Zd((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.NP);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        oA oAVar = this.EW;
        if (oAVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), oAVar.lc - oAVar.NP);
        byteBuffer.put(oAVar.EW, oAVar.NP, min);
        int i = oAVar.NP + min;
        oAVar.NP = i;
        this.NP -= min;
        if (i == oAVar.lc) {
            this.EW = oAVar.NP();
            bTk.EW(oAVar);
        }
        return min;
    }

    public String toString() {
        return oA().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                oA lc2 = lc(1);
                int min = Math.min(i, 8192 - lc2.lc);
                byteBuffer.get(lc2.EW, lc2.lc, min);
                i -= min;
                lc2.lc += min;
            }
            this.NP += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    public String EW(long j, Charset charset) throws EOFException {
        seu.EW(this.NP, 0L, j);
        if (charset != null) {
            if (j <= 2147483647L) {
                if (j == 0) {
                    return "";
                }
                oA oAVar = this.EW;
                int i = oAVar.NP;
                if (i + j > oAVar.lc) {
                    return new String(EW(j), charset);
                }
                String str = new String(oAVar.EW, i, (int) j, charset);
                int i2 = (int) (oAVar.NP + j);
                oAVar.NP = i2;
                this.NP -= j;
                if (i2 == oAVar.lc) {
                    this.EW = oAVar.NP();
                    bTk.EW(oAVar);
                }
                return str;
            }
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        throw new IllegalArgumentException("charset == null");
    }

    public oA lc(int i) {
        if (i > 0 && i <= 8192) {
            oA oAVar = this.EW;
            if (oAVar == null) {
                oA EW = bTk.EW();
                this.EW = EW;
                EW.oIF = EW;
                EW.bTk = EW;
                return EW;
            }
            oA oAVar2 = oAVar.oIF;
            return (oAVar2.lc + i > 8192 || !oAVar2.oA) ? oAVar2.EW(bTk.EW()) : oAVar2;
        }
        throw new IllegalArgumentException();
    }

    public final Zd Zd(int i) {
        if (i == 0) {
            return Zd.lc;
        }
        return new oIF(this, i);
    }

    public EW NP(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            seu.EW(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                oA lc2 = lc(1);
                int min = Math.min(i3 - i, 8192 - lc2.lc);
                System.arraycopy(bArr, i, lc2.EW, lc2.lc, min);
                i += min;
                lc2.lc += min;
            }
            this.NP += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] EW(long j) throws EOFException {
        seu.EW(this.NP, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            EW(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    public void EW(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int EW = EW(bArr, i, bArr.length - i);
            if (EW == -1) {
                throw new EOFException();
            }
            i += EW;
        }
    }

    public EW NP(int i) {
        oA lc2 = lc(1);
        byte[] bArr = lc2.EW;
        int i2 = lc2.lc;
        lc2.lc = i2 + 1;
        bArr[i2] = (byte) i;
        this.NP++;
        return this;
    }

    public int EW(byte[] bArr, int i, int i2) {
        seu.EW(bArr.length, i, i2);
        oA oAVar = this.EW;
        if (oAVar == null) {
            return -1;
        }
        int min = Math.min(i2, oAVar.lc - oAVar.NP);
        System.arraycopy(oAVar.EW, oAVar.NP, bArr, i, min);
        int i3 = oAVar.NP + min;
        oAVar.NP = i3;
        this.NP -= min;
        if (i3 == oAVar.lc) {
            this.EW = oAVar.NP();
            bTk.EW(oAVar);
        }
        return min;
    }

    public EW NP(long j) {
        if (j == 0) {
            return NP(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        oA lc2 = lc(numberOfTrailingZeros);
        byte[] bArr = lc2.EW;
        int i = lc2.lc;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = lc[(int) (15 & j)];
            j >>>= 4;
        }
        lc2.lc += numberOfTrailingZeros;
        this.NP += numberOfTrailingZeros;
        return this;
    }

    public EW EW(String str) {
        return EW(str, 0, str.length());
    }

    public EW EW(String str, int i, int i2) {
        char charAt;
        if (str != null) {
            if (i >= 0) {
                if (i2 >= i) {
                    if (i2 > str.length()) {
                        throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
                    }
                    while (i < i2) {
                        char charAt2 = str.charAt(i);
                        if (charAt2 < 128) {
                            oA lc2 = lc(1);
                            byte[] bArr = lc2.EW;
                            int i3 = lc2.lc - i;
                            int min = Math.min(i2, 8192 - i3);
                            int i4 = i + 1;
                            bArr[i + i3] = (byte) charAt2;
                            while (true) {
                                i = i4;
                                if (i >= min || (charAt = str.charAt(i)) >= 128) {
                                    break;
                                }
                                i4 = i + 1;
                                bArr[i + i3] = (byte) charAt;
                            }
                            int i5 = lc2.lc;
                            int i6 = (i3 + i) - i5;
                            lc2.lc = i5 + i6;
                            this.NP += i6;
                        } else {
                            if (charAt2 < 2048) {
                                NP((charAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                                NP((charAt2 & '?') | 128);
                            } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                                int i7 = i + 1;
                                char charAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                                if (charAt2 <= 56319 && charAt3 >= 56320 && charAt3 <= 57343) {
                                    int i8 = (((charAt2 & 10239) << 10) | (9215 & charAt3)) + 65536;
                                    NP((i8 >> 18) | 240);
                                    NP(((i8 >> 12) & 63) | 128);
                                    NP(((i8 >> 6) & 63) | 128);
                                    NP((i8 & 63) | 128);
                                    i += 2;
                                } else {
                                    NP(63);
                                    i = i7;
                                }
                            } else {
                                NP((charAt2 >> '\f') | 224);
                                NP(((charAt2 >> 6) & 63) | 128);
                                NP((charAt2 & '?') | 128);
                            }
                            i++;
                        }
                    }
                    return this;
                }
                throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
            }
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        throw new IllegalArgumentException("string == null");
    }

    public EW EW(int i) {
        if (i < 128) {
            NP(i);
        } else if (i < 2048) {
            NP((i >> 6) | PsExtractor.AUDIO_STREAM);
            NP((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                NP(63);
            } else {
                NP((i >> 12) | 224);
                NP(((i >> 6) & 63) | 128);
                NP((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            NP((i >> 18) | 240);
            NP(((i >> 12) & 63) | 128);
            NP(((i >> 6) & 63) | 128);
            NP((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public EW EW(String str, int i, int i2, Charset charset) {
        if (str != null) {
            if (i >= 0) {
                if (i2 >= i) {
                    if (i2 > str.length()) {
                        throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
                    } else if (charset != null) {
                        if (charset.equals(seu.EW)) {
                            return EW(str, i, i2);
                        }
                        byte[] bytes = str.substring(i, i2).getBytes(charset);
                        return NP(bytes, 0, bytes.length);
                    } else {
                        throw new IllegalArgumentException("charset == null");
                    }
                }
                throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
            }
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        throw new IllegalArgumentException("string == null");
    }
}
