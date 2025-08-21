package com.google.ads.interactivemedia.v3.internal;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public final class da {
    private static final int[] a = {1, 2, 3, 6};
    private static final int[] b = {48000, 44100, 32000};
    private static final int[] c = {24000, 22050, 16000};
    private static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] f = {69, 87, 104, 121, Token.USE_STACK, 174, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static int a() {
        return 1536;
    }

    public static bs b(ut utVar, String str, String str2, fa faVar) {
        String str3;
        utVar.d(2);
        int i = b[(utVar.e() & PsExtractor.AUDIO_STREAM) >> 6];
        int e2 = utVar.e();
        int i2 = d[(e2 & 14) >> 1];
        if ((e2 & 1) != 0) {
            i2++;
        }
        if (((utVar.e() & 30) >> 1) > 0 && (2 & utVar.e()) != 0) {
            i2 += 2;
        }
        int i3 = i2;
        if (utVar.b() > 0 && (utVar.e() & 1) != 0) {
            str3 = MimeTypes.AUDIO_E_AC3_JOC;
        } else {
            str3 = MimeTypes.AUDIO_E_AC3;
        }
        return bs.a(str, str3, null, -1, -1, i3, i, null, faVar, 0, str2);
    }

    public static bs a(ut utVar, String str, String str2, fa faVar) {
        int i = b[(utVar.e() & PsExtractor.AUDIO_STREAM) >> 6];
        int e2 = utVar.e();
        int i2 = d[(e2 & 56) >> 3];
        if ((e2 & 4) != 0) {
            i2++;
        }
        return bs.a(str, MimeTypes.AUDIO_AC3, null, -1, -1, i2, i, null, faVar, 0, str2);
    }

    public static db a(us usVar) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int c2;
        int i6;
        int i7;
        int i8;
        String str2;
        int b2 = usVar.b();
        usVar.b(40);
        boolean z = usVar.c(5) == 16;
        usVar.a(b2);
        int i9 = -1;
        if (z) {
            usVar.b(16);
            int c3 = usVar.c(2);
            if (c3 == 0) {
                i9 = 0;
            } else if (c3 == 1) {
                i9 = 1;
            } else if (c3 == 2) {
                i9 = 2;
            }
            usVar.b(3);
            int c4 = (usVar.c(11) + 1) << 1;
            int c5 = usVar.c(2);
            if (c5 == 3) {
                i7 = c[usVar.c(2)];
                c2 = 3;
                i6 = 6;
            } else {
                c2 = usVar.c(2);
                i6 = a[c2];
                i7 = b[c5];
            }
            int i10 = i6 * 256;
            int c6 = usVar.c(3);
            boolean d2 = usVar.d();
            int i11 = d[c6] + (d2 ? 1 : 0);
            usVar.b(10);
            if (usVar.d()) {
                usVar.b(8);
            }
            if (c6 == 0) {
                usVar.b(5);
                if (usVar.d()) {
                    usVar.b(8);
                }
            }
            if (i9 == 1 && usVar.d()) {
                usVar.b(16);
            }
            if (usVar.d()) {
                if (c6 > 2) {
                    usVar.b(2);
                }
                if ((c6 & 1) != 0 && c6 > 2) {
                    usVar.b(6);
                }
                if ((c6 & 4) != 0) {
                    usVar.b(6);
                }
                if (d2 && usVar.d()) {
                    usVar.b(5);
                }
                if (i9 == 0) {
                    if (usVar.d()) {
                        usVar.b(6);
                    }
                    if (c6 == 0 && usVar.d()) {
                        usVar.b(6);
                    }
                    if (usVar.d()) {
                        usVar.b(6);
                    }
                    int c7 = usVar.c(2);
                    if (c7 == 1) {
                        usVar.b(5);
                    } else if (c7 == 2) {
                        usVar.b(12);
                    } else if (c7 == 3) {
                        int c8 = usVar.c(5);
                        if (usVar.d()) {
                            usVar.b(5);
                            if (usVar.d()) {
                                usVar.b(4);
                            }
                            if (usVar.d()) {
                                usVar.b(4);
                            }
                            if (usVar.d()) {
                                usVar.b(4);
                            }
                            if (usVar.d()) {
                                usVar.b(4);
                            }
                            if (usVar.d()) {
                                usVar.b(4);
                            }
                            if (usVar.d()) {
                                usVar.b(4);
                            }
                            if (usVar.d()) {
                                usVar.b(4);
                            }
                            if (usVar.d()) {
                                if (usVar.d()) {
                                    usVar.b(4);
                                }
                                if (usVar.d()) {
                                    usVar.b(4);
                                }
                            }
                        }
                        if (usVar.d()) {
                            usVar.b(5);
                            if (usVar.d()) {
                                usVar.b(7);
                                if (usVar.d()) {
                                    usVar.b(8);
                                }
                            }
                        }
                        usVar.b((c8 + 2) * 8);
                        usVar.e();
                    }
                    if (c6 < 2) {
                        if (usVar.d()) {
                            usVar.b(14);
                        }
                        if (c6 == 0 && usVar.d()) {
                            usVar.b(14);
                        }
                    }
                    if (usVar.d()) {
                        if (c2 == 0) {
                            usVar.b(5);
                        } else {
                            for (int i12 = 0; i12 < i6; i12++) {
                                if (usVar.d()) {
                                    usVar.b(5);
                                }
                            }
                        }
                    }
                }
            }
            if (usVar.d()) {
                usVar.b(5);
                if (c6 == 2) {
                    usVar.b(4);
                }
                if (c6 >= 6) {
                    usVar.b(2);
                }
                if (usVar.d()) {
                    usVar.b(8);
                }
                if (c6 == 0 && usVar.d()) {
                    usVar.b(8);
                }
                i8 = 3;
                if (c5 < 3) {
                    usVar.c();
                }
            } else {
                i8 = 3;
            }
            if (i9 == 0 && c2 != i8) {
                usVar.c();
            }
            if (i9 == 2 && (c2 == i8 || usVar.d())) {
                usVar.b(6);
            }
            if (usVar.d() && usVar.c(6) == 1 && usVar.c(8) == 1) {
                str2 = MimeTypes.AUDIO_E_AC3_JOC;
            } else {
                str2 = MimeTypes.AUDIO_E_AC3;
            }
            str = str2;
            i4 = i9;
            i = c4;
            i2 = i7;
            i5 = i10;
            i3 = i11;
        } else {
            usVar.b(32);
            int c9 = usVar.c(2);
            int a2 = a(c9, usVar.c(6));
            usVar.b(8);
            int c10 = usVar.c(3);
            if ((c10 & 1) != 0 && c10 != 1) {
                usVar.b(2);
            }
            if ((c10 & 4) != 0) {
                usVar.b(2);
            }
            if (c10 == 2) {
                usVar.b(2);
            }
            int i13 = b[c9];
            boolean d3 = usVar.d();
            str = MimeTypes.AUDIO_AC3;
            i = a2;
            i2 = i13;
            i3 = d[c10] + (d3 ? 1 : 0);
            i4 = -1;
            i5 = 1536;
        }
        return new db(str, i4, i3, i2, i, i5, (byte) 0);
    }

    public static int b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i = position; i <= limit; i++) {
            if ((byteBuffer.getInt(i + 4) & (-16777217)) == -1167101192) {
                return i - position;
            }
        }
        return -1;
    }

    public static int b(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                return 40 << ((bArr[(b2 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    public static int a(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 255) >> 3) == 16) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) << 1;
        }
        byte b2 = bArr[4];
        return a((b2 & 192) >> 6, b2 & 63);
    }

    public static int a(ByteBuffer byteBuffer) {
        return (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? a[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4] : 6) * 256;
    }

    public static int a(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    private static int a(int i, int i2) {
        int i3 = i2 / 2;
        if (i >= 0) {
            int[] iArr = b;
            if (i >= iArr.length || i2 < 0) {
                return -1;
            }
            int[] iArr2 = f;
            if (i3 >= iArr2.length) {
                return -1;
            }
            int i4 = iArr[i];
            if (i4 == 44100) {
                return (iArr2[i3] + (i2 % 2)) * 2;
            }
            int i5 = e[i3];
            return i4 == 32000 ? i5 * 6 : i5 * 4;
        }
        return -1;
    }
}
