package o;

import okio.ByteString;
/* loaded from: classes5.dex */
public final class k63 {
    public static final k63 a = new k63();
    public static final ByteString b = ByteString.Companion.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    public static final String[] c = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] d = new String[64];
    public static final String[] e;

    static {
        String[] strArr = new String[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            String binaryString = Integer.toBinaryString(i2);
            cr3.e(binaryString, "toBinaryString(it)");
            strArr[i2] = wq7.F(si8.t("%8s", binaryString), ' ', '0', false, 4, null);
        }
        e = strArr;
        String[] strArr2 = d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i3 = iArr[0];
        strArr2[i3 | 8] = cr3.o(strArr2[i3], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i4 = 0;
        while (i4 < 3) {
            int i5 = iArr2[i4];
            i4++;
            int i6 = iArr[0];
            String[] strArr3 = d;
            int i7 = i6 | i5;
            StringBuilder sb = new StringBuilder();
            sb.append((Object) strArr3[i6]);
            sb.append('|');
            sb.append((Object) strArr3[i5]);
            strArr3[i7] = sb.toString();
            strArr3[i7 | 8] = ((Object) strArr3[i6]) + '|' + ((Object) strArr3[i5]) + "|PADDED";
        }
        int length = d.length;
        while (i < length) {
            int i8 = i + 1;
            String[] strArr4 = d;
            if (strArr4[i] == null) {
                strArr4[i] = e[i];
            }
            i = i8;
        }
    }

    public final String a(int i, int i2) {
        String str;
        if (i2 == 0) {
            return "";
        }
        if (i != 2 && i != 3) {
            if (i != 4 && i != 6) {
                if (i != 7 && i != 8) {
                    String[] strArr = d;
                    if (i2 < strArr.length) {
                        str = strArr[i2];
                        cr3.c(str);
                    } else {
                        str = e[i2];
                    }
                    String str2 = str;
                    if (i == 5 && (i2 & 4) != 0) {
                        return wq7.G(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
                    }
                    if (i == 0 && (i2 & 32) != 0) {
                        return wq7.G(str2, "PRIORITY", "COMPRESSED", false, 4, null);
                    }
                    return str2;
                }
            } else if (i2 == 1) {
                return "ACK";
            } else {
                return e[i2];
            }
        }
        return e[i2];
    }

    public final String b(int i) {
        String[] strArr = c;
        if (i < strArr.length) {
            return strArr[i];
        }
        return si8.t("0x%02x", Integer.valueOf(i));
    }

    public final String c(boolean z, int i, int i2, int i3, int i4) {
        String str;
        String b2 = b(i3);
        String a2 = a(i3, i4);
        if (z) {
            str = "<<";
        } else {
            str = ">>";
        }
        return si8.t("%s 0x%08x %5d %-13s %s", str, Integer.valueOf(i), Integer.valueOf(i2), b2, a2);
    }
}
