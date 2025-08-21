package com.google.ads.interactivemedia.v3.internal;

import java.math.BigInteger;
/* loaded from: classes2.dex */
public final class xe extends wz {
    private static final Class<?>[] a = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};
    private Object b;

    public xe(Boolean bool) {
        a(bool);
    }

    private final void a(Object obj) {
        boolean z;
        if (obj instanceof Character) {
            this.b = String.valueOf(((Character) obj).charValue());
            return;
        }
        if (!(obj instanceof Number) && !(obj instanceof String)) {
            Class<?> cls = obj.getClass();
            z = false;
            for (Class<?> cls2 : a) {
                if (!cls2.isAssignableFrom(cls)) {
                }
            }
            tt.a(z);
            this.b = obj;
        }
        z = true;
        tt.a(z);
        this.b = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final String b() {
        Object obj = this.b;
        if (obj instanceof Number) {
            return a().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        return (String) obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final double c() {
        if (this.b instanceof Number) {
            return a().doubleValue();
        }
        return Double.parseDouble(b());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final long d() {
        if (this.b instanceof Number) {
            return a().longValue();
        }
        return Long.parseLong(b());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final int e() {
        if (this.b instanceof Number) {
            return a().intValue();
        }
        return Integer.parseInt(b());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xe.class != obj.getClass()) {
            return false;
        }
        xe xeVar = (xe) obj;
        if (this.b == null) {
            if (xeVar.b == null) {
                return true;
            }
            return false;
        } else if (a(this) && a(xeVar)) {
            if (a().longValue() == xeVar.a().longValue()) {
                return true;
            }
            return false;
        } else {
            Object obj2 = this.b;
            if ((obj2 instanceof Number) && (xeVar.b instanceof Number)) {
                double doubleValue = a().doubleValue();
                double doubleValue2 = xeVar.a().doubleValue();
                if (doubleValue == doubleValue2 || (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2))) {
                    return true;
                }
                return false;
            }
            return obj2.equals(xeVar.b);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final boolean f() {
        Object obj = this.b;
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return Boolean.parseBoolean(b());
    }

    public final boolean h() {
        return this.b instanceof Boolean;
    }

    public final int hashCode() {
        long doubleToLongBits;
        if (this.b == null) {
            return 31;
        }
        if (a(this)) {
            doubleToLongBits = a().longValue();
        } else {
            Object obj = this.b;
            if (obj instanceof Number) {
                doubleToLongBits = Double.doubleToLongBits(a().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public final boolean i() {
        return this.b instanceof Number;
    }

    public final boolean j() {
        return this.b instanceof String;
    }

    public xe(Number number) {
        a(number);
    }

    public xe(String str) {
        a(str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.wz
    public final Number a() {
        Object obj = this.b;
        return obj instanceof String ? new yn((String) obj) : (Number) obj;
    }

    private static boolean a(xe xeVar) {
        Object obj = xeVar.b;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }
        return false;
    }
}
