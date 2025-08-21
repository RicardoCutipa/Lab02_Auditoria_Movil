package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import o.gi;
import o.i41;
import o.n98;
import o.p31;
/* loaded from: classes.dex */
public class ShapeTrimPath implements i41 {
    public final String a;
    public final Type b;
    public final gi c;
    public final gi d;
    public final gi e;
    public final boolean f;

    /* loaded from: classes.dex */
    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i) {
            if (i != 1) {
                if (i == 2) {
                    return INDIVIDUALLY;
                }
                throw new IllegalArgumentException("Unknown trim path type " + i);
            }
            return SIMULTANEOUSLY;
        }
    }

    public ShapeTrimPath(String str, Type type, gi giVar, gi giVar2, gi giVar3, boolean z) {
        this.a = str;
        this.b = type;
        this.c = giVar;
        this.d = giVar2;
        this.e = giVar3;
        this.f = z;
    }

    @Override // o.i41
    public p31 a(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar) {
        return new n98(aVar, this);
    }

    public gi b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public gi d() {
        return this.e;
    }

    public gi e() {
        return this.c;
    }

    public Type f() {
        return this.b;
    }

    public boolean g() {
        return this.f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.c + ", end: " + this.d + ", offset: " + this.e + "}";
    }
}
