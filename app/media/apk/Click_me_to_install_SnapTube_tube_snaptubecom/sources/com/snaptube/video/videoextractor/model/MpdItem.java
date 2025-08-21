package com.snaptube.video.videoextractor.model;
/* loaded from: classes4.dex */
public class MpdItem {
    public int a;
    public int b;
    public int c;
    public String d;
    public String e;
    public int f;
    public int g;
    public String h;
    public String i;
    public long j;

    public boolean a(Object obj) {
        return obj instanceof MpdItem;
    }

    public String b() {
        return this.i;
    }

    public long c() {
        return this.j;
    }

    public int d() {
        return this.b;
    }

    public int e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MpdItem)) {
            return false;
        }
        MpdItem mpdItem = (MpdItem) obj;
        if (!mpdItem.a(this) || g() != mpdItem.g() || d() != mpdItem.d() || i() != mpdItem.i()) {
            return false;
        }
        String j = j();
        String j2 = mpdItem.j();
        if (j != null ? !j.equals(j2) : j2 != null) {
            return false;
        }
        String h = h();
        String h2 = mpdItem.h();
        if (h != null ? !h.equals(h2) : h2 != null) {
            return false;
        }
        if (k() != mpdItem.k() || e() != mpdItem.e()) {
            return false;
        }
        String f = f();
        String f2 = mpdItem.f();
        if (f != null ? !f.equals(f2) : f2 != null) {
            return false;
        }
        String b = b();
        String b2 = mpdItem.b();
        if (b != null ? !b.equals(b2) : b2 != null) {
            return false;
        }
        if (c() == mpdItem.c()) {
            return true;
        }
        return false;
    }

    public String f() {
        return this.h;
    }

    public int g() {
        return this.a;
    }

    public String h() {
        return this.e;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int g = ((((g() + 31) * 31) + d()) * 31) + i();
        String j = j();
        int i = g * 31;
        int i2 = 0;
        if (j == null) {
            hashCode = 0;
        } else {
            hashCode = j.hashCode();
        }
        int i3 = i + hashCode;
        String h = h();
        int i4 = i3 * 31;
        if (h == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = h.hashCode();
        }
        int k = ((((i4 + hashCode2) * 31) + k()) * 31) + e();
        String f = f();
        int i5 = k * 31;
        if (f == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = f.hashCode();
        }
        int i6 = i5 + hashCode3;
        String b = b();
        int i7 = i6 * 31;
        if (b != null) {
            i2 = b.hashCode();
        }
        long c = c();
        return ((i7 + i2) * 31) + ((int) ((c >>> 32) ^ c));
    }

    public int i() {
        return this.c;
    }

    public String j() {
        return this.d;
    }

    public int k() {
        return this.f;
    }

    public void l(String str) {
        this.i = str;
    }

    public void m(long j) {
        this.j = j;
    }

    public void n(int i) {
        this.b = i;
    }

    public void o(int i) {
        this.g = i;
    }

    public void p(String str) {
        this.h = str;
    }

    public void q(int i) {
        this.a = i;
    }

    public void r(String str) {
        this.e = str;
    }

    public void s(int i) {
        this.c = i;
    }

    public void t(String str) {
        this.d = str;
    }

    public String toString() {
        return "MpdItem(periodIndex=" + g() + ", groupIndex=" + d() + ", trackIndex=" + i() + ", url=" + j() + ", tag=" + h() + ", width=" + k() + ", height=" + e() + ", mimeType=" + f() + ", codecs=" + b() + ", durationInSeconds=" + c() + ")";
    }

    public void u(int i) {
        this.f = i;
    }
}
