package com.google.ads.interactivemedia.v3.internal;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class xt implements Serializable, WildcardType {
    private static final long serialVersionUID = 0;
    private final Type a;
    private final Type b;

    public xt(Type[] typeArr, Type[] typeArr2) {
        boolean z;
        boolean z2;
        if (typeArr2.length <= 1) {
            z = true;
        } else {
            z = false;
        }
        tt.a(z);
        if (typeArr.length == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        tt.a(z2);
        if (typeArr2.length == 1) {
            tt.a(typeArr2[0]);
            xq.d(typeArr2[0]);
            tt.a(typeArr[0] == Object.class);
            this.b = xq.a(typeArr2[0]);
            this.a = Object.class;
            return;
        }
        tt.a(typeArr[0]);
        xq.d(typeArr[0]);
        this.b = null;
        this.a = xq.a(typeArr[0]);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof WildcardType) && xq.a(this, (WildcardType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.b;
        return type != null ? new Type[]{type} : xq.a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.a};
    }

    public final int hashCode() {
        int i;
        Type type = this.b;
        if (type != null) {
            i = type.hashCode() + 31;
        } else {
            i = 1;
        }
        return i ^ (this.a.hashCode() + 31);
    }

    public final String toString() {
        if (this.b != null) {
            return "? super " + xq.c(this.b);
        } else if (this.a == Object.class) {
            return "?";
        } else {
            return "? extends " + xq.c(this.a);
        }
    }
}
