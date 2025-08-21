package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ju;
/* loaded from: classes2.dex */
public final class TtmlStyle {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public float k;
    public String l;
    public TtmlStyle m;
    public Layout.Alignment n;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface FontSizeUnit {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface StyleFlags {
    }

    public TtmlStyle a(TtmlStyle ttmlStyle) {
        return l(ttmlStyle, true);
    }

    public int b() {
        if (this.e) {
            return this.d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.c) {
            return this.b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String d() {
        return this.a;
    }

    public float e() {
        return this.k;
    }

    public int f() {
        return this.j;
    }

    public String g() {
        return this.l;
    }

    public int h() {
        int i;
        int i2 = this.h;
        if (i2 == -1 && this.i == -1) {
            return -1;
        }
        int i3 = 0;
        if (i2 == 1) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.i == 1) {
            i3 = 2;
        }
        return i | i3;
    }

    public Layout.Alignment i() {
        return this.n;
    }

    public boolean j() {
        return this.e;
    }

    public boolean k() {
        return this.c;
    }

    public final TtmlStyle l(TtmlStyle ttmlStyle, boolean z) {
        if (ttmlStyle != null) {
            if (!this.c && ttmlStyle.c) {
                q(ttmlStyle.b);
            }
            if (this.h == -1) {
                this.h = ttmlStyle.h;
            }
            if (this.i == -1) {
                this.i = ttmlStyle.i;
            }
            if (this.a == null) {
                this.a = ttmlStyle.a;
            }
            if (this.f == -1) {
                this.f = ttmlStyle.f;
            }
            if (this.g == -1) {
                this.g = ttmlStyle.g;
            }
            if (this.n == null) {
                this.n = ttmlStyle.n;
            }
            if (this.j == -1) {
                this.j = ttmlStyle.j;
                this.k = ttmlStyle.k;
            }
            if (z && !this.e && ttmlStyle.e) {
                o(ttmlStyle.d);
            }
        }
        return this;
    }

    public boolean m() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if (this.g == 1) {
            return true;
        }
        return false;
    }

    public TtmlStyle o(int i) {
        this.d = i;
        this.e = true;
        return this;
    }

    public TtmlStyle p(boolean z) {
        boolean z2;
        if (this.m == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ju.g(z2);
        this.h = z ? 1 : 0;
        return this;
    }

    public TtmlStyle q(int i) {
        boolean z;
        if (this.m == null) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        this.b = i;
        this.c = true;
        return this;
    }

    public TtmlStyle r(String str) {
        boolean z;
        if (this.m == null) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        this.a = str;
        return this;
    }

    public TtmlStyle s(float f) {
        this.k = f;
        return this;
    }

    public TtmlStyle t(int i) {
        this.j = i;
        return this;
    }

    public TtmlStyle u(String str) {
        this.l = str;
        return this;
    }

    public TtmlStyle v(boolean z) {
        boolean z2;
        if (this.m == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ju.g(z2);
        this.i = z ? 1 : 0;
        return this;
    }

    public TtmlStyle w(boolean z) {
        boolean z2;
        if (this.m == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ju.g(z2);
        this.f = z ? 1 : 0;
        return this;
    }

    public TtmlStyle x(Layout.Alignment alignment) {
        this.n = alignment;
        return this;
    }

    public TtmlStyle y(boolean z) {
        boolean z2;
        if (this.m == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ju.g(z2);
        this.g = z ? 1 : 0;
        return this;
    }
}
