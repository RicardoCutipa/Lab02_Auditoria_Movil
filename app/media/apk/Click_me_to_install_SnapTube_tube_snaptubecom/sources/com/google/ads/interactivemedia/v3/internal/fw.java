package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public final class fw {
    private static final String[] h = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] i = {44100, 48000, 32000};
    private static final int[] j = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] k = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    private static final int[] l = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    private static final int[] m = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    private static final int[] n = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public int a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public static int a(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = i[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? j[i5 - 1] : k[i5 - 1]) * 12) / i8) + i9) << 2;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? l[i5 - 1] : m[i5 - 1];
        } else {
            i7 = n[i5 - 1];
        }
        int i10 = Token.DOTDOT;
        if (i3 == 3) {
            return ((i7 * Token.DOTDOT) / i8) + i9;
        }
        if (i4 == 1) {
            i10 = 72;
        }
        return ((i10 * i7) / i8) + i9;
    }

    public static boolean a(int i2, fw fwVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return false;
        }
        int i11 = i[i6];
        if (i3 == 2) {
            i11 /= 2;
        } else if (i3 == 0) {
            i11 /= 4;
        }
        int i12 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            i9 = ((((i3 == 3 ? j[i5 - 1] : k[i5 - 1]) * 12) / i11) + i12) << 2;
            i10 = 384;
        } else {
            if (i3 == 3) {
                i7 = i4 == 2 ? l[i5 - 1] : m[i5 - 1];
            } else {
                i7 = n[i5 - 1];
                r8 = i4 == 1 ? 576 : 1152;
                if (i4 == 1) {
                    i8 = 72;
                    i9 = ((i8 * i7) / i11) + i12;
                    i10 = r8;
                }
            }
            i8 = Token.DOTDOT;
            i9 = ((i8 * i7) / i11) + i12;
            i10 = r8;
        }
        int i13 = ((i9 * 8) * i11) / i10;
        String str = h[3 - i4];
        int i14 = ((i2 >> 6) & 3) == 3 ? 1 : 2;
        fwVar.a = i3;
        fwVar.b = str;
        fwVar.c = i9;
        fwVar.d = i11;
        fwVar.e = i14;
        fwVar.f = i13;
        fwVar.g = i10;
        return true;
    }
}
