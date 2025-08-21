package o;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.a;
import androidx.core.app.NotificationCompat;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.ku8;
/* loaded from: classes.dex */
public class nv4 implements Comparable {
    public static String[] D = {"position", SnapAdConstants.KEY_X, SnapAdConstants.KEY_Y, "width", "height", "pathRotate"};
    public int c;
    public n02 p;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float a = 1.0f;
    public int b = 0;
    public boolean d = false;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 1.0f;
    public float j = 1.0f;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public float m = 0.0f;
    public float n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    public float f613o = 0.0f;
    public int q = 0;
    public float w = Float.NaN;
    public float x = Float.NaN;
    public int y = -1;
    public LinkedHashMap z = new LinkedHashMap();
    public int A = 0;
    public double[] B = new double[18];
    public double[] C = new double[18];

    public void a(HashMap hashMap, int i) {
        for (String str : hashMap.keySet()) {
            ku8 ku8Var = (ku8) hashMap.get(str);
            str.hashCode();
            float f = 1.0f;
            float f2 = 0.0f;
            char c = 65535;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                        c = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c = 7;
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        c = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c = '\r';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    if (!Float.isNaN(this.g)) {
                        f2 = this.g;
                    }
                    ku8Var.c(i, f2);
                    break;
                case 1:
                    if (!Float.isNaN(this.h)) {
                        f2 = this.h;
                    }
                    ku8Var.c(i, f2);
                    break;
                case 2:
                    if (!Float.isNaN(this.m)) {
                        f2 = this.m;
                    }
                    ku8Var.c(i, f2);
                    break;
                case 3:
                    if (!Float.isNaN(this.n)) {
                        f2 = this.n;
                    }
                    ku8Var.c(i, f2);
                    break;
                case 4:
                    if (!Float.isNaN(this.f613o)) {
                        f2 = this.f613o;
                    }
                    ku8Var.c(i, f2);
                    break;
                case 5:
                    if (!Float.isNaN(this.x)) {
                        f2 = this.x;
                    }
                    ku8Var.c(i, f2);
                    break;
                case 6:
                    if (!Float.isNaN(this.i)) {
                        f = this.i;
                    }
                    ku8Var.c(i, f);
                    break;
                case 7:
                    if (!Float.isNaN(this.j)) {
                        f = this.j;
                    }
                    ku8Var.c(i, f);
                    break;
                case '\b':
                    if (!Float.isNaN(this.k)) {
                        f2 = this.k;
                    }
                    ku8Var.c(i, f2);
                    break;
                case '\t':
                    if (!Float.isNaN(this.l)) {
                        f2 = this.l;
                    }
                    ku8Var.c(i, f2);
                    break;
                case '\n':
                    if (!Float.isNaN(this.f)) {
                        f2 = this.f;
                    }
                    ku8Var.c(i, f2);
                    break;
                case 11:
                    if (!Float.isNaN(this.e)) {
                        f2 = this.e;
                    }
                    ku8Var.c(i, f2);
                    break;
                case '\f':
                    if (!Float.isNaN(this.w)) {
                        f2 = this.w;
                    }
                    ku8Var.c(i, f2);
                    break;
                case '\r':
                    if (!Float.isNaN(this.a)) {
                        f = this.a;
                    }
                    ku8Var.c(i, f);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(RequestTimeModel.DELIMITER)[1];
                        if (this.z.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.z.get(str2);
                            if (ku8Var instanceof ku8.b) {
                                ((ku8.b) ku8Var).i(i, constraintAttribute);
                                break;
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i + ", value" + constraintAttribute.e() + ku8Var);
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    }
            }
        }
    }

    public void b(View view) {
        float alpha;
        this.c = view.getVisibility();
        if (view.getVisibility() != 0) {
            alpha = 0.0f;
        } else {
            alpha = view.getAlpha();
        }
        this.a = alpha;
        this.d = false;
        this.e = view.getElevation();
        this.f = view.getRotation();
        this.g = view.getRotationX();
        this.h = view.getRotationY();
        this.i = view.getScaleX();
        this.j = view.getScaleY();
        this.k = view.getPivotX();
        this.l = view.getPivotY();
        this.m = view.getTranslationX();
        this.n = view.getTranslationY();
        this.f613o = view.getTranslationZ();
    }

    public void c(a.C0008a c0008a) {
        float f;
        a.d dVar = c0008a.c;
        int i = dVar.c;
        this.b = i;
        int i2 = dVar.b;
        this.c = i2;
        if (i2 != 0 && i == 0) {
            f = 0.0f;
        } else {
            f = dVar.d;
        }
        this.a = f;
        a.e eVar = c0008a.f;
        this.d = eVar.m;
        this.e = eVar.n;
        this.f = eVar.b;
        this.g = eVar.c;
        this.h = eVar.d;
        this.i = eVar.e;
        this.j = eVar.f;
        this.k = eVar.g;
        this.l = eVar.h;
        this.m = eVar.j;
        this.n = eVar.k;
        this.f613o = eVar.l;
        this.p = n02.c(c0008a.d.d);
        a.c cVar = c0008a.d;
        this.w = cVar.i;
        this.q = cVar.f;
        this.y = cVar.b;
        this.x = c0008a.c.e;
        for (String str : c0008a.g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) c0008a.g.get(str);
            if (constraintAttribute.g()) {
                this.z.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: d */
    public int compareTo(nv4 nv4Var) {
        return Float.compare(this.r, nv4Var.r);
    }

    public final boolean f(float f, float f2) {
        if (!Float.isNaN(f) && !Float.isNaN(f2)) {
            if (Math.abs(f - f2) <= 1.0E-6f) {
                return false;
            }
            return true;
        } else if (Float.isNaN(f) == Float.isNaN(f2)) {
            return false;
        } else {
            return true;
        }
    }

    public void g(nv4 nv4Var, HashSet hashSet) {
        if (f(this.a, nv4Var.a)) {
            hashSet.add("alpha");
        }
        if (f(this.e, nv4Var.e)) {
            hashSet.add("elevation");
        }
        int i = this.c;
        int i2 = nv4Var.c;
        if (i != i2 && this.b == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (f(this.f, nv4Var.f)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.w) || !Float.isNaN(nv4Var.w)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.x) || !Float.isNaN(nv4Var.x)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (f(this.g, nv4Var.g)) {
            hashSet.add("rotationX");
        }
        if (f(this.h, nv4Var.h)) {
            hashSet.add("rotationY");
        }
        if (f(this.k, nv4Var.k)) {
            hashSet.add("transformPivotX");
        }
        if (f(this.l, nv4Var.l)) {
            hashSet.add("transformPivotY");
        }
        if (f(this.i, nv4Var.i)) {
            hashSet.add("scaleX");
        }
        if (f(this.j, nv4Var.j)) {
            hashSet.add("scaleY");
        }
        if (f(this.m, nv4Var.m)) {
            hashSet.add("translationX");
        }
        if (f(this.n, nv4Var.n)) {
            hashSet.add("translationY");
        }
        if (f(this.f613o, nv4Var.f613o)) {
            hashSet.add("translationZ");
        }
    }

    public void h(float f, float f2, float f3, float f4) {
        this.s = f;
        this.t = f2;
        this.u = f3;
        this.v = f4;
    }

    public void i(Rect rect, View view, int i, float f) {
        h(rect.left, rect.top, rect.width(), rect.height());
        b(view);
        this.k = Float.NaN;
        this.l = Float.NaN;
        if (i != 1) {
            if (i == 2) {
                this.f = f + 90.0f;
                return;
            }
            return;
        }
        this.f = f - 90.0f;
    }

    public void j(Rect rect, androidx.constraintlayout.widget.a aVar, int i, int i2) {
        h(rect.left, rect.top, rect.width(), rect.height());
        c(aVar.A(i2));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return;
                    }
                }
            }
            float f = this.f + 90.0f;
            this.f = f;
            if (f > 180.0f) {
                this.f = f - 360.0f;
                return;
            }
            return;
        }
        this.f -= 90.0f;
    }

    public void k(View view) {
        h(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        b(view);
    }
}
