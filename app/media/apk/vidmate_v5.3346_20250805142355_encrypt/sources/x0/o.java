package x0;

import a1.a0;
import a1.z;
import android.os.RemoteException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public abstract class o extends z {

    /* renamed from: b  reason: collision with root package name */
    public int f4660b;

    public o(byte[] bArr) {
        boolean z5;
        if (bArr.length == 25) {
            z5 = true;
        } else {
            z5 = false;
        }
        a1.n.b(z5);
        this.f4660b = Arrays.hashCode(bArr);
    }

    public static byte[] G(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public abstract byte[] F();

    @Override // a1.a0
    public final h1.a b() {
        return new h1.b(F());
    }

    @Override // a1.a0
    public final int c() {
        return this.f4660b;
    }

    public final boolean equals(Object obj) {
        h1.a b6;
        if (obj != null && (obj instanceof a0)) {
            try {
                a0 a0Var = (a0) obj;
                if (a0Var.c() != this.f4660b || (b6 = a0Var.b()) == null) {
                    return false;
                }
                return Arrays.equals(F(), (byte[]) h1.b.G(b6));
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4660b;
    }
}
