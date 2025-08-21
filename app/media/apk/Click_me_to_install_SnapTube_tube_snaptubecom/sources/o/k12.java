package o;

import android.content.Context;
import android.graphics.Color;
import com.google.android.material.R$attr;
/* loaded from: classes2.dex */
public class k12 {
    public final boolean a;
    public final int b;
    public final int c;
    public final float d;

    public k12(Context context) {
        this.a = ri4.b(context, R$attr.elevationOverlayEnabled, false);
        this.b = vi4.b(context, R$attr.elevationOverlayColor, 0);
        this.c = vi4.b(context, R$attr.colorSurface, 0);
        this.d = context.getResources().getDisplayMetrics().density;
    }

    public float a(float f) {
        float f2 = this.d;
        if (f2 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i, float f) {
        float a = a(f);
        return iv0.p(vi4.h(iv0.p(i, 255), this.b, a), Color.alpha(i));
    }

    public int c(int i, float f) {
        if (this.a && f(i)) {
            return b(i, f);
        }
        return i;
    }

    public int d(float f) {
        return c(this.c, f);
    }

    public boolean e() {
        return this.a;
    }

    public final boolean f(int i) {
        if (iv0.p(i, 255) == this.c) {
            return true;
        }
        return false;
    }
}
