package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$id;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.b;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import o.a16;
import o.bm0;
import o.cj4;
import o.ct;
import o.ew1;
import o.nj;
import o.rv4;
import o.sj;
import o.sv4;
@Deprecated
/* loaded from: classes2.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect c;
    public final RectF d;
    public final RectF e;
    public final int[] f;
    public float g;
    public float h;

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ View b;
        public final /* synthetic */ View c;

        public a(boolean z, View view, View view2) {
            this.a = z;
            this.b = view;
            this.c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.a) {
                this.b.setVisibility(4);
                this.c.setAlpha(1.0f);
                this.c.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.a) {
                this.b.setVisibility(0);
                this.c.setAlpha(0.0f);
                this.c.setVisibility(4);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ View a;

        public b(View view) {
            this.a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.a.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ com.google.android.material.circularreveal.b a;
        public final /* synthetic */ Drawable b;

        public c(com.google.android.material.circularreveal.b bVar, Drawable drawable) {
            this.a = bVar;
            this.b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.a.setCircularRevealOverlayDrawable(this.b);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends AnimatorListenerAdapter {
        public final /* synthetic */ com.google.android.material.circularreveal.b a;

        public d(com.google.android.material.circularreveal.b bVar) {
            this.a = bVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.e revealInfo = this.a.getRevealInfo();
            revealInfo.c = Float.MAX_VALUE;
            this.a.setRevealInfo(revealInfo);
        }
    }

    /* loaded from: classes2.dex */
    public static class e {
        public rv4 a;
        public a16 b;
    }

    public FabTransformationBehavior() {
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public AnimatorSet J(View view, View view2, boolean z, boolean z2) {
        e e0 = e0(view2.getContext(), z);
        if (z) {
            this.g = view.getTranslationX();
            this.h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        X(view, view2, z, z2, e0, arrayList, arrayList2);
        RectF rectF = this.d;
        c0(view, view2, z, z2, e0, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        W(view, view2, z, e0, arrayList);
        Z(view, view2, z, z2, e0, arrayList, arrayList2);
        Y(view, view2, z, z2, e0, width, height, arrayList, arrayList2);
        V(view, view2, z, z2, e0, arrayList, arrayList2);
        U(view, view2, z, z2, e0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        sj.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i));
        }
        return animatorSet;
    }

    public final ViewGroup K(View view) {
        View findViewById = view.findViewById(R$id.mtrl_child_content_container);
        if (findViewById != null) {
            return f0(findViewById);
        }
        if (!(view instanceof TransformationChildLayout) && !(view instanceof TransformationChildCard)) {
            return f0(view);
        }
        return f0(((ViewGroup) view).getChildAt(0));
    }

    public final void L(View view, e eVar, sv4 sv4Var, sv4 sv4Var2, float f, float f2, float f3, float f4, RectF rectF) {
        float S = S(eVar, sv4Var, f, f3);
        float S2 = S(eVar, sv4Var2, f2, f4);
        Rect rect = this.c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.d;
        rectF2.set(rect);
        RectF rectF3 = this.e;
        T(view, rectF3);
        rectF3.offset(S, S2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    public final void M(View view, RectF rectF) {
        T(view, rectF);
        rectF.offset(this.g, this.h);
    }

    public final Pair N(float f, float f2, boolean z, e eVar) {
        sv4 h;
        sv4 h2;
        int i;
        if (f != 0.0f && f2 != 0.0f) {
            if ((z && f2 < 0.0f) || (!z && i > 0)) {
                h = eVar.a.h("translationXCurveUpwards");
                h2 = eVar.a.h("translationYCurveUpwards");
            } else {
                h = eVar.a.h("translationXCurveDownwards");
                h2 = eVar.a.h("translationYCurveDownwards");
            }
        } else {
            h = eVar.a.h("translationXLinear");
            h2 = eVar.a.h("translationYLinear");
        }
        return new Pair(h, h2);
    }

    public final float O(View view, View view2, a16 a16Var) {
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(-Q(view, view2, a16Var), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    public final float P(View view, View view2, a16 a16Var) {
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(0.0f, -R(view, view2, a16Var));
        return rectF.centerY() - rectF2.top;
    }

    public final float Q(View view, View view2, a16 a16Var) {
        float centerX;
        float centerX2;
        float f;
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        M(view, rectF);
        T(view2, rectF2);
        int i = a16Var.a & 7;
        if (i != 1) {
            if (i != 3) {
                if (i != 5) {
                    f = 0.0f;
                    return f + a16Var.b;
                }
                centerX = rectF2.right;
                centerX2 = rectF.right;
            } else {
                centerX = rectF2.left;
                centerX2 = rectF.left;
            }
        } else {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        }
        f = centerX - centerX2;
        return f + a16Var.b;
    }

    public final float R(View view, View view2, a16 a16Var) {
        float centerY;
        float centerY2;
        float f;
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        M(view, rectF);
        T(view2, rectF2);
        int i = a16Var.a & 112;
        if (i != 16) {
            if (i != 48) {
                if (i != 80) {
                    f = 0.0f;
                    return f + a16Var.c;
                }
                centerY = rectF2.bottom;
                centerY2 = rectF.bottom;
            } else {
                centerY = rectF2.top;
                centerY2 = rectF.top;
            }
        } else {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        }
        f = centerY - centerY2;
        return f + a16Var.c;
    }

    public final float S(e eVar, sv4 sv4Var, float f, float f2) {
        long c2 = sv4Var.c();
        long d2 = sv4Var.d();
        sv4 h = eVar.a.h("expansion");
        return nj.a(f, f2, sv4Var.e().getInterpolation(((float) (((h.c() + h.d()) + 17) - c2)) / ((float) d2)));
    }

    public final void T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public final void U(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2) {
        ViewGroup K;
        ObjectAnimator ofFloat;
        if (!(view2 instanceof ViewGroup)) {
            return;
        }
        if (((view2 instanceof com.google.android.material.circularreveal.b) && CircularRevealHelper.j == 0) || (K = K(view2)) == null) {
            return;
        }
        if (z) {
            if (!z2) {
                bm0.a.set(K, Float.valueOf(0.0f));
            }
            ofFloat = ObjectAnimator.ofFloat(K, bm0.a, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(K, bm0.a, 0.0f);
        }
        eVar.a.h("contentFade").a(ofFloat);
        list.add(ofFloat);
    }

    public final void V(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2) {
        ObjectAnimator ofInt;
        if (!(view2 instanceof com.google.android.material.circularreveal.b)) {
            return;
        }
        com.google.android.material.circularreveal.b bVar = (com.google.android.material.circularreveal.b) view2;
        int d0 = d0(view);
        int i = 16777215 & d0;
        if (z) {
            if (!z2) {
                bVar.setCircularRevealScrimColor(d0);
            }
            ofInt = ObjectAnimator.ofInt(bVar, b.d.a, i);
        } else {
            ofInt = ObjectAnimator.ofInt(bVar, b.d.a, d0);
        }
        ofInt.setEvaluator(ct.b());
        eVar.a.h(TtmlNode.ATTR_TTS_COLOR).a(ofInt);
        list.add(ofInt);
    }

    public final void W(View view, View view2, boolean z, e eVar, List list) {
        float Q = Q(view, view2, eVar.b);
        float R = R(view, view2, eVar.b);
        Pair N = N(Q, R, z, eVar);
        sv4 sv4Var = (sv4) N.first;
        sv4 sv4Var2 = (sv4) N.second;
        Property property = View.TRANSLATION_X;
        if (!z) {
            Q = this.g;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, Q);
        Property property2 = View.TRANSLATION_Y;
        if (!z) {
            R = this.h;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, property2, R);
        sv4Var.a(ofFloat);
        sv4Var2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    public final void X(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2) {
        ObjectAnimator ofFloat;
        float elevation = ViewCompat.getElevation(view2) - ViewCompat.getElevation(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-elevation);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Z, -elevation);
        }
        eVar.a.h("elevation").a(ofFloat);
        list.add(ofFloat);
    }

    public final void Y(View view, View view2, boolean z, boolean z2, e eVar, float f, float f2, List list, List list2) {
        Animator animator;
        if (!(view2 instanceof com.google.android.material.circularreveal.b)) {
            return;
        }
        com.google.android.material.circularreveal.b bVar = (com.google.android.material.circularreveal.b) view2;
        float O = O(view, view2, eVar.b);
        float P = P(view, view2, eVar.b);
        ((FloatingActionButton) view).i(this.c);
        float width = this.c.width() / 2.0f;
        sv4 h = eVar.a.h("expansion");
        if (z) {
            if (!z2) {
                bVar.setRevealInfo(new b.e(O, P, width));
            }
            if (z2) {
                width = bVar.getRevealInfo().c;
            }
            animator = com.google.android.material.circularreveal.a.a(bVar, O, P, cj4.b(O, P, 0.0f, 0.0f, f, f2));
            animator.addListener(new d(bVar));
            b0(view2, h.c(), (int) O, (int) P, width, list);
        } else {
            float f3 = bVar.getRevealInfo().c;
            Animator a2 = com.google.android.material.circularreveal.a.a(bVar, O, P, width);
            int i = (int) O;
            int i2 = (int) P;
            b0(view2, h.c(), i, i2, f3, list);
            a0(view2, h.c(), h.d(), eVar.a.i(), i, i2, width, list);
            animator = a2;
        }
        h.a(animator);
        list.add(animator);
        list2.add(com.google.android.material.circularreveal.a.b(bVar));
    }

    public final void Z(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2) {
        ObjectAnimator ofInt;
        if ((view2 instanceof com.google.android.material.circularreveal.b) && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.b bVar = (com.google.android.material.circularreveal.b) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z) {
                if (!z2) {
                    drawable.setAlpha(255);
                }
                ofInt = ObjectAnimator.ofInt(drawable, ew1.b, 0);
            } else {
                ofInt = ObjectAnimator.ofInt(drawable, ew1.b, 255);
            }
            ofInt.addUpdateListener(new b(view2));
            eVar.a.h("iconFade").a(ofInt);
            list.add(ofInt);
            list2.add(new c(bVar, drawable));
        }
    }

    public final void a0(View view, long j, long j2, long j3, int i, int i2, float f, List list) {
        long j4 = j + j2;
        if (j4 < j3) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(j4);
            createCircularReveal.setDuration(j3 - j4);
            list.add(createCircularReveal);
        }
    }

    public final void b0(View view, long j, int i, int i2, float f, List list) {
        if (j > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j);
            list.add(createCircularReveal);
        }
    }

    public final void c0(View view, View view2, boolean z, boolean z2, e eVar, List list, List list2, RectF rectF) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float Q = Q(view, view2, eVar.b);
        float R = R(view, view2, eVar.b);
        Pair N = N(Q, R, z, eVar);
        sv4 sv4Var = (sv4) N.first;
        sv4 sv4Var2 = (sv4) N.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-Q);
                view2.setTranslationY(-R);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, 0.0f);
            L(view2, eVar, sv4Var, sv4Var2, -Q, -R, 0.0f, 0.0f, rectF);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, View.TRANSLATION_X, -Q);
            ofFloat2 = ObjectAnimator.ofFloat(view2, View.TRANSLATION_Y, -R);
        }
        sv4Var.a(ofFloat);
        sv4Var2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    public final int d0(View view) {
        ColorStateList backgroundTintList = ViewCompat.getBackgroundTintList(view);
        if (backgroundTintList != null) {
            return backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor());
        }
        return 0;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            if (!(view2 instanceof FloatingActionButton)) {
                return false;
            }
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            if (expandedComponentIdHint != 0 && expandedComponentIdHint != view.getId()) {
                return false;
            }
            return true;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    public abstract e e0(Context context, boolean z);

    public final ViewGroup f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.e eVar) {
        if (eVar.h == 0) {
            eVar.h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }
}
