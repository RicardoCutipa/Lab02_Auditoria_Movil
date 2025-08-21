package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
/* loaded from: classes2.dex */
public class FixAppBarBehavior extends AppBarLayout.Behavior {
    public AppBarLayout.BaseBehavior.d s;

    public FixAppBarBehavior() {
    }

    @Override // o.z13, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public /* bridge */ /* synthetic */ boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.D(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, o.z13
    /* renamed from: W */
    public boolean H(AppBarLayout appBarLayout) {
        AppBarLayout.BaseBehavior.d dVar = this.s;
        if (dVar != null && !dVar.a(appBarLayout)) {
            return false;
        }
        return true;
    }

    @Override // o.z13, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public /* bridge */ /* synthetic */ boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.k(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void o0(AppBarLayout.BaseBehavior.d dVar) {
        this.s = dVar;
        super.o0(dVar);
    }

    public FixAppBarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
