package com.snaptube.premium.navigation;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.R;
import com.snaptube.premium.view.PointImageView;
import o.d88;
import o.jk1;
import o.lg3;
import o.ub7;
import o.zw1;
/* loaded from: classes4.dex */
public class NavigationBarItemView extends LinearLayout {
    public TextView a;
    public PointImageView b;
    public lg3 c;
    public ub7 d;

    /* loaded from: classes4.dex */
    public class a extends ub7 {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ax7
        /* renamed from: q */
        public void i(Drawable drawable, d88 d88Var) {
            if (NavigationBarItemView.this.b == null) {
                return;
            }
            Drawable mutate = drawable.getConstantState().newDrawable().mutate();
            mutate.setColorFilter(ContextCompat.getColor(NavigationBarItemView.this.getContext(), R.color.text_accent_color), PorterDuff.Mode.SRC_ATOP);
            NavigationBarItemView.this.b.setImageDrawable(zw1.i(drawable, mutate));
        }
    }

    public NavigationBarItemView(@NonNull Context context) {
        super(context);
        this.d = new a(jk1.b(getContext(), 24), jk1.b(getContext(), 24));
        d();
    }

    public final PointImageView b() {
        PointImageView pointImageView = new PointImageView(getContext());
        LinearLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = getResources().getDimensionPixelSize(R.dimen.bottom_nav_icon_wrap_width);
        generateDefaultLayoutParams.height = getResources().getDimensionPixelSize(R.dimen.bottom_nav_icon_wrap_height);
        generateDefaultLayoutParams.gravity = 17;
        generateDefaultLayoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bottom_nav_text_adjust_margin_top);
        generateDefaultLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bottom_nav_text_adjust_margin_bottom);
        int b = jk1.b(getContext(), 8);
        int b2 = jk1.b(getContext(), 4);
        pointImageView.setPadding(b, b2, b, b2);
        pointImageView.setAdjustViewBounds(true);
        pointImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(pointImageView, generateDefaultLayoutParams);
        return pointImageView;
    }

    public final TextView c() {
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = -1;
        generateDefaultLayoutParams.height = -2;
        generateDefaultLayoutParams.gravity = 1;
        generateDefaultLayoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bottom_nav_text_adjust_margin_top);
        generateDefaultLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bottom_nav_text_adjust_margin_bottom);
        textView.setTextColor(getResources().getColorStateList(R.color.nav_text_color));
        textView.setTextSize(2, 11.0f);
        textView.setGravity(17);
        addView(textView, generateDefaultLayoutParams);
        return textView;
    }

    public final void d() {
        this.b = b();
        this.a = c();
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setGravity(17);
        setOrientation(1);
    }

    public ImageView getIconView() {
        return this.b;
    }

    public PointImageView getPointImageView() {
        return this.b;
    }

    public TextView getTitleView() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lg3 lg3Var = this.c;
        if (lg3Var != null) {
            lg3Var.cancel();
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        this.b.setSelected(z);
        this.a.setSelected(z);
        this.a.setTypeface(null, z ? 1 : 0);
    }

    public NavigationBarItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new a(jk1.b(getContext(), 24), jk1.b(getContext(), 24));
        d();
    }

    public NavigationBarItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new a(jk1.b(getContext(), 24), jk1.b(getContext(), 24));
        d();
    }
}
