package o;

import android.graphics.Insets;
import android.graphics.Rect;
import androidx.annotation.DoNotInline;
/* loaded from: classes.dex */
public final class qn3 {
    public static final qn3 e = new qn3(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    /* loaded from: classes.dex */
    public static class a {
        @DoNotInline
        public static Insets a(int i, int i2, int i3, int i4) {
            return Insets.of(i, i2, i3, i4);
        }
    }

    public qn3(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static qn3 a(qn3 qn3Var, qn3 qn3Var2) {
        return b(Math.max(qn3Var.a, qn3Var2.a), Math.max(qn3Var.b, qn3Var2.b), Math.max(qn3Var.c, qn3Var2.c), Math.max(qn3Var.d, qn3Var2.d));
    }

    public static qn3 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new qn3(i, i2, i3, i4);
    }

    public static qn3 c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static qn3 d(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public Insets e() {
        return a.a(this.a, this.b, this.c, this.d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qn3.class != obj.getClass()) {
            return false;
        }
        qn3 qn3Var = (qn3) obj;
        if (this.d == qn3Var.d && this.a == qn3Var.a && this.c == qn3Var.c && this.b == qn3Var.b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
