package o;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
/* loaded from: classes.dex */
public class ey2 implements yx3 {
    public final a23 b;
    public final URL c;
    public final String d;
    public String e;
    public URL f;
    public volatile byte[] g;
    public int h;

    public ey2(URL url) {
        this(url, a23.b);
    }

    public String a() {
        String str = this.d;
        if (str == null) {
            return ((URL) w16.d(this.c)).toString();
        }
        return str;
    }

    public final byte[] b() {
        if (this.g == null) {
            this.g = a().getBytes(yx3.a);
        }
        return this.g;
    }

    public Map c() {
        return this.b.a();
    }

    public final String d() {
        if (TextUtils.isEmpty(this.e)) {
            String str = this.d;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) w16.d(this.c)).toString();
            }
            this.e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    public final URL e() {
        if (this.f == null) {
            this.f = new URL(d());
        }
        return this.f;
    }

    @Override // o.yx3
    public boolean equals(Object obj) {
        if (!(obj instanceof ey2)) {
            return false;
        }
        ey2 ey2Var = (ey2) obj;
        if (!a().equals(ey2Var.a()) || !this.b.equals(ey2Var.b)) {
            return false;
        }
        return true;
    }

    public String f() {
        return d();
    }

    public URL g() {
        return e();
    }

    @Override // o.yx3
    public int hashCode() {
        if (this.h == 0) {
            int hashCode = a().hashCode();
            this.h = hashCode;
            this.h = (hashCode * 31) + this.b.hashCode();
        }
        return this.h;
    }

    public String toString() {
        return a();
    }

    @Override // o.yx3
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(b());
    }

    public ey2(String str) {
        this(str, a23.b);
    }

    public ey2(URL url, a23 a23Var) {
        this.c = (URL) w16.d(url);
        this.d = null;
        this.b = (a23) w16.d(a23Var);
    }

    public ey2(String str, a23 a23Var) {
        this.c = null;
        this.d = w16.b(str);
        this.b = (a23) w16.d(a23Var);
    }
}
