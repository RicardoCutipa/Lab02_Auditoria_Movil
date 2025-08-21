package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
/* loaded from: classes2.dex */
public abstract class g60 {
    public int a;
    public int b;
    public int[] c = new int[0];
    public int d;
    public int e;
    public int f;

    public g60(Context context, AttributeSet attributeSet, int i, int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.mtrl_progress_track_thickness);
        TypedArray h = t08.h(context, attributeSet, R$styleable.BaseProgressIndicator, i, i2, new int[0]);
        this.a = xi4.c(context, h, R$styleable.BaseProgressIndicator_trackThickness, dimensionPixelSize);
        this.b = Math.min(xi4.c(context, h, R$styleable.BaseProgressIndicator_trackCornerRadius, 0), this.a / 2);
        this.e = h.getInt(R$styleable.BaseProgressIndicator_showAnimationBehavior, 0);
        this.f = h.getInt(R$styleable.BaseProgressIndicator_hideAnimationBehavior, 0);
        c(context, h);
        d(context, h);
        h.recycle();
    }

    public boolean a() {
        if (this.f != 0) {
            return true;
        }
        return false;
    }

    public boolean b() {
        if (this.e != 0) {
            return true;
        }
        return false;
    }

    public final void c(Context context, TypedArray typedArray) {
        int i = R$styleable.BaseProgressIndicator_indicatorColor;
        if (!typedArray.hasValue(i)) {
            this.c = new int[]{vi4.b(context, R$attr.colorPrimary, -1)};
        } else if (typedArray.peekValue(i).type != 1) {
            this.c = new int[]{typedArray.getColor(i, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i, -1));
            this.c = intArray;
            if (intArray.length != 0) {
                return;
            }
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    public final void d(Context context, TypedArray typedArray) {
        int i = R$styleable.BaseProgressIndicator_trackColor;
        if (typedArray.hasValue(i)) {
            this.d = typedArray.getColor(i, -1);
            return;
        }
        this.d = this.c[0];
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16842803});
        float f = obtainStyledAttributes.getFloat(0, 0.2f);
        obtainStyledAttributes.recycle();
        this.d = vi4.a(this.d, (int) (f * 255.0f));
    }

    public abstract void e();
}
