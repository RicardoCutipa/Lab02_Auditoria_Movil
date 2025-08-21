package o;

import java.io.IOException;
import java.io.StringWriter;
/* loaded from: classes2.dex */
public abstract class av3 {
    public boolean a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public byte b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public float d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public ou3 f() {
        if (l()) {
            return (ou3) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public nv3 g() {
        if (n()) {
            return (nv3) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public sv3 h() {
        if (o()) {
            return (sv3) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public long i() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public short j() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String k() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean l() {
        return this instanceof ou3;
    }

    public boolean m() {
        return this instanceof lv3;
    }

    public boolean n() {
        return this instanceof nv3;
    }

    public boolean o() {
        return this instanceof sv3;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            sw3 sw3Var = new sw3(stringWriter);
            sw3Var.d0(true);
            wp7.b(this, sw3Var);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
