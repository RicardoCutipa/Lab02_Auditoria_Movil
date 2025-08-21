package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import java.util.Map;
import o.b66;
import o.dv8;
import o.jn5;
import o.k88;
import o.l88;
import o.oc5;
import o.sd6;
import o.ys8;
/* loaded from: classes.dex */
public class a extends Transition {
    public static final String[] M = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property N = new b(PointF.class, "boundsOrigin");
    public static final Property O = new c(PointF.class, "topLeft");
    public static final Property P = new d(PointF.class, "bottomRight");
    public static final Property Q = new e(PointF.class, "bottomRight");
    public static final Property R = new f(PointF.class, "topLeft");
    public static final Property S = new g(PointF.class, "position");
    public static sd6 T = new sd6();
    public int[] J = new int[2];
    public boolean K = false;
    public boolean L = false;

    /* renamed from: androidx.transition.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0050a extends AnimatorListenerAdapter {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ BitmapDrawable b;
        public final /* synthetic */ View c;
        public final /* synthetic */ float d;

        public C0050a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            this.a = viewGroup;
            this.b = bitmapDrawable;
            this.c = view;
            this.d = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            dv8.b(this.a).b(this.b);
            dv8.g(this.c, this.d);
        }
    }

    /* loaded from: classes.dex */
    public class b extends Property {
        public Rect a;

        public b(Class cls, String str) {
            super(cls, str);
            this.a = new Rect();
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.a);
            Rect rect = this.a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.a);
            this.a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.a);
        }
    }

    /* loaded from: classes.dex */
    public class c extends Property {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    /* loaded from: classes.dex */
    public class d extends Property {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* loaded from: classes.dex */
    public class e extends Property {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            dv8.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* loaded from: classes.dex */
    public class f extends Property {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            dv8.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* loaded from: classes.dex */
    public class g extends Property {
        public g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            dv8.f(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* loaded from: classes.dex */
    public class h extends AnimatorListenerAdapter {
        public final /* synthetic */ k a;
        private k mViewBounds;

        public h(k kVar) {
            this.a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* loaded from: classes.dex */
    public class i extends AnimatorListenerAdapter {
        public boolean a;
        public final /* synthetic */ View b;
        public final /* synthetic */ Rect c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int g;

        public i(View view, Rect rect, int i, int i2, int i3, int i4) {
            this.b = view;
            this.c = rect;
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.a) {
                ViewCompat.setClipBounds(this.b, this.c);
                dv8.f(this.b, this.d, this.e, this.f, this.g);
            }
        }
    }

    /* loaded from: classes.dex */
    public class j extends androidx.transition.d {
        public boolean a = false;
        public final /* synthetic */ ViewGroup b;

        public j(ViewGroup viewGroup) {
            this.b = viewGroup;
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void a(Transition transition) {
            ys8.c(this.b, true);
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void c(Transition transition) {
            ys8.c(this.b, false);
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void d(Transition transition) {
            if (!this.a) {
                ys8.c(this.b, false);
            }
            transition.P(this);
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void e(Transition transition) {
            ys8.c(this.b, false);
            this.a = true;
        }
    }

    /* loaded from: classes.dex */
    public static class k {
        public int a;
        public int b;
        public int c;
        public int d;
        public View e;
        public int f;
        public int g;

        public k(View view) {
            this.e = view;
        }

        public void a(PointF pointF) {
            this.c = Math.round(pointF.x);
            this.d = Math.round(pointF.y);
            int i = this.g + 1;
            this.g = i;
            if (this.f == i) {
                b();
            }
        }

        public final void b() {
            dv8.f(this.e, this.a, this.b, this.c, this.d);
            this.f = 0;
            this.g = 0;
        }

        public void c(PointF pointF) {
            this.a = Math.round(pointF.x);
            this.b = Math.round(pointF.y);
            int i = this.f + 1;
            this.f = i;
            if (i == this.g) {
                b();
            }
        }
    }

    @Override // androidx.transition.Transition
    public String[] D() {
        return M;
    }

    public final void c0(l88 l88Var) {
        View view = l88Var.b;
        if (ViewCompat.isLaidOut(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            l88Var.a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            l88Var.a.put("android:changeBounds:parent", l88Var.b.getParent());
            if (this.L) {
                l88Var.b.getLocationInWindow(this.J);
                l88Var.a.put("android:changeBounds:windowX", Integer.valueOf(this.J[0]));
                l88Var.a.put("android:changeBounds:windowY", Integer.valueOf(this.J[1]));
            }
            if (this.K) {
                l88Var.a.put("android:changeBounds:clip", ViewCompat.getClipBounds(view));
            }
        }
    }

    public final boolean d0(View view, View view2) {
        if (!this.L) {
            return true;
        }
        l88 t = t(view, true);
        if (t == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == t.b) {
            return true;
        }
        return false;
    }

    @Override // androidx.transition.Transition
    public void g(l88 l88Var) {
        c0(l88Var);
    }

    @Override // androidx.transition.Transition
    public void j(l88 l88Var) {
        c0(l88Var);
    }

    @Override // androidx.transition.Transition
    public Animator n(ViewGroup viewGroup, l88 l88Var, l88 l88Var2) {
        int i2;
        View view;
        ObjectAnimator a;
        int i3;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator c2;
        if (l88Var == null || l88Var2 == null) {
            return null;
        }
        Map map = l88Var.a;
        Map map2 = l88Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = l88Var2.b;
        if (d0(viewGroup2, viewGroup3)) {
            Rect rect2 = (Rect) l88Var.a.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) l88Var2.a.get("android:changeBounds:bounds");
            int i4 = rect2.left;
            int i5 = rect3.left;
            int i6 = rect2.top;
            int i7 = rect3.top;
            int i8 = rect2.right;
            int i9 = rect3.right;
            int i10 = rect2.bottom;
            int i11 = rect3.bottom;
            int i12 = i8 - i4;
            int i13 = i10 - i6;
            int i14 = i9 - i5;
            int i15 = i11 - i7;
            Rect rect4 = (Rect) l88Var.a.get("android:changeBounds:clip");
            Rect rect5 = (Rect) l88Var2.a.get("android:changeBounds:clip");
            if ((i12 != 0 && i13 != 0) || (i14 != 0 && i15 != 0)) {
                if (i4 == i5 && i6 == i7) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                if (i8 != i9 || i10 != i11) {
                    i2++;
                }
            } else {
                i2 = 0;
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i2++;
            }
            if (i2 > 0) {
                if (!this.K) {
                    view = view2;
                    dv8.f(view, i4, i6, i8, i10);
                    if (i2 == 2) {
                        if (i12 == i14 && i13 == i15) {
                            c2 = oc5.a(view, S, v().a(i4, i6, i5, i7));
                        } else {
                            k kVar = new k(view);
                            ObjectAnimator a2 = oc5.a(kVar, O, v().a(i4, i6, i5, i7));
                            ObjectAnimator a3 = oc5.a(kVar, P, v().a(i8, i10, i9, i11));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(a2, a3);
                            animatorSet.addListener(new h(kVar));
                            c2 = animatorSet;
                        }
                    } else if (i4 == i5 && i6 == i7) {
                        c2 = oc5.a(view, Q, v().a(i8, i10, i9, i11));
                    } else {
                        c2 = oc5.a(view, R, v().a(i4, i6, i5, i7));
                    }
                } else {
                    view = view2;
                    dv8.f(view, i4, i6, Math.max(i12, i14) + i4, Math.max(i13, i15) + i6);
                    if (i4 == i5 && i6 == i7) {
                        a = null;
                    } else {
                        a = oc5.a(view, S, v().a(i4, i6, i5, i7));
                    }
                    if (rect4 == null) {
                        i3 = 0;
                        rect4 = new Rect(0, 0, i12, i13);
                    } else {
                        i3 = 0;
                    }
                    if (rect5 == null) {
                        rect = new Rect(i3, i3, i14, i15);
                    } else {
                        rect = rect5;
                    }
                    if (!rect4.equals(rect)) {
                        ViewCompat.setClipBounds(view, rect4);
                        sd6 sd6Var = T;
                        Object[] objArr = new Object[2];
                        objArr[i3] = rect4;
                        objArr[1] = rect;
                        ObjectAnimator ofObject = ObjectAnimator.ofObject(view, "clipBounds", sd6Var, objArr);
                        ofObject.addListener(new i(view, rect5, i5, i7, i9, i11));
                        objectAnimator = ofObject;
                    } else {
                        objectAnimator = null;
                    }
                    c2 = k88.c(a, objectAnimator);
                }
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    ys8.c(viewGroup4, true);
                    a(new j(viewGroup4));
                }
                return c2;
            }
            return null;
        }
        int intValue = ((Integer) l88Var.a.get("android:changeBounds:windowX")).intValue();
        int intValue2 = ((Integer) l88Var.a.get("android:changeBounds:windowY")).intValue();
        int intValue3 = ((Integer) l88Var2.a.get("android:changeBounds:windowX")).intValue();
        int intValue4 = ((Integer) l88Var2.a.get("android:changeBounds:windowY")).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup.getLocationInWindow(this.J);
        Bitmap createBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
        view2.draw(new Canvas(createBitmap));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        float c3 = dv8.c(view2);
        dv8.g(view2, 0.0f);
        dv8.b(viewGroup).a(bitmapDrawable);
        jn5 v = v();
        int[] iArr = this.J;
        int i16 = iArr[0];
        int i17 = iArr[1];
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, b66.a(N, v.a(intValue - i16, intValue2 - i17, intValue3 - i16, intValue4 - i17)));
        ofPropertyValuesHolder.addListener(new C0050a(viewGroup, bitmapDrawable, view2, c3));
        return ofPropertyValuesHolder;
    }
}
