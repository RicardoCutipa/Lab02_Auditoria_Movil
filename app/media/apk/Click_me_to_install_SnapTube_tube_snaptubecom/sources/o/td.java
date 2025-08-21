package o;

import android.graphics.RectF;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class td implements x51 {
    public final x51 a;
    public final float b;

    public td(float f, x51 x51Var) {
        while (x51Var instanceof td) {
            x51Var = ((td) x51Var).a;
            f += ((td) x51Var).b;
        }
        this.a = x51Var;
        this.b = f;
    }

    @Override // o.x51
    public float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td)) {
            return false;
        }
        td tdVar = (td) obj;
        if (this.a.equals(tdVar.a) && this.b == tdVar.b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
