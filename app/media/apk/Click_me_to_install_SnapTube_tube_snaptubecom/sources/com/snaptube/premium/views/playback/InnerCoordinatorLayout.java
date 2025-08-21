package com.snaptube.premium.views.playback;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public class InnerCoordinatorLayout extends CoordinatorLayout {
    public boolean z;

    public InnerCoordinatorLayout(@NonNull @NotNull Context context) {
        super(context);
        this.z = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, o.x25
    public void c(View view, int i, int i2, int[] iArr, int i3) {
        super.c(view, i, i2, iArr, i3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, o.x25
    public boolean r(View view, View view2, int i, int i2) {
        return super.r(view, view2, i, i2);
    }

    public void setForceHandle(boolean z) {
        this.z = z;
    }

    public InnerCoordinatorLayout(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z = false;
    }

    public InnerCoordinatorLayout(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.z = false;
    }
}
