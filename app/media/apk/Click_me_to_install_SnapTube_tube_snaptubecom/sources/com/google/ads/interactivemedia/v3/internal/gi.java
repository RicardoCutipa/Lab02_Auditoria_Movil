package com.google.ads.interactivemedia.v3.internal;

import android.util.SparseArray;
import com.google.ads.interactivemedia.v3.internal.fa;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public final class gi implements fq {
    private static final byte[] a = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] b = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final byte[] c = vf.c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] d = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] e = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final UUID f = new UUID(72057594037932032L, -9223371306706625679L);
    private boolean A;
    private int B;
    private long C;
    private boolean D;
    private long E;
    private long F;
    private long G;
    private ul H;
    private ul I;
    private boolean J;
    private int K;
    private long L;
    private long M;
    private int N;
    private int O;
    private int[] P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean X;
    private byte Y;
    private int Z;
    private int aa;
    private int ab;
    private boolean ac;
    private boolean ad;
    private fs ae;
    private final gh g;
    private final gm h;
    private final SparseArray<gj> i;
    private final boolean j;
    private final ut k;
    private final ut l;
    private final ut m;
    private final ut n;

    /* renamed from: o  reason: collision with root package name */
    private final ut f141o;
    private final ut p;
    private final ut q;
    private final ut r;
    private final ut s;
    private ByteBuffer t;
    private long u;
    private long v;
    private long w;
    private long x;
    private long y;
    private gj z;

    public gi() {
        this(0);
    }

    public static int a(int i) {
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

    public static boolean b(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    private final void d() {
        this.T = 0;
        this.ab = 0;
        this.aa = 0;
        this.U = false;
        this.V = false;
        this.X = false;
        this.Z = 0;
        this.Y = (byte) 0;
        this.W = false;
        this.p.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    public gi(int i) {
        this(new gh(), i);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final boolean a(fr frVar) throws IOException, InterruptedException {
        return new gl().a(frVar);
    }

    public final void c(int i) throws ca {
        fy gaVar;
        ul ulVar;
        ul ulVar2;
        int i2;
        int i3 = 0;
        if (i == 160) {
            if (this.K != 2) {
                return;
            }
            if (!this.ad) {
                this.S |= 1;
            }
            a(this.i.get(this.Q), this.L);
            this.K = 0;
        } else if (i == 174) {
            String str = this.z.b;
            if ("V_VP8".equals(str) || "V_VP9".equals(str) || "V_AV1".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "V_THEORA".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L2".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str) || "S_DVBSUB".equals(str)) {
                gj gjVar = this.z;
                gjVar.a(this.ae, gjVar.c);
                SparseArray<gj> sparseArray = this.i;
                gj gjVar2 = this.z;
                sparseArray.put(gjVar2.c, gjVar2);
            }
            this.z = null;
        } else if (i == 19899) {
            int i4 = this.B;
            if (i4 != -1) {
                long j = this.C;
                if (j != -1) {
                    if (i4 == 475249515) {
                        this.E = j;
                        return;
                    }
                    return;
                }
            }
            throw new ca("Mandatory element SeekID or SeekPosition not found");
        } else if (i == 25152) {
            gj gjVar3 = this.z;
            if (gjVar3.f) {
                if (gjVar3.h != null) {
                    gjVar3.j = new fa(new fa.a(at.a, MimeTypes.VIDEO_WEBM, this.z.h.b));
                    return;
                }
                throw new ca("Encrypted Track found but ContentEncKeyID was not found");
            }
        } else if (i == 28032) {
            gj gjVar4 = this.z;
            if (gjVar4.f && gjVar4.g != null) {
                throw new ca("Combining encryption and compression is not supported");
            }
        } else if (i == 357149030) {
            if (this.w == C.TIME_UNSET) {
                this.w = 1000000L;
            }
            long j2 = this.x;
            if (j2 != C.TIME_UNSET) {
                this.y = a(j2);
            }
        } else if (i != 374648427) {
            if (i == 475249515 && !this.A) {
                fs fsVar = this.ae;
                if (this.v != -1 && this.y != C.TIME_UNSET && (ulVar = this.H) != null && ulVar.a() != 0 && (ulVar2 = this.I) != null && ulVar2.a() == this.H.a()) {
                    int a2 = this.H.a();
                    int[] iArr = new int[a2];
                    long[] jArr = new long[a2];
                    long[] jArr2 = new long[a2];
                    long[] jArr3 = new long[a2];
                    for (int i5 = 0; i5 < a2; i5++) {
                        jArr3[i5] = this.H.a(i5);
                        jArr[i5] = this.v + this.I.a(i5);
                    }
                    while (true) {
                        i2 = a2 - 1;
                        if (i3 >= i2) {
                            break;
                        }
                        int i6 = i3 + 1;
                        iArr[i3] = (int) (jArr[i6] - jArr[i3]);
                        jArr2[i3] = jArr3[i6] - jArr3[i3];
                        i3 = i6;
                    }
                    iArr[i2] = (int) ((this.v + this.u) - jArr[i2]);
                    jArr2[i2] = this.y - jArr3[i2];
                    this.H = null;
                    this.I = null;
                    gaVar = new fn(iArr, jArr, jArr2, jArr3);
                } else {
                    this.H = null;
                    this.I = null;
                    gaVar = new ga(this.y);
                }
                fsVar.a(gaVar);
                this.A = true;
            }
        } else if (this.i.size() != 0) {
            this.ae.a();
        } else {
            throw new ca("No valid tracks were found");
        }
    }

    private gi(gh ghVar, int i) {
        this.v = -1L;
        this.w = C.TIME_UNSET;
        this.x = C.TIME_UNSET;
        this.y = C.TIME_UNSET;
        this.E = -1L;
        this.F = -1L;
        this.G = C.TIME_UNSET;
        this.g = ghVar;
        ghVar.a(new gg(this, (byte) 0));
        this.j = (i & 1) == 0;
        this.h = new gm();
        this.i = new SparseArray<>();
        this.m = new ut(4);
        this.n = new ut(ByteBuffer.allocate(4).putInt(-1).array());
        this.f141o = new ut(4);
        this.k = new ut(up.a);
        this.l = new ut(4);
        this.p = new ut();
        this.q = new ut();
        this.r = new ut(8);
        this.s = new ut();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        this.ae = fsVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        this.G = C.TIME_UNSET;
        this.K = 0;
        this.g.a();
        this.h.a();
        d();
        for (int i = 0; i < this.i.size(); i++) {
            gk gkVar = this.i.valueAt(i).Q;
            if (gkVar != null) {
                gkVar.a();
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final int a(fr frVar, fx fxVar) throws IOException, InterruptedException {
        this.ac = false;
        boolean z = true;
        while (z && !this.ac) {
            z = this.g.a(frVar);
            if (z) {
                long c2 = frVar.c();
                if (this.D) {
                    this.F = c2;
                    fxVar.a = this.E;
                    this.D = false;
                } else if (this.A) {
                    long j = this.F;
                    if (j != -1) {
                        fxVar.a = j;
                        this.F = -1L;
                    }
                } else {
                    continue;
                }
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.i.size(); i++) {
            gj valueAt = this.i.valueAt(i);
            gk gkVar = valueAt.Q;
            if (gkVar != null) {
                gkVar.a(valueAt);
            }
        }
        return -1;
    }

    public final void a(int i, long j, long j2) throws ca {
        if (i == 160) {
            this.ad = false;
        } else if (i == 174) {
            this.z = new gj((byte) 0);
        } else if (i == 187) {
            this.J = false;
        } else if (i == 19899) {
            this.B = -1;
            this.C = -1L;
        } else if (i == 20533) {
            this.z.f = true;
        } else if (i == 21968) {
            this.z.v = true;
        } else if (i == 408125543) {
            long j3 = this.v;
            if (j3 != -1 && j3 != j) {
                throw new ca("Multiple Segment elements not supported");
            }
            this.v = j;
            this.u = j2;
        } else if (i != 475249515) {
            if (i == 524531317 && !this.A) {
                if (this.j && this.E != -1) {
                    this.D = true;
                    return;
                }
                this.ae.a(new ga(this.y));
                this.A = true;
            }
        } else {
            this.H = new ul();
            this.I = new ul();
        }
    }

    public final void a(int i, long j) throws ca {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(55);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw new ca(sb.toString());
        } else if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw new ca(sb2.toString());
        } else {
            switch (i) {
                case 131:
                    this.z.d = (int) j;
                    return;
                case 136:
                    this.z.S = j == 1;
                    return;
                case Token.CONST /* 155 */:
                    this.M = a(j);
                    return;
                case Token.LETEXPR /* 159 */:
                    this.z.L = (int) j;
                    return;
                case 176:
                    this.z.k = (int) j;
                    return;
                case 179:
                    this.H.a(a(j));
                    return;
                case 186:
                    this.z.l = (int) j;
                    return;
                case AD_RESPONSE_EMPTY_VALUE:
                    this.z.c = (int) j;
                    return;
                case 231:
                    this.G = a(j);
                    return;
                case 241:
                    if (this.J) {
                        return;
                    }
                    this.I.a(j);
                    this.J = true;
                    return;
                case 251:
                    this.ad = true;
                    return;
                case 16980:
                    if (j == 3) {
                        return;
                    }
                    StringBuilder sb3 = new StringBuilder(50);
                    sb3.append("ContentCompAlgo ");
                    sb3.append(j);
                    sb3.append(" not supported");
                    throw new ca(sb3.toString());
                case 17029:
                    if (j < 1 || j > 2) {
                        StringBuilder sb4 = new StringBuilder(53);
                        sb4.append("DocTypeReadVersion ");
                        sb4.append(j);
                        sb4.append(" not supported");
                        throw new ca(sb4.toString());
                    }
                    return;
                case 17143:
                    if (j == 1) {
                        return;
                    }
                    StringBuilder sb5 = new StringBuilder(50);
                    sb5.append("EBMLReadVersion ");
                    sb5.append(j);
                    sb5.append(" not supported");
                    throw new ca(sb5.toString());
                case 18401:
                    if (j == 5) {
                        return;
                    }
                    StringBuilder sb6 = new StringBuilder(49);
                    sb6.append("ContentEncAlgo ");
                    sb6.append(j);
                    sb6.append(" not supported");
                    throw new ca(sb6.toString());
                case 18408:
                    if (j == 1) {
                        return;
                    }
                    StringBuilder sb7 = new StringBuilder(56);
                    sb7.append("AESSettingsCipherMode ");
                    sb7.append(j);
                    sb7.append(" not supported");
                    throw new ca(sb7.toString());
                case 21420:
                    this.C = j + this.v;
                    return;
                case 21432:
                    int i2 = (int) j;
                    if (i2 == 0) {
                        this.z.u = 0;
                        return;
                    } else if (i2 == 1) {
                        this.z.u = 2;
                        return;
                    } else if (i2 == 3) {
                        this.z.u = 1;
                        return;
                    } else if (i2 != 15) {
                        return;
                    } else {
                        this.z.u = 3;
                        return;
                    }
                case 21680:
                    this.z.m = (int) j;
                    return;
                case 21682:
                    this.z.f142o = (int) j;
                    return;
                case 21690:
                    this.z.n = (int) j;
                    return;
                case 21930:
                    this.z.R = j == 1;
                    return;
                case 22186:
                    this.z.O = j;
                    return;
                case 22203:
                    this.z.P = j;
                    return;
                case 25188:
                    this.z.M = (int) j;
                    return;
                case 30321:
                    int i3 = (int) j;
                    if (i3 == 0) {
                        this.z.p = 0;
                        return;
                    } else if (i3 == 1) {
                        this.z.p = 1;
                        return;
                    } else if (i3 == 2) {
                        this.z.p = 2;
                        return;
                    } else if (i3 != 3) {
                        return;
                    } else {
                        this.z.p = 3;
                        return;
                    }
                case 2352003:
                    this.z.e = (int) j;
                    return;
                case 2807729:
                    this.w = j;
                    return;
                default:
                    switch (i) {
                        case 21945:
                            int i4 = (int) j;
                            if (i4 == 1) {
                                this.z.y = 2;
                                return;
                            } else if (i4 != 2) {
                                return;
                            } else {
                                this.z.y = 1;
                                return;
                            }
                        case 21946:
                            int i5 = (int) j;
                            if (i5 != 1) {
                                if (i5 == 16) {
                                    this.z.x = 6;
                                    return;
                                } else if (i5 == 18) {
                                    this.z.x = 7;
                                    return;
                                } else if (i5 != 6 && i5 != 7) {
                                    return;
                                }
                            }
                            this.z.x = 3;
                            return;
                        case 21947:
                            gj gjVar = this.z;
                            gjVar.v = true;
                            int i6 = (int) j;
                            if (i6 == 1) {
                                gjVar.w = 1;
                                return;
                            } else if (i6 == 9) {
                                gjVar.w = 6;
                                return;
                            } else if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                gjVar.w = 2;
                                return;
                            } else {
                                return;
                            }
                        case 21948:
                            this.z.z = (int) j;
                            return;
                        case 21949:
                            this.z.A = (int) j;
                            return;
                        default:
                            return;
                    }
            }
        }
    }

    public final void a(int i, double d2) throws ca {
        if (i == 181) {
            this.z.N = (int) d2;
        } else if (i != 17545) {
            switch (i) {
                case 21969:
                    this.z.B = (float) d2;
                    return;
                case 21970:
                    this.z.C = (float) d2;
                    return;
                case 21971:
                    this.z.D = (float) d2;
                    return;
                case 21972:
                    this.z.E = (float) d2;
                    return;
                case 21973:
                    this.z.F = (float) d2;
                    return;
                case 21974:
                    this.z.G = (float) d2;
                    return;
                case 21975:
                    this.z.H = (float) d2;
                    return;
                case 21976:
                    this.z.I = (float) d2;
                    return;
                case 21977:
                    this.z.J = (float) d2;
                    return;
                case 21978:
                    this.z.K = (float) d2;
                    return;
                default:
                    switch (i) {
                        case 30323:
                            this.z.q = (float) d2;
                            return;
                        case 30324:
                            this.z.r = (float) d2;
                            return;
                        case 30325:
                            this.z.s = (float) d2;
                            return;
                        default:
                            return;
                    }
            }
        } else {
            this.x = (long) d2;
        }
    }

    public final void a(int i, String str) throws ca {
        if (i == 134) {
            this.z.b = str;
        } else if (i != 17026) {
            if (i == 21358) {
                this.z.a = str;
            } else if (i != 2274716) {
            } else {
                gj.a(this.z, str);
            }
        } else if ("webm".equals(str) || "matroska".equals(str)) {
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw new ca(sb.toString());
        }
    }

    public final void a(int i, int i2, fr frVar) throws IOException, InterruptedException {
        long j;
        int i3;
        int i4;
        int i5;
        int i6 = 1;
        int i7 = 0;
        if (i != 161 && i != 163) {
            if (i == 16981) {
                byte[] bArr = new byte[i2];
                this.z.g = bArr;
                frVar.b(bArr, 0, i2);
                return;
            } else if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                frVar.b(bArr2, 0, i2);
                this.z.h = new gd(1, bArr2, 0, 0);
                return;
            } else if (i == 21419) {
                Arrays.fill(this.f141o.a, (byte) 0);
                frVar.b(this.f141o.a, 4 - i2, i2);
                this.f141o.c(0);
                this.B = (int) this.f141o.j();
                return;
            } else if (i == 25506) {
                byte[] bArr3 = new byte[i2];
                this.z.i = bArr3;
                frVar.b(bArr3, 0, i2);
                return;
            } else if (i == 30322) {
                byte[] bArr4 = new byte[i2];
                this.z.t = bArr4;
                frVar.b(bArr4, 0, i2);
                return;
            } else {
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unexpected id: ");
                sb.append(i);
                throw new ca(sb.toString());
            }
        }
        if (this.K == 0) {
            this.Q = (int) this.h.a(frVar, false, true, 8);
            this.R = this.h.b();
            this.M = C.TIME_UNSET;
            this.K = 1;
            this.m.a();
        }
        gj gjVar = this.i.get(this.Q);
        if (gjVar == null) {
            frVar.b(i2 - this.R);
            this.K = 0;
            return;
        }
        if (this.K == 1) {
            a(frVar, 3);
            int i8 = (this.m.a[2] & 6) >> 1;
            byte b2 = 255;
            if (i8 == 0) {
                this.O = 1;
                int[] a2 = a(this.P, 1);
                this.P = a2;
                a2[0] = (i2 - this.R) - 3;
            } else if (i == 163) {
                int i9 = 4;
                a(frVar, 4);
                int i10 = (this.m.a[3] & 255) + 1;
                this.O = i10;
                int[] a3 = a(this.P, i10);
                this.P = a3;
                if (i8 == 2) {
                    int i11 = this.O;
                    Arrays.fill(a3, 0, i11, ((i2 - this.R) - 4) / i11);
                } else if (i8 != 1) {
                    if (i8 == 3) {
                        int i12 = 0;
                        int i13 = 0;
                        while (true) {
                            int i14 = this.O;
                            if (i12 < i14 - 1) {
                                this.P[i12] = i7;
                                int i15 = i9 + 1;
                                a(frVar, i15);
                                if (this.m.a[i9] == 0) {
                                    throw new ca("No valid varint length mask found");
                                }
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= 8) {
                                        j = 0;
                                        break;
                                    }
                                    int i17 = i6 << (7 - i16);
                                    if ((this.m.a[i9] & i17) != 0) {
                                        i15 += i16;
                                        a(frVar, i15);
                                        j = (~i17) & this.m.a[i9] & b2;
                                        int i18 = i9 + 1;
                                        while (i18 < i15) {
                                            j = (j << 8) | (this.m.a[i18] & b2);
                                            i18++;
                                            b2 = 255;
                                        }
                                        if (i12 > 0) {
                                            j -= (1 << ((i16 * 7) + 6)) - 1;
                                        }
                                    } else {
                                        i16++;
                                        i6 = 1;
                                        b2 = 255;
                                    }
                                }
                                i9 = i15;
                                if (j < -2147483648L || j > 2147483647L) {
                                    break;
                                }
                                int i19 = (int) j;
                                int[] iArr = this.P;
                                if (i12 != 0) {
                                    i19 += iArr[i12 - 1];
                                }
                                iArr[i12] = i19;
                                i13 += i19;
                                i12++;
                                i6 = 1;
                                i7 = 0;
                                b2 = 255;
                            } else {
                                i6 = 1;
                                this.P[i14 - 1] = ((i2 - this.R) - i9) - i13;
                                break;
                            }
                        }
                        throw new ca("EBML lacing sample size out of range.");
                    }
                    StringBuilder sb2 = new StringBuilder(36);
                    sb2.append("Unexpected lacing value: ");
                    sb2.append(i8);
                    throw new ca(sb2.toString());
                } else {
                    int i20 = 0;
                    int i21 = 0;
                    while (true) {
                        i3 = this.O;
                        if (i20 >= i3 - 1) {
                            break;
                        }
                        this.P[i20] = 0;
                        while (true) {
                            i4 = i9 + 1;
                            a(frVar, i4);
                            int i22 = this.m.a[i9] & 255;
                            int[] iArr2 = this.P;
                            i5 = iArr2[i20] + i22;
                            iArr2[i20] = i5;
                            if (i22 != 255) {
                                break;
                            }
                            i9 = i4;
                        }
                        i21 += i5;
                        i20++;
                        i9 = i4;
                    }
                    this.P[i3 - 1] = ((i2 - this.R) - i9) - i21;
                }
            } else {
                throw new ca("Lacing only supported in SimpleBlocks.");
            }
            byte[] bArr5 = this.m.a;
            this.L = this.G + a((bArr5[i6] & 255) | (bArr5[0] << 8));
            byte b3 = this.m.a[2];
            this.S = ((gjVar.d == 2 || (i == 163 && (b3 & 128) == 128)) ? 1 : 0) | ((b3 & 8) == 8 ? Integer.MIN_VALUE : 0);
            this.K = 2;
            this.N = 0;
        }
        if (i != 163) {
            a(frVar, gjVar, this.P[0]);
            return;
        }
        while (true) {
            int i23 = this.N;
            if (i23 < this.O) {
                a(frVar, gjVar, this.P[i23]);
                a(gjVar, this.L + ((this.N * gjVar.e) / 1000));
                this.N++;
            } else {
                this.K = 0;
                return;
            }
        }
    }

    private final void a(gj gjVar, long j) {
        gk gkVar = gjVar.Q;
        if (gkVar != null) {
            gkVar.a(gjVar, j);
        } else {
            if ("S_TEXT/UTF8".equals(gjVar.b)) {
                a(gjVar, "%02d:%02d:%02d,%03d", 19, 1000L, b);
            } else if ("S_TEXT/ASS".equals(gjVar.b)) {
                a(gjVar, "%01d:%02d:%02d:%02d", 21, 10000L, e);
            }
            gjVar.T.a(j, this.S, this.ab, 0, gjVar.h);
        }
        this.ac = true;
        d();
    }

    private final void a(fr frVar, int i) throws IOException, InterruptedException {
        if (this.m.c() >= i) {
            return;
        }
        ut utVar = this.m;
        byte[] bArr = utVar.a;
        if (bArr.length < i) {
            utVar.a(Arrays.copyOf(bArr, Math.max(bArr.length << 1, i)), this.m.c());
        }
        ut utVar2 = this.m;
        frVar.b(utVar2.a, utVar2.c(), i - this.m.c());
        this.m.b(i);
    }

    private final void a(fr frVar, gj gjVar, int i) throws IOException, InterruptedException {
        int i2;
        if ("S_TEXT/UTF8".equals(gjVar.b)) {
            a(frVar, a, i);
        } else if ("S_TEXT/ASS".equals(gjVar.b)) {
            a(frVar, d, i);
        } else {
            gc gcVar = gjVar.T;
            if (!this.U) {
                if (gjVar.f) {
                    this.S &= -1073741825;
                    if (!this.V) {
                        frVar.b(this.m.a, 0, 1);
                        this.T++;
                        byte b2 = this.m.a[0];
                        if ((b2 & 128) != 128) {
                            this.Y = b2;
                            this.V = true;
                        } else {
                            throw new ca("Extension bit is set in signal byte");
                        }
                    }
                    byte b3 = this.Y;
                    if ((b3 & 1) == 1) {
                        boolean z = (b3 & 2) == 2;
                        this.S |= 1073741824;
                        if (!this.W) {
                            frVar.b(this.r.a, 0, 8);
                            this.T += 8;
                            this.W = true;
                            ut utVar = this.m;
                            utVar.a[0] = (byte) ((z ? 128 : 0) | 8);
                            utVar.c(0);
                            gcVar.a(this.m, 1);
                            this.ab++;
                            this.r.c(0);
                            gcVar.a(this.r, 8);
                            this.ab += 8;
                        }
                        if (z) {
                            if (!this.X) {
                                frVar.b(this.m.a, 0, 1);
                                this.T++;
                                this.m.c(0);
                                this.Z = this.m.e();
                                this.X = true;
                            }
                            int i3 = this.Z << 2;
                            this.m.a(i3);
                            frVar.b(this.m.a, 0, i3);
                            this.T += i3;
                            short s = (short) ((this.Z / 2) + 1);
                            int i4 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.t;
                            if (byteBuffer == null || byteBuffer.capacity() < i4) {
                                this.t = ByteBuffer.allocate(i4);
                            }
                            this.t.position(0);
                            this.t.putShort(s);
                            int i5 = 0;
                            int i6 = 0;
                            while (true) {
                                i2 = this.Z;
                                if (i5 >= i2) {
                                    break;
                                }
                                int p = this.m.p();
                                if (i5 % 2 == 0) {
                                    this.t.putShort((short) (p - i6));
                                } else {
                                    this.t.putInt(p - i6);
                                }
                                i5++;
                                i6 = p;
                            }
                            int i7 = (i - this.T) - i6;
                            if (i2 % 2 == 1) {
                                this.t.putInt(i7);
                            } else {
                                this.t.putShort((short) i7);
                                this.t.putInt(0);
                            }
                            this.s.a(this.t.array(), i4);
                            gcVar.a(this.s, i4);
                            this.ab += i4;
                        }
                    }
                } else {
                    byte[] bArr = gjVar.g;
                    if (bArr != null) {
                        this.p.a(bArr, bArr.length);
                    }
                }
                this.U = true;
            }
            int c2 = i + this.p.c();
            if (!"V_MPEG4/ISO/AVC".equals(gjVar.b) && !"V_MPEGH/ISO/HEVC".equals(gjVar.b)) {
                if (gjVar.Q != null) {
                    qi.c(this.p.c() == 0);
                    gjVar.Q.a(frVar, this.S, c2);
                }
                while (true) {
                    int i8 = this.T;
                    if (i8 >= c2) {
                        break;
                    }
                    a(frVar, gcVar, c2 - i8);
                }
            } else {
                byte[] bArr2 = this.l.a;
                bArr2[0] = 0;
                bArr2[1] = 0;
                bArr2[2] = 0;
                int i9 = gjVar.U;
                int i10 = 4 - i9;
                while (this.T < c2) {
                    int i11 = this.aa;
                    if (i11 == 0) {
                        int min = Math.min(i9, this.p.b());
                        frVar.b(bArr2, i10 + min, i9 - min);
                        if (min > 0) {
                            this.p.a(bArr2, i10, min);
                        }
                        this.T += i9;
                        this.l.c(0);
                        this.aa = this.l.p();
                        this.k.c(0);
                        gcVar.a(this.k, 4);
                        this.ab += 4;
                    } else {
                        this.aa = i11 - a(frVar, gcVar, i11);
                    }
                }
            }
            if ("A_VORBIS".equals(gjVar.b)) {
                this.n.c(0);
                gcVar.a(this.n, 4);
                this.ab += 4;
            }
        }
    }

    private final void a(fr frVar, byte[] bArr, int i) throws IOException, InterruptedException {
        int length = bArr.length + i;
        ut utVar = this.q;
        byte[] bArr2 = utVar.a;
        if (bArr2.length < length) {
            utVar.a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        frVar.b(this.q.a, bArr.length, i);
        this.q.a(length);
    }

    private final void a(gj gjVar, String str, int i, long j, byte[] bArr) {
        byte[] c2;
        byte[] bArr2;
        byte[] bArr3 = this.q.a;
        long j2 = this.M;
        if (j2 == C.TIME_UNSET) {
            c2 = bArr;
            bArr2 = c2;
        } else {
            int i2 = (int) (j2 / 3600000000L);
            long j3 = j2 - ((i2 * 3600) * 1000000);
            int i3 = (int) (j3 / 60000000);
            long j4 = j3 - ((i3 * 60) * 1000000);
            int i4 = (int) (j4 / 1000000);
            c2 = vf.c(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (i4 * 1000000)) / j))));
            bArr2 = bArr;
        }
        System.arraycopy(c2, 0, bArr3, i, bArr2.length);
        gc gcVar = gjVar.T;
        ut utVar = this.q;
        gcVar.a(utVar, utVar.c());
        this.ab += this.q.c();
    }

    private final int a(fr frVar, gc gcVar, int i) throws IOException, InterruptedException {
        int a2;
        int b2 = this.p.b();
        if (b2 > 0) {
            a2 = Math.min(i, b2);
            gcVar.a(this.p, a2);
        } else {
            a2 = gcVar.a(frVar, i, false);
        }
        this.T += a2;
        this.ab += a2;
        return a2;
    }

    private final long a(long j) throws ca {
        long j2 = this.w;
        if (j2 != C.TIME_UNSET) {
            return vf.c(j, j2, 1000L);
        }
        throw new ca("Can't scale timecode prior to timecodeScale being set.");
    }

    private static int[] a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length << 1, i)];
    }
}
