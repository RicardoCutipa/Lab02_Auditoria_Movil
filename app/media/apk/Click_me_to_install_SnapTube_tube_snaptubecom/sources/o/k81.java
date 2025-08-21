package o;
/* loaded from: classes4.dex */
public abstract class k81 {
    public static char[] a = "0123456789ABCDEF".toCharArray();
    public static char[] b = "0123456789abcdef".toCharArray();

    public static int a(String str, int i, int i2, int i3) {
        int i4 = 0;
        while (i < i2) {
            char charAt = str.charAt(i);
            int i5 = 0;
            while (true) {
                char[] cArr = a;
                if (i5 < cArr.length) {
                    if (charAt != cArr[i5] && charAt != b[i5]) {
                        i5++;
                    }
                } else {
                    i5 = -1;
                    break;
                }
            }
            i4 = (i4 * i3) + i5;
            i++;
        }
        return i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.k81.b(java.lang.String):java.lang.String");
    }
}
