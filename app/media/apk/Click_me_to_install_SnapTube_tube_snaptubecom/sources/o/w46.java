package o;

import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class w46 {
    public String a;
    public Map b;
    public VideoInfo c;
    public Exception d;
    public boolean e;
    public in8 f;

    public w46() {
        this.b = new HashMap();
    }

    public boolean a(Object obj) {
        return obj instanceof w46;
    }

    public Exception b() {
        return this.d;
    }

    public in8 c() {
        return this.f;
    }

    public Map d() {
        return this.b;
    }

    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w46)) {
            return false;
        }
        w46 w46Var = (w46) obj;
        if (!w46Var.a(this)) {
            return false;
        }
        String e = e();
        String e2 = w46Var.e();
        if (e != null ? !e.equals(e2) : e2 != null) {
            return false;
        }
        Map d = d();
        Map d2 = w46Var.d();
        if (d != null ? !d.equals(d2) : d2 != null) {
            return false;
        }
        VideoInfo f = f();
        VideoInfo f2 = w46Var.f();
        if (f != null ? !f.equals(f2) : f2 != null) {
            return false;
        }
        Exception b = b();
        Exception b2 = w46Var.b();
        if (b != null ? !b.equals(b2) : b2 != null) {
            return false;
        }
        if (g() != w46Var.g()) {
            return false;
        }
        in8 c = c();
        in8 c2 = w46Var.c();
        if (c != null ? c.equals(c2) : c2 == null) {
            return true;
        }
        return false;
    }

    public VideoInfo f() {
        return this.c;
    }

    public boolean g() {
        return this.e;
    }

    public void h(in8 in8Var) {
        this.f = in8Var;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i;
        String e = e();
        int i2 = 0;
        if (e == null) {
            hashCode = 0;
        } else {
            hashCode = e.hashCode();
        }
        Map d = d();
        int i3 = (hashCode + 31) * 31;
        if (d == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = d.hashCode();
        }
        int i4 = i3 + hashCode2;
        VideoInfo f = f();
        int i5 = i4 * 31;
        if (f == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = f.hashCode();
        }
        int i6 = i5 + hashCode3;
        Exception b = b();
        int i7 = i6 * 31;
        if (b == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = b.hashCode();
        }
        int i8 = (i7 + hashCode4) * 31;
        if (g()) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i9 = i8 + i;
        in8 c = c();
        int i10 = i9 * 31;
        if (c != null) {
            i2 = c.hashCode();
        }
        return i10 + i2;
    }

    public void i(boolean z) {
        this.e = z;
    }

    public void j(VideoInfo videoInfo) {
        this.c = videoInfo;
    }

    public String toString() {
        return "ProcessorContext(url=" + e() + ", extras=" + d() + ", videoInfo=" + f() + ", exception=" + b() + ", handled=" + g() + ", extractor=" + c() + ")";
    }

    public w46(String str, Map map, VideoInfo videoInfo) {
        this.a = str;
        this.b = map;
        this.c = videoInfo;
    }
}
