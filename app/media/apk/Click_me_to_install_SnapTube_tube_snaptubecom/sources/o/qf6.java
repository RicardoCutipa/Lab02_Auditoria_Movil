package o;

import android.graphics.RectF;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class qf6 implements x51 {
    public final float a;

    public qf6(float f) {
        this.a = f;
    }

    @Override // o.x51
    public float a(RectF rectF) {
        return this.a * rectF.height();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qf6) && this.a == ((qf6) obj).a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a)});
    }
}
