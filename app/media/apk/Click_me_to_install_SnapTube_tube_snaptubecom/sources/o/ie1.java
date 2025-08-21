package o;

import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public final class ie1 {
    public final Drawable a;
    public final boolean b;

    public ie1(Drawable drawable, boolean z) {
        cr3.f(drawable, "drawable");
        this.a = drawable;
        this.b = z;
    }

    public final Drawable a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ie1)) {
            return false;
        }
        ie1 ie1Var = (ie1) obj;
        if (cr3.a(this.a, ie1Var.a) && this.b == ie1Var.b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        return "DecodeResult(drawable=" + this.a + ", isSampled=" + this.b + ')';
    }
}
