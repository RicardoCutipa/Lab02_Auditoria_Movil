package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.a;
import com.bumptech.glide.d;
import com.bumptech.glide.manager.b;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import o.aq4;
import o.eo;
import o.ge4;
import o.gq4;
import o.he4;
import o.la0;
import o.le4;
import o.mf1;
import o.mt;
import o.na0;
import o.nt;
import o.t21;
import o.vm1;
import o.w16;
import o.xi6;
import o.xq3;
import o.xx2;
/* loaded from: classes.dex */
public final class b {
    public com.bumptech.glide.load.engine.f c;
    public la0 d;
    public nt e;
    public aq4 f;
    public xx2 g;
    public xx2 h;
    public vm1.a i;
    public gq4 j;
    public t21 k;
    public b.InterfaceC0072b n;

    /* renamed from: o  reason: collision with root package name */
    public xx2 f75o;
    public boolean p;
    public List q;
    public final Map a = new mt();
    public final d.a b = new d.a();
    public int l = 4;
    public a.InterfaceC0060a m = new a();

    /* loaded from: classes.dex */
    public class a implements a.InterfaceC0060a {
        public a() {
        }

        @Override // com.bumptech.glide.a.InterfaceC0060a
        public xi6 build() {
            return new xi6();
        }
    }

    /* renamed from: com.bumptech.glide.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0061b implements a.InterfaceC0060a {
        public final /* synthetic */ xi6 a;

        public C0061b(xi6 xi6Var) {
            this.a = xi6Var;
        }

        @Override // com.bumptech.glide.a.InterfaceC0060a
        public xi6 build() {
            xi6 xi6Var = this.a;
            if (xi6Var == null) {
                return new xi6();
            }
            return xi6Var;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
    }

    /* loaded from: classes.dex */
    public static final class d {
    }

    /* loaded from: classes.dex */
    public static final class e {
    }

    /* loaded from: classes.dex */
    public static final class f {
    }

    public com.bumptech.glide.a a(Context context, List list, eo eoVar) {
        if (this.g == null) {
            this.g = xx2.h();
        }
        if (this.h == null) {
            this.h = xx2.f();
        }
        if (this.f75o == null) {
            this.f75o = xx2.d();
        }
        if (this.j == null) {
            this.j = new gq4.a(context).a();
        }
        if (this.k == null) {
            this.k = new mf1();
        }
        if (this.d == null) {
            int b = this.j.b();
            if (b > 0) {
                this.d = new he4(b);
            } else {
                this.d = new na0();
            }
        }
        if (this.e == null) {
            this.e = new ge4(this.j.a());
        }
        if (this.f == null) {
            this.f = new le4(this.j.d());
        }
        if (this.i == null) {
            this.i = new xq3(context);
        }
        if (this.c == null) {
            this.c = new com.bumptech.glide.load.engine.f(this.f, this.i, this.h, this.g, xx2.i(), this.f75o, this.p);
        }
        List list2 = this.q;
        if (list2 == null) {
            this.q = Collections.emptyList();
        } else {
            this.q = Collections.unmodifiableList(list2);
        }
        com.bumptech.glide.d b2 = this.b.b();
        return new com.bumptech.glide.a(context, this.c, this.f, this.d, this.e, new com.bumptech.glide.manager.b(this.n, b2), this.k, this.l, this.m, this.a, this.q, list, eoVar, b2);
    }

    public b b(la0 la0Var) {
        this.d = la0Var;
        return this;
    }

    public b c(a.InterfaceC0060a interfaceC0060a) {
        this.m = (a.InterfaceC0060a) w16.d(interfaceC0060a);
        return this;
    }

    public b d(xi6 xi6Var) {
        return c(new C0061b(xi6Var));
    }

    public b e(aq4 aq4Var) {
        this.f = aq4Var;
        return this;
    }

    public void f(b.InterfaceC0072b interfaceC0072b) {
        this.n = interfaceC0072b;
    }
}
