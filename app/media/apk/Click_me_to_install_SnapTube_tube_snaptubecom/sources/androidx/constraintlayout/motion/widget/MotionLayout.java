package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.motion.widget.a;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R$styleable;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import o.by3;
import o.e31;
import o.kn7;
import o.ov4;
import o.pv4;
import o.t23;
import o.u23;
import o.wd1;
import o.wo7;
import o.xk1;
import o.y25;
/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements y25 {
    public static boolean x1;
    public Interpolator A;
    public int A0;
    public Interpolator B;
    public int B0;
    public float C;
    public int C0;
    public int D;
    public int D0;
    public int E;
    public boolean E0;
    public int F;
    public float F0;
    public int G;
    public float G0;
    public int H;
    public long H0;
    public boolean I;
    public float I0;
    public HashMap J;
    public boolean J0;
    public long K;
    public ArrayList K0;
    public float L;
    public ArrayList L0;
    public float M;
    public ArrayList M0;
    public float N;
    public CopyOnWriteArrayList N0;
    public long O;
    public int O0;
    public float P;
    public long P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public boolean S;
    public float S0;
    public j T;
    public boolean T0;
    public float U;
    public boolean U0;
    public float V;
    public int V0;
    public int W;
    public int W0;
    public int X0;
    public int Y0;
    public int Z0;
    public int a1;
    public float b1;
    public by3 c1;
    public boolean d1;
    public i e1;
    public e f0;
    public Runnable f1;
    public int[] g1;
    public int h1;
    public boolean i1;
    public int j1;
    public HashMap k1;
    public int l1;
    public int m1;
    public int n1;
    public Rect o1;
    public boolean p1;
    public TransitionState q1;
    public f r1;
    public boolean s1;
    public RectF t1;
    public View u1;
    public boolean v0;
    public Matrix v1;
    public wo7 w0;
    public ArrayList w1;
    public d x0;
    public xk1 y0;
    public androidx.constraintlayout.motion.widget.a z;
    public boolean z0;

    /* loaded from: classes.dex */
    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setNestedScrollingEnabled(true);
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.e1.a();
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TransitionState.values().length];
            a = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class d extends pv4 {
        public float a = 0.0f;
        public float b = 0.0f;
        public float c;

        public d() {
        }

        @Override // o.pv4
        public float a() {
            return MotionLayout.this.C;
        }

        public void b(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            float f3;
            float f4 = this.a;
            if (f4 > 0.0f) {
                float f5 = this.c;
                if (f4 / f5 < f) {
                    f = f4 / f5;
                }
                MotionLayout.this.C = f4 - (f5 * f);
                f2 = (f4 * f) - (((f5 * f) * f) / 2.0f);
                f3 = this.b;
            } else {
                float f6 = this.c;
                if ((-f4) / f6 < f) {
                    f = (-f4) / f6;
                }
                MotionLayout.this.C = (f6 * f) + f4;
                f2 = (f4 * f) + (((f6 * f) * f) / 2.0f);
                f3 = this.b;
            }
            return f2 + f3;
        }
    }

    /* loaded from: classes.dex */
    public class e {
        public float[] a;
        public int[] b;
        public float[] c;
        public Path d;
        public Paint e;
        public Paint f;
        public Paint g;
        public Paint h;
        public Paint i;
        public float[] j;
        public DashPathEffect p;
        public int q;
        public int t;
        public final int k = -21965;
        public final int l = -2067046;
        public final int m = -13391360;
        public final int n = 1996488704;

        /* renamed from: o  reason: collision with root package name */
        public final int f26o = 10;
        public Rect r = new Rect();
        public boolean s = false;

        public e() {
            this.t = 1;
            Paint paint = new Paint();
            this.e = paint;
            paint.setAntiAlias(true);
            this.e.setColor(-21965);
            this.e.setStrokeWidth(2.0f);
            Paint paint2 = this.e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f = paint3;
            paint3.setAntiAlias(true);
            this.f.setColor(-2067046);
            this.f.setStrokeWidth(2.0f);
            this.f.setStyle(style);
            Paint paint4 = new Paint();
            this.g = paint4;
            paint4.setAntiAlias(true);
            this.g.setColor(-13391360);
            this.g.setStrokeWidth(2.0f);
            this.g.setStyle(style);
            Paint paint5 = new Paint();
            this.h = paint5;
            paint5.setAntiAlias(true);
            this.h.setColor(-13391360);
            this.h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.j = new float[8];
            Paint paint6 = new Paint();
            this.i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.p = dashPathEffect;
            this.g.setPathEffect(dashPathEffect);
            this.c = new float[100];
            this.b = new int[50];
            if (this.s) {
                this.e.setStrokeWidth(8.0f);
                this.i.setStrokeWidth(8.0f);
                this.f.setStrokeWidth(8.0f);
                this.t = 4;
            }
        }

        public void a(Canvas canvas, HashMap hashMap, int i, int i2) {
            if (hashMap != null && hashMap.size() != 0) {
                canvas.save();
                if (!MotionLayout.this.isInEditMode() && (i2 & 1) == 2) {
                    String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.F) + ":" + MotionLayout.this.getProgress();
                    canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.h);
                    canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.e);
                }
                for (ov4 ov4Var : hashMap.values()) {
                    int m = ov4Var.m();
                    if (i2 > 0 && m == 0) {
                        m = 1;
                    }
                    if (m != 0) {
                        this.q = ov4Var.c(this.c, this.b);
                        if (m >= 1) {
                            int i3 = i / 16;
                            float[] fArr = this.a;
                            if (fArr == null || fArr.length != i3 * 2) {
                                this.a = new float[i3 * 2];
                                this.d = new Path();
                            }
                            int i4 = this.t;
                            canvas.translate(i4, i4);
                            this.e.setColor(1996488704);
                            this.i.setColor(1996488704);
                            this.f.setColor(1996488704);
                            this.g.setColor(1996488704);
                            ov4Var.d(this.a, i3);
                            b(canvas, m, this.q, ov4Var);
                            this.e.setColor(-21965);
                            this.f.setColor(-2067046);
                            this.i.setColor(-2067046);
                            this.g.setColor(-13391360);
                            int i5 = this.t;
                            canvas.translate(-i5, -i5);
                            b(canvas, m, this.q, ov4Var);
                            if (m == 5) {
                                j(canvas, ov4Var);
                            }
                        }
                    }
                }
                canvas.restore();
            }
        }

        public void b(Canvas canvas, int i, int i2, ov4 ov4Var) {
            if (i == 4) {
                d(canvas);
            }
            if (i == 2) {
                g(canvas);
            }
            if (i == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i, i2, ov4Var);
        }

        public final void c(Canvas canvas) {
            canvas.drawLines(this.a, this.e);
        }

        public final void d(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.q; i++) {
                int i2 = this.b[i];
                if (i2 == 1) {
                    z = true;
                }
                if (i2 == 0) {
                    z2 = true;
                }
            }
            if (z) {
                g(canvas);
            }
            if (z2) {
                e(canvas);
            }
        }

        public final void e(Canvas canvas) {
            float[] fArr = this.a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.g);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.g);
        }

        public final void f(Canvas canvas, float f, float f2) {
            float[] fArr = this.a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float min = Math.min(f3, f5);
            float max = Math.max(f4, f6);
            float min2 = f - Math.min(f3, f5);
            float max2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
            l(str, this.h);
            canvas.drawText(str, ((min2 / 2.0f) - (this.r.width() / 2)) + min, f2 - 20.0f, this.h);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.g);
            String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
            l(str2, this.h);
            canvas.drawText(str2, f + 5.0f, max - ((max2 / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.g);
        }

        public final void g(Canvas canvas) {
            float[] fArr = this.a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.g);
        }

        public final void h(Canvas canvas, float f, float f2) {
            float[] fArr = this.a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f - f3) * f7) + ((f2 - f4) * f8)) / (hypot * hypot);
            float f10 = f3 + (f7 * f9);
            float f11 = f4 + (f9 * f8);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float hypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            String str = "" + (((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
            l(str, this.h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.r.width() / 2), -20.0f, this.h);
            canvas.drawLine(f, f2, f10, f11, this.g);
        }

        public final void i(Canvas canvas, float f, float f2, int i, int i2) {
            String str = "" + (((int) ((((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i)) + 0.5d)) / 100.0f);
            l(str, this.h);
            canvas.drawText(str, ((f / 2.0f) - (this.r.width() / 2)) + 0.0f, f2 - 20.0f, this.h);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.g);
            String str2 = "" + (((int) ((((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2)) + 0.5d)) / 100.0f);
            l(str2, this.h);
            canvas.drawText(str2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.g);
        }

        public final void j(Canvas canvas, ov4 ov4Var) {
            this.d.reset();
            for (int i = 0; i <= 50; i++) {
                ov4Var.e(i / 50, this.j, 0);
                Path path = this.d;
                float[] fArr = this.j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.d;
                float[] fArr2 = this.j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.d;
                float[] fArr3 = this.j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.d;
                float[] fArr4 = this.j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.d.close();
            }
            this.e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.d, this.e);
            canvas.translate(-2.0f, -2.0f);
            this.e.setColor(-65536);
            canvas.drawPath(this.d, this.e);
        }

        public final void k(Canvas canvas, int i, int i2, ov4 ov4Var) {
            int i3;
            int i4;
            float f;
            float f2;
            View view = ov4Var.b;
            if (view != null) {
                i3 = view.getWidth();
                i4 = ov4Var.b.getHeight();
            } else {
                i3 = 0;
                i4 = 0;
            }
            for (int i5 = 1; i5 < i2 - 1; i5++) {
                if (i != 4 || this.b[i5 - 1] != 0) {
                    float[] fArr = this.c;
                    int i6 = i5 * 2;
                    float f3 = fArr[i6];
                    float f4 = fArr[i6 + 1];
                    this.d.reset();
                    this.d.moveTo(f3, f4 + 10.0f);
                    this.d.lineTo(f3 + 10.0f, f4);
                    this.d.lineTo(f3, f4 - 10.0f);
                    this.d.lineTo(f3 - 10.0f, f4);
                    this.d.close();
                    int i7 = i5 - 1;
                    ov4Var.q(i7);
                    if (i == 4) {
                        int i8 = this.b[i7];
                        if (i8 == 1) {
                            h(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (i8 == 0) {
                            f(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (i8 == 2) {
                            f = f4;
                            f2 = f3;
                            i(canvas, f3 - 0.0f, f4 - 0.0f, i3, i4);
                            canvas.drawPath(this.d, this.i);
                        }
                        f = f4;
                        f2 = f3;
                        canvas.drawPath(this.d, this.i);
                    } else {
                        f = f4;
                        f2 = f3;
                    }
                    if (i == 2) {
                        h(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == 3) {
                        f(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == 6) {
                        i(canvas, f2 - 0.0f, f - 0.0f, i3, i4);
                    }
                    canvas.drawPath(this.d, this.i);
                }
            }
            float[] fArr2 = this.a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f);
                float[] fArr3 = this.a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f);
            }
        }

        public void l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.r);
        }
    }

    /* loaded from: classes.dex */
    public class f {
        public androidx.constraintlayout.core.widgets.d a = new androidx.constraintlayout.core.widgets.d();
        public androidx.constraintlayout.core.widgets.d b = new androidx.constraintlayout.core.widgets.d();
        public androidx.constraintlayout.widget.a c = null;
        public androidx.constraintlayout.widget.a d = null;
        public int e;
        public int f;

        public f() {
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00e8  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x013c A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a() {
            /*
                Method dump skipped, instructions count: 359
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.f.a():void");
        }

        public final void b(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.E == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar = this.b;
                androidx.constraintlayout.widget.a aVar = this.d;
                if (aVar != null && aVar.d != 0) {
                    i6 = i2;
                } else {
                    i6 = i;
                }
                if (aVar != null && aVar.d != 0) {
                    i7 = i;
                } else {
                    i7 = i2;
                }
                motionLayout2.h0(dVar, optimizationLevel, i6, i7);
                androidx.constraintlayout.widget.a aVar2 = this.c;
                if (aVar2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    androidx.constraintlayout.core.widgets.d dVar2 = this.a;
                    int i9 = aVar2.d;
                    if (i9 == 0) {
                        i8 = i;
                    } else {
                        i8 = i2;
                    }
                    if (i9 == 0) {
                        i = i2;
                    }
                    motionLayout3.h0(dVar2, optimizationLevel, i8, i);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.a aVar3 = this.c;
            if (aVar3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar3 = this.a;
                int i10 = aVar3.d;
                if (i10 == 0) {
                    i4 = i;
                } else {
                    i4 = i2;
                }
                if (i10 == 0) {
                    i5 = i2;
                } else {
                    i5 = i;
                }
                motionLayout4.h0(dVar3, optimizationLevel, i4, i5);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            androidx.constraintlayout.core.widgets.d dVar4 = this.b;
            androidx.constraintlayout.widget.a aVar4 = this.d;
            if (aVar4 != null && aVar4.d != 0) {
                i3 = i2;
            } else {
                i3 = i;
            }
            if (aVar4 == null || aVar4.d == 0) {
                i = i2;
            }
            motionLayout5.h0(dVar4, optimizationLevel, i3, i);
        }

        public void c(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.core.widgets.d dVar2) {
            ConstraintWidget constraintWidget;
            ArrayList o1 = dVar.o1();
            HashMap hashMap = new HashMap();
            hashMap.put(dVar, dVar2);
            dVar2.o1().clear();
            dVar2.n(dVar, hashMap);
            Iterator it2 = o1.iterator();
            while (it2.hasNext()) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) it2.next();
                if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.a) {
                    constraintWidget = new androidx.constraintlayout.core.widgets.a();
                } else if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.f) {
                    constraintWidget = new androidx.constraintlayout.core.widgets.f();
                } else if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.e) {
                    constraintWidget = new androidx.constraintlayout.core.widgets.e();
                } else if (constraintWidget2 instanceof androidx.constraintlayout.core.widgets.h) {
                    constraintWidget = new androidx.constraintlayout.core.widgets.h();
                } else if (constraintWidget2 instanceof t23) {
                    constraintWidget = new u23();
                } else {
                    constraintWidget = new ConstraintWidget();
                }
                dVar2.a(constraintWidget);
                hashMap.put(constraintWidget2, constraintWidget);
            }
            Iterator it3 = o1.iterator();
            while (it3.hasNext()) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) it3.next();
                ((ConstraintWidget) hashMap.get(constraintWidget3)).n(constraintWidget3, hashMap);
            }
        }

        public ConstraintWidget d(androidx.constraintlayout.core.widgets.d dVar, View view) {
            if (dVar.u() == view) {
                return dVar;
            }
            ArrayList o1 = dVar.o1();
            int size = o1.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) o1.get(i);
                if (constraintWidget.u() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        public void e(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.a aVar, androidx.constraintlayout.widget.a aVar2) {
            this.c = aVar;
            this.d = aVar2;
            this.a = new androidx.constraintlayout.core.widgets.d();
            this.b = new androidx.constraintlayout.core.widgets.d();
            this.a.S1(MotionLayout.this.c.F1());
            this.b.S1(MotionLayout.this.c.F1());
            this.a.r1();
            this.b.r1();
            c(MotionLayout.this.c, this.a);
            c(MotionLayout.this.c, this.b);
            if (MotionLayout.this.N > 0.5d) {
                if (aVar != null) {
                    j(this.a, aVar);
                }
                j(this.b, aVar2);
            } else {
                j(this.b, aVar2);
                if (aVar != null) {
                    j(this.a, aVar);
                }
            }
            this.a.V1(MotionLayout.this.d0());
            this.a.X1();
            this.b.V1(MotionLayout.this.d0());
            this.b.X1();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    androidx.constraintlayout.core.widgets.d dVar2 = this.a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar2.M0(dimensionBehaviour);
                    this.b.M0(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    androidx.constraintlayout.core.widgets.d dVar3 = this.a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar3.d1(dimensionBehaviour2);
                    this.b.d1(dimensionBehaviour2);
                }
            }
        }

        public boolean f(int i, int i2) {
            if (i == this.e && i2 == this.f) {
                return false;
            }
            return true;
        }

        public void g(int i, int i2) {
            boolean z;
            boolean z2;
            boolean z3;
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.Z0 = mode;
            motionLayout.a1 = mode2;
            motionLayout.getOptimizationLevel();
            b(i, i2);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                b(i, i2);
                MotionLayout.this.V0 = this.a.V();
                MotionLayout.this.W0 = this.a.z();
                MotionLayout.this.X0 = this.b.V();
                MotionLayout.this.Y0 = this.b.z();
                MotionLayout motionLayout2 = MotionLayout.this;
                if (motionLayout2.V0 == motionLayout2.X0 && motionLayout2.W0 == motionLayout2.Y0) {
                    z = false;
                } else {
                    z = true;
                }
                motionLayout2.U0 = z;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i3 = motionLayout3.V0;
            int i4 = motionLayout3.W0;
            int i5 = motionLayout3.Z0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                i3 = (int) (i3 + (motionLayout3.b1 * (motionLayout3.X0 - i3)));
            }
            int i6 = i3;
            int i7 = motionLayout3.a1;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                i4 = (int) (i4 + (motionLayout3.b1 * (motionLayout3.Y0 - i4)));
            }
            int i8 = i4;
            if (!this.a.N1() && !this.b.N1()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!this.a.L1() && !this.b.L1()) {
                z3 = false;
            } else {
                z3 = true;
            }
            MotionLayout.this.g0(i, i2, i6, i8, z2, z3);
        }

        public void h() {
            g(MotionLayout.this.G, MotionLayout.this.H);
            MotionLayout.this.j1();
        }

        public void i(int i, int i2) {
            this.e = i;
            this.f = i2;
        }

        public final void j(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.a aVar) {
            SparseArray sparseArray = new SparseArray();
            Constraints.a aVar2 = new Constraints.a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, dVar);
            sparseArray.put(MotionLayout.this.getId(), dVar);
            if (aVar != null && aVar.d != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.h0(this.b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            Iterator it2 = dVar.o1().iterator();
            while (it2.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it2.next();
                sparseArray.put(((View) constraintWidget.u()).getId(), constraintWidget);
            }
            Iterator it3 = dVar.o1().iterator();
            while (it3.hasNext()) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) it3.next();
                View view = (View) constraintWidget2.u();
                aVar.l(view.getId(), aVar2);
                constraintWidget2.h1(aVar.D(view.getId()));
                constraintWidget2.I0(aVar.y(view.getId()));
                if (view instanceof ConstraintHelper) {
                    aVar.j((ConstraintHelper) view, constraintWidget2, aVar2, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).s();
                    }
                }
                aVar2.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.N(false, view, constraintWidget2, aVar2, sparseArray);
                if (aVar.C(view.getId()) == 1) {
                    constraintWidget2.g1(view.getVisibility());
                } else {
                    constraintWidget2.g1(aVar.B(view.getId()));
                }
            }
            Iterator it4 = dVar.o1().iterator();
            while (it4.hasNext()) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) it4.next();
                if (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.i) {
                    t23 t23Var = (t23) constraintWidget3;
                    ((ConstraintHelper) constraintWidget3.u()).q(dVar, t23Var, sparseArray);
                    ((androidx.constraintlayout.core.widgets.i) t23Var).r1();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void c();

        void d(MotionEvent motionEvent);

        float e();

        float f();

        void g(int i);
    }

    /* loaded from: classes.dex */
    public static class h implements g {
        public static h b = new h();
        public VelocityTracker a;

        public static h a() {
            b.a = VelocityTracker.obtain();
            return b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public void c() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public void d(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public float e() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public float f() {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.g
        public void g(int i) {
            VelocityTracker velocityTracker = this.a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i);
            }
        }
    }

    /* loaded from: classes.dex */
    public class i {
        public float a = Float.NaN;
        public float b = Float.NaN;
        public int c = -1;
        public int d = -1;
        public final String e = "motion.progress";
        public final String f = "motion.velocity";
        public final String g = "motion.StartState";
        public final String h = "motion.EndState";

        public i() {
        }

        public void a() {
            int i = this.c;
            if (i != -1 || this.d != -1) {
                if (i == -1) {
                    MotionLayout.this.p1(this.d);
                } else {
                    int i2 = this.d;
                    if (i2 == -1) {
                        MotionLayout.this.setState(i, -1, -1);
                    } else {
                        MotionLayout.this.setTransition(i, i2);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.b)) {
                if (Float.isNaN(this.a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.a);
                return;
            }
            MotionLayout.this.setProgress(this.a, this.b);
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = -1;
            this.d = -1;
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.a);
            bundle.putFloat("motion.velocity", this.b);
            bundle.putInt("motion.StartState", this.c);
            bundle.putInt("motion.EndState", this.d);
            return bundle;
        }

        public void c() {
            this.d = MotionLayout.this.F;
            this.c = MotionLayout.this.D;
            this.b = MotionLayout.this.getVelocity();
            this.a = MotionLayout.this.getProgress();
        }

        public void d(int i) {
            this.d = i;
        }

        public void e(float f) {
            this.a = f;
        }

        public void f(int i) {
            this.c = i;
        }

        public void g(Bundle bundle) {
            this.a = bundle.getFloat("motion.progress");
            this.b = bundle.getFloat("motion.velocity");
            this.c = bundle.getInt("motion.StartState");
            this.d = bundle.getInt("motion.EndState");
        }

        public void h(float f) {
            this.b = f;
        }
    }

    /* loaded from: classes.dex */
    public interface j {
        void onTransitionChange(MotionLayout motionLayout, int i, int i2, float f);

        void onTransitionCompleted(MotionLayout motionLayout, int i);

        void onTransitionStarted(MotionLayout motionLayout, int i, int i2);

        void onTransitionTrigger(MotionLayout motionLayout, int i, boolean z, float f);
    }

    public MotionLayout(@NonNull Context context) {
        super(context);
        this.B = null;
        this.C = 0.0f;
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = 0;
        this.H = 0;
        this.I = true;
        this.J = new HashMap();
        this.K = 0L;
        this.L = 1.0f;
        this.M = 0.0f;
        this.N = 0.0f;
        this.P = 0.0f;
        this.R = false;
        this.S = false;
        this.W = 0;
        this.v0 = false;
        this.w0 = new wo7();
        this.x0 = new d();
        this.z0 = true;
        this.E0 = false;
        this.J0 = false;
        this.K0 = null;
        this.L0 = null;
        this.M0 = null;
        this.N0 = null;
        this.O0 = 0;
        this.P0 = -1L;
        this.Q0 = 0.0f;
        this.R0 = 0;
        this.S0 = 0.0f;
        this.T0 = false;
        this.U0 = false;
        this.c1 = new by3();
        this.d1 = false;
        this.f1 = null;
        this.g1 = null;
        this.h1 = 0;
        this.i1 = false;
        this.j1 = 0;
        this.k1 = new HashMap();
        this.o1 = new Rect();
        this.p1 = false;
        this.q1 = TransitionState.UNDEFINED;
        this.r1 = new f();
        this.s1 = false;
        this.t1 = new RectF();
        this.u1 = null;
        this.v1 = null;
        this.w1 = new ArrayList();
        c1(null);
    }

    public static boolean v1(float f2, float f3, float f4) {
        if (f2 > 0.0f) {
            float f5 = f2 / f4;
            return f3 + ((f2 * f5) - (((f4 * f5) * f5) / 2.0f)) > 1.0f;
        }
        float f6 = (-f2) / f4;
        return f3 + ((f2 * f6) + (((f4 * f6) * f6) / 2.0f)) < 0.0f;
    }

    public void J0(float f2) {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar == null) {
            return;
        }
        float f3 = this.N;
        float f4 = this.M;
        if (f3 != f4 && this.Q) {
            this.N = f4;
        }
        float f5 = this.N;
        if (f5 == f2) {
            return;
        }
        this.v0 = false;
        this.P = f2;
        this.L = aVar.p() / 1000.0f;
        setProgress(this.P);
        this.A = null;
        this.B = this.z.s();
        this.Q = false;
        this.K = getNanoTime();
        this.R = true;
        this.M = f5;
        this.N = f5;
        invalidate();
    }

    public boolean K0(int i2, ov4 ov4Var) {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null) {
            return aVar.g(i2, ov4Var);
        }
        return false;
    }

    public final boolean L0(View view, MotionEvent motionEvent, float f2, float f3) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f2, f3);
            boolean onTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f2, -f3);
            return onTouchEvent;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(f2, f3);
        if (this.v1 == null) {
            this.v1 = new Matrix();
        }
        matrix.invert(this.v1);
        obtain.transform(this.v1);
        boolean onTouchEvent2 = view.onTouchEvent(obtain);
        obtain.recycle();
        return onTouchEvent2;
    }

    public final void M0() {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int F = aVar.F();
        androidx.constraintlayout.motion.widget.a aVar2 = this.z;
        N0(F, aVar2.l(aVar2.F()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator it2 = this.z.o().iterator();
        while (it2.hasNext()) {
            a.b bVar = (a.b) it2.next();
            if (bVar == this.z.c) {
                Log.v("MotionLayout", "CHECK: CURRENT");
            }
            O0(bVar);
            int A = bVar.A();
            int y = bVar.y();
            String c2 = wd1.c(getContext(), A);
            String c3 = wd1.c(getContext(), y);
            if (sparseIntArray.get(A) == y) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + c2 + "->" + c3);
            }
            if (sparseIntArray2.get(y) == A) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + c2 + "->" + c3);
            }
            sparseIntArray.put(A, y);
            sparseIntArray2.put(y, A);
            if (this.z.l(A) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + c2);
            }
            if (this.z.l(y) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + c2);
            }
        }
    }

    public final void N0(int i2, androidx.constraintlayout.widget.a aVar) {
        String c2 = wd1.c(getContext(), i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            if (id == -1) {
                Log.w("MotionLayout", "CHECK: " + c2 + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (aVar.x(id) == null) {
                Log.w("MotionLayout", "CHECK: " + c2 + " NO CONSTRAINTS for " + wd1.d(childAt));
            }
        }
        int[] z = aVar.z();
        for (int i4 = 0; i4 < z.length; i4++) {
            int i5 = z[i4];
            String c3 = wd1.c(getContext(), i5);
            if (findViewById(z[i4]) == null) {
                Log.w("MotionLayout", "CHECK: " + c2 + " NO View matches id " + c3);
            }
            if (aVar.y(i5) == -1) {
                Log.w("MotionLayout", "CHECK: " + c2 + "(" + c3 + ") no LAYOUT_HEIGHT");
            }
            if (aVar.D(i5) == -1) {
                Log.w("MotionLayout", "CHECK: " + c2 + "(" + c3 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    public final void O0(a.b bVar) {
        if (bVar.A() == bVar.y()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    public final void P0() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            ov4 ov4Var = (ov4) this.J.get(childAt);
            if (ov4Var != null) {
                ov4Var.D(childAt);
            }
        }
    }

    public void Q0(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ov4 ov4Var = (ov4) this.J.get(getChildAt(i2));
            if (ov4Var != null) {
                ov4Var.f(z);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void R0(boolean r23) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.R0(boolean):void");
    }

    public final void S0() {
        float f2;
        boolean z;
        float signum = Math.signum(this.P - this.N);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.A;
        if (!(interpolator instanceof wo7)) {
            f2 = ((((float) (nanoTime - this.O)) * signum) * 1.0E-9f) / this.L;
        } else {
            f2 = 0.0f;
        }
        float f3 = this.N + f2;
        if (this.Q) {
            f3 = this.P;
        }
        int i2 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
        if ((i2 > 0 && f3 >= this.P) || (signum <= 0.0f && f3 <= this.P)) {
            f3 = this.P;
            z = true;
        } else {
            z = false;
        }
        if (interpolator != null && !z) {
            if (this.v0) {
                f3 = interpolator.getInterpolation(((float) (nanoTime - this.K)) * 1.0E-9f);
            } else {
                f3 = interpolator.getInterpolation(f3);
            }
        }
        if ((i2 > 0 && f3 >= this.P) || (signum <= 0.0f && f3 <= this.P)) {
            f3 = this.P;
        }
        this.b1 = f3;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.B;
        if (interpolator2 != null) {
            f3 = interpolator2.getInterpolation(f3);
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            ov4 ov4Var = (ov4) this.J.get(childAt);
            if (ov4Var != null) {
                ov4Var.x(childAt, f3, nanoTime2, this.c1);
            }
        }
        if (this.U0) {
            requestLayout();
        }
    }

    public final void T0() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.T != null || ((copyOnWriteArrayList = this.N0) != null && !copyOnWriteArrayList.isEmpty())) && this.S0 != this.M) {
            if (this.R0 != -1) {
                j jVar = this.T;
                if (jVar != null) {
                    jVar.onTransitionStarted(this, this.D, this.F);
                }
                CopyOnWriteArrayList copyOnWriteArrayList2 = this.N0;
                if (copyOnWriteArrayList2 != null) {
                    Iterator it2 = copyOnWriteArrayList2.iterator();
                    while (it2.hasNext()) {
                        ((j) it2.next()).onTransitionStarted(this, this.D, this.F);
                    }
                }
                this.T0 = true;
            }
            this.R0 = -1;
            float f2 = this.M;
            this.S0 = f2;
            j jVar2 = this.T;
            if (jVar2 != null) {
                jVar2.onTransitionChange(this, this.D, this.F, f2);
            }
            CopyOnWriteArrayList copyOnWriteArrayList3 = this.N0;
            if (copyOnWriteArrayList3 != null) {
                Iterator it3 = copyOnWriteArrayList3.iterator();
                while (it3.hasNext()) {
                    ((j) it3.next()).onTransitionChange(this, this.D, this.F, this.M);
                }
            }
            this.T0 = true;
        }
    }

    public void U0() {
        int i2;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.T != null || ((copyOnWriteArrayList = this.N0) != null && !copyOnWriteArrayList.isEmpty())) && this.R0 == -1) {
            this.R0 = this.E;
            if (!this.w1.isEmpty()) {
                ArrayList arrayList = this.w1;
                i2 = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            } else {
                i2 = -1;
            }
            int i3 = this.E;
            if (i2 != i3 && i3 != -1) {
                this.w1.add(Integer.valueOf(i3));
            }
        }
        g1();
        Runnable runnable = this.f1;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.g1;
        if (iArr != null && this.h1 > 0) {
            p1(iArr[0]);
            int[] iArr2 = this.g1;
            System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
            this.h1--;
        }
    }

    public void V0(int i2, boolean z, float f2) {
        j jVar = this.T;
        if (jVar != null) {
            jVar.onTransitionTrigger(this, i2, z, f2);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.N0;
        if (copyOnWriteArrayList != null) {
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                ((j) it2.next()).onTransitionTrigger(this, i2, z, f2);
            }
        }
    }

    public void W0(int i2, float f2, float f3, float f4, float[] fArr) {
        String resourceName;
        HashMap hashMap = this.J;
        View X = X(i2);
        ov4 ov4Var = (ov4) hashMap.get(X);
        if (ov4Var != null) {
            ov4Var.l(f2, f3, f4, fArr);
            float y = X.getY();
            this.U = f2;
            this.V = y;
            return;
        }
        if (X == null) {
            resourceName = "" + i2;
        } else {
            resourceName = X.getContext().getResources().getResourceName(i2);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    public androidx.constraintlayout.widget.a X0(int i2) {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar == null) {
            return null;
        }
        return aVar.l(i2);
    }

    public ov4 Y0(int i2) {
        return (ov4) this.J.get(findViewById(i2));
    }

    public a.b Z0(int i2) {
        return this.z.G(i2);
    }

    public void a1(View view, float f2, float f3, float[] fArr, int i2) {
        float f4;
        float f5 = this.C;
        float f6 = this.N;
        if (this.A != null) {
            float signum = Math.signum(this.P - f6);
            float interpolation = this.A.getInterpolation(this.N + 1.0E-5f);
            f4 = this.A.getInterpolation(this.N);
            f5 = (signum * ((interpolation - f4) / 1.0E-5f)) / this.L;
        } else {
            f4 = f6;
        }
        Interpolator interpolator = this.A;
        if (interpolator instanceof pv4) {
            f5 = ((pv4) interpolator).a();
        }
        ov4 ov4Var = (ov4) this.J.get(view);
        if ((i2 & 1) == 0) {
            ov4Var.r(f4, view.getWidth(), view.getHeight(), f2, f3, fArr);
        } else {
            ov4Var.l(f4, f2, f3, fArr);
        }
        if (i2 < 2) {
            fArr[0] = fArr[0] * f5;
            fArr[1] = fArr[1] * f5;
        }
    }

    public final boolean b1(float f2, float f3, View view, MotionEvent motionEvent) {
        boolean z;
        View childAt;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (b1((childAt.getLeft() + f2) - view.getScrollX(), (childAt.getTop() + f3) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!z) {
            this.t1.set(f2, f3, (view.getRight() + f2) - view.getLeft(), (view.getBottom() + f3) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.t1.contains(motionEvent.getX(), motionEvent.getY())) && L0(view, motionEvent, -f2, -f3)) {
                return true;
            }
        }
        return z;
    }

    @Override // o.x25
    public void c(View view, int i2, int i3, int[] iArr, int i4) {
        a.b bVar;
        androidx.constraintlayout.motion.widget.b B;
        int q;
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null && (bVar = aVar.c) != null && bVar.C()) {
            int i5 = -1;
            if (bVar.C() && (B = bVar.B()) != null && (q = B.q()) != -1 && view.getId() != q) {
                return;
            }
            if (aVar.w()) {
                androidx.constraintlayout.motion.widget.b B2 = bVar.B();
                if (B2 != null && (B2.e() & 4) != 0) {
                    i5 = i3;
                }
                float f2 = this.M;
                if ((f2 == 1.0f || f2 == 0.0f) && view.canScrollVertically(i5)) {
                    return;
                }
            }
            if (bVar.B() != null && (bVar.B().e() & 1) != 0) {
                float x = aVar.x(i2, i3);
                float f3 = this.N;
                if ((f3 <= 0.0f && x < 0.0f) || (f3 >= 1.0f && x > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new a(view));
                    return;
                }
            }
            float f4 = this.M;
            long nanoTime = getNanoTime();
            float f5 = i2;
            this.F0 = f5;
            float f6 = i3;
            this.G0 = f6;
            this.I0 = (float) ((nanoTime - this.H0) * 1.0E-9d);
            this.H0 = nanoTime;
            aVar.P(f5, f6);
            if (f4 != this.M) {
                iArr[0] = i2;
                iArr[1] = i3;
            }
            R0(false);
            if (iArr[0] != 0 || iArr[1] != 0) {
                this.E0 = true;
            }
        }
    }

    public final void c1(AttributeSet attributeSet) {
        androidx.constraintlayout.motion.widget.a aVar;
        int i2;
        x1 = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLayout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == R$styleable.MotionLayout_layoutDescription) {
                    this.z = new androidx.constraintlayout.motion.widget.a(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == R$styleable.MotionLayout_currentState) {
                    this.E = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == R$styleable.MotionLayout_motionProgress) {
                    this.P = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.R = true;
                } else if (index == R$styleable.MotionLayout_applyMotionScene) {
                    z = obtainStyledAttributes.getBoolean(index, z);
                } else if (index == R$styleable.MotionLayout_showPaths) {
                    if (this.W == 0) {
                        if (obtainStyledAttributes.getBoolean(index, false)) {
                            i2 = 2;
                        } else {
                            i2 = 0;
                        }
                        this.W = i2;
                    }
                } else if (index == R$styleable.MotionLayout_motionDebug) {
                    this.W = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (this.z == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.z = null;
            }
        }
        if (this.W != 0) {
            M0();
        }
        if (this.E == -1 && (aVar = this.z) != null) {
            this.E = aVar.F();
            this.D = this.z.F();
            this.F = this.z.q();
        }
    }

    public boolean d1() {
        return this.I;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        String e2;
        long j2;
        androidx.constraintlayout.motion.widget.d dVar;
        ArrayList arrayList = this.M0;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((MotionHelper) it2.next()).y(canvas);
            }
        }
        R0(false);
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null && (dVar = aVar.s) != null) {
            dVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.z == null) {
            return;
        }
        if ((this.W & 1) == 1 && !isInEditMode()) {
            this.O0++;
            long nanoTime = getNanoTime();
            long j3 = this.P0;
            if (j3 != -1) {
                if (nanoTime - j3 > 200000000) {
                    this.Q0 = ((int) ((this.O0 / (((float) j2) * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.O0 = 0;
                    this.P0 = nanoTime;
                }
            } else {
                this.P0 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            StringBuilder sb = new StringBuilder();
            sb.append(this.Q0 + " fps " + wd1.e(this, this.D) + " -> ");
            sb.append(wd1.e(this, this.F));
            sb.append(" (progress: ");
            sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb.append(" ) state=");
            int i2 = this.E;
            if (i2 == -1) {
                e2 = "undefined";
            } else {
                e2 = wd1.e(this, i2);
            }
            sb.append(e2);
            String sb2 = sb.toString();
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.drawText(sb2, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(sb2, 10.0f, getHeight() - 30, paint);
        }
        if (this.W > 1) {
            if (this.f0 == null) {
                this.f0 = new e();
            }
            this.f0.a(canvas, this.J, this.z.p(), this.W);
        }
        ArrayList arrayList2 = this.M0;
        if (arrayList2 != null) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                ((MotionHelper) it3.next()).x(canvas);
            }
        }
    }

    public g e1() {
        return h.a();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void f0(int i2) {
        this.k = null;
    }

    public void f1() {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar == null) {
            return;
        }
        if (aVar.h(this, this.E)) {
            requestLayout();
            return;
        }
        int i2 = this.E;
        if (i2 != -1) {
            this.z.f(this, i2);
        }
        if (this.z.b0()) {
            this.z.Z();
        }
    }

    public final void g1() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.T == null && ((copyOnWriteArrayList = this.N0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.T0 = false;
        Iterator it2 = this.w1.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            j jVar = this.T;
            if (jVar != null) {
                jVar.onTransitionCompleted(this, num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.N0;
            if (copyOnWriteArrayList2 != null) {
                Iterator it3 = copyOnWriteArrayList2.iterator();
                while (it3.hasNext()) {
                    ((j) it3.next()).onTransitionCompleted(this, num.intValue());
                }
            }
        }
        this.w1.clear();
    }

    public int[] getConstraintSetIds() {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar == null) {
            return null;
        }
        return aVar.n();
    }

    public int getCurrentState() {
        return this.E;
    }

    public ArrayList<a.b> getDefinedTransitions() {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar == null) {
            return null;
        }
        return aVar.o();
    }

    public xk1 getDesignTool() {
        if (this.y0 == null) {
            this.y0 = new xk1(this);
        }
        return this.y0;
    }

    public int getEndState() {
        return this.F;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.N;
    }

    public androidx.constraintlayout.motion.widget.a getScene() {
        return this.z;
    }

    public int getStartState() {
        return this.D;
    }

    public float getTargetPosition() {
        return this.P;
    }

    public Bundle getTransitionState() {
        if (this.e1 == null) {
            this.e1 = new i();
        }
        this.e1.c();
        return this.e1.b();
    }

    public long getTransitionTimeMs() {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null) {
            this.L = aVar.p() / 1000.0f;
        }
        return this.L * 1000.0f;
    }

    public float getVelocity() {
        return this.C;
    }

    @Override // o.x25
    public void h(View view, View view2, int i2, int i3) {
        this.H0 = getNanoTime();
        this.I0 = 0.0f;
        this.F0 = 0.0f;
        this.G0 = 0.0f;
    }

    public void h1() {
        this.r1.h();
        invalidate();
    }

    @Override // o.x25
    public void i(View view, int i2) {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null) {
            float f2 = this.I0;
            if (f2 != 0.0f) {
                aVar.Q(this.F0 / f2, this.G0 / f2);
            }
        }
    }

    public boolean i1(j jVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.N0;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        return copyOnWriteArrayList.remove(jVar);
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    public final void j1() {
        float f2;
        float f3;
        int childCount = getChildCount();
        this.r1.a();
        boolean z = true;
        this.R = true;
        SparseArray sparseArray = new SparseArray();
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            sparseArray.put(childAt.getId(), this.J.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int j2 = this.z.j();
        if (j2 != -1) {
            for (int i4 = 0; i4 < childCount; i4++) {
                ov4 ov4Var = (ov4) this.J.get(getChildAt(i4));
                if (ov4Var != null) {
                    ov4Var.C(j2);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.J.size()];
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            ov4 ov4Var2 = (ov4) this.J.get(getChildAt(i6));
            if (ov4Var2.h() != -1) {
                sparseBooleanArray.put(ov4Var2.h(), true);
                iArr[i5] = ov4Var2.h();
                i5++;
            }
        }
        if (this.M0 != null) {
            for (int i7 = 0; i7 < i5; i7++) {
                ov4 ov4Var3 = (ov4) this.J.get(findViewById(iArr[i7]));
                if (ov4Var3 != null) {
                    this.z.t(ov4Var3);
                }
            }
            Iterator it2 = this.M0.iterator();
            while (it2.hasNext()) {
                ((MotionHelper) it2.next()).z(this, this.J);
            }
            for (int i8 = 0; i8 < i5; i8++) {
                ov4 ov4Var4 = (ov4) this.J.get(findViewById(iArr[i8]));
                if (ov4Var4 != null) {
                    ov4Var4.H(width, height, this.L, getNanoTime());
                }
            }
        } else {
            for (int i9 = 0; i9 < i5; i9++) {
                ov4 ov4Var5 = (ov4) this.J.get(findViewById(iArr[i9]));
                if (ov4Var5 != null) {
                    this.z.t(ov4Var5);
                    ov4Var5.H(width, height, this.L, getNanoTime());
                }
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = getChildAt(i10);
            ov4 ov4Var6 = (ov4) this.J.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && ov4Var6 != null) {
                this.z.t(ov4Var6);
                ov4Var6.H(width, height, this.L, getNanoTime());
            }
        }
        float E = this.z.E();
        if (E != 0.0f) {
            if (E >= 0.0d) {
                z = false;
            }
            float abs = Math.abs(E);
            float f4 = -3.4028235E38f;
            float f5 = Float.MAX_VALUE;
            float f6 = Float.MAX_VALUE;
            float f7 = -3.4028235E38f;
            for (int i11 = 0; i11 < childCount; i11++) {
                ov4 ov4Var7 = (ov4) this.J.get(getChildAt(i11));
                if (!Float.isNaN(ov4Var7.l)) {
                    for (int i12 = 0; i12 < childCount; i12++) {
                        ov4 ov4Var8 = (ov4) this.J.get(getChildAt(i12));
                        if (!Float.isNaN(ov4Var8.l)) {
                            f5 = Math.min(f5, ov4Var8.l);
                            f4 = Math.max(f4, ov4Var8.l);
                        }
                    }
                    while (i2 < childCount) {
                        ov4 ov4Var9 = (ov4) this.J.get(getChildAt(i2));
                        if (!Float.isNaN(ov4Var9.l)) {
                            ov4Var9.n = 1.0f / (1.0f - abs);
                            if (z) {
                                ov4Var9.m = abs - (((f4 - ov4Var9.l) / (f4 - f5)) * abs);
                            } else {
                                ov4Var9.m = abs - (((ov4Var9.l - f5) * abs) / (f4 - f5));
                            }
                        }
                        i2++;
                    }
                    return;
                }
                float n = ov4Var7.n();
                float o2 = ov4Var7.o();
                if (z) {
                    f3 = o2 - n;
                } else {
                    f3 = o2 + n;
                }
                f6 = Math.min(f6, f3);
                f7 = Math.max(f7, f3);
            }
            while (i2 < childCount) {
                ov4 ov4Var10 = (ov4) this.J.get(getChildAt(i2));
                float n2 = ov4Var10.n();
                float o3 = ov4Var10.o();
                if (z) {
                    f2 = o3 - n2;
                } else {
                    f2 = o3 + n2;
                }
                ov4Var10.n = 1.0f / (1.0f - abs);
                ov4Var10.m = abs - (((f2 - f6) * abs) / (f7 - f6));
                i2++;
            }
        }
    }

    public final Rect k1(ConstraintWidget constraintWidget) {
        this.o1.top = constraintWidget.X();
        this.o1.left = constraintWidget.W();
        Rect rect = this.o1;
        int V = constraintWidget.V();
        Rect rect2 = this.o1;
        rect.right = V + rect2.left;
        int z = constraintWidget.z();
        Rect rect3 = this.o1;
        rect2.bottom = z + rect3.top;
        return rect3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
        if (r10 != 7) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l1(int r10, float r11, float r12) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.l1(int, float, float):void");
    }

    public void m1() {
        J0(1.0f);
        this.f1 = null;
    }

    @Override // o.y25
    public void n(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (this.E0 || i2 != 0 || i3 != 0) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
        }
        this.E0 = false;
    }

    public void n1(Runnable runnable) {
        J0(1.0f);
        this.f1 = runnable;
    }

    @Override // o.x25
    public void o(View view, int i2, int i3, int i4, int i5, int i6) {
    }

    public void o1() {
        J0(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        a.b bVar;
        int i2;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.n1 = display.getRotation();
        }
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null && (i2 = this.E) != -1) {
            androidx.constraintlayout.widget.a l = aVar.l(i2);
            this.z.T(this);
            ArrayList arrayList = this.M0;
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((MotionHelper) it2.next()).w(this);
                }
            }
            if (l != null) {
                l.i(this);
            }
            this.D = this.E;
        }
        f1();
        i iVar = this.e1;
        if (iVar != null) {
            if (this.p1) {
                post(new b());
                return;
            } else {
                iVar.a();
                return;
            }
        }
        androidx.constraintlayout.motion.widget.a aVar2 = this.z;
        if (aVar2 != null && (bVar = aVar2.c) != null && bVar.x() == 4) {
            m1();
            setState(TransitionState.SETUP);
            setState(TransitionState.MOVING);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.b B;
        int q;
        RectF p;
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null && this.I) {
            androidx.constraintlayout.motion.widget.d dVar = aVar.s;
            if (dVar != null) {
                dVar.h(motionEvent);
            }
            a.b bVar = this.z.c;
            if (bVar != null && bVar.C() && (B = bVar.B()) != null && ((motionEvent.getAction() != 0 || (p = B.p(this, new RectF())) == null || p.contains(motionEvent.getX(), motionEvent.getY())) && (q = B.q()) != -1)) {
                View view = this.u1;
                if (view == null || view.getId() != q) {
                    this.u1 = findViewById(q);
                }
                View view2 = this.u1;
                if (view2 != null) {
                    this.t1.set(view2.getLeft(), this.u1.getTop(), this.u1.getRight(), this.u1.getBottom());
                    if (this.t1.contains(motionEvent.getX(), motionEvent.getY()) && !b1(this.u1.getLeft(), this.u1.getTop(), this.u1, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.d1 = true;
        try {
            if (this.z == null) {
                super.onLayout(z, i2, i3, i4, i5);
                return;
            }
            int i6 = i4 - i2;
            int i7 = i5 - i3;
            if (this.C0 != i6 || this.D0 != i7) {
                h1();
                R0(true);
            }
            this.C0 = i6;
            this.D0 = i7;
            this.A0 = i6;
            this.B0 = i7;
        } finally {
            this.d1 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        boolean z;
        if (this.z == null) {
            super.onMeasure(i2, i3);
            return;
        }
        boolean z2 = false;
        if (this.G == i2 && this.H == i3) {
            z = false;
        } else {
            z = true;
        }
        if (this.s1) {
            this.s1 = false;
            f1();
            g1();
            z = true;
        }
        if (this.h) {
            z = true;
        }
        this.G = i2;
        this.H = i3;
        int F = this.z.F();
        int q = this.z.q();
        if ((z || this.r1.f(F, q)) && this.D != -1) {
            super.onMeasure(i2, i3);
            this.r1.e(this.c, this.z.l(F), this.z.l(q));
            this.r1.h();
            this.r1.i(F, q);
        } else {
            if (z) {
                super.onMeasure(i2, i3);
            }
            z2 = true;
        }
        if (this.U0 || z2) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int V = this.c.V() + getPaddingLeft() + getPaddingRight();
            int z3 = this.c.z() + paddingTop;
            int i4 = this.Z0;
            if (i4 == Integer.MIN_VALUE || i4 == 0) {
                int i5 = this.V0;
                V = (int) (i5 + (this.b1 * (this.X0 - i5)));
                requestLayout();
            }
            int i6 = this.a1;
            if (i6 == Integer.MIN_VALUE || i6 == 0) {
                int i7 = this.W0;
                z3 = (int) (i7 + (this.b1 * (this.Y0 - i7)));
                requestLayout();
            }
            setMeasuredDimension(V, z3);
        }
        S0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i2) {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null) {
            aVar.W(d0());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null && this.I && aVar.b0()) {
            a.b bVar = this.z.c;
            if (bVar != null && !bVar.C()) {
                return super.onTouchEvent(motionEvent);
            }
            this.z.R(motionEvent, getCurrentState(), this);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.N0 == null) {
                this.N0 = new CopyOnWriteArrayList();
            }
            this.N0.add(motionHelper);
            if (motionHelper.v()) {
                if (this.K0 == null) {
                    this.K0 = new ArrayList();
                }
                this.K0.add(motionHelper);
            }
            if (motionHelper.u()) {
                if (this.L0 == null) {
                    this.L0 = new ArrayList();
                }
                this.L0.add(motionHelper);
            }
            if (motionHelper.t()) {
                if (this.M0 == null) {
                    this.M0 = new ArrayList();
                }
                this.M0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.K0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.L0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public void p1(int i2) {
        if (!isAttachedToWindow()) {
            if (this.e1 == null) {
                this.e1 = new i();
            }
            this.e1.d(i2);
            return;
        }
        q1(i2, -1, -1);
    }

    public void q1(int i2, int i3, int i4) {
        r1(i2, i3, i4, -1);
    }

    @Override // o.x25
    public boolean r(View view, View view2, int i2, int i3) {
        a.b bVar;
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null && (bVar = aVar.c) != null && bVar.B() != null && (this.z.c.B().e() & 2) == 0) {
            return true;
        }
        return false;
    }

    public void r1(int i2, int i3, int i4, int i5) {
        kn7 kn7Var;
        int a2;
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null && (kn7Var = aVar.b) != null && (a2 = kn7Var.a(this.E, i2, i3, i4)) != -1) {
            i2 = a2;
        }
        int i6 = this.E;
        if (i6 == i2) {
            return;
        }
        if (this.D == i2) {
            J0(0.0f);
            if (i5 > 0) {
                this.L = i5 / 1000.0f;
            }
        } else if (this.F == i2) {
            J0(1.0f);
            if (i5 > 0) {
                this.L = i5 / 1000.0f;
            }
        } else {
            this.F = i2;
            if (i6 != -1) {
                setTransition(i6, i2);
                J0(1.0f);
                this.N = 0.0f;
                m1();
                if (i5 > 0) {
                    this.L = i5 / 1000.0f;
                    return;
                }
                return;
            }
            this.v0 = false;
            this.P = 1.0f;
            this.M = 0.0f;
            this.N = 0.0f;
            this.O = getNanoTime();
            this.K = getNanoTime();
            this.Q = false;
            this.A = null;
            if (i5 == -1) {
                this.L = this.z.p() / 1000.0f;
            }
            this.D = -1;
            this.z.X(-1, this.F);
            SparseArray sparseArray = new SparseArray();
            if (i5 == 0) {
                this.L = this.z.p() / 1000.0f;
            } else if (i5 > 0) {
                this.L = i5 / 1000.0f;
            }
            int childCount = getChildCount();
            this.J.clear();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                this.J.put(childAt, new ov4(childAt));
                sparseArray.put(childAt.getId(), this.J.get(childAt));
            }
            this.R = true;
            this.r1.e(this.c, null, this.z.l(i2));
            h1();
            this.r1.a();
            P0();
            int width = getWidth();
            int height = getHeight();
            if (this.M0 != null) {
                for (int i8 = 0; i8 < childCount; i8++) {
                    ov4 ov4Var = (ov4) this.J.get(getChildAt(i8));
                    if (ov4Var != null) {
                        this.z.t(ov4Var);
                    }
                }
                Iterator it2 = this.M0.iterator();
                while (it2.hasNext()) {
                    ((MotionHelper) it2.next()).z(this, this.J);
                }
                for (int i9 = 0; i9 < childCount; i9++) {
                    ov4 ov4Var2 = (ov4) this.J.get(getChildAt(i9));
                    if (ov4Var2 != null) {
                        ov4Var2.H(width, height, this.L, getNanoTime());
                    }
                }
            } else {
                for (int i10 = 0; i10 < childCount; i10++) {
                    ov4 ov4Var3 = (ov4) this.J.get(getChildAt(i10));
                    if (ov4Var3 != null) {
                        this.z.t(ov4Var3);
                        ov4Var3.H(width, height, this.L, getNanoTime());
                    }
                }
            }
            float E = this.z.E();
            if (E != 0.0f) {
                float f2 = Float.MAX_VALUE;
                float f3 = -3.4028235E38f;
                for (int i11 = 0; i11 < childCount; i11++) {
                    ov4 ov4Var4 = (ov4) this.J.get(getChildAt(i11));
                    float o2 = ov4Var4.o() + ov4Var4.n();
                    f2 = Math.min(f2, o2);
                    f3 = Math.max(f3, o2);
                }
                for (int i12 = 0; i12 < childCount; i12++) {
                    ov4 ov4Var5 = (ov4) this.J.get(getChildAt(i12));
                    float n = ov4Var5.n();
                    float o3 = ov4Var5.o();
                    ov4Var5.n = 1.0f / (1.0f - E);
                    ov4Var5.m = E - ((((n + o3) - f2) * E) / (f3 - f2));
                }
            }
            this.M = 0.0f;
            this.N = 0.0f;
            this.R = true;
            invalidate();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        androidx.constraintlayout.motion.widget.a aVar;
        a.b bVar;
        if (!this.U0 && this.E == -1 && (aVar = this.z) != null && (bVar = aVar.c) != null && bVar.z() == 0) {
            return;
        }
        super.requestLayout();
    }

    public void s1() {
        this.r1.e(this.c, this.z.l(this.D), this.z.l(this.F));
        h1();
    }

    public void setDebugMode(int i2) {
        this.W = i2;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.p1 = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.I = z;
    }

    public void setInterpolatedProgress(float f2) {
        if (this.z != null) {
            setState(TransitionState.MOVING);
            Interpolator s = this.z.s();
            if (s != null) {
                setProgress(s.getInterpolation(f2));
                return;
            }
        }
        setProgress(f2);
    }

    public void setOnHide(float f2) {
        ArrayList arrayList = this.L0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.L0.get(i2)).setProgress(f2);
            }
        }
    }

    public void setOnShow(float f2) {
        ArrayList arrayList = this.K0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.K0.get(i2)).setProgress(f2);
            }
        }
    }

    public void setProgress(float f2, float f3) {
        if (!isAttachedToWindow()) {
            if (this.e1 == null) {
                this.e1 = new i();
            }
            this.e1.e(f2);
            this.e1.h(f3);
            return;
        }
        setProgress(f2);
        setState(TransitionState.MOVING);
        this.C = f3;
        J0(1.0f);
    }

    public void setScene(androidx.constraintlayout.motion.widget.a aVar) {
        this.z = aVar;
        aVar.W(d0());
        h1();
    }

    public void setStartState(int i2) {
        if (!isAttachedToWindow()) {
            if (this.e1 == null) {
                this.e1 = new i();
            }
            this.e1.f(i2);
            this.e1.d(i2);
            return;
        }
        this.E = i2;
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.E == -1) {
            return;
        }
        TransitionState transitionState3 = this.q1;
        this.q1 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            T0();
        }
        int i2 = c.a[transitionState3.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3 && transitionState == transitionState2) {
                U0();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            T0();
        }
        if (transitionState == transitionState2) {
            U0();
        }
    }

    public void setTransition(int i2, int i3) {
        if (!isAttachedToWindow()) {
            if (this.e1 == null) {
                this.e1 = new i();
            }
            this.e1.f(i2);
            this.e1.d(i3);
            return;
        }
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null) {
            this.D = i2;
            this.F = i3;
            aVar.X(i2, i3);
            this.r1.e(this.c, this.z.l(i2), this.z.l(i3));
            h1();
            this.N = 0.0f;
            o1();
        }
    }

    public void setTransitionDuration(int i2) {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            aVar.V(i2);
        }
    }

    public void setTransitionListener(j jVar) {
        this.T = jVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.e1 == null) {
            this.e1 = new i();
        }
        this.e1.g(bundle);
        if (isAttachedToWindow()) {
            this.e1.a();
        }
    }

    public void t1(int i2, androidx.constraintlayout.widget.a aVar) {
        androidx.constraintlayout.motion.widget.a aVar2 = this.z;
        if (aVar2 != null) {
            aVar2.U(i2, aVar);
        }
        s1();
        if (this.E == i2) {
            aVar.i(this);
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return wd1.c(context, this.D) + "->" + wd1.c(context, this.F) + " (pos:" + this.N + " Dpos/Dt:" + this.C;
    }

    public void u1(int i2, View... viewArr) {
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null) {
            aVar.c0(i2, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    public void setProgress(float f2) {
        int i2 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i2 < 0 || f2 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.e1 == null) {
                this.e1 = new i();
            }
            this.e1.e(f2);
            return;
        }
        if (i2 <= 0) {
            if (this.N == 1.0f && this.E == this.F) {
                setState(TransitionState.MOVING);
            }
            this.E = this.D;
            if (this.N == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f2 >= 1.0f) {
            if (this.N == 0.0f && this.E == this.D) {
                setState(TransitionState.MOVING);
            }
            this.E = this.F;
            if (this.N == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.E = -1;
            setState(TransitionState.MOVING);
        }
        if (this.z == null) {
            return;
        }
        this.Q = true;
        this.P = f2;
        this.M = f2;
        this.O = -1L;
        this.K = -1L;
        this.A = null;
        this.R = true;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i2, int i3, int i4) {
        setState(TransitionState.SETUP);
        this.E = i2;
        this.D = -1;
        this.F = -1;
        e31 e31Var = this.k;
        if (e31Var != null) {
            e31Var.d(i2, i3, i4);
            return;
        }
        androidx.constraintlayout.motion.widget.a aVar = this.z;
        if (aVar != null) {
            aVar.l(i2).i(this);
        }
    }

    public void setTransition(int i2) {
        float f2;
        if (this.z != null) {
            a.b Z0 = Z0(i2);
            this.D = Z0.A();
            this.F = Z0.y();
            if (!isAttachedToWindow()) {
                if (this.e1 == null) {
                    this.e1 = new i();
                }
                this.e1.f(this.D);
                this.e1.d(this.F);
                return;
            }
            int i3 = this.E;
            if (i3 == this.D) {
                f2 = 0.0f;
            } else {
                f2 = i3 == this.F ? 1.0f : Float.NaN;
            }
            this.z.Y(Z0);
            this.r1.e(this.c, this.z.l(this.D), this.z.l(this.F));
            h1();
            if (this.N != f2) {
                if (f2 == 0.0f) {
                    Q0(true);
                    this.z.l(this.D).i(this);
                } else if (f2 == 1.0f) {
                    Q0(false);
                    this.z.l(this.F).i(this);
                }
            }
            this.N = Float.isNaN(f2) ? 0.0f : f2;
            if (Float.isNaN(f2)) {
                Log.v("MotionLayout", wd1.b() + " transitionToStart ");
                o1();
                return;
            }
            setProgress(f2);
        }
    }

    public void setTransition(a.b bVar) {
        this.z.Y(bVar);
        setState(TransitionState.SETUP);
        if (this.E == this.z.q()) {
            this.N = 1.0f;
            this.M = 1.0f;
            this.P = 1.0f;
        } else {
            this.N = 0.0f;
            this.M = 0.0f;
            this.P = 0.0f;
        }
        this.O = bVar.D(1) ? -1L : getNanoTime();
        int F = this.z.F();
        int q = this.z.q();
        if (F == this.D && q == this.F) {
            return;
        }
        this.D = F;
        this.F = q;
        this.z.X(F, q);
        this.r1.e(this.c, this.z.l(this.D), this.z.l(this.F));
        this.r1.i(this.D, this.F);
        this.r1.h();
        h1();
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = null;
        this.C = 0.0f;
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = 0;
        this.H = 0;
        this.I = true;
        this.J = new HashMap();
        this.K = 0L;
        this.L = 1.0f;
        this.M = 0.0f;
        this.N = 0.0f;
        this.P = 0.0f;
        this.R = false;
        this.S = false;
        this.W = 0;
        this.v0 = false;
        this.w0 = new wo7();
        this.x0 = new d();
        this.z0 = true;
        this.E0 = false;
        this.J0 = false;
        this.K0 = null;
        this.L0 = null;
        this.M0 = null;
        this.N0 = null;
        this.O0 = 0;
        this.P0 = -1L;
        this.Q0 = 0.0f;
        this.R0 = 0;
        this.S0 = 0.0f;
        this.T0 = false;
        this.U0 = false;
        this.c1 = new by3();
        this.d1 = false;
        this.f1 = null;
        this.g1 = null;
        this.h1 = 0;
        this.i1 = false;
        this.j1 = 0;
        this.k1 = new HashMap();
        this.o1 = new Rect();
        this.p1 = false;
        this.q1 = TransitionState.UNDEFINED;
        this.r1 = new f();
        this.s1 = false;
        this.t1 = new RectF();
        this.u1 = null;
        this.v1 = null;
        this.w1 = new ArrayList();
        c1(attributeSet);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.B = null;
        this.C = 0.0f;
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = 0;
        this.H = 0;
        this.I = true;
        this.J = new HashMap();
        this.K = 0L;
        this.L = 1.0f;
        this.M = 0.0f;
        this.N = 0.0f;
        this.P = 0.0f;
        this.R = false;
        this.S = false;
        this.W = 0;
        this.v0 = false;
        this.w0 = new wo7();
        this.x0 = new d();
        this.z0 = true;
        this.E0 = false;
        this.J0 = false;
        this.K0 = null;
        this.L0 = null;
        this.M0 = null;
        this.N0 = null;
        this.O0 = 0;
        this.P0 = -1L;
        this.Q0 = 0.0f;
        this.R0 = 0;
        this.S0 = 0.0f;
        this.T0 = false;
        this.U0 = false;
        this.c1 = new by3();
        this.d1 = false;
        this.f1 = null;
        this.g1 = null;
        this.h1 = 0;
        this.i1 = false;
        this.j1 = 0;
        this.k1 = new HashMap();
        this.o1 = new Rect();
        this.p1 = false;
        this.q1 = TransitionState.UNDEFINED;
        this.r1 = new f();
        this.s1 = false;
        this.t1 = new RectF();
        this.u1 = null;
        this.v1 = null;
        this.w1 = new ArrayList();
        c1(attributeSet);
    }
}
