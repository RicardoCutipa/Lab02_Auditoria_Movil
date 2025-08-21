package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.Arrays;
/* loaded from: classes2.dex */
public abstract class ux1 {
    public static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] c = {64, 112, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 7
            r4 = 6
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4f
            r2 = -1
            if (r1 == r2) goto L3e
            r2 = 31
            if (r1 == r2) goto L26
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L20:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
            goto L5e
        L26:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
        L36:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = 1
            goto L5e
        L3e:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
            goto L36
        L4f:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L20
        L5e:
            if (r0 == 0) goto L64
            int r7 = r7 * 16
            int r7 = r7 / 14
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ux1.a(byte[]):int");
    }

    public static dm5 b(byte[] bArr) {
        if (bArr[0] == Byte.MAX_VALUE) {
            return new dm5(bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        if (c(copyOf)) {
            for (int i = 0; i < copyOf.length - 1; i += 2) {
                byte b2 = copyOf[i];
                int i2 = i + 1;
                copyOf[i] = copyOf[i2];
                copyOf[i2] = b2;
            }
        }
        dm5 dm5Var = new dm5(copyOf);
        if (copyOf[0] == 31) {
            dm5 dm5Var2 = new dm5(copyOf);
            while (dm5Var2.b() >= 16) {
                dm5Var2.q(2);
                dm5Var.f(dm5Var2.h(14), 14);
            }
        }
        dm5Var.m(copyOf);
        return dm5Var;
    }

    public static boolean c(byte[] bArr) {
        byte b2 = bArr[0];
        if (b2 != -2 && b2 != -1) {
            return false;
        }
        return true;
    }

    public static boolean d(int i) {
        if (i != 2147385345 && i != -25230976 && i != 536864768 && i != -14745368) {
            return false;
        }
        return true;
    }

    public static int e(ByteBuffer byteBuffer) {
        int i;
        byte b2;
        int i2;
        byte b3;
        int position = byteBuffer.position();
        byte b4 = byteBuffer.get(position);
        if (b4 != -2) {
            if (b4 != -1) {
                if (b4 != 31) {
                    i = (byteBuffer.get(position + 4) & 1) << 6;
                    b2 = byteBuffer.get(position + 5);
                } else {
                    i = (byteBuffer.get(position + 5) & 7) << 4;
                    b3 = byteBuffer.get(position + 6);
                }
            } else {
                i = (byteBuffer.get(position + 4) & 7) << 4;
                b3 = byteBuffer.get(position + 7);
            }
            i2 = b3 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (byteBuffer.get(position + 5) & 1) << 6;
        b2 = byteBuffer.get(position + 4);
        i2 = b2 & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    public static int f(byte[] bArr) {
        int i;
        byte b2;
        int i2;
        byte b3;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 != -1) {
                if (b4 != 31) {
                    i = (bArr[4] & 1) << 6;
                    b2 = bArr[5];
                } else {
                    i = (bArr[5] & 7) << 4;
                    b3 = bArr[6];
                }
            } else {
                i = (bArr[4] & 7) << 4;
                b3 = bArr[7];
            }
            i2 = b3 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (bArr[5] & 1) << 6;
        b2 = bArr[4];
        i2 = b2 & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    public static Format g(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        int i;
        int i2;
        dm5 b2 = b(bArr);
        b2.q(60);
        int i3 = a[b2.h(6)];
        int i4 = b[b2.h(4)];
        int h = b2.h(5);
        int[] iArr = c;
        if (h >= iArr.length) {
            i = -1;
        } else {
            i = (iArr[h] * 1000) / 2;
        }
        b2.q(10);
        if (b2.h(2) > 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        return Format.B(str, MimeTypes.AUDIO_DTS, null, i, -1, i3 + i2, i4, null, drmInitData, 0, str2);
    }
}
