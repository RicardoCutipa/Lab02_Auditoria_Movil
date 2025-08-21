package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;
import java.util.List;
import o.gi;
import o.hi;
import o.i41;
import o.ii;
import o.jz2;
import o.li;
import o.p31;
/* loaded from: classes.dex */
public class a implements i41 {
    public final String a;
    public final GradientType b;
    public final hi c;
    public final ii d;
    public final li e;
    public final li f;
    public final gi g;
    public final ShapeStroke.LineCapType h;
    public final ShapeStroke.LineJoinType i;
    public final float j;
    public final List k;
    public final gi l;
    public final boolean m;

    public a(String str, GradientType gradientType, hi hiVar, ii iiVar, li liVar, li liVar2, gi giVar, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f, List list, gi giVar2, boolean z) {
        this.a = str;
        this.b = gradientType;
        this.c = hiVar;
        this.d = iiVar;
        this.e = liVar;
        this.f = liVar2;
        this.g = giVar;
        this.h = lineCapType;
        this.i = lineJoinType;
        this.j = f;
        this.k = list;
        this.l = giVar2;
        this.m = z;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new jz2(lottieDrawable, aVar, this);
    }

    public ShapeStroke.LineCapType b() {
        return this.h;
    }

    public gi c() {
        return this.l;
    }

    public li d() {
        return this.f;
    }

    public hi e() {
        return this.c;
    }

    public GradientType f() {
        return this.b;
    }

    public ShapeStroke.LineJoinType g() {
        return this.i;
    }

    public List h() {
        return this.k;
    }

    public float i() {
        return this.j;
    }

    public String j() {
        return this.a;
    }

    public ii k() {
        return this.d;
    }

    public li l() {
        return this.e;
    }

    public gi m() {
        return this.g;
    }

    public boolean n() {
        return this.m;
    }
}
