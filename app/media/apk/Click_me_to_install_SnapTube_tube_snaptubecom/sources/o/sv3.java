package o;

import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigInteger;
import java.util.Objects;
/* loaded from: classes2.dex */
public final class sv3 extends av3 {
    public final Object a;

    public sv3(Boolean bool) {
        Objects.requireNonNull(bool);
        this.a = bool;
    }

    public static boolean r(sv3 sv3Var) {
        Object obj = sv3Var.a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        if (!(number instanceof BigInteger) && !(number instanceof Long) && !(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            return false;
        }
        return true;
    }

    @Override // o.av3
    public boolean a() {
        if (q()) {
            return ((Boolean) this.a).booleanValue();
        }
        return Boolean.parseBoolean(k());
    }

    @Override // o.av3
    public byte b() {
        if (s()) {
            return p().byteValue();
        }
        return Byte.parseByte(k());
    }

    @Override // o.av3
    public double c() {
        if (s()) {
            return p().doubleValue();
        }
        return Double.parseDouble(k());
    }

    @Override // o.av3
    public float d() {
        if (s()) {
            return p().floatValue();
        }
        return Float.parseFloat(k());
    }

    @Override // o.av3
    public int e() {
        if (s()) {
            return p().intValue();
        }
        return Integer.parseInt(k());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sv3.class != obj.getClass()) {
            return false;
        }
        sv3 sv3Var = (sv3) obj;
        if (this.a == null) {
            if (sv3Var.a == null) {
                return true;
            }
            return false;
        } else if (r(this) && r(sv3Var)) {
            if (p().longValue() == sv3Var.p().longValue()) {
                return true;
            }
            return false;
        } else {
            Object obj2 = this.a;
            if ((obj2 instanceof Number) && (sv3Var.a instanceof Number)) {
                double doubleValue = p().doubleValue();
                double doubleValue2 = sv3Var.p().doubleValue();
                if (doubleValue == doubleValue2) {
                    return true;
                }
                if (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2)) {
                    return true;
                }
                return false;
            }
            return obj2.equals(sv3Var.a);
        }
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (r(this)) {
            doubleToLongBits = p().longValue();
        } else {
            Object obj = this.a;
            if (obj instanceof Number) {
                doubleToLongBits = Double.doubleToLongBits(p().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    @Override // o.av3
    public long i() {
        if (s()) {
            return p().longValue();
        }
        return Long.parseLong(k());
    }

    @Override // o.av3
    public short j() {
        if (s()) {
            return p().shortValue();
        }
        return Short.parseShort(k());
    }

    @Override // o.av3
    public String k() {
        Object obj = this.a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (s()) {
            return p().toString();
        }
        if (q()) {
            return ((Boolean) this.a).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.a.getClass());
    }

    public Number p() {
        Object obj = this.a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new LazilyParsedNumber((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public boolean q() {
        return this.a instanceof Boolean;
    }

    public boolean s() {
        return this.a instanceof Number;
    }

    public boolean t() {
        return this.a instanceof String;
    }

    public sv3(Number number) {
        Objects.requireNonNull(number);
        this.a = number;
    }

    public sv3(String str) {
        Objects.requireNonNull(str);
        this.a = str;
    }

    public sv3(Character ch) {
        Objects.requireNonNull(ch);
        this.a = ch.toString();
    }
}
