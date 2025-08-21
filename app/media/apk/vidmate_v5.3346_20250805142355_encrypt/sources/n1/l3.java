package n1;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class l3 {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f2928a = Charset.forName("UTF-8");

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f2929b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f2929b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length >= 0) {
                if (0 + length <= Integer.MAX_VALUE) {
                    return;
                }
                throw p3.a();
            }
            throw p3.b();
        } catch (p3 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j6) {
        return (int) (j6 ^ (j6 >>> 32));
    }

    public static i3 b(Object obj, Object obj2) {
        i3.a e = ((n4) obj).e();
        n4 n4Var = (n4) obj2;
        e.getClass();
        if (e.f2873a.getClass().isInstance(n4Var)) {
            e.i((i3) ((f2) n4Var));
            return e.l();
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
