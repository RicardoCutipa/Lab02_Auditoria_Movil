package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$dimen;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes2.dex */
public class BottomNavigationMenuView extends NavigationBarMenuView {
    public boolean A;
    public int[] B;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public BottomNavigationMenuView(@NonNull Context context) {
        super(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.v = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_max_width);
        this.w = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_min_width);
        this.x = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_max_width);
        this.y = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_min_width);
        this.z = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_height);
        this.B = new int[5];
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    public NavigationBarItemView f(Context context) {
        return new BottomNavigationItemView(context);
    }

    public boolean l() {
        return this.A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                if (ViewCompat.getLayoutDirection(this) == 1) {
                    int i9 = i5 - i7;
                    childAt.layout(i9 - childAt.getMeasuredWidth(), 0, i9, i6);
                } else {
                    childAt.layout(i7, 0, childAt.getMeasuredWidth() + i7, i6);
                }
                i7 += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        MenuBuilder menu = getMenu();
        int size = View.MeasureSpec.getSize(i);
        int size2 = menu.G().size();
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.z, 1073741824);
        int i6 = 1;
        if (g(getLabelVisibilityMode(), size2) && l()) {
            View childAt = getChildAt(getSelectedItemPosition());
            int i7 = this.y;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.x, Integer.MIN_VALUE), makeMeasureSpec);
                i7 = Math.max(i7, childAt.getMeasuredWidth());
            }
            if (childAt.getVisibility() != 8) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            int i8 = size2 - i3;
            int min = Math.min(size - (this.w * i8), Math.min(i7, this.x));
            int i9 = size - min;
            if (i8 == 0) {
                i4 = 1;
            } else {
                i4 = i8;
            }
            int min2 = Math.min(i9 / i4, this.v);
            int i10 = i9 - (i8 * min2);
            for (int i11 = 0; i11 < childCount; i11++) {
                if (getChildAt(i11).getVisibility() != 8) {
                    int[] iArr = this.B;
                    if (i11 == getSelectedItemPosition()) {
                        i5 = min;
                    } else {
                        i5 = min2;
                    }
                    iArr[i11] = i5;
                    if (i10 > 0) {
                        int[] iArr2 = this.B;
                        iArr2[i11] = iArr2[i11] + 1;
                        i10--;
                    }
                } else {
                    this.B[i11] = 0;
                }
            }
        } else {
            if (size2 != 0) {
                i6 = size2;
            }
            int min3 = Math.min(size / i6, this.x);
            int i12 = size - (size2 * min3);
            for (int i13 = 0; i13 < childCount; i13++) {
                if (getChildAt(i13).getVisibility() != 8) {
                    int[] iArr3 = this.B;
                    iArr3[i13] = min3;
                    if (i12 > 0) {
                        iArr3[i13] = min3 + 1;
                        i12--;
                    }
                } else {
                    this.B[i13] = 0;
                }
            }
        }
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.B[i15], 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i14 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(i14, View.MeasureSpec.makeMeasureSpec(i14, 1073741824), 0), View.resolveSizeAndState(this.z, makeMeasureSpec, 0));
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.A = z;
    }
}
