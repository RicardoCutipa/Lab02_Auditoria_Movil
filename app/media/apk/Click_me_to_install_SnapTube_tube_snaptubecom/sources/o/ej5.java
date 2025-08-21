package o;

import java.security.MessageDigest;
/* loaded from: classes.dex */
public final class ej5 {
    public static final b e = new a();
    public final Object a;
    public final b b;
    public final String c;
    public volatile byte[] d;

    /* loaded from: classes.dex */
    public interface b {
        void a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    public ej5(String str, Object obj, b bVar) {
        this.c = w16.b(str);
        this.a = obj;
        this.b = (b) w16.d(bVar);
    }

    public static ej5 a(String str, Object obj, b bVar) {
        return new ej5(str, obj, bVar);
    }

    public static b b() {
        return e;
    }

    public static ej5 e(String str) {
        return new ej5(str, null, b());
    }

    public static ej5 f(String str, Object obj) {
        return new ej5(str, obj, b());
    }

    public Object c() {
        return this.a;
    }

    public final byte[] d() {
        if (this.d == null) {
            this.d = this.c.getBytes(yx3.a);
        }
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ej5) {
            return this.c.equals(((ej5) obj).c);
        }
        return false;
    }

    public void g(Object obj, MessageDigest messageDigest) {
        this.b.a(d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.c + "'}";
    }

    /* loaded from: classes.dex */
    public class a implements b {
        @Override // o.ej5.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
