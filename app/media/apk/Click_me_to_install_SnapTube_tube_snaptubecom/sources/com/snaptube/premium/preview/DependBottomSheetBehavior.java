package com.snaptube.premium.preview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mbridge.msdk.c.h;
import com.snaptube.premium.R;
import com.snaptube.premium.preview.video.VideoPlayListFragment;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.pn2;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0001H$¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J-\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00018\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010$\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001fR*\u0010+\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0016\u00102\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u001eR\u0016\u00104\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u001eR\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010\u001fR*\u0010B\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010(¨\u0006E"}, d2 = {"Lcom/snaptube/premium/preview/DependBottomSheetBehavior;", "Landroid/view/View;", "V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "D", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "dependency", "e", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z", h.a, "", "N0", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)I", "L0", "P0", "Lo/dd8;", "O0", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)V", "Z", "I", "touchSlop", "f0", "initialY", "v0", "initialX", "value", "w0", "getContentHeight", "()I", "Q0", "(I)V", "contentHeight", "x0", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "y0", "Landroid/view/View;", "z0", "A0", "handle", "B0", "isPointInChildWhenDown", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "C0", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "bottomSheetCallback", "D0", "lastDependencyHeight", "Lkotlin/Function0;", "E0", "Lo/tu2;", "getReMeasurePost", "()Lo/tu2;", "R0", "(Lo/tu2;)V", "reMeasurePost", "M0", "titleBarHeight", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDependBottomSheetBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DependBottomSheetBehavior.kt\ncom/snaptube/premium/preview/DependBottomSheetBehavior\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,191:1\n260#2:192\n262#2,2:193\n262#2,2:195\n*S KotlinDebug\n*F\n+ 1 DependBottomSheetBehavior.kt\ncom/snaptube/premium/preview/DependBottomSheetBehavior\n*L\n49#1:192\n155#1:193,2\n169#1:195,2\n*E\n"})
/* loaded from: classes4.dex */
public abstract class DependBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {
    public boolean A0;
    public boolean B0;
    public final BottomSheetBehavior.g C0;
    public int D0;
    public tu2 E0;
    public final int Z;
    public int f0;
    public int v0;
    public int w0;
    public CoordinatorLayout x0;
    public View y0;
    public View z0;

    /* loaded from: classes4.dex */
    public static final class a extends BottomSheetBehavior.g {
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void a(View view, float f) {
            int i;
            cr3.f(view, "bottomSheet");
            ProductionEnv.d("VideoLocalPlay", "slideOffset " + f);
            View findViewById = view.findViewById(R.id.iv_indicator);
            if (findViewById != null) {
                if (f == 0.0f) {
                    i = 4;
                } else {
                    i = 0;
                }
                findViewById.setVisibility(i);
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, int i) {
            View findViewById;
            cr3.f(view, "bottomSheet");
            ProductionEnv.d("VideoLocalPlay", "onStateChanged " + i);
            if (i == 4 && (findViewById = view.findViewById(R.id.iv_indicator)) != null) {
                findViewById.setVisibility(4);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DependBottomSheetBehavior(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.Z = ViewConfiguration.get(context).getScaledTouchSlop();
        a aVar = new a();
        this.C0 = aVar;
        S(aVar);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        cr3.f(coordinatorLayout, "parent");
        cr3.f(view, "child");
        cr3.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getAction() == 0) {
            this.A0 = false;
            this.B0 = coordinatorLayout.F(view, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (view.getVisibility() == 0 && !coordinatorLayout.F(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        float y = motionEvent.getY() - this.f0;
                        if (g0() == 3 || (g0() == 4 && Math.abs(y) > this.Z && y < 0.0f)) {
                            this.A0 = !this.B0;
                        }
                    }
                } else if (this.A0) {
                    if (g0() == 3) {
                        A0(4);
                    } else if (g0() == 4) {
                        A0(3);
                    }
                }
            } else {
                this.v0 = (int) motionEvent.getX();
                this.f0 = (int) motionEvent.getY();
                this.A0 = false;
            }
            if (!this.A0 && !P0(coordinatorLayout, view, motionEvent)) {
                return false;
            }
            return true;
        }
        return P0(coordinatorLayout, view, motionEvent);
    }

    public abstract int L0(CoordinatorLayout coordinatorLayout, View view, View view2);

    public abstract int M0();

    public int N0(CoordinatorLayout coordinatorLayout, View view, View view2) {
        cr3.f(coordinatorLayout, "parent");
        cr3.f(view, "child");
        cr3.f(view2, "dependency");
        return Math.min(this.w0, Math.max(VideoPlayListFragment.q.a(), (coordinatorLayout.getHeight() - view2.getHeight()) - pn2.a(48.0f)));
    }

    public final void O0(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int f0;
        ProductionEnv.d("VideoLocalPlay", "reMeasureHeight");
        if (coordinatorLayout != null && view != null && view2 != null) {
            tu2 tu2Var = this.E0;
            if (tu2Var != null) {
                tu2Var.invoke();
            }
            this.E0 = null;
            if (this.w0 == 0) {
                view.setVisibility(8);
                return;
            }
            u0(false);
            A0(4);
            w0(N0(coordinatorLayout, view, view2));
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (this.w0 > f0() - M0()) {
                f0 = L0(coordinatorLayout, view, view2);
            } else {
                f0 = f0();
            }
            layoutParams.height = f0;
            View findViewById = view.findViewById(R.id.iv_indicator);
            if (findViewById != null) {
                findViewById.setVisibility(4);
            }
            view.setVisibility(0);
        }
    }

    public final boolean P0(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        try {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(motionEvent.getAction() & (-65281));
            return super.D(coordinatorLayout, view, obtain);
        } catch (IllegalArgumentException e) {
            ProductionEnv.throwExceptForDebugging("TouchEventException", e);
            return false;
        }
    }

    public final void Q0(int i) {
        this.w0 = i;
        O0(this.x0, this.y0, this.z0);
    }

    public final void R0(tu2 tu2Var) {
        this.E0 = tu2Var;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        cr3.f(coordinatorLayout, "parent");
        cr3.f(view, "child");
        cr3.f(view2, "dependency");
        this.y0 = view;
        this.x0 = coordinatorLayout;
        if (view2.getId() == R.id.cl_top_content) {
            this.z0 = view2;
            return true;
        }
        return super.e(coordinatorLayout, view, view2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        cr3.f(coordinatorLayout, "parent");
        cr3.f(view, "child");
        cr3.f(view2, "dependency");
        if (view2.getHeight() == this.D0) {
            return super.h(coordinatorLayout, view, view2);
        }
        O0(coordinatorLayout, view, view2);
        this.D0 = view2.getHeight();
        return true;
    }
}
