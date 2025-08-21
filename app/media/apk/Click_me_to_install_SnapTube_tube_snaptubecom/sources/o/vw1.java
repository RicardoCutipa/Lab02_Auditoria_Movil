package o;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
/* loaded from: classes.dex */
public final class vw1 extends tg2 {
    public final Drawable a;
    public final boolean b;
    public final DataSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw1(Drawable drawable, boolean z, DataSource dataSource) {
        super(null);
        cr3.f(drawable, "drawable");
        cr3.f(dataSource, "dataSource");
        this.a = drawable;
        this.b = z;
        this.c = dataSource;
    }

    public static /* synthetic */ vw1 e(vw1 vw1Var, Drawable drawable, boolean z, DataSource dataSource, int i, Object obj) {
        if ((i & 1) != 0) {
            drawable = vw1Var.a;
        }
        if ((i & 2) != 0) {
            z = vw1Var.b;
        }
        if ((i & 4) != 0) {
            dataSource = vw1Var.c;
        }
        return vw1Var.d(drawable, z, dataSource);
    }

    public final Drawable a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final DataSource c() {
        return this.c;
    }

    public final vw1 d(Drawable drawable, boolean z, DataSource dataSource) {
        cr3.f(drawable, "drawable");
        cr3.f(dataSource, "dataSource");
        return new vw1(drawable, z, dataSource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw1)) {
            return false;
        }
        vw1 vw1Var = (vw1) obj;
        if (cr3.a(this.a, vw1Var.a) && this.b == vw1Var.b && this.c == vw1Var.c) {
            return true;
        }
        return false;
    }

    public final Drawable f() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((hashCode + i) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "DrawableResult(drawable=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ')';
    }
}
