package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.a;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$id;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import o.by3;
import o.fy3;
import o.n02;
import o.ov4;
import o.wd1;
import o.zx3;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class c {
    public static String w = "ViewTransition";
    public int a;
    public int e;
    public fy3 f;
    public a.C0008a g;
    public int j;
    public String k;

    /* renamed from: o  reason: collision with root package name */
    public Context f30o;
    public int b = -1;
    public boolean c = false;
    public int d = 0;
    public int h = -1;
    public int i = -1;
    public int l = 0;
    public String m = null;
    public int n = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;
    public int v = -1;

    /* loaded from: classes.dex */
    public class a implements Interpolator {
        public final /* synthetic */ n02 a;

        public a(n02 n02Var) {
            this.a = n02Var;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.a.a(f);
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public final int a;
        public final int b;
        public long c;
        public ov4 d;
        public int e;
        public int f;
        public d h;
        public Interpolator i;
        public float k;
        public float l;
        public long m;

        /* renamed from: o  reason: collision with root package name */
        public boolean f31o;
        public by3 g = new by3();
        public boolean j = false;
        public Rect n = new Rect();

        public b(d dVar, ov4 ov4Var, int i, int i2, int i3, Interpolator interpolator, int i4, int i5) {
            float f;
            this.f31o = false;
            this.h = dVar;
            this.d = ov4Var;
            this.e = i;
            this.f = i2;
            long nanoTime = System.nanoTime();
            this.c = nanoTime;
            this.m = nanoTime;
            this.h.b(this);
            this.i = interpolator;
            this.a = i4;
            this.b = i5;
            if (i3 == 3) {
                this.f31o = true;
            }
            if (i == 0) {
                f = Float.MAX_VALUE;
            } else {
                f = 1.0f / i;
            }
            this.l = f;
            a();
        }

        public void a() {
            if (this.j) {
                c();
            } else {
                b();
            }
        }

        public void b() {
            float interpolation;
            long nanoTime = System.nanoTime();
            this.m = nanoTime;
            float f = this.k + (((float) ((nanoTime - this.m) * 1.0E-6d)) * this.l);
            this.k = f;
            if (f >= 1.0f) {
                this.k = 1.0f;
            }
            Interpolator interpolator = this.i;
            if (interpolator == null) {
                interpolation = this.k;
            } else {
                interpolation = interpolator.getInterpolation(this.k);
            }
            float f2 = interpolation;
            ov4 ov4Var = this.d;
            boolean x = ov4Var.x(ov4Var.b, f2, nanoTime, this.g);
            if (this.k >= 1.0f) {
                if (this.a != -1) {
                    this.d.v().setTag(this.a, Long.valueOf(System.nanoTime()));
                }
                if (this.b != -1) {
                    this.d.v().setTag(this.b, null);
                }
                if (!this.f31o) {
                    this.h.g(this);
                }
            }
            if (this.k < 1.0f || x) {
                this.h.e();
            }
        }

        public void c() {
            float interpolation;
            long nanoTime = System.nanoTime();
            this.m = nanoTime;
            float f = this.k - (((float) ((nanoTime - this.m) * 1.0E-6d)) * this.l);
            this.k = f;
            if (f < 0.0f) {
                this.k = 0.0f;
            }
            Interpolator interpolator = this.i;
            if (interpolator == null) {
                interpolation = this.k;
            } else {
                interpolation = interpolator.getInterpolation(this.k);
            }
            float f2 = interpolation;
            ov4 ov4Var = this.d;
            boolean x = ov4Var.x(ov4Var.b, f2, nanoTime, this.g);
            if (this.k <= 0.0f) {
                if (this.a != -1) {
                    this.d.v().setTag(this.a, Long.valueOf(System.nanoTime()));
                }
                if (this.b != -1) {
                    this.d.v().setTag(this.b, null);
                }
                this.h.g(this);
            }
            if (this.k > 0.0f || x) {
                this.h.e();
            }
        }

        public void d(int i, float f, float f2) {
            if (i != 1) {
                if (i == 2) {
                    this.d.v().getHitRect(this.n);
                    if (!this.n.contains((int) f, (int) f2) && !this.j) {
                        e(true);
                    }
                }
            } else if (!this.j) {
                e(true);
            }
        }

        public void e(boolean z) {
            int i;
            float f;
            this.j = z;
            if (z && (i = this.f) != -1) {
                if (i == 0) {
                    f = Float.MAX_VALUE;
                } else {
                    f = 1.0f / i;
                }
                this.l = f;
            }
            this.h.e();
            this.m = System.nanoTime();
        }
    }

    public c(Context context, XmlPullParser xmlPullParser) {
        char c;
        this.f30o = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType != 3) {
                        continue;
                    } else if ("ViewTransition".equals(xmlPullParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (name.equals("ConstraintOverride")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case 366511058:
                            if (name.equals("CustomMethod")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1791837707:
                            if (name.equals("CustomAttribute")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    if (c != 0) {
                        if (c != 1) {
                            if (c != 2) {
                                if (c != 3 && c != 4) {
                                    String str = w;
                                    Log.e(str, wd1.a() + " unknown tag " + name);
                                    String str2 = w;
                                    Log.e(str2, ".xml:" + xmlPullParser.getLineNumber());
                                } else {
                                    ConstraintAttribute.i(context, xmlPullParser, this.g.g);
                                }
                            } else {
                                this.g = androidx.constraintlayout.widget.a.m(context, xmlPullParser);
                            }
                        } else {
                            this.f = new fy3(context, xmlPullParser);
                        }
                    } else {
                        l(context, xmlPullParser);
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public void b(d dVar, MotionLayout motionLayout, View view) {
        ov4 ov4Var = new ov4(view);
        ov4Var.A(view);
        this.f.a(ov4Var);
        ov4Var.H(motionLayout.getWidth(), motionLayout.getHeight(), this.h, System.nanoTime());
        new b(dVar, ov4Var, this.h, this.i, this.b, f(motionLayout.getContext()), this.p, this.q);
    }

    public void c(d dVar, MotionLayout motionLayout, int i, androidx.constraintlayout.widget.a aVar, final View... viewArr) {
        int[] constraintSetIds;
        if (this.c) {
            return;
        }
        int i2 = this.e;
        if (i2 == 2) {
            b(dVar, motionLayout, viewArr[0]);
            return;
        }
        if (i2 == 1) {
            for (int i3 : motionLayout.getConstraintSetIds()) {
                if (i3 != i) {
                    androidx.constraintlayout.widget.a X0 = motionLayout.X0(i3);
                    for (View view : viewArr) {
                        a.C0008a x = X0.x(view.getId());
                        a.C0008a c0008a = this.g;
                        if (c0008a != null) {
                            c0008a.d(x);
                            x.g.putAll(this.g.g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.a aVar2 = new androidx.constraintlayout.widget.a();
        aVar2.q(aVar);
        for (View view2 : viewArr) {
            a.C0008a x2 = aVar2.x(view2.getId());
            a.C0008a c0008a2 = this.g;
            if (c0008a2 != null) {
                c0008a2.d(x2);
                x2.g.putAll(this.g.g);
            }
        }
        motionLayout.t1(i, aVar2);
        int i4 = R$id.view_transition;
        motionLayout.t1(i4, aVar);
        motionLayout.setState(i4, -1, -1);
        a.b bVar = new a.b(-1, motionLayout.z, i4, i);
        for (View view3 : viewArr) {
            n(bVar, view3);
        }
        motionLayout.setTransition(bVar);
        motionLayout.n1(new Runnable() { // from class: o.uu8
            @Override // java.lang.Runnable
            public final void run() {
                androidx.constraintlayout.motion.widget.c.this.j(viewArr);
            }
        });
    }

    public boolean d(View view) {
        boolean z;
        boolean z2;
        int i = this.r;
        if (i == -1 || view.getTag(i) != null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = this.s;
        if (i2 == -1 || view.getTag(i2) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    public int e() {
        return this.a;
    }

    public Interpolator f(Context context) {
        int i = this.l;
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        return null;
                                    }
                                    return new AnticipateInterpolator();
                                }
                                return new OvershootInterpolator();
                            }
                            return new BounceInterpolator();
                        }
                        return new DecelerateInterpolator();
                    }
                    return new AccelerateInterpolator();
                }
                return new AccelerateDecelerateInterpolator();
            }
            return new a(n02.c(this.m));
        }
        return AnimationUtils.loadInterpolator(context, this.n);
    }

    public int g() {
        return this.t;
    }

    public int h() {
        return this.u;
    }

    public int i() {
        return this.b;
    }

    public final /* synthetic */ void j(View[] viewArr) {
        if (this.p != -1) {
            for (View view : viewArr) {
                view.setTag(this.p, Long.valueOf(System.nanoTime()));
            }
        }
        if (this.q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(this.q, null);
            }
        }
    }

    public boolean k(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.j == -1 && this.k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.j) {
            return true;
        }
        if (this.k == null || !(view.getLayoutParams() instanceof ConstraintLayout.b) || (str = ((ConstraintLayout.b) view.getLayoutParams()).b0) == null || !str.matches(this.k)) {
            return false;
        }
        return true;
    }

    public final void l(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.ViewTransition);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == R$styleable.ViewTransition_android_id) {
                this.a = obtainStyledAttributes.getResourceId(index, this.a);
            } else if (index == R$styleable.ViewTransition_motionTarget) {
                if (MotionLayout.x1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.j);
                    this.j = resourceId;
                    if (resourceId == -1) {
                        this.k = obtainStyledAttributes.getString(index);
                    }
                } else if (obtainStyledAttributes.peekValue(index).type == 3) {
                    this.k = obtainStyledAttributes.getString(index);
                } else {
                    this.j = obtainStyledAttributes.getResourceId(index, this.j);
                }
            } else if (index == R$styleable.ViewTransition_onStateTransition) {
                this.b = obtainStyledAttributes.getInt(index, this.b);
            } else if (index == R$styleable.ViewTransition_transitionDisable) {
                this.c = obtainStyledAttributes.getBoolean(index, this.c);
            } else if (index == R$styleable.ViewTransition_pathMotionArc) {
                this.d = obtainStyledAttributes.getInt(index, this.d);
            } else if (index == R$styleable.ViewTransition_duration) {
                this.h = obtainStyledAttributes.getInt(index, this.h);
            } else if (index == R$styleable.ViewTransition_upDuration) {
                this.i = obtainStyledAttributes.getInt(index, this.i);
            } else if (index == R$styleable.ViewTransition_viewTransitionMode) {
                this.e = obtainStyledAttributes.getInt(index, this.e);
            } else if (index == R$styleable.ViewTransition_motionInterpolator) {
                int i2 = obtainStyledAttributes.peekValue(index).type;
                if (i2 == 1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                    this.n = resourceId2;
                    if (resourceId2 != -1) {
                        this.l = -2;
                    }
                } else if (i2 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.m = string;
                    if (string != null && string.indexOf("/") > 0) {
                        this.n = obtainStyledAttributes.getResourceId(index, -1);
                        this.l = -2;
                    } else {
                        this.l = -1;
                    }
                } else {
                    this.l = obtainStyledAttributes.getInteger(index, this.l);
                }
            } else if (index == R$styleable.ViewTransition_setsTag) {
                this.p = obtainStyledAttributes.getResourceId(index, this.p);
            } else if (index == R$styleable.ViewTransition_clearsTag) {
                this.q = obtainStyledAttributes.getResourceId(index, this.q);
            } else if (index == R$styleable.ViewTransition_ifTagSet) {
                this.r = obtainStyledAttributes.getResourceId(index, this.r);
            } else if (index == R$styleable.ViewTransition_ifTagNotSet) {
                this.s = obtainStyledAttributes.getResourceId(index, this.s);
            } else if (index == R$styleable.ViewTransition_SharedValueId) {
                this.u = obtainStyledAttributes.getResourceId(index, this.u);
            } else if (index == R$styleable.ViewTransition_SharedValue) {
                this.t = obtainStyledAttributes.getInteger(index, this.t);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public boolean m(int i) {
        int i2 = this.b;
        if (i2 == 1) {
            if (i != 0) {
                return false;
            }
            return true;
        } else if (i2 == 2) {
            if (i != 1) {
                return false;
            }
            return true;
        } else if (i2 != 3 || i != 0) {
            return false;
        } else {
            return true;
        }
    }

    public final void n(a.b bVar, View view) {
        int i = this.h;
        if (i != -1) {
            bVar.E(i);
        }
        bVar.H(this.d);
        bVar.F(this.l, this.m, this.n);
        int id = view.getId();
        fy3 fy3Var = this.f;
        if (fy3Var != null) {
            ArrayList d = fy3Var.d(-1);
            fy3 fy3Var2 = new fy3();
            Iterator it2 = d.iterator();
            while (it2.hasNext()) {
                fy3Var2.c(((zx3) it2.next()).clone().i(id));
            }
            bVar.t(fy3Var2);
        }
    }

    public String toString() {
        return "ViewTransition(" + wd1.c(this.f30o, this.a) + ")";
    }
}
