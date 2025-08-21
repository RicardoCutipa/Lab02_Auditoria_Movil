package o;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import androidx.legacy.widget.Space;
import androidx.viewpager.widget.ViewPager;
import java.util.LinkedList;
/* loaded from: classes3.dex */
public class df6 implements cf6, v51, ValueAnimator.AnimatorUpdateListener {
    public View a;
    public View b;
    public View c;
    public View d;
    public View e;
    public int f = 0;
    public boolean g = true;
    public boolean h = true;
    public cw6 i = new cw6();

    public df6(View view) {
        this.c = view;
        this.b = view;
        this.a = view;
    }

    @Override // o.cf6
    public void a(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.a.getLeft(), -this.a.getTop());
        View view = this.c;
        View view2 = this.a;
        if (view != view2) {
            this.c = l(view2, pointF, view);
        }
        if (this.c == this.a) {
            this.i.a = null;
        } else {
            this.i.a = pointF;
        }
    }

    @Override // o.cf6
    public void b(boolean z) {
        this.i.c = z;
    }

    @Override // o.cf6
    public ValueAnimator.AnimatorUpdateListener c(int i) {
        View view = this.c;
        if (view != null && i != 0) {
            if ((i < 0 && me7.c(view, 1)) || (i > 0 && me7.c(this.c, -1))) {
                this.f = i;
                return this;
            }
            return null;
        }
        return null;
    }

    @Override // o.cf6
    public void d(hf6 hf6Var, View view, View view2) {
        k(this.a, hf6Var);
        if (view != null || view2 != null) {
            this.d = view;
            this.e = view2;
            FrameLayout frameLayout = new FrameLayout(this.a.getContext());
            int indexOfChild = hf6Var.i().getLayout().indexOfChild(this.a);
            hf6Var.i().getLayout().removeView(this.a);
            frameLayout.addView(this.a, 0, new ViewGroup.LayoutParams(-1, -1));
            hf6Var.i().getLayout().addView(frameLayout, indexOfChild, this.a.getLayoutParams());
            this.a = frameLayout;
            if (view != null) {
                view.setTag("fixed-top");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                int indexOfChild2 = viewGroup.indexOfChild(view);
                viewGroup.removeView(view);
                layoutParams.height = me7.i(view);
                viewGroup.addView(new Space(this.a.getContext()), indexOfChild2, layoutParams);
                frameLayout.addView(view, 1, layoutParams);
            }
            if (view2 != null) {
                view2.setTag("fixed-bottom");
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                int indexOfChild3 = viewGroup2.indexOfChild(view2);
                viewGroup2.removeView(view2);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
                layoutParams2.height = me7.i(view2);
                viewGroup2.addView(new Space(this.a.getContext()), indexOfChild3, layoutParams2);
                layoutParams3.gravity = 80;
                frameLayout.addView(view2, 1, layoutParams3);
            }
        }
    }

    @Override // o.cf6
    public void e(bw6 bw6Var) {
        if (bw6Var instanceof cw6) {
            this.i = (cw6) bw6Var;
        } else {
            this.i.b = bw6Var;
        }
    }

    @Override // o.cf6
    public View f() {
        return this.c;
    }

    @Override // o.cf6
    public boolean g() {
        if (this.g && this.i.a(this.a)) {
            return true;
        }
        return false;
    }

    @Override // o.cf6
    public View getView() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // o.cf6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3 = -1
            if (r7 == r3) goto L21
            android.view.View r4 = r5.b
            android.view.View r7 = r4.findViewById(r7)
            if (r7 == 0) goto L21
            if (r6 <= 0) goto L16
            float r4 = (float) r6
            r7.setTranslationY(r4)
            r7 = 1
            goto L22
        L16:
            float r4 = r7.getTranslationY()
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L21
            r7.setTranslationY(r1)
        L21:
            r7 = 0
        L22:
            if (r8 == r3) goto L3e
            android.view.View r3 = r5.b
            android.view.View r8 = r3.findViewById(r8)
            if (r8 == 0) goto L3e
            if (r6 >= 0) goto L33
            float r7 = (float) r6
            r8.setTranslationY(r7)
            goto L3f
        L33:
            float r0 = r8.getTranslationY()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L3e
            r8.setTranslationY(r1)
        L3e:
            r0 = r7
        L3f:
            if (r0 != 0) goto L48
            android.view.View r7 = r5.b
            float r8 = (float) r6
            r7.setTranslationY(r8)
            goto L4d
        L48:
            android.view.View r7 = r5.b
            r7.setTranslationY(r1)
        L4d:
            android.view.View r7 = r5.d
            if (r7 == 0) goto L59
            int r8 = java.lang.Math.max(r2, r6)
            float r8 = (float) r8
            r7.setTranslationY(r8)
        L59:
            android.view.View r7 = r5.e
            if (r7 == 0) goto L65
            int r6 = java.lang.Math.min(r2, r6)
            float r6 = (float) r6
            r7.setTranslationY(r6)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.df6.h(int, int, int):void");
    }

    @Override // o.cf6
    public boolean i() {
        if (this.h && this.i.b(this.a)) {
            return true;
        }
        return false;
    }

    @Override // o.v51
    public void j(boolean z, boolean z2) {
        this.g = z;
        this.h = z2;
    }

    public void k(View view, hf6 hf6Var) {
        boolean z;
        boolean isInEditMode = this.a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof z25) || (view2 instanceof v25))) {
                break;
            }
            if (view2 == null) {
                z = true;
            } else {
                z = false;
            }
            view = m(view, z);
            if (view == view2) {
                break;
            }
            if (!isInEditMode) {
                yk1.a(view, hf6Var, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.c = view2;
        }
    }

    public View l(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (me7.h(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ((childAt instanceof ViewPager) || !me7.f(childAt)) {
                        pointF.offset(pointF2.x, pointF2.y);
                        View l = l(childAt, pointF, view2);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return l;
                    }
                    return childAt;
                }
            }
        }
        return view2;
    }

    public View m(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && me7.f(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        linkedList.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        if (view2 != null) {
            return view2;
        }
        return view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (intValue - this.f) * this.c.getScaleY();
            View view = this.c;
            if (view instanceof AbsListView) {
                me7.k((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f = intValue;
    }
}
