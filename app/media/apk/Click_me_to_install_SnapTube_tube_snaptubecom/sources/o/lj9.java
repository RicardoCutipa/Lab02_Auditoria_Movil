package o;
/* loaded from: classes4.dex */
public final class lj9 {
    public static byte[] a(byte[] bArr) {
        byte[] digest;
        synchronized (mj9.class) {
            digest = mj9.a.digest(bArr);
        }
        return digest;
    }
}
