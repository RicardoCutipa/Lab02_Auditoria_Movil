package o;

import android.graphics.Bitmap;
/* loaded from: classes4.dex */
public final class uq8 {
    public static final a h = new a(null);
    public String a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Bitmap g;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public uq8(String str, int i, int i2, int i3, int i4, int i5, Bitmap bitmap) {
        cr3.f(str, "cover");
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = bitmap;
    }

    public final Bitmap a() {
        return this.g;
    }

    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.f;
    }

    public final int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uq8)) {
            return false;
        }
        uq8 uq8Var = (uq8) obj;
        if (cr3.a(this.a, uq8Var.a) && this.b == uq8Var.b && this.c == uq8Var.c && this.d == uq8Var.d && this.e == uq8Var.e && this.f == uq8Var.f && cr3.a(this.g, uq8Var.g)) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.d;
    }

    public final int g() {
        return this.e;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31;
        Bitmap bitmap = this.g;
        if (bitmap == null) {
            hashCode = 0;
        } else {
            hashCode = bitmap.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        String str = this.a;
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        int i4 = this.e;
        int i5 = this.f;
        Bitmap bitmap = this.g;
        return "VideoSelectCover(cover=" + str + ", width=" + i + ", height=" + i2 + ", x=" + i3 + ", y=" + i4 + ", type=" + i5 + ", bitmap=" + bitmap + ")";
    }
}
