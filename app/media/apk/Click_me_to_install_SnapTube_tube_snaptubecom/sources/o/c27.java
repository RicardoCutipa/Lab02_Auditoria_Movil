package o;

import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.R$style;
import java.util.List;
import java.util.Set;
/* loaded from: classes5.dex */
public final class c27 {
    public i4 A;
    public Class B;
    public Set a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public List j;
    public boolean k;
    public int l;
    public int m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public dj3 f540o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public boolean t;
    public String u;
    public boolean v;
    public long w;
    public long x;
    public long y;
    public boolean z;

    /* loaded from: classes5.dex */
    public static final class a {
        public static final c27 a = new c27();
    }

    public static c27 a() {
        c27 b = b();
        b.f();
        return b;
    }

    public static c27 b() {
        return a.a;
    }

    public boolean c() {
        if (this.e != -1) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.c && MimeType.ofImage().containsAll(this.a)) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.c && MimeType.ofVideo().containsAll(this.a)) {
            return true;
        }
        return false;
    }

    public final c27 f() {
        this.a = null;
        this.b = true;
        this.c = false;
        this.d = R$style.Matisse_Zhihu;
        this.e = 0;
        this.f = false;
        this.g = 1;
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.k = false;
        this.l = 3;
        this.m = 0;
        this.n = 0.5f;
        this.f540o = new wx2();
        this.p = true;
        this.q = false;
        this.r = false;
        this.s = Integer.MAX_VALUE;
        this.t = false;
        this.v = true;
        this.u = null;
        this.w = 0L;
        this.x = 0L;
        this.y = 0L;
        this.z = false;
        this.B = null;
        return this;
    }

    public boolean g() {
        if (!this.f) {
            if (this.g == 1) {
                return true;
            }
            if (this.h == 1 && this.i == 1) {
                return true;
            }
        }
        return false;
    }

    public c27() {
    }
}
