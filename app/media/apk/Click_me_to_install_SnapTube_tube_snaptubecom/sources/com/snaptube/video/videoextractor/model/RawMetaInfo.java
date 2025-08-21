package com.snaptube.video.videoextractor.model;
/* loaded from: classes4.dex */
public class RawMetaInfo {
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;
    public long f;

    public boolean a(Object obj) {
        return obj instanceof RawMetaInfo;
    }

    public int b() {
        return this.c;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.d;
    }

    public long e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RawMetaInfo)) {
            return false;
        }
        RawMetaInfo rawMetaInfo = (RawMetaInfo) obj;
        if (!rawMetaInfo.a(this)) {
            return false;
        }
        String g = g();
        String g2 = rawMetaInfo.g();
        if (g != null ? !g.equals(g2) : g2 != null) {
            return false;
        }
        String f = f();
        String f2 = rawMetaInfo.f();
        if (f != null ? !f.equals(f2) : f2 != null) {
            return false;
        }
        if (b() != rawMetaInfo.b()) {
            return false;
        }
        String d = d();
        String d2 = rawMetaInfo.d();
        if (d != null ? !d.equals(d2) : d2 != null) {
            return false;
        }
        String c = c();
        String c2 = rawMetaInfo.c();
        if (c != null ? !c.equals(c2) : c2 != null) {
            return false;
        }
        if (e() == rawMetaInfo.e()) {
            return true;
        }
        return false;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String g = g();
        int i = 0;
        if (g == null) {
            hashCode = 0;
        } else {
            hashCode = g.hashCode();
        }
        String f = f();
        int i2 = (hashCode + 31) * 31;
        if (f == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = f.hashCode();
        }
        int b = ((i2 + hashCode2) * 31) + b();
        String d = d();
        int i3 = b * 31;
        if (d == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = d.hashCode();
        }
        int i4 = i3 + hashCode3;
        String c = c();
        int i5 = i4 * 31;
        if (c != null) {
            i = c.hashCode();
        }
        long e = e();
        return ((i5 + i) * 31) + ((int) ((e >>> 32) ^ e));
    }

    public String toString() {
        return "RawMetaInfo(title=" + g() + ", thumbnail=" + f() + ", duration=" + b() + ", formatExt=" + d() + ", formatAlias=" + c() + ", size=" + e() + ")";
    }
}
