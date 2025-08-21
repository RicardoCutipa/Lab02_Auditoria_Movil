package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.google.android.material.shape.MaterialShapeDrawable;
import io.intercom.android.sdk.models.carousel.ActionType;
import o.qf6;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public abstract class RadialViewGroup extends ConstraintLayout {
    public int A;
    public MaterialShapeDrawable B;
    public final Runnable z;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RadialViewGroup.this.q0();
        }
    }

    public RadialViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R$layout.material_radial_view_group, this);
        ViewCompat.setBackground(this, m0());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RadialViewGroup, i, 0);
        this.A = obtainStyledAttributes.getDimensionPixelSize(R$styleable.RadialViewGroup_materialCircleRadius, 0);
        this.z = new a();
        obtainStyledAttributes.recycle();
    }

    public static boolean p0(View view) {
        return ActionType.SKIP.equals(view.getTag());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(ViewCompat.generateViewId());
        }
        r0();
    }

    public final Drawable m0() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.B = materialShapeDrawable;
        materialShapeDrawable.Y(new qf6(0.5f));
        this.B.a0(ColorStateList.valueOf(-1));
        return this.B;
    }

    public int n0() {
        return this.A;
    }

    public void o0(int i) {
        this.A = i;
        q0();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        q0();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        r0();
    }

    public void q0() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (p0(getChildAt(i2))) {
                i++;
            }
        }
        androidx.constraintlayout.widget.a aVar = new androidx.constraintlayout.widget.a();
        aVar.p(this);
        float f = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            int i4 = R$id.circle_center;
            if (id != i4 && !p0(childAt)) {
                aVar.t(childAt.getId(), i4, this.A, f);
                f += 360.0f / (childCount - i);
            }
        }
        aVar.i(this);
    }

    public final void r0() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.z);
            handler.post(this.z);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.B.a0(ColorStateList.valueOf(i));
    }
}
