package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import o.b06;
import o.gi;
import o.i41;
import o.p31;
import o.ui;
/* loaded from: classes.dex */
public class PolystarShape implements i41 {
    public final String a;
    public final Type b;
    public final gi c;
    public final ui d;
    public final gi e;
    public final gi f;
    public final gi g;
    public final gi h;
    public final gi i;
    public final boolean j;
    public final boolean k;

    /* loaded from: classes.dex */
    public enum Type {
        STAR(1),
        POLYGON(2);
        
        private final int value;

        Type(int i) {
            this.value = i;
        }

        public static Type forValue(int i) {
            Type[] values;
            for (Type type : values()) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, gi giVar, ui uiVar, gi giVar2, gi giVar3, gi giVar4, gi giVar5, gi giVar6, boolean z, boolean z2) {
        this.a = str;
        this.b = type;
        this.c = giVar;
        this.d = uiVar;
        this.e = giVar2;
        this.f = giVar3;
        this.g = giVar4;
        this.h = giVar5;
        this.i = giVar6;
        this.j = z;
        this.k = z2;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new b06(lottieDrawable, aVar, this);
    }

    public gi b() {
        return this.f;
    }

    public gi c() {
        return this.h;
    }

    public String d() {
        return this.a;
    }

    public gi e() {
        return this.g;
    }

    public gi f() {
        return this.i;
    }

    public gi g() {
        return this.c;
    }

    public ui h() {
        return this.d;
    }

    public gi i() {
        return this.e;
    }

    public Type j() {
        return this.b;
    }

    public boolean k() {
        return this.j;
    }

    public boolean l() {
        return this.k;
    }
}
