package o;
/* loaded from: classes5.dex */
public abstract class ne9 {
    public static final byte[] a(String str) {
        cr3.f(str, "<this>");
        byte[] bytes = str.getBytes(gl0.b);
        cr3.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final String b(byte[] bArr) {
        cr3.f(bArr, "<this>");
        return new String(bArr, gl0.b);
    }
}
