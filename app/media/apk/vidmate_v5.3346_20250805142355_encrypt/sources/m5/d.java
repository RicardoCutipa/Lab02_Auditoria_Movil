package m5;

import java.io.IOException;
/* compiled from: Http2.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final q5.g f2542a = q5.g.i("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f2543b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f2544c = new String[64];

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f2545d = new String[256];

    static {
        int i6 = 0;
        int i7 = 0;
        while (true) {
            String[] strArr = f2545d;
            if (i7 >= strArr.length) {
                break;
            }
            strArr[i7] = h5.c.k("%8s", Integer.toBinaryString(i7)).replace(' ', '0');
            i7++;
        }
        String[] strArr2 = f2544c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i8 = 0; i8 < 1; i8++) {
            int i9 = iArr[i8];
            String[] strArr3 = f2544c;
            strArr3[i9 | 8] = k3.e.f(new StringBuilder(), strArr3[i9], "|PADDED");
        }
        String[] strArr4 = f2544c;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr2[i10];
            for (int i12 = 0; i12 < 1; i12++) {
                int i13 = iArr[i12];
                String[] strArr5 = f2544c;
                int i14 = i13 | i11;
                strArr5[i14] = strArr5[i13] + '|' + strArr5[i11];
                StringBuilder sb = new StringBuilder();
                sb.append(strArr5[i13]);
                sb.append('|');
                strArr5[i14 | 8] = k3.e.f(sb, strArr5[i11], "|PADDED");
            }
        }
        while (true) {
            String[] strArr6 = f2544c;
            if (i6 < strArr6.length) {
                if (strArr6[i6] == null) {
                    strArr6[i6] = f2545d[i6];
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public static String a(boolean z5, int i6, int i7, byte b6, byte b7) {
        String k6;
        String str;
        String str2;
        String str3;
        String[] strArr = f2543b;
        if (b6 < strArr.length) {
            k6 = strArr[b6];
        } else {
            k6 = h5.c.k("0x%02x", Byte.valueOf(b6));
        }
        if (b7 == 0) {
            str = "";
        } else {
            if (b6 != 2 && b6 != 3) {
                if (b6 != 4 && b6 != 6) {
                    if (b6 != 7 && b6 != 8) {
                        String[] strArr2 = f2544c;
                        if (b7 < strArr2.length) {
                            str2 = strArr2[b7];
                        } else {
                            str2 = f2545d[b7];
                        }
                        if (b6 == 5 && (b7 & 4) != 0) {
                            str = str2.replace("HEADERS", "PUSH_PROMISE");
                        } else if (b6 == 0 && (b7 & 32) != 0) {
                            str = str2.replace("PRIORITY", "COMPRESSED");
                        } else {
                            str = str2;
                        }
                    }
                } else if (b7 == 1) {
                    str = "ACK";
                } else {
                    str = f2545d[b7];
                }
            }
            str = f2545d[b7];
        }
        Object[] objArr = new Object[5];
        if (z5) {
            str3 = "<<";
        } else {
            str3 = ">>";
        }
        objArr[0] = str3;
        objArr[1] = Integer.valueOf(i6);
        objArr[2] = Integer.valueOf(i7);
        objArr[3] = k6;
        objArr[4] = str;
        return h5.c.k("%s 0x%08x %5d %-13s %s", objArr);
    }

    public static void b(String str, Object... objArr) {
        throw new IOException(h5.c.k(str, objArr));
    }
}
