package com.airbnb.lottie.model.layer;

import java.util.List;
import java.util.Locale;
import o.gi;
import o.ib0;
import o.pc4;
import o.pi;
import o.px1;
import o.qi;
import o.si;
/* loaded from: classes.dex */
public class Layer {
    public final List a;
    public final pc4 b;
    public final String c;
    public final long d;
    public final LayerType e;
    public final long f;
    public final String g;
    public final List h;
    public final si i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;

    /* renamed from: o  reason: collision with root package name */
    public final int f72o;
    public final int p;
    public final pi q;
    public final qi r;
    public final gi s;
    public final List t;
    public final MatteType u;
    public final boolean v;
    public final ib0 w;
    public final px1 x;

    /* loaded from: classes.dex */
    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* loaded from: classes.dex */
    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer(List list, pc4 pc4Var, String str, long j, LayerType layerType, long j2, String str2, List list2, si siVar, int i, int i2, int i3, float f, float f2, int i4, int i5, pi piVar, qi qiVar, List list3, MatteType matteType, gi giVar, boolean z, ib0 ib0Var, px1 px1Var) {
        this.a = list;
        this.b = pc4Var;
        this.c = str;
        this.d = j;
        this.e = layerType;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = siVar;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.f72o = i4;
        this.p = i5;
        this.q = piVar;
        this.r = qiVar;
        this.t = list3;
        this.u = matteType;
        this.s = giVar;
        this.v = z;
        this.w = ib0Var;
        this.x = px1Var;
    }

    public ib0 a() {
        return this.w;
    }

    public pc4 b() {
        return this.b;
    }

    public px1 c() {
        return this.x;
    }

    public long d() {
        return this.d;
    }

    public List e() {
        return this.t;
    }

    public LayerType f() {
        return this.e;
    }

    public List g() {
        return this.h;
    }

    public MatteType h() {
        return this.u;
    }

    public String i() {
        return this.c;
    }

    public long j() {
        return this.f;
    }

    public int k() {
        return this.p;
    }

    public int l() {
        return this.f72o;
    }

    public String m() {
        return this.g;
    }

    public List n() {
        return this.a;
    }

    public int o() {
        return this.l;
    }

    public int p() {
        return this.k;
    }

    public int q() {
        return this.j;
    }

    public float r() {
        return this.n / this.b.e();
    }

    public pi s() {
        return this.q;
    }

    public qi t() {
        return this.r;
    }

    public String toString() {
        return y("");
    }

    public gi u() {
        return this.s;
    }

    public float v() {
        return this.m;
    }

    public si w() {
        return this.i;
    }

    public boolean x() {
        return this.v;
    }

    public String y(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i());
        sb.append("\n");
        Layer t = this.b.t(j());
        if (t != null) {
            sb.append("\t\tParents: ");
            sb.append(t.i());
            Layer t2 = this.b.t(t.j());
            while (t2 != null) {
                sb.append("->");
                sb.append(t2.i());
                t2 = this.b.t(t2.j());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!g().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(g().size());
            sb.append("\n");
        }
        if (q() != 0 && p() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(q()), Integer.valueOf(p()), Integer.valueOf(o())));
        }
        if (!this.a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (Object obj : this.a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(obj);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
