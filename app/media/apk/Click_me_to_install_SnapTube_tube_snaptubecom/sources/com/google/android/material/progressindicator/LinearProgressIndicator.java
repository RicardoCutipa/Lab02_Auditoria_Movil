package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.a34;
import o.c34;
import o.g60;
import o.il1;
import o.ol3;
import o.z24;
/* loaded from: classes2.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<c34> {
    public static final int p = R$style.Widget_MaterialComponents_LinearProgressIndicator;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public @interface IndeterminateAnimationType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public @interface IndicatorDirection {
    }

    public LinearProgressIndicator(@NonNull Context context) {
        this(context, null);
    }

    private void r() {
        setIndeterminateDrawable(ol3.t(getContext(), (c34) this.a));
        setProgressDrawable(il1.v(getContext(), (c34) this.a));
    }

    public int getIndeterminateAnimationType() {
        return ((c34) this.a).g;
    }

    public int getIndicatorDirection() {
        return ((c34) this.a).h;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g60 g60Var = this.a;
        c34 c34Var = (c34) g60Var;
        boolean z2 = true;
        if (((c34) g60Var).h != 1 && ((ViewCompat.getLayoutDirection(this) != 1 || ((c34) this.a).h != 2) && (ViewCompat.getLayoutDirection(this) != 0 || ((c34) this.a).h != 3))) {
            z2 = false;
        }
        c34Var.i = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingLeft = i - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i2 - (getPaddingTop() + getPaddingBottom());
        ol3 indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        il1 progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: q */
    public c34 i(Context context, AttributeSet attributeSet) {
        return new c34(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i) {
        if (((c34) this.a).g == i) {
            return;
        }
        if (p() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        g60 g60Var = this.a;
        ((c34) g60Var).g = i;
        ((c34) g60Var).e();
        if (i == 0) {
            getIndeterminateDrawable().w(new z24((c34) this.a));
        } else {
            getIndeterminateDrawable().w(new a34(getContext(), (c34) this.a));
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((c34) this.a).e();
    }

    public void setIndicatorDirection(int i) {
        g60 g60Var = this.a;
        ((c34) g60Var).h = i;
        c34 c34Var = (c34) g60Var;
        boolean z = true;
        if (i != 1 && ((ViewCompat.getLayoutDirection(this) != 1 || ((c34) this.a).h != 2) && (ViewCompat.getLayoutDirection(this) != 0 || i != 3))) {
            z = false;
        }
        c34Var.i = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setProgressCompat(int i, boolean z) {
        g60 g60Var = this.a;
        if (g60Var != null && ((c34) g60Var).g == 0 && isIndeterminate()) {
            return;
        }
        super.setProgressCompat(i, z);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((c34) this.a).e();
        invalidate();
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i, p);
        r();
    }
}
