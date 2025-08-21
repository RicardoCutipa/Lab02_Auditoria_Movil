package p1;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class s3 {
    public long A;
    public long B;
    public long C;
    public String D;
    public boolean E;
    public long F;
    public long G;

    /* renamed from: a  reason: collision with root package name */
    public final m4 f3907a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3908b;

    /* renamed from: c  reason: collision with root package name */
    public String f3909c;

    /* renamed from: d  reason: collision with root package name */
    public String f3910d;
    public String e;

    /* renamed from: f  reason: collision with root package name */
    public String f3911f;

    /* renamed from: g  reason: collision with root package name */
    public long f3912g;

    /* renamed from: h  reason: collision with root package name */
    public long f3913h;

    /* renamed from: i  reason: collision with root package name */
    public long f3914i;

    /* renamed from: j  reason: collision with root package name */
    public String f3915j;

    /* renamed from: k  reason: collision with root package name */
    public long f3916k;

    /* renamed from: l  reason: collision with root package name */
    public String f3917l;

    /* renamed from: m  reason: collision with root package name */
    public long f3918m;

    /* renamed from: n  reason: collision with root package name */
    public long f3919n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f3920o;

    /* renamed from: p  reason: collision with root package name */
    public long f3921p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3922q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3923r;

    /* renamed from: s  reason: collision with root package name */
    public String f3924s;

    /* renamed from: t  reason: collision with root package name */
    public Boolean f3925t;

    /* renamed from: u  reason: collision with root package name */
    public long f3926u;

    /* renamed from: v  reason: collision with root package name */
    public ArrayList f3927v;

    /* renamed from: w  reason: collision with root package name */
    public String f3928w;

    /* renamed from: x  reason: collision with root package name */
    public long f3929x;

    /* renamed from: y  reason: collision with root package name */
    public long f3930y;

    /* renamed from: z  reason: collision with root package name */
    public long f3931z;

    public s3(m4 m4Var, String str) {
        a1.n.g(m4Var);
        a1.n.d(str);
        this.f3907a = m4Var;
        this.f3908b = str;
        m4Var.i().n();
    }

    public final void A(String str) {
        this.f3907a.i().n();
        this.E |= !c7.q0(this.f3915j, str);
        this.f3915j = str;
    }

    public final void B(long j6) {
        boolean z5;
        this.f3907a.i().n();
        boolean z6 = this.E;
        if (this.F != j6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.E = z6 | z5;
        this.F = j6;
    }

    public final void C(String str) {
        this.f3907a.i().n();
        this.E |= !c7.q0(this.f3917l, str);
        this.f3917l = str;
    }

    public final String D() {
        this.f3907a.i().n();
        return this.f3911f;
    }

    public final void E(String str) {
        this.f3907a.i().n();
        this.E |= !c7.q0(this.D, str);
        this.D = str;
    }

    public final String F() {
        this.f3907a.i().n();
        return this.f3915j;
    }

    public final long G() {
        this.f3907a.i().n();
        return this.f3916k;
    }

    public final void H(long j6) {
        boolean z5;
        this.f3907a.i().n();
        boolean z6 = this.E;
        if (this.f3921p != j6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.E = z6 | z5;
        this.f3921p = j6;
    }

    public final void a(long j6) {
        boolean z5;
        this.f3907a.i().n();
        boolean z6 = this.E;
        if (this.f3913h != j6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.E = z6 | z5;
        this.f3913h = j6;
    }

    public final void b(Boolean bool) {
        boolean equals;
        this.f3907a.i().n();
        boolean z5 = this.E;
        Boolean bool2 = this.f3925t;
        if (bool2 == null && bool == null) {
            equals = true;
        } else if (bool2 == null) {
            equals = false;
        } else {
            equals = bool2.equals(bool);
        }
        this.E = z5 | (!equals);
        this.f3925t = bool;
    }

    public final void c(String str) {
        this.f3907a.i().n();
        this.E |= !c7.q0(this.f3909c, str);
        this.f3909c = str;
    }

    public final void d(List<String> list) {
        boolean equals;
        ArrayList arrayList;
        this.f3907a.i().n();
        ArrayList arrayList2 = this.f3927v;
        if (arrayList2 == null && list == null) {
            equals = true;
        } else if (arrayList2 == null) {
            equals = false;
        } else {
            equals = arrayList2.equals(list);
        }
        if (!equals) {
            this.E = true;
            if (list != null) {
                arrayList = new ArrayList(list);
            } else {
                arrayList = null;
            }
            this.f3927v = arrayList;
        }
    }

    public final void e(boolean z5) {
        boolean z6;
        this.f3907a.i().n();
        boolean z7 = this.E;
        if (this.f3920o != z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.E = z7 | z6;
        this.f3920o = z5;
    }

    public final String f() {
        this.f3907a.i().n();
        String str = this.D;
        E(null);
        return str;
    }

    public final boolean g() {
        this.f3907a.i().n();
        return this.f3922q;
    }

    public final ArrayList h() {
        this.f3907a.i().n();
        return this.f3927v;
    }

    public final void i(long j6) {
        boolean z5;
        this.f3907a.i().n();
        boolean z6 = this.E;
        if (this.f3914i != j6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.E = z6 | z5;
        this.f3914i = j6;
    }

    public final void j(String str) {
        this.f3907a.i().n();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !c7.q0(this.f3910d, str);
        this.f3910d = str;
    }

    public final void k(boolean z5) {
        boolean z6;
        this.f3907a.i().n();
        boolean z7 = this.E;
        if (this.f3922q != z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.E = z7 | z6;
        this.f3922q = z5;
    }

    public final String l() {
        this.f3907a.i().n();
        return this.f3908b;
    }

    public final void m(long j6) {
        boolean z5;
        this.f3907a.i().n();
        boolean z6 = this.E;
        if (this.f3916k != j6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.E = z6 | z5;
        this.f3916k = j6;
    }

    public final void n(String str) {
        this.f3907a.i().n();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !c7.q0(this.f3924s, str);
        this.f3924s = str;
    }

    public final void o(boolean z5) {
        boolean z6;
        this.f3907a.i().n();
        boolean z7 = this.E;
        if (this.f3923r != z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.E = z7 | z6;
        this.f3923r = z5;
    }

    public final String p() {
        this.f3907a.i().n();
        return this.f3909c;
    }

    public final void q(long j6) {
        boolean z5;
        this.f3907a.i().n();
        boolean z6 = this.E;
        if (this.f3918m != j6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.E = z6 | z5;
        this.f3918m = j6;
    }

    public final void r(String str) {
        this.f3907a.i().n();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !c7.q0(this.f3928w, str);
        this.f3928w = str;
    }

    public final String s() {
        this.f3907a.i().n();
        return this.f3910d;
    }

    public final void t(long j6) {
        boolean z5;
        this.f3907a.i().n();
        boolean z6 = this.E;
        if (this.f3919n != j6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.E = z6 | z5;
        this.f3919n = j6;
    }

    public final void u(String str) {
        this.f3907a.i().n();
        this.E |= !c7.q0(this.e, str);
        this.e = str;
    }

    public final String v() {
        this.f3907a.i().n();
        return this.f3924s;
    }

    public final void w(long j6) {
        boolean z5;
        this.f3907a.i().n();
        boolean z6 = this.E;
        if (this.f3926u != j6) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.E = z6 | z5;
        this.f3926u = j6;
    }

    public final void x(String str) {
        this.f3907a.i().n();
        this.E |= !c7.q0(this.f3911f, str);
        this.f3911f = str;
    }

    public final String y() {
        this.f3907a.i().n();
        return this.f3928w;
    }

    public final void z(long j6) {
        boolean z5;
        boolean z6 = false;
        if (j6 >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        a1.n.b(z5);
        this.f3907a.i().n();
        boolean z7 = this.E;
        if (this.f3912g != j6) {
            z6 = true;
        }
        this.E = z6 | z7;
        this.f3912g = j6;
    }
}
