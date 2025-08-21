package com.google.android.exoplayer2.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.video.ColorInfo;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import o.ac2;
import o.bk8;
import o.em5;
import o.ga4;
import o.h17;
import o.jo0;
import o.ju;
import o.kz;
import o.l05;
import o.mb2;
import o.ni8;
import o.o02;
import o.tb2;
import o.tf1;
import o.v23;
import o.vb4;
import o.wg7;
import o.x68;
import o.y06;
import o.ys4;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public class MatroskaExtractor implements Extractor {
    public static final ac2 b0 = new ac2() { // from class: o.jj4
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] t;
            t = MatroskaExtractor.t();
            return t;
        }
    };
    public static final byte[] c0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] d0 = ni8.f0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    public static final byte[] e0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    public static final UUID f0 = new UUID(72057594037932032L, -9223371306706625679L);
    public long A;
    public long B;
    public vb4 C;
    public vb4 D;
    public boolean E;
    public boolean F;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public byte Y;
    public boolean Z;
    public final o02 a;
    public tb2 a0;
    public final bk8 b;
    public final SparseArray c;
    public final boolean d;
    public final em5 e;
    public final em5 f;
    public final em5 g;
    public final em5 h;
    public final em5 i;
    public final em5 j;
    public final em5 k;
    public final em5 l;
    public final em5 m;
    public final em5 n;

    /* renamed from: o  reason: collision with root package name */
    public ByteBuffer f188o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public c u;
    public boolean v;
    public int w;
    public long x;
    public boolean y;
    public long z;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Flags {
    }

    /* loaded from: classes2.dex */
    public final class b implements EbmlProcessor {
        public b() {
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void a(int i, int i2, mb2 mb2Var) {
            MatroskaExtractor.this.g(i, i2, mb2Var);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void endMasterElement(int i) {
            MatroskaExtractor.this.j(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void floatElement(int i, double d) {
            MatroskaExtractor.this.m(i, d);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public int getElementType(int i) {
            return MatroskaExtractor.this.o(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void integerElement(int i, long j) {
            MatroskaExtractor.this.q(i, j);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public boolean isLevel1Element(int i) {
            return MatroskaExtractor.this.s(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void startMasterElement(int i, long j, long j2) {
            MatroskaExtractor.this.z(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void stringElement(int i, String str) {
            MatroskaExtractor.this.A(i, str);
        }
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public int A;
        public int B;
        public float C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;
        public float J;
        public float K;
        public float L;
        public int M;
        public int N;
        public int O;
        public long P;
        public long Q;
        public d R;
        public boolean S;
        public boolean T;
        public String U;
        public x68 V;
        public int W;
        public String a;
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;
        public boolean g;
        public byte[] h;
        public x68.a i;
        public byte[] j;
        public DrmInitData k;
        public int l;
        public int m;
        public int n;

        /* renamed from: o  reason: collision with root package name */
        public int f189o;
        public int p;
        public int q;
        public float r;
        public float s;
        public float t;
        public byte[] u;
        public int v;
        public boolean w;
        public int x;
        public int y;
        public int z;

        public c() {
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.f189o = -1;
            this.p = 0;
            this.q = -1;
            this.r = 0.0f;
            this.s = 0.0f;
            this.t = 0.0f;
            this.u = null;
            this.v = -1;
            this.w = false;
            this.x = -1;
            this.y = -1;
            this.z = -1;
            this.A = 1000;
            this.B = 200;
            this.C = -1.0f;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = -1.0f;
            this.K = -1.0f;
            this.L = -1.0f;
            this.M = 1;
            this.N = -1;
            this.O = 8000;
            this.P = 0L;
            this.Q = 0L;
            this.T = true;
            this.U = "eng";
        }

        public static Pair e(em5 em5Var) {
            try {
                em5Var.N(16);
                long p = em5Var.p();
                if (p == 1482049860) {
                    return new Pair("video/divx", null);
                }
                if (p == 859189832) {
                    return new Pair(MimeTypes.VIDEO_H263, null);
                }
                if (p == 826496599) {
                    byte[] bArr = em5Var.a;
                    for (int c = em5Var.c() + 20; c < bArr.length - 4; c++) {
                        if (bArr[c] == 0 && bArr[c + 1] == 0 && bArr[c + 2] == 1 && bArr[c + 3] == 15) {
                            return new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr, c, bArr.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                ga4.i("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair(MimeTypes.VIDEO_UNKNOWN, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        public static boolean f(em5 em5Var) {
            try {
                int r = em5Var.r();
                if (r == 1) {
                    return true;
                }
                if (r != 65534) {
                    return false;
                }
                em5Var.M(24);
                if (em5Var.s() == MatroskaExtractor.f0.getMostSignificantBits()) {
                    if (em5Var.s() == MatroskaExtractor.f0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }

        public static List g(byte[] bArr) {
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
                            throw new ParserException("Error parsing vorbis codec private");
                        }
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    throw new ParserException("Error parsing vorbis codec private");
                }
                throw new ParserException("Error parsing vorbis codec private");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }

        public final byte[] b() {
            if (this.C != -1.0f && this.D != -1.0f && this.E != -1.0f && this.F != -1.0f && this.G != -1.0f && this.H != -1.0f && this.I != -1.0f && this.J != -1.0f && this.K != -1.0f && this.L != -1.0f) {
                byte[] bArr = new byte[25];
                ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                order.put((byte) 0);
                order.putShort((short) ((this.C * 50000.0f) + 0.5f));
                order.putShort((short) ((this.D * 50000.0f) + 0.5f));
                order.putShort((short) ((this.E * 50000.0f) + 0.5f));
                order.putShort((short) ((this.F * 50000.0f) + 0.5f));
                order.putShort((short) ((this.G * 50000.0f) + 0.5f));
                order.putShort((short) ((this.H * 50000.0f) + 0.5f));
                order.putShort((short) ((this.I * 50000.0f) + 0.5f));
                order.putShort((short) ((this.J * 50000.0f) + 0.5f));
                order.putShort((short) (this.K + 0.5f));
                order.putShort((short) (this.L + 0.5f));
                order.putShort((short) this.A);
                order.putShort((short) this.B);
                return bArr;
            }
            return null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public void c(tb2 tb2Var, int i) {
            char c;
            List singletonList;
            int T;
            int i2;
            int i3;
            int i4;
            Format D;
            int i5;
            int i6;
            float f;
            ColorInfo colorInfo;
            int i7;
            int i8;
            String str = this.b;
            str.hashCode();
            int i9 = 1;
            String str2 = MimeTypes.AUDIO_RAW;
            switch (str.hashCode()) {
                case -2095576542:
                    if (str.equals("V_MPEG4/ISO/AP")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -2095575984:
                    if (str.equals("V_MPEG4/ISO/SP")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1985379776:
                    if (str.equals("A_MS/ACM")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1784763192:
                    if (str.equals("A_TRUEHD")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1730367663:
                    if (str.equals("A_VORBIS")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641358:
                    if (str.equals("A_MPEG/L2")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641357:
                    if (str.equals("A_MPEG/L3")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -1373388978:
                    if (str.equals("V_MS/VFW/FOURCC")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -933872740:
                    if (str.equals("S_DVBSUB")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -538363189:
                    if (str.equals("V_MPEG4/ISO/ASP")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -538363109:
                    if (str.equals("V_MPEG4/ISO/AVC")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -425012669:
                    if (str.equals("S_VOBSUB")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case -356037306:
                    if (str.equals("A_DTS/LOSSLESS")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 62923557:
                    if (str.equals("A_AAC")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 62923603:
                    if (str.equals("A_AC3")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case 62927045:
                    if (str.equals("A_DTS")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 82318131:
                    if (str.equals("V_AV1")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338133:
                    if (str.equals("V_VP8")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338134:
                    if (str.equals("V_VP9")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 99146302:
                    if (str.equals("S_HDMV/PGS")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 444813526:
                    if (str.equals("V_THEORA")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 542569478:
                    if (str.equals("A_DTS/EXPRESS")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 725957860:
                    if (str.equals("A_PCM/INT/LIT")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case 738597099:
                    if (str.equals("S_TEXT/ASS")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case 855502857:
                    if (str.equals("V_MPEGH/ISO/HEVC")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 1422270023:
                    if (str.equals("S_TEXT/UTF8")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 1809237540:
                    if (str.equals("V_MPEG2")) {
                        c = 26;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950749482:
                    if (str.equals("A_EAC3")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950789798:
                    if (str.equals("A_FLAC")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951062397:
                    if (str.equals("A_OPUS")) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case '\t':
                    byte[] bArr = this.j;
                    if (bArr == null) {
                        singletonList = null;
                    } else {
                        singletonList = Collections.singletonList(bArr);
                    }
                    str2 = MimeTypes.VIDEO_MP4V;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 2:
                    if (f(new em5(this.j))) {
                        T = ni8.T(this.N);
                        if (T == 0) {
                            ga4.i("MatroskaExtractor", "Unsupported PCM bit depth: " + this.N + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        }
                        i2 = T;
                        singletonList = null;
                        i3 = -1;
                        break;
                    } else {
                        ga4.i("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                    }
                    str2 = MimeTypes.AUDIO_UNKNOWN;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                case 3:
                    this.R = new d();
                    str2 = MimeTypes.AUDIO_TRUEHD;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 4:
                    singletonList = g(this.j);
                    str2 = MimeTypes.AUDIO_VORBIS;
                    i2 = -1;
                    i3 = FragmentTransaction.TRANSIT_EXIT_MASK;
                    break;
                case 5:
                    str2 = MimeTypes.AUDIO_MPEG_L2;
                    singletonList = null;
                    i2 = -1;
                    i3 = 4096;
                    break;
                case 6:
                    str2 = MimeTypes.AUDIO_MPEG;
                    singletonList = null;
                    i2 = -1;
                    i3 = 4096;
                    break;
                case 7:
                    Pair e = e(new em5(this.j));
                    str2 = (String) e.first;
                    singletonList = (List) e.second;
                    i2 = -1;
                    i3 = -1;
                    break;
                case '\b':
                    byte[] bArr2 = this.j;
                    singletonList = Collections.singletonList(new byte[]{bArr2[0], bArr2[1], bArr2[2], bArr2[3]});
                    str2 = MimeTypes.APPLICATION_DVBSUBS;
                    i2 = -1;
                    i3 = -1;
                    break;
                case '\n':
                    kz b = kz.b(new em5(this.j));
                    singletonList = b.a;
                    this.W = b.b;
                    str2 = MimeTypes.VIDEO_H264;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 11:
                    singletonList = Collections.singletonList(this.j);
                    str2 = MimeTypes.APPLICATION_VOBSUB;
                    i2 = -1;
                    i3 = -1;
                    break;
                case '\f':
                    str2 = MimeTypes.AUDIO_DTS_HD;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case '\r':
                    singletonList = Collections.singletonList(this.j);
                    str2 = MimeTypes.AUDIO_AAC;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 14:
                    str2 = MimeTypes.AUDIO_AC3;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 15:
                case 21:
                    str2 = MimeTypes.AUDIO_DTS;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 16:
                    str2 = "video/av01";
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 17:
                    str2 = MimeTypes.VIDEO_VP8;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 18:
                    str2 = MimeTypes.VIDEO_VP9;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 19:
                    str2 = MimeTypes.APPLICATION_PGS;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 20:
                    str2 = MimeTypes.VIDEO_UNKNOWN;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 22:
                    T = ni8.T(this.N);
                    if (T == 0) {
                        ga4.i("MatroskaExtractor", "Unsupported PCM bit depth: " + this.N + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str2 = MimeTypes.AUDIO_UNKNOWN;
                        singletonList = null;
                        i2 = -1;
                        i3 = -1;
                        break;
                    }
                    i2 = T;
                    singletonList = null;
                    i3 = -1;
                case 23:
                    str2 = MimeTypes.TEXT_SSA;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 24:
                    v23 a = v23.a(new em5(this.j));
                    singletonList = a.a;
                    this.W = a.b;
                    str2 = MimeTypes.VIDEO_H265;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 25:
                    str2 = MimeTypes.APPLICATION_SUBRIP;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 26:
                    str2 = MimeTypes.VIDEO_MPEG2;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 27:
                    str2 = MimeTypes.AUDIO_E_AC3;
                    singletonList = null;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 28:
                    singletonList = Collections.singletonList(this.j);
                    str2 = MimeTypes.AUDIO_FLAC;
                    i2 = -1;
                    i3 = -1;
                    break;
                case 29:
                    singletonList = new ArrayList(3);
                    singletonList.add(this.j);
                    ByteBuffer allocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    singletonList.add(allocate.order(byteOrder).putLong(this.P).array());
                    singletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.Q).array());
                    str2 = MimeTypes.AUDIO_OPUS;
                    i2 = -1;
                    i3 = 5760;
                    break;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
            boolean z = this.T;
            if (this.S) {
                i4 = 2;
            } else {
                i4 = 0;
            }
            int i10 = (z ? 1 : 0) | i4;
            if (ys4.l(str2)) {
                D = Format.A(Integer.toString(i), str2, null, -1, i3, this.M, this.O, i2, singletonList, this.k, i10, this.U);
            } else if (ys4.n(str2)) {
                if (this.p == 0) {
                    int i11 = this.n;
                    i5 = -1;
                    if (i11 == -1) {
                        i11 = this.l;
                    }
                    this.n = i11;
                    int i12 = this.f189o;
                    if (i12 == -1) {
                        i12 = this.m;
                    }
                    this.f189o = i12;
                } else {
                    i5 = -1;
                }
                if (this.n != i5 && (i8 = this.f189o) != i5) {
                    f = (this.m * i6) / (this.l * i8);
                } else {
                    f = -1.0f;
                }
                if (this.w) {
                    colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                } else {
                    colorInfo = null;
                }
                if ("htc_video_rotA-000".equals(this.a)) {
                    i5 = 0;
                } else if ("htc_video_rotA-090".equals(this.a)) {
                    i5 = 90;
                } else if ("htc_video_rotA-180".equals(this.a)) {
                    i5 = Context.VERSION_1_8;
                } else if ("htc_video_rotA-270".equals(this.a)) {
                    i5 = 270;
                }
                if (this.q == 0 && Float.compare(this.r, 0.0f) == 0 && Float.compare(this.s, 0.0f) == 0) {
                    if (Float.compare(this.t, 0.0f) == 0) {
                        i7 = 0;
                    } else if (Float.compare(this.s, 90.0f) == 0) {
                        i7 = 90;
                    } else if (Float.compare(this.s, -180.0f) != 0 && Float.compare(this.s, 180.0f) != 0) {
                        if (Float.compare(this.s, -90.0f) == 0) {
                            i7 = 270;
                        }
                    } else {
                        i7 = Context.VERSION_1_8;
                    }
                    D = Format.O(Integer.toString(i), str2, null, -1, i3, this.l, this.m, -1.0f, singletonList, i7, f, this.u, this.v, colorInfo, this.k);
                    i9 = 2;
                }
                i7 = i5;
                D = Format.O(Integer.toString(i), str2, null, -1, i3, this.l, this.m, -1.0f, singletonList, i7, f, this.u, this.v, colorInfo, this.k);
                i9 = 2;
            } else {
                if (MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                    D = Format.J(Integer.toString(i), str2, i10, this.U, this.k);
                } else if (MimeTypes.TEXT_SSA.equals(str2)) {
                    ArrayList arrayList = new ArrayList(2);
                    arrayList.add(MatroskaExtractor.d0);
                    arrayList.add(this.j);
                    D = Format.K(Integer.toString(i), str2, null, -1, i10, this.U, -1, this.k, Long.MAX_VALUE, arrayList);
                } else if (!MimeTypes.APPLICATION_VOBSUB.equals(str2) && !MimeTypes.APPLICATION_PGS.equals(str2) && !MimeTypes.APPLICATION_DVBSUBS.equals(str2)) {
                    throw new ParserException("Unexpected MIME type.");
                } else {
                    D = Format.D(Integer.toString(i), str2, null, -1, i10, singletonList, this.U, this.k);
                }
                i9 = 3;
            }
            x68 track = tb2Var.track(this.c, i9);
            this.V = track;
            track.c(D);
        }

        public void d() {
            d dVar = this.R;
            if (dVar != null) {
                dVar.a(this);
            }
        }

        public void h() {
            d dVar = this.R;
            if (dVar != null) {
                dVar.b();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class d {
        public final byte[] a = new byte[10];
        public boolean b;
        public int c;
        public long d;
        public int e;
        public int f;
        public int g;

        public void a(c cVar) {
            if (this.c > 0) {
                cVar.V.a(this.d, this.e, this.f, this.g, cVar.i);
                this.c = 0;
            }
        }

        public void b() {
            this.b = false;
            this.c = 0;
        }

        public void c(c cVar, long j, int i, int i2, int i3) {
            if (!this.b) {
                return;
            }
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(cVar);
            }
        }

        public void d(mb2 mb2Var) {
            if (this.b) {
                return;
            }
            mb2Var.peekFully(this.a, 0, 10);
            mb2Var.resetPeekPosition();
            if (Ac3Util.i(this.a) == 0) {
                return;
            }
            this.b = true;
        }
    }

    public MatroskaExtractor() {
        this(0);
    }

    public static int[] k(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        if (iArr.length >= i) {
            return iArr;
        }
        return new int[Math.max(iArr.length * 2, i)];
    }

    public static byte[] n(long j, String str, long j2) {
        boolean z;
        if (j != C.TIME_UNSET) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        int i = (int) (j / 3600000000L);
        long j3 = j - ((i * 3600) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - ((i2 * 60) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return ni8.f0(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2))));
    }

    public static boolean r(String str) {
        if (!"V_VP8".equals(str) && !"V_VP9".equals(str) && !"V_AV1".equals(str) && !"V_MPEG2".equals(str) && !"V_MPEG4/ISO/SP".equals(str) && !"V_MPEG4/ISO/ASP".equals(str) && !"V_MPEG4/ISO/AP".equals(str) && !"V_MPEG4/ISO/AVC".equals(str) && !"V_MPEGH/ISO/HEVC".equals(str) && !"V_MS/VFW/FOURCC".equals(str) && !"V_THEORA".equals(str) && !"A_OPUS".equals(str) && !"A_VORBIS".equals(str) && !"A_AAC".equals(str) && !"A_MPEG/L2".equals(str) && !"A_MPEG/L3".equals(str) && !"A_AC3".equals(str) && !"A_EAC3".equals(str) && !"A_TRUEHD".equals(str) && !"A_DTS".equals(str) && !"A_DTS/EXPRESS".equals(str) && !"A_DTS/LOSSLESS".equals(str) && !"A_FLAC".equals(str) && !"A_MS/ACM".equals(str) && !"A_PCM/INT/LIT".equals(str) && !"S_TEXT/UTF8".equals(str) && !"S_TEXT/ASS".equals(str) && !"S_VOBSUB".equals(str) && !"S_HDMV/PGS".equals(str) && !"S_DVBSUB".equals(str)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] t() {
        return new Extractor[]{new MatroskaExtractor()};
    }

    public static void y(String str, long j, byte[] bArr) {
        byte[] n;
        int i;
        str.hashCode();
        if (!str.equals("S_TEXT/ASS")) {
            if (str.equals("S_TEXT/UTF8")) {
                n = n(j, "%02d:%02d:%02d,%03d", 1000L);
                i = 19;
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            n = n(j, "%01d:%02d:%02d:%02d", 10000L);
            i = 21;
        }
        System.arraycopy(n, 0, bArr, i, n.length);
    }

    public void A(int i, String str) {
        if (i != 134) {
            if (i != 17026) {
                if (i != 21358) {
                    if (i == 2274716) {
                        this.u.U = str;
                        return;
                    }
                    return;
                }
                this.u.a = str;
                return;
            } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                throw new ParserException("DocType " + str + " not supported");
            } else {
                return;
            }
        }
        this.u.b = str;
    }

    public final int B(mb2 mb2Var, c cVar, int i) {
        boolean z;
        int i2;
        if ("S_TEXT/UTF8".equals(cVar.b)) {
            C(mb2Var, c0, i);
            return l();
        } else if ("S_TEXT/ASS".equals(cVar.b)) {
            C(mb2Var, e0, i);
            return l();
        } else {
            x68 x68Var = cVar.V;
            boolean z2 = true;
            if (!this.U) {
                if (cVar.g) {
                    this.O &= -1073741825;
                    int i3 = 128;
                    if (!this.V) {
                        mb2Var.readFully(this.g.a, 0, 1);
                        this.R++;
                        byte b2 = this.g.a[0];
                        if ((b2 & 128) != 128) {
                            this.Y = b2;
                            this.V = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    byte b3 = this.Y;
                    if ((b3 & 1) == 1) {
                        if ((b3 & 2) == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.O |= 1073741824;
                        if (!this.Z) {
                            mb2Var.readFully(this.l.a, 0, 8);
                            this.R += 8;
                            this.Z = true;
                            em5 em5Var = this.g;
                            byte[] bArr = em5Var.a;
                            if (!z) {
                                i3 = 0;
                            }
                            bArr[0] = (byte) (i3 | 8);
                            em5Var.M(0);
                            x68Var.d(this.g, 1);
                            this.S++;
                            this.l.M(0);
                            x68Var.d(this.l, 8);
                            this.S += 8;
                        }
                        if (z) {
                            if (!this.W) {
                                mb2Var.readFully(this.g.a, 0, 1);
                                this.R++;
                                this.g.M(0);
                                this.X = this.g.z();
                                this.W = true;
                            }
                            int i4 = this.X * 4;
                            this.g.I(i4);
                            mb2Var.readFully(this.g.a, 0, i4);
                            this.R += i4;
                            short s = (short) ((this.X / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.f188o;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.f188o = ByteBuffer.allocate(i5);
                            }
                            this.f188o.position(0);
                            this.f188o.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.X;
                                if (i6 >= i2) {
                                    break;
                                }
                                int D = this.g.D();
                                if (i6 % 2 == 0) {
                                    this.f188o.putShort((short) (D - i7));
                                } else {
                                    this.f188o.putInt(D - i7);
                                }
                                i6++;
                                i7 = D;
                            }
                            int i8 = (i - this.R) - i7;
                            if (i2 % 2 == 1) {
                                this.f188o.putInt(i8);
                            } else {
                                this.f188o.putShort((short) i8);
                                this.f188o.putInt(0);
                            }
                            this.m.K(this.f188o.array(), i5);
                            x68Var.d(this.m, i5);
                            this.S += i5;
                        }
                    }
                } else {
                    byte[] bArr2 = cVar.h;
                    if (bArr2 != null) {
                        this.j.K(bArr2, bArr2.length);
                    }
                }
                if (cVar.f > 0) {
                    this.O |= 268435456;
                    this.n.H();
                    this.g.I(4);
                    em5 em5Var2 = this.g;
                    byte[] bArr3 = em5Var2.a;
                    bArr3[0] = (byte) ((i >> 24) & 255);
                    bArr3[1] = (byte) ((i >> 16) & 255);
                    bArr3[2] = (byte) ((i >> 8) & 255);
                    bArr3[3] = (byte) (i & 255);
                    x68Var.d(em5Var2, 4);
                    this.S += 4;
                }
                this.U = true;
            }
            int d2 = i + this.j.d();
            if (!"V_MPEG4/ISO/AVC".equals(cVar.b) && !"V_MPEGH/ISO/HEVC".equals(cVar.b)) {
                if (cVar.R != null) {
                    if (this.j.d() != 0) {
                        z2 = false;
                    }
                    ju.g(z2);
                    cVar.R.d(mb2Var);
                }
                while (true) {
                    int i9 = this.R;
                    if (i9 >= d2) {
                        break;
                    }
                    int D2 = D(mb2Var, x68Var, d2 - i9);
                    this.R += D2;
                    this.S += D2;
                }
            } else {
                byte[] bArr4 = this.f.a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i10 = cVar.W;
                int i11 = 4 - i10;
                while (this.R < d2) {
                    int i12 = this.T;
                    if (i12 == 0) {
                        E(mb2Var, bArr4, i11, i10);
                        this.R += i10;
                        this.f.M(0);
                        this.T = this.f.D();
                        this.e.M(0);
                        x68Var.d(this.e, 4);
                        this.S += 4;
                    } else {
                        int D3 = D(mb2Var, x68Var, i12);
                        this.R += D3;
                        this.S += D3;
                        this.T -= D3;
                    }
                }
            }
            if ("A_VORBIS".equals(cVar.b)) {
                this.h.M(0);
                x68Var.d(this.h, 4);
                this.S += 4;
            }
            return l();
        }
    }

    public final void C(mb2 mb2Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        if (this.k.b() < length) {
            this.k.a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.k.a, 0, bArr.length);
        }
        mb2Var.readFully(this.k.a, bArr.length, i);
        this.k.I(length);
    }

    public final int D(mb2 mb2Var, x68 x68Var, int i) {
        int a2 = this.j.a();
        if (a2 > 0) {
            int min = Math.min(i, a2);
            x68Var.d(this.j, min);
            return min;
        }
        return x68Var.b(mb2Var, i, false);
    }

    public final void E(mb2 mb2Var, byte[] bArr, int i, int i2) {
        int min = Math.min(i2, this.j.a());
        mb2Var.readFully(bArr, i + min, i2 - min);
        if (min > 0) {
            this.j.h(bArr, i, min);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final boolean a(mb2 mb2Var) {
        return new wg7().b(mb2Var);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void b(tb2 tb2Var) {
        this.a0 = tb2Var;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final int d(mb2 mb2Var, y06 y06Var) {
        this.F = false;
        boolean z = true;
        while (z && !this.F) {
            z = this.a.a(mb2Var);
            if (z && u(y06Var, mb2Var.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.c.size(); i++) {
            ((c) this.c.valueAt(i)).d();
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0205, code lost:
        throw new com.google.android.exoplayer2.ParserException("EBML lacing sample size out of range.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(int r22, int r23, o.mb2 r24) {
        /*
            Method dump skipped, instructions count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.g(int, int, o.mb2):void");
    }

    public final h17 h() {
        vb4 vb4Var;
        vb4 vb4Var2;
        int i;
        if (this.q != -1 && this.t != C.TIME_UNSET && (vb4Var = this.C) != null && vb4Var.c() != 0 && (vb4Var2 = this.D) != null && vb4Var2.c() == this.C.c()) {
            int c2 = this.C.c();
            int[] iArr = new int[c2];
            long[] jArr = new long[c2];
            long[] jArr2 = new long[c2];
            long[] jArr3 = new long[c2];
            int i2 = 0;
            for (int i3 = 0; i3 < c2; i3++) {
                jArr3[i3] = this.C.b(i3);
                jArr[i3] = this.q + this.D.b(i3);
            }
            while (true) {
                i = c2 - 1;
                if (i2 >= i) {
                    break;
                }
                int i4 = i2 + 1;
                iArr[i2] = (int) (jArr[i4] - jArr[i2]);
                jArr2[i2] = jArr3[i4] - jArr3[i2];
                i2 = i4;
            }
            iArr[i] = (int) ((this.q + this.p) - jArr[i]);
            long j = this.t - jArr3[i];
            jArr2[i] = j;
            if (j <= 0) {
                ga4.i("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j);
                iArr = Arrays.copyOf(iArr, i);
                jArr = Arrays.copyOf(jArr, i);
                jArr2 = Arrays.copyOf(jArr2, i);
                jArr3 = Arrays.copyOf(jArr3, i);
            }
            this.C = null;
            this.D = null;
            return new jo0(iArr, jArr, jArr2, jArr3);
        }
        this.C = null;
        this.D = null;
        return new h17.b(this.t);
    }

    public final void i(c cVar, long j, int i, int i2, int i3) {
        d dVar = cVar.R;
        if (dVar != null) {
            dVar.c(cVar, j, i, i2, i3);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.b) || "S_TEXT/ASS".equals(cVar.b)) {
                if (this.K > 1) {
                    ga4.i("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.I;
                    if (j2 == C.TIME_UNSET) {
                        ga4.i("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        y(cVar.b, j2, this.k.a);
                        x68 x68Var = cVar.V;
                        em5 em5Var = this.k;
                        x68Var.d(em5Var, em5Var.d());
                        i2 += this.k.d();
                    }
                }
            }
            if ((268435456 & i) != 0) {
                if (this.K > 1) {
                    i &= -268435457;
                } else {
                    int d2 = this.n.d();
                    cVar.V.d(this.n, d2);
                    i2 += d2;
                }
            }
            cVar.V.a(j, i, i2, i3, cVar.i);
        }
        this.F = true;
    }

    public void j(int i) {
        if (i != 160) {
            if (i != 174) {
                if (i != 19899) {
                    if (i != 25152) {
                        if (i != 28032) {
                            if (i != 357149030) {
                                if (i != 374648427) {
                                    if (i == 475249515 && !this.v) {
                                        this.a0.h(h());
                                        this.v = true;
                                        return;
                                    }
                                    return;
                                } else if (this.c.size() != 0) {
                                    this.a0.endTracks();
                                    return;
                                } else {
                                    throw new ParserException("No valid tracks were found");
                                }
                            }
                            if (this.r == C.TIME_UNSET) {
                                this.r = 1000000L;
                            }
                            long j = this.s;
                            if (j != C.TIME_UNSET) {
                                this.t = x(j);
                                return;
                            }
                            return;
                        }
                        c cVar = this.u;
                        if (cVar.g && cVar.h != null) {
                            throw new ParserException("Combining encryption and compression is not supported");
                        }
                        return;
                    }
                    c cVar2 = this.u;
                    if (cVar2.g) {
                        if (cVar2.i != null) {
                            cVar2.k = new DrmInitData(new DrmInitData.SchemeData(com.google.android.exoplayer2.C.a, MimeTypes.VIDEO_WEBM, this.u.i.b));
                            return;
                        }
                        throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                    }
                    return;
                }
                int i2 = this.w;
                if (i2 != -1) {
                    long j2 = this.x;
                    if (j2 != -1) {
                        if (i2 == 475249515) {
                            this.z = j2;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            }
            if (r(this.u.b)) {
                c cVar3 = this.u;
                cVar3.c(this.a0, cVar3.c);
                SparseArray sparseArray = this.c;
                c cVar4 = this.u;
                sparseArray.put(cVar4.c, cVar4);
            }
            this.u = null;
        } else if (this.G == 2) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.K; i4++) {
                i3 += this.L[i4];
            }
            c cVar5 = (c) this.c.get(this.M);
            for (int i5 = 0; i5 < this.K; i5++) {
                long j3 = ((cVar5.e * i5) / 1000) + this.H;
                int i6 = this.O;
                if (i5 == 0 && !this.Q) {
                    i6 |= 1;
                }
                int i7 = this.L[i5];
                i3 -= i7;
                i(cVar5, j3, i6, i7, i3);
            }
            this.G = 0;
        }
    }

    public final int l() {
        int i = this.S;
        w();
        return i;
    }

    public void m(int i, double d2) {
        if (i != 181) {
            if (i != 17545) {
                switch (i) {
                    case 21969:
                        this.u.C = (float) d2;
                        return;
                    case 21970:
                        this.u.D = (float) d2;
                        return;
                    case 21971:
                        this.u.E = (float) d2;
                        return;
                    case 21972:
                        this.u.F = (float) d2;
                        return;
                    case 21973:
                        this.u.G = (float) d2;
                        return;
                    case 21974:
                        this.u.H = (float) d2;
                        return;
                    case 21975:
                        this.u.I = (float) d2;
                        return;
                    case 21976:
                        this.u.J = (float) d2;
                        return;
                    case 21977:
                        this.u.K = (float) d2;
                        return;
                    case 21978:
                        this.u.L = (float) d2;
                        return;
                    default:
                        switch (i) {
                            case 30323:
                                this.u.r = (float) d2;
                                return;
                            case 30324:
                                this.u.s = (float) d2;
                                return;
                            case 30325:
                                this.u.t = (float) d2;
                                return;
                            default:
                                return;
                        }
                }
            }
            this.s = (long) d2;
            return;
        }
        this.u.O = (int) d2;
    }

    public int o(int i) {
        switch (i) {
            case 131:
            case 136:
            case Token.CONST /* 155 */:
            case Token.LETEXPR /* 159 */:
            case 176:
            case 179:
            case 186:
            case AD_RESPONSE_EMPTY_VALUE:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case Token.YIELD_STAR /* 166 */:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case Token.DEBUGGER /* 161 */:
            case Token.GENEXPR /* 163 */:
            case Token.ARROW /* 165 */:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    public void p(c cVar, int i, mb2 mb2Var, int i2) {
        if (i == 4 && "V_VP9".equals(cVar.b)) {
            this.n.I(i2);
            mb2Var.readFully(this.n.a, 0, i2);
            return;
        }
        mb2Var.skipFully(i2);
    }

    public void q(int i, long j) {
        if (i != 20529) {
            if (i != 20530) {
                boolean z = false;
                switch (i) {
                    case 131:
                        this.u.d = (int) j;
                        return;
                    case 136:
                        c cVar = this.u;
                        if (j == 1) {
                            z = true;
                        }
                        cVar.T = z;
                        return;
                    case Token.CONST /* 155 */:
                        this.I = x(j);
                        return;
                    case Token.LETEXPR /* 159 */:
                        this.u.M = (int) j;
                        return;
                    case 176:
                        this.u.l = (int) j;
                        return;
                    case 179:
                        this.C.a(x(j));
                        return;
                    case 186:
                        this.u.m = (int) j;
                        return;
                    case AD_RESPONSE_EMPTY_VALUE:
                        this.u.c = (int) j;
                        return;
                    case 231:
                        this.B = x(j);
                        return;
                    case 238:
                        this.P = (int) j;
                        return;
                    case 241:
                        if (!this.E) {
                            this.D.a(j);
                            this.E = true;
                            return;
                        }
                        return;
                    case 251:
                        this.Q = true;
                        return;
                    case 16980:
                        if (j != 3) {
                            throw new ParserException("ContentCompAlgo " + j + " not supported");
                        }
                        return;
                    case 17029:
                        if (j < 1 || j > 2) {
                            throw new ParserException("DocTypeReadVersion " + j + " not supported");
                        }
                        return;
                    case 17143:
                        if (j != 1) {
                            throw new ParserException("EBMLReadVersion " + j + " not supported");
                        }
                        return;
                    case 18401:
                        if (j != 5) {
                            throw new ParserException("ContentEncAlgo " + j + " not supported");
                        }
                        return;
                    case 18408:
                        if (j != 1) {
                            throw new ParserException("AESSettingsCipherMode " + j + " not supported");
                        }
                        return;
                    case 21420:
                        this.x = j + this.q;
                        return;
                    case 21432:
                        int i2 = (int) j;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 3) {
                                    if (i2 == 15) {
                                        this.u.v = 3;
                                        return;
                                    }
                                    return;
                                }
                                this.u.v = 1;
                                return;
                            }
                            this.u.v = 2;
                            return;
                        }
                        this.u.v = 0;
                        return;
                    case 21680:
                        this.u.n = (int) j;
                        return;
                    case 21682:
                        this.u.p = (int) j;
                        return;
                    case 21690:
                        this.u.f189o = (int) j;
                        return;
                    case 21930:
                        c cVar2 = this.u;
                        if (j == 1) {
                            z = true;
                        }
                        cVar2.S = z;
                        return;
                    case 21998:
                        this.u.f = (int) j;
                        return;
                    case 22186:
                        this.u.P = j;
                        return;
                    case 22203:
                        this.u.Q = j;
                        return;
                    case 25188:
                        this.u.N = (int) j;
                        return;
                    case 30321:
                        int i3 = (int) j;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    if (i3 == 3) {
                                        this.u.q = 3;
                                        return;
                                    }
                                    return;
                                }
                                this.u.q = 2;
                                return;
                            }
                            this.u.q = 1;
                            return;
                        }
                        this.u.q = 0;
                        return;
                    case 2352003:
                        this.u.e = (int) j;
                        return;
                    case 2807729:
                        this.r = j;
                        return;
                    default:
                        switch (i) {
                            case 21945:
                                int i4 = (int) j;
                                if (i4 != 1) {
                                    if (i4 == 2) {
                                        this.u.z = 1;
                                        return;
                                    }
                                    return;
                                }
                                this.u.z = 2;
                                return;
                            case 21946:
                                int i5 = (int) j;
                                if (i5 != 1) {
                                    if (i5 != 16) {
                                        if (i5 != 18) {
                                            if (i5 != 6 && i5 != 7) {
                                                return;
                                            }
                                        } else {
                                            this.u.y = 7;
                                            return;
                                        }
                                    } else {
                                        this.u.y = 6;
                                        return;
                                    }
                                }
                                this.u.y = 3;
                                return;
                            case 21947:
                                c cVar3 = this.u;
                                cVar3.w = true;
                                int i6 = (int) j;
                                if (i6 != 1) {
                                    if (i6 != 9) {
                                        if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                            cVar3.x = 2;
                                            return;
                                        }
                                        return;
                                    }
                                    cVar3.x = 6;
                                    return;
                                }
                                cVar3.x = 1;
                                return;
                            case 21948:
                                this.u.A = (int) j;
                                return;
                            case 21949:
                                this.u.B = (int) j;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j != 1) {
                throw new ParserException("ContentEncodingScope " + j + " not supported");
            }
        } else if (j == 0) {
        } else {
            throw new ParserException("ContentEncodingOrder " + j + " not supported");
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void release() {
    }

    public boolean s(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.B = C.TIME_UNSET;
        this.G = 0;
        this.a.reset();
        this.b.e();
        w();
        for (int i = 0; i < this.c.size(); i++) {
            ((c) this.c.valueAt(i)).h();
        }
    }

    public final boolean u(y06 y06Var, long j) {
        if (this.y) {
            this.A = j;
            y06Var.a = this.z;
            this.y = false;
            return true;
        }
        if (this.v) {
            long j2 = this.A;
            if (j2 != -1) {
                y06Var.a = j2;
                this.A = -1L;
                return true;
            }
        }
        return false;
    }

    public final void v(mb2 mb2Var, int i) {
        if (this.g.d() >= i) {
            return;
        }
        if (this.g.b() < i) {
            em5 em5Var = this.g;
            byte[] bArr = em5Var.a;
            em5Var.K(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i)), this.g.d());
        }
        em5 em5Var2 = this.g;
        mb2Var.readFully(em5Var2.a, em5Var2.d(), i - this.g.d());
        this.g.L(i);
    }

    public final void w() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = (byte) 0;
        this.Z = false;
        this.j.H();
    }

    public final long x(long j) {
        long j2 = this.r;
        if (j2 != C.TIME_UNSET) {
            return ni8.E0(j, j2, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    public void z(int i, long j, long j2) {
        if (i != 160) {
            if (i != 174) {
                if (i != 187) {
                    if (i != 19899) {
                        if (i != 20533) {
                            if (i != 21968) {
                                if (i != 408125543) {
                                    if (i != 475249515) {
                                        if (i == 524531317 && !this.v) {
                                            if (this.d && this.z != -1) {
                                                this.y = true;
                                                return;
                                            }
                                            this.a0.h(new h17.b(this.t));
                                            this.v = true;
                                            return;
                                        }
                                        return;
                                    }
                                    this.C = new vb4();
                                    this.D = new vb4();
                                    return;
                                }
                                long j3 = this.q;
                                if (j3 != -1 && j3 != j) {
                                    throw new ParserException("Multiple Segment elements not supported");
                                }
                                this.q = j;
                                this.p = j2;
                                return;
                            }
                            this.u.w = true;
                            return;
                        }
                        this.u.g = true;
                        return;
                    }
                    this.w = -1;
                    this.x = -1L;
                    return;
                }
                this.E = false;
                return;
            }
            this.u = new c();
            return;
        }
        this.Q = false;
    }

    public MatroskaExtractor(int i) {
        this(new tf1(), i);
    }

    public MatroskaExtractor(o02 o02Var, int i) {
        this.q = -1L;
        this.r = C.TIME_UNSET;
        this.s = C.TIME_UNSET;
        this.t = C.TIME_UNSET;
        this.z = -1L;
        this.A = -1L;
        this.B = C.TIME_UNSET;
        this.a = o02Var;
        o02Var.b(new b());
        this.d = (i & 1) == 0;
        this.b = new bk8();
        this.c = new SparseArray();
        this.g = new em5(4);
        this.h = new em5(ByteBuffer.allocate(4).putInt(-1).array());
        this.i = new em5(4);
        this.e = new em5(l05.a);
        this.f = new em5(4);
        this.j = new em5();
        this.k = new em5();
        this.l = new em5(8);
        this.m = new em5();
        this.n = new em5();
    }
}
