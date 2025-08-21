package com.google.ads.interactivemedia.v3.internal;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class xs implements Serializable, ParameterizedType {
    private static final long serialVersionUID = 0;
    private final Type a;
    private final Type b;
    private final Type[] c;

    public xs(Type type, Type type2, Type... typeArr) {
        Type a;
        boolean z;
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z2 = true;
            if (!Modifier.isStatic(cls.getModifiers()) && cls.getEnclosingClass() != null) {
                z = false;
            } else {
                z = true;
            }
            if (type == null && !z) {
                z2 = false;
            }
            tt.a(z2);
        }
        if (type == null) {
            a = null;
        } else {
            a = xq.a(type);
        }
        this.a = a;
        this.b = xq.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.c = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            tt.a(this.c[i]);
            xq.d(this.c[i]);
            Type[] typeArr3 = this.c;
            typeArr3[i] = xq.a(typeArr3[i]);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ParameterizedType) && xq.a(this, (ParameterizedType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.b;
    }

    public final int hashCode() {
        int i;
        int hashCode = Arrays.hashCode(this.c) ^ this.b.hashCode();
        Type type = this.a;
        if (type != null) {
            i = type.hashCode();
        } else {
            i = 0;
        }
        return hashCode ^ i;
    }

    public final String toString() {
        int length = this.c.length;
        if (length == 0) {
            return xq.c(this.b);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(xq.c(this.b));
        sb.append("<");
        sb.append(xq.c(this.c[0]));
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            sb.append(xq.c(this.c[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
