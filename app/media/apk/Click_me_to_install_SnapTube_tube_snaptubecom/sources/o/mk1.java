package o;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import net.pubnative.mediation.broadcast.MediationEventBus;
/* loaded from: classes2.dex */
public final class mk1 {
    public final Class a;
    public final int b;
    public final int c;

    public mk1(Class cls, int i, int i2) {
        this.a = (Class) z16.c(cls, "Null dependency anInterface.");
        this.b = i;
        this.c = i2;
    }

    public static mk1 a(Class cls) {
        return new mk1(cls, 0, 2);
    }

    public static String b(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return "deferred";
                }
                throw new AssertionError("Unsupported injection: " + i);
            }
            return MediationEventBus.PARAM_PROVIDER;
        }
        return DevicePublicKeyStringDef.DIRECT;
    }

    public static mk1 h(Class cls) {
        return new mk1(cls, 0, 0);
    }

    public static mk1 i(Class cls) {
        return new mk1(cls, 0, 1);
    }

    public static mk1 j(Class cls) {
        return new mk1(cls, 1, 0);
    }

    public static mk1 k(Class cls) {
        return new mk1(cls, 1, 1);
    }

    public static mk1 l(Class cls) {
        return new mk1(cls, 2, 0);
    }

    public Class c() {
        return this.a;
    }

    public boolean d() {
        if (this.c == 2) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof mk1)) {
            return false;
        }
        mk1 mk1Var = (mk1) obj;
        if (this.a != mk1Var.a || this.b != mk1Var.b || this.c != mk1Var.c) {
            return false;
        }
        return true;
    }

    public boolean f() {
        if (this.b == 1) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.b == 2) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        if (i == 1) {
            str = "required";
        } else if (i == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(b(this.c));
        sb.append("}");
        return sb.toString();
    }
}
