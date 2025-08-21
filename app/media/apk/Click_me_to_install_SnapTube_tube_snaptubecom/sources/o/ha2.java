package o;

import com.snaptube.video.videoextractor.model.OfficialStatus;
/* loaded from: classes4.dex */
public class ha2 {
    public String a;
    public oi6 b;
    public OfficialStatus c;
    public String d;

    public boolean a(Object obj) {
        return obj instanceof ha2;
    }

    public oi6 b() {
        return this.b;
    }

    public OfficialStatus c() {
        return this.c;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ha2)) {
            return false;
        }
        ha2 ha2Var = (ha2) obj;
        if (!ha2Var.a(this)) {
            return false;
        }
        String d = d();
        String d2 = ha2Var.d();
        if (d != null ? !d.equals(d2) : d2 != null) {
            return false;
        }
        oi6 b = b();
        oi6 b2 = ha2Var.b();
        if (b != null ? !b.equals(b2) : b2 != null) {
            return false;
        }
        OfficialStatus c = c();
        OfficialStatus c2 = ha2Var.c();
        if (c != null ? !c.equals(c2) : c2 != null) {
            return false;
        }
        String e = e();
        String e2 = ha2Var.e();
        if (e != null ? e.equals(e2) : e2 == null) {
            return true;
        }
        return false;
    }

    public void f(oi6 oi6Var) {
        this.b = oi6Var;
    }

    public void g(OfficialStatus officialStatus) {
        this.c = officialStatus;
    }

    public void h(String str) {
        this.a = str;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String d = d();
        int i = 0;
        if (d == null) {
            hashCode = 0;
        } else {
            hashCode = d.hashCode();
        }
        oi6 b = b();
        int i2 = (hashCode + 31) * 31;
        if (b == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = b.hashCode();
        }
        int i3 = i2 + hashCode2;
        OfficialStatus c = c();
        int i4 = i3 * 31;
        if (c == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = c.hashCode();
        }
        int i5 = i4 + hashCode3;
        String e = e();
        int i6 = i5 * 31;
        if (e != null) {
            i = e.hashCode();
        }
        return i6 + i;
    }

    public void i(String str) {
        this.d = str;
    }

    public String toString() {
        return "ExtractContext(proxyGroup=" + d() + ", interceptor=" + b() + ", officialStatus=" + c() + ", webRedirectUrl=" + e() + ")";
    }
}
