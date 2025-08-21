package o;

import android.graphics.RectF;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class x implements x51 {
    public final float a;

    public x(float f) {
        this.a = f;
    }

    @Override // o.x51
    public float a(RectF rectF) {
        return this.a;
    }

    public float b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof x) && this.a == ((x) obj).a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a)});
    }
}
