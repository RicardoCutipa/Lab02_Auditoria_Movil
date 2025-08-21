package o;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import o.hd2;
/* loaded from: classes.dex */
public class wq6 {
    public final ie4 a = new ie4(1000);
    public final g06 b = hd2.d(10, new a());

    /* loaded from: classes.dex */
    public class a implements hd2.d {
        public a() {
        }

        @Override // o.hd2.d
        /* renamed from: a */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements hd2.f {
        public final MessageDigest a;
        public final ln7 b = ln7.a();

        public b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // o.hd2.f
        public ln7 d() {
            return this.b;
        }
    }

    public final String a(yx3 yx3Var) {
        b bVar = (b) w16.d(this.b.a());
        try {
            yx3Var.updateDiskCacheKey(bVar.a);
            return oi8.x(bVar.a.digest());
        } finally {
            this.b.b(bVar);
        }
    }

    public String b(yx3 yx3Var) {
        String str;
        synchronized (this.a) {
            str = (String) this.a.g(yx3Var);
        }
        if (str == null) {
            str = a(yx3Var);
        }
        synchronized (this.a) {
            this.a.k(yx3Var, str);
        }
        return str;
    }
}
