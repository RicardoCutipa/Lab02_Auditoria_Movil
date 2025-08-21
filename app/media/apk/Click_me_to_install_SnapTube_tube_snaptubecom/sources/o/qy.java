package o;

import android.content.Context;
/* loaded from: classes2.dex */
public final class qy extends u71 {
    public final Context a;
    public final xt0 b;
    public final xt0 c;
    public final String d;

    public qy(Context context, xt0 xt0Var, xt0 xt0Var2, String str) {
        if (context != null) {
            this.a = context;
            if (xt0Var != null) {
                this.b = xt0Var;
                if (xt0Var2 != null) {
                    this.c = xt0Var2;
                    if (str != null) {
                        this.d = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    @Override // o.u71
    public Context b() {
        return this.a;
    }

    @Override // o.u71
    public String c() {
        return this.d;
    }

    @Override // o.u71
    public xt0 d() {
        return this.c;
    }

    @Override // o.u71
    public xt0 e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u71)) {
            return false;
        }
        u71 u71Var = (u71) obj;
        if (this.a.equals(u71Var.b()) && this.b.equals(u71Var.e()) && this.c.equals(u71Var.d()) && this.d.equals(u71Var.c())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.a + ", wallClock=" + this.b + ", monotonicClock=" + this.c + ", backendName=" + this.d + "}";
    }
}
