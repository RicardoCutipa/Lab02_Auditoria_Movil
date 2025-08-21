package com.snaptube.premium.views.playback;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.snaptube.premium.R;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public class AppBarLayoutWithoutInterceptBehavior extends AppBarLayout {

    /* loaded from: classes4.dex */
    public static class Behavior extends AppBarLayout.Behavior {
        public NestRecyclerViewFrameLayout s;
        public int t;
        public int u = -1;

        @Override // o.z13, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.D(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: i0 */
        public void q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            NestRecyclerViewFrameLayout u0 = u0(coordinatorLayout);
            if (u0 != null) {
                u0.g(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
            }
            iArr[1] = 0;
            super.i0(coordinatorLayout, appBarLayout, view, i, i2 - iArr[1], iArr, i3);
        }

        public final NestRecyclerViewFrameLayout u0(View view) {
            if (this.s == null) {
                Context context = view.getContext();
                if (context instanceof Activity) {
                    View findViewById = ((Activity) context).findViewById(R.id.animate_wrapper);
                    if (findViewById instanceof NestRecyclerViewFrameLayout) {
                        this.s = (NestRecyclerViewFrameLayout) findViewById;
                    }
                }
            }
            return this.s;
        }

        @Override // o.z13, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: v0 */
        public boolean k(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, MotionEvent motionEvent) {
            NestRecyclerViewFrameLayout u0 = u0(coordinatorLayout);
            if (u0 != null) {
                if (this.u < 0) {
                    this.u = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
                }
                int y = (int) motionEvent.getY();
                if (motionEvent.getActionMasked() == 2) {
                    int i = this.t - y;
                    if (Math.abs(i) > this.u && u0.f(i)) {
                        return false;
                    }
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.t = y;
                }
            }
            return super.k(coordinatorLayout, appBarLayout, motionEvent);
        }
    }

    public AppBarLayoutWithoutInterceptBehavior(@NonNull @NotNull Context context) {
        super(context);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    @NotNull
    public CoordinatorLayout.c getBehavior() {
        return new Behavior();
    }

    public AppBarLayoutWithoutInterceptBehavior(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AppBarLayoutWithoutInterceptBehavior(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
