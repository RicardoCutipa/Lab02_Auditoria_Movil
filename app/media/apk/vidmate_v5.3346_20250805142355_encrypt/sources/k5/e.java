package k5;

import g5.b0;
/* compiled from: HttpHeaders.java */
/* loaded from: classes.dex */
public final class e {
    static {
        q5.g.i("\"\\");
        q5.g.i("\t ,=");
    }

    public static long a(b0 b0Var) {
        String c6 = b0Var.f1549f.c("Content-Length");
        if (c6 != null) {
            try {
                return Long.parseLong(c6);
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }
        return -1L;
    }

    public static boolean b(b0 b0Var) {
        if (b0Var.f1545a.f1759b.equals("HEAD")) {
            return false;
        }
        int i6 = b0Var.f1547c;
        if (((i6 >= 100 && i6 < 200) || i6 == 204 || i6 == 304) && a(b0Var) == -1 && !"chunked".equalsIgnoreCase(b0Var.m("Transfer-Encoding"))) {
            return false;
        }
        return true;
    }

    public static int c(int i6, String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x01ea, code lost:
        if (r9 == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x021d, code lost:
        if (r11 != false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x022c, code lost:
        if (r11 == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x022e, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x033e, code lost:
        if (r0 != null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010d, code lost:
        if (r19 <= 0) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0394 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(g5.j r33, g5.q r34, g5.p r35) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k5.e.d(g5.j, g5.q, g5.p):void");
    }

    public static int e(int i6, String str, String str2) {
        while (i6 < str.length() && str2.indexOf(str.charAt(i6)) == -1) {
            i6++;
        }
        return i6;
    }
}
