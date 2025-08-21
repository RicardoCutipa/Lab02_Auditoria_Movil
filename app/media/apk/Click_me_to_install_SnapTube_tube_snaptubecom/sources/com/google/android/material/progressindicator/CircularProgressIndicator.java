package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ap0;
import o.g60;
import o.il1;
import o.ol3;
/* loaded from: classes2.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<ap0> {
    public static final int p = R$style.Widget_MaterialComponents_CircularProgressIndicator;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public @interface IndicatorDirection {
    }

    public CircularProgressIndicator(@NonNull Context context) {
        this(context, null);
    }

    public int getIndicatorDirection() {
        return ((ap0) this.a).i;
    }

    @Px
    public int getIndicatorInset() {
        return ((ap0) this.a).h;
    }

    @Px
    public int getIndicatorSize() {
        return ((ap0) this.a).g;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: q */
    public ap0 i(Context context, AttributeSet attributeSet) {
        return new ap0(context, attributeSet);
    }

    public final void r() {
        setIndeterminateDrawable(ol3.s(getContext(), (ap0) this.a));
        setProgressDrawable(il1.u(getContext(), (ap0) this.a));
    }

    public void setIndicatorDirection(int i) {
        ((ap0) this.a).i = i;
        invalidate();
    }

    public void setIndicatorInset(@Px int i) {
        g60 g60Var = this.a;
        if (((ap0) g60Var).h != i) {
            ((ap0) g60Var).h = i;
            invalidate();
        }
    }

    public void setIndicatorSize(@Px int i) {
        int max = Math.max(i, getTrackThickness() * 2);
        g60 g60Var = this.a;
        if (((ap0) g60Var).g != max) {
            ((ap0) g60Var).g = max;
            ((ap0) g60Var).e();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((ap0) this.a).e();
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i, p);
        r();
    }
}
