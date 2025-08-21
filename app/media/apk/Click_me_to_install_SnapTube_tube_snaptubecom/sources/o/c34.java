package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import com.google.android.material.progressindicator.LinearProgressIndicator;
/* loaded from: classes2.dex */
public final class c34 extends g60 {
    public int g;
    public int h;
    public boolean i;

    public c34(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.linearProgressIndicatorStyle);
    }

    @Override // o.g60
    public void e() {
        if (this.g == 0) {
            if (this.b <= 0) {
                if (this.c.length < 3) {
                    throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
                }
                return;
            }
            throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
        }
    }

    public c34(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, LinearProgressIndicator.p);
    }

    public c34(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray h = t08.h(context, attributeSet, R$styleable.LinearProgressIndicator, R$attr.linearProgressIndicatorStyle, LinearProgressIndicator.p, new int[0]);
        this.g = h.getInt(R$styleable.LinearProgressIndicator_indeterminateAnimationType, 1);
        this.h = h.getInt(R$styleable.LinearProgressIndicator_indicatorDirectionLinear, 0);
        h.recycle();
        e();
        this.i = this.h == 1;
    }
}
