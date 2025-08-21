package com.bykv.vk.openvk.preload.a;

import java.math.BigInteger;
/* loaded from: classes.dex */
public final class m extends h {
    private final Object a;

    public m(Boolean bool) {
        this.a = com.bykv.vk.openvk.preload.falconx.a.a.a(bool);
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final Number a() {
        Object obj = this.a;
        return obj instanceof String ? new com.bykv.vk.openvk.preload.a.b.f((String) obj) : (Number) obj;
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final String b() {
        Object obj = this.a;
        if (obj instanceof Number) {
            return a().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        return (String) obj;
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final double c() {
        if (this.a instanceof Number) {
            return a().doubleValue();
        }
        return Double.parseDouble(b());
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final long d() {
        if (this.a instanceof Number) {
            return a().longValue();
        }
        return Long.parseLong(b());
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final int e() {
        if (this.a instanceof Number) {
            return a().intValue();
        }
        return Integer.parseInt(b());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.a == null) {
            if (mVar.a == null) {
                return true;
            }
            return false;
        } else if (a(this) && a(mVar)) {
            if (a().longValue() == mVar.a().longValue()) {
                return true;
            }
            return false;
        } else {
            Object obj2 = this.a;
            if ((obj2 instanceof Number) && (mVar.a instanceof Number)) {
                double doubleValue = a().doubleValue();
                double doubleValue2 = mVar.a().doubleValue();
                if (doubleValue == doubleValue2 || (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2))) {
                    return true;
                }
                return false;
            }
            return obj2.equals(mVar.a);
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.h
    public final boolean f() {
        Object obj = this.a;
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return Boolean.parseBoolean(b());
    }

    public final boolean g() {
        return this.a instanceof Boolean;
    }

    public final boolean h() {
        return this.a instanceof Number;
    }

    public final int hashCode() {
        long doubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (a(this)) {
            doubleToLongBits = a().longValue();
        } else {
            Object obj = this.a;
            if (obj instanceof Number) {
                doubleToLongBits = Double.doubleToLongBits(a().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public final boolean i() {
        return this.a instanceof String;
    }

    private static boolean a(m mVar) {
        Object obj = mVar.a;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }
        return false;
    }

    public m(Number number) {
        this.a = com.bykv.vk.openvk.preload.falconx.a.a.a(number);
    }

    public m(String str) {
        this.a = com.bykv.vk.openvk.preload.falconx.a.a.a(str);
    }
}
