package o;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public abstract class qu8 extends b38 {

    /* loaded from: classes.dex */
    public static class a extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setAlpha(f(f, j, view, by3Var));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends qu8 {
        public String l;
        public SparseArray m;
        public SparseArray n = new SparseArray();

        /* renamed from: o  reason: collision with root package name */
        public float[] f641o;
        public float[] p;

        public b(String str, SparseArray sparseArray) {
            this.l = str.split(RequestTimeModel.DELIMITER)[1];
            this.m = sparseArray;
        }

        @Override // o.b38
        public void b(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // o.b38
        public void e(int i) {
            int size = this.m.size();
            int h = ((ConstraintAttribute) this.m.valueAt(0)).h();
            double[] dArr = new double[size];
            int i2 = h + 2;
            this.f641o = new float[i2];
            this.p = new float[h];
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int keyAt = this.m.keyAt(i3);
                float[] fArr = (float[]) this.n.valueAt(i3);
                dArr[i3] = keyAt * 0.01d;
                ((ConstraintAttribute) this.m.valueAt(i3)).f(this.f641o);
                int i4 = 0;
                while (true) {
                    float[] fArr2 = this.f641o;
                    if (i4 < fArr2.length) {
                        dArr2[i3][i4] = fArr2[i4];
                        i4++;
                    }
                }
                double[] dArr3 = dArr2[i3];
                dArr3[h] = fArr[0];
                dArr3[h + 1] = fArr[1];
            }
            this.a = z81.a(i, dArr, dArr2);
        }

        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            boolean z;
            this.a.e(f, this.f641o);
            float[] fArr = this.f641o;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.i;
            if (Float.isNaN(this.j)) {
                float a = by3Var.a(view, this.l, 0);
                this.j = a;
                if (Float.isNaN(a)) {
                    this.j = 0.0f;
                }
            }
            float f4 = (float) ((this.j + ((j2 * 1.0E-9d) * f2)) % 1.0d);
            this.j = f4;
            this.i = j;
            float a2 = a(f4);
            this.h = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.p;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z2 = this.h;
                float f5 = this.f641o[i];
                if (f5 != 0.0d) {
                    z = true;
                } else {
                    z = false;
                }
                this.h = z2 | z;
                fArr2[i] = (f5 * a2) + f3;
                i++;
            }
            ((ConstraintAttribute) this.m.valueAt(0)).k(view, this.p);
            if (f2 != 0.0f) {
                this.h = true;
            }
            return this.h;
        }

        public void j(int i, ConstraintAttribute constraintAttribute, float f, int i2, float f2) {
            this.m.append(i, constraintAttribute);
            this.n.append(i, new float[]{f, f2});
            this.b = Math.max(this.b, i2);
        }
    }

    /* loaded from: classes.dex */
    public static class c extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setElevation(f(f, j, view, by3Var));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class d extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            return this.h;
        }

        public boolean j(View view, by3 by3Var, float f, long j, double d, double d2) {
            view.setRotation(f(f, j, view, by3Var) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class e extends qu8 {
        public boolean l = false;

        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(f(f, j, view, by3Var));
            } else if (this.l) {
                return false;
            } else {
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.l = true;
                    method = null;
                }
                Method method2 = method;
                if (method2 != null) {
                    try {
                        method2.invoke(view, Float.valueOf(f(f, j, view, by3Var)));
                    } catch (IllegalAccessException e) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e2);
                    }
                }
            }
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class f extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setRotation(f(f, j, view, by3Var));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class g extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setRotationX(f(f, j, view, by3Var));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class h extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setRotationY(f(f, j, view, by3Var));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class i extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setScaleX(f(f, j, view, by3Var));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class j extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setScaleY(f(f, j, view, by3Var));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class k extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setTranslationX(f(f, j, view, by3Var));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class l extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setTranslationY(f(f, j, view, by3Var));
            return this.h;
        }
    }

    /* loaded from: classes.dex */
    public static class m extends qu8 {
        @Override // o.qu8
        public boolean i(View view, float f, long j, by3 by3Var) {
            view.setTranslationZ(f(f, j, view, by3Var));
            return this.h;
        }
    }

    public static qu8 g(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    public static qu8 h(String str, long j2) {
        qu8 gVar;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c2 = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                    c2 = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c2 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c2 = 7;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c2 = '\b';
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c2 = 11;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                gVar = new g();
                break;
            case 1:
                gVar = new h();
                break;
            case 2:
                gVar = new k();
                break;
            case 3:
                gVar = new l();
                break;
            case 4:
                gVar = new m();
                break;
            case 5:
                gVar = new e();
                break;
            case 6:
                gVar = new i();
                break;
            case 7:
                gVar = new j();
                break;
            case '\b':
                gVar = new f();
                break;
            case '\t':
                gVar = new c();
                break;
            case '\n':
                gVar = new d();
                break;
            case 11:
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.c(j2);
        return gVar;
    }

    public float f(float f2, long j2, View view, by3 by3Var) {
        boolean z;
        this.a.e(f2, this.g);
        float[] fArr = this.g;
        float f3 = fArr[1];
        int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
        if (i2 == 0) {
            this.h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.j)) {
            float a2 = by3Var.a(view, this.f, 0);
            this.j = a2;
            if (Float.isNaN(a2)) {
                this.j = 0.0f;
            }
        }
        float f4 = (float) ((this.j + (((j2 - this.i) * 1.0E-9d) * f3)) % 1.0d);
        this.j = f4;
        by3Var.b(view, this.f, 0, f4);
        this.i = j2;
        float f5 = this.g[0];
        float a3 = (a(this.j) * f5) + this.g[2];
        if (f5 == 0.0f && i2 == 0) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        return a3;
    }

    public abstract boolean i(View view, float f2, long j2, by3 by3Var);
}
