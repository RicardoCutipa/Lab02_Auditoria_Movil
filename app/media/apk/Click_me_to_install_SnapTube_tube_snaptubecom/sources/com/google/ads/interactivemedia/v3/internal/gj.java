package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
/* loaded from: classes2.dex */
public final class gj {
    public int A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public int L;
    public int M;
    public int N;
    public long O;
    public long P;
    public gk Q;
    public boolean R;
    public boolean S;
    public gc T;
    public int U;
    private String V;
    public String a;
    public String b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public byte[] g;
    public gd h;
    public byte[] i;
    public fa j;
    public int k;
    public int l;
    public int m;
    public int n;

    /* renamed from: o */
    public int f142o;
    public int p;
    public float q;
    public float r;
    public float s;
    public byte[] t;
    public int u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public int z;

    private gj() {
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.f142o = 0;
        this.p = -1;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.t = null;
        this.u = -1;
        this.v = false;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.z = 1000;
        this.A = 200;
        this.B = -1.0f;
        this.C = -1.0f;
        this.D = -1.0f;
        this.E = -1.0f;
        this.F = -1.0f;
        this.G = -1.0f;
        this.H = -1.0f;
        this.I = -1.0f;
        this.J = -1.0f;
        this.K = -1.0f;
        this.L = 1;
        this.M = -1;
        this.N = 8000;
        this.O = 0L;
        this.P = 0L;
        this.S = true;
        this.V = "eng";
    }

    private static boolean b(ut utVar) throws ca {
        UUID uuid;
        UUID uuid2;
        try {
            int g = utVar.g();
            if (g == 1) {
                return true;
            }
            if (g == 65534) {
                utVar.c(24);
                long m = utVar.m();
                uuid = gi.f;
                if (m == uuid.getMostSignificantBits()) {
                    long m2 = utVar.m();
                    uuid2 = gi.f;
                    if (m2 == uuid2.getLeastSignificantBits()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ca("Error parsing MS/ACM codec private");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:471:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x039b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.ads.interactivemedia.v3.internal.fs r34, int r35) throws com.google.ads.interactivemedia.v3.internal.ca {
        /*
            Method dump skipped, instructions count: 1698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.gj.a(com.google.ads.interactivemedia.v3.internal.fs, int):void");
    }

    public /* synthetic */ gj(byte b) {
        this();
    }

    private static Pair<String, List<byte[]>> a(ut utVar) throws ca {
        try {
            utVar.d(16);
            long k = utVar.k();
            if (k == 1482049860) {
                return new Pair<>("video/divx", null);
            }
            if (k == 859189832) {
                return new Pair<>(MimeTypes.VIDEO_H263, null);
            }
            if (k == 826496599) {
                byte[] bArr = utVar.a;
                for (int d = utVar.d() + 20; d < bArr.length - 4; d++) {
                    if (bArr[d] == 0 && bArr[d + 1] == 0 && bArr[d + 2] == 1 && bArr[d + 3] == 15) {
                        return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr, d, bArr.length)));
                    }
                }
                throw new ca("Failed to find FourCC VC1 initialization data");
            }
            Log.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
            return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ca("Error parsing FourCC private data");
        }
    }

    private static List<byte[]> a(byte[] bArr) throws ca {
        int i;
        int i2;
        try {
            if (bArr[0] == 2) {
                int i3 = 1;
                int i4 = 0;
                while (true) {
                    i = bArr[i3];
                    if (i != -1) {
                        break;
                    }
                    i4 += 255;
                    i3++;
                }
                int i5 = i3 + 1;
                int i6 = i4 + i;
                int i7 = 0;
                while (true) {
                    i2 = bArr[i5];
                    if (i2 != -1) {
                        break;
                    }
                    i7 += 255;
                    i5++;
                }
                int i8 = i5 + 1;
                int i9 = i7 + i2;
                if (bArr[i8] == 1) {
                    byte[] bArr2 = new byte[i6];
                    System.arraycopy(bArr, i8, bArr2, 0, i6);
                    int i10 = i8 + i6;
                    if (bArr[i10] == 3) {
                        int i11 = i10 + i9;
                        if (bArr[i11] == 5) {
                            byte[] bArr3 = new byte[bArr.length - i11];
                            System.arraycopy(bArr, i11, bArr3, 0, bArr.length - i11);
                            ArrayList arrayList = new ArrayList(2);
                            arrayList.add(bArr2);
                            arrayList.add(bArr3);
                            return arrayList;
                        }
                        throw new ca("Error parsing vorbis codec private");
                    }
                    throw new ca("Error parsing vorbis codec private");
                }
                throw new ca("Error parsing vorbis codec private");
            }
            throw new ca("Error parsing vorbis codec private");
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ca("Error parsing vorbis codec private");
        }
    }

    public static /* synthetic */ String a(gj gjVar, String str) {
        gjVar.V = str;
        return str;
    }
}
