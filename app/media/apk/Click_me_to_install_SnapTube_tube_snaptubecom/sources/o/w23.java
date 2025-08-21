package o;
/* loaded from: classes4.dex */
public class w23 {
    public static final char[] a = "0123456789abcdef".toCharArray();
    public static final char[] b = "0123456789ABCDEF".toCharArray();

    public static char[] a(byte[] bArr, boolean z) {
        char[] cArr;
        if (z) {
            cArr = a;
        } else {
            cArr = b;
        }
        return b(bArr, cArr);
    }

    public static char[] b(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length * 2];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b2 & 240) >>> 4];
            i += 2;
            cArr2[i2] = cArr[b2 & 15];
        }
        return cArr2;
    }

    public static String c(byte[] bArr, boolean z) {
        return new String(a(bArr, z));
    }
}
