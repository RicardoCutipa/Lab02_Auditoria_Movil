package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R$styleable;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import o.qu8;
/* loaded from: classes.dex */
public class ly3 extends zx3 {
    public String g;
    public int h = -1;
    public float i = Float.NaN;
    public float j = Float.NaN;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public float m = Float.NaN;
    public float n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f603o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;
    public float t = Float.NaN;
    public int u = 0;
    public String v = null;
    public float w = Float.NaN;
    public float x = 0.0f;

    /* loaded from: classes.dex */
    public static class a {
        public static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyTimeCycle_android_alpha, 1);
            a.append(R$styleable.KeyTimeCycle_android_elevation, 2);
            a.append(R$styleable.KeyTimeCycle_android_rotation, 4);
            a.append(R$styleable.KeyTimeCycle_android_rotationX, 5);
            a.append(R$styleable.KeyTimeCycle_android_rotationY, 6);
            a.append(R$styleable.KeyTimeCycle_android_scaleX, 7);
            a.append(R$styleable.KeyTimeCycle_transitionPathRotate, 8);
            a.append(R$styleable.KeyTimeCycle_transitionEasing, 9);
            a.append(R$styleable.KeyTimeCycle_motionTarget, 10);
            a.append(R$styleable.KeyTimeCycle_framePosition, 12);
            a.append(R$styleable.KeyTimeCycle_curveFit, 13);
            a.append(R$styleable.KeyTimeCycle_android_scaleY, 14);
            a.append(R$styleable.KeyTimeCycle_android_translationX, 15);
            a.append(R$styleable.KeyTimeCycle_android_translationY, 16);
            a.append(R$styleable.KeyTimeCycle_android_translationZ, 17);
            a.append(R$styleable.KeyTimeCycle_motionProgress, 18);
            a.append(R$styleable.KeyTimeCycle_wavePeriod, 20);
            a.append(R$styleable.KeyTimeCycle_waveOffset, 21);
            a.append(R$styleable.KeyTimeCycle_waveShape, 19);
        }

        public static void a(ly3 ly3Var, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (a.get(index)) {
                    case 1:
                        ly3Var.i = typedArray.getFloat(index, ly3Var.i);
                        break;
                    case 2:
                        ly3Var.j = typedArray.getDimension(index, ly3Var.j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                    case 4:
                        ly3Var.k = typedArray.getFloat(index, ly3Var.k);
                        break;
                    case 5:
                        ly3Var.l = typedArray.getFloat(index, ly3Var.l);
                        break;
                    case 6:
                        ly3Var.m = typedArray.getFloat(index, ly3Var.m);
                        break;
                    case 7:
                        ly3Var.f603o = typedArray.getFloat(index, ly3Var.f603o);
                        break;
                    case 8:
                        ly3Var.n = typedArray.getFloat(index, ly3Var.n);
                        break;
                    case 9:
                        ly3Var.g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.x1) {
                            int resourceId = typedArray.getResourceId(index, ly3Var.b);
                            ly3Var.b = resourceId;
                            if (resourceId == -1) {
                                ly3Var.c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            ly3Var.c = typedArray.getString(index);
                            break;
                        } else {
                            ly3Var.b = typedArray.getResourceId(index, ly3Var.b);
                            break;
                        }
                    case 12:
                        ly3Var.a = typedArray.getInt(index, ly3Var.a);
                        break;
                    case 13:
                        ly3Var.h = typedArray.getInteger(index, ly3Var.h);
                        break;
                    case 14:
                        ly3Var.p = typedArray.getFloat(index, ly3Var.p);
                        break;
                    case 15:
                        ly3Var.q = typedArray.getDimension(index, ly3Var.q);
                        break;
                    case 16:
                        ly3Var.r = typedArray.getDimension(index, ly3Var.r);
                        break;
                    case 17:
                        ly3Var.s = typedArray.getDimension(index, ly3Var.s);
                        break;
                    case 18:
                        ly3Var.t = typedArray.getFloat(index, ly3Var.t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            ly3Var.v = typedArray.getString(index);
                            ly3Var.u = 7;
                            break;
                        } else {
                            ly3Var.u = typedArray.getInt(index, ly3Var.u);
                            break;
                        }
                    case 20:
                        ly3Var.w = typedArray.getFloat(index, ly3Var.w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            ly3Var.x = typedArray.getDimension(index, ly3Var.x);
                            break;
                        } else {
                            ly3Var.x = typedArray.getFloat(index, ly3Var.x);
                            break;
                        }
                }
            }
        }
    }

    public ly3() {
        this.d = 3;
        this.e = new HashMap();
    }

    public void U(HashMap hashMap) {
        for (String str : hashMap.keySet()) {
            qu8 qu8Var = (qu8) hashMap.get(str);
            if (qu8Var != null) {
                if (str.startsWith("CUSTOM")) {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((qu8.b) qu8Var).j(this.a, constraintAttribute, this.w, this.u, this.x);
                    }
                } else {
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
                        case -40300674:
                            if (str.equals("rotation")) {
                                c = '\b';
                                break;
                            }
                            break;
                        case -4379043:
                            if (str.equals("elevation")) {
                                c = '\t';
                                break;
                            }
                            break;
                        case 37232917:
                            if (str.equals("transitionPathRotate")) {
                                c = '\n';
                                break;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                c = 11;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            if (!Float.isNaN(this.l)) {
                                qu8Var.b(this.a, this.l, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case 1:
                            if (!Float.isNaN(this.m)) {
                                qu8Var.b(this.a, this.m, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (!Float.isNaN(this.q)) {
                                qu8Var.b(this.a, this.q, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case 3:
                            if (!Float.isNaN(this.r)) {
                                qu8Var.b(this.a, this.r, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case 4:
                            if (!Float.isNaN(this.s)) {
                                qu8Var.b(this.a, this.s, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case 5:
                            if (!Float.isNaN(this.t)) {
                                qu8Var.b(this.a, this.t, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case 6:
                            if (!Float.isNaN(this.f603o)) {
                                qu8Var.b(this.a, this.f603o, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case 7:
                            if (!Float.isNaN(this.p)) {
                                qu8Var.b(this.a, this.p, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case '\b':
                            if (!Float.isNaN(this.k)) {
                                qu8Var.b(this.a, this.k, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case '\t':
                            if (!Float.isNaN(this.j)) {
                                qu8Var.b(this.a, this.j, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case '\n':
                            if (!Float.isNaN(this.n)) {
                                qu8Var.b(this.a, this.n, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        case 11:
                            if (!Float.isNaN(this.i)) {
                                qu8Var.b(this.a, this.i, this.w, this.u, this.x);
                                break;
                            } else {
                                continue;
                            }
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            continue;
                    }
                }
            }
        }
    }

    @Override // o.zx3
    public void a(HashMap hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // o.zx3
    /* renamed from: b */
    public zx3 clone() {
        return new ly3().c(this);
    }

    @Override // o.zx3
    public zx3 c(zx3 zx3Var) {
        super.c(zx3Var);
        ly3 ly3Var = (ly3) zx3Var;
        this.g = ly3Var.g;
        this.h = ly3Var.h;
        this.u = ly3Var.u;
        this.w = ly3Var.w;
        this.x = ly3Var.x;
        this.t = ly3Var.t;
        this.i = ly3Var.i;
        this.j = ly3Var.j;
        this.k = ly3Var.k;
        this.n = ly3Var.n;
        this.l = ly3Var.l;
        this.m = ly3Var.m;
        this.f603o = ly3Var.f603o;
        this.p = ly3Var.p;
        this.q = ly3Var.q;
        this.r = ly3Var.r;
        this.s = ly3Var.s;
        return this;
    }

    @Override // o.zx3
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f603o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (this.e.size() > 0) {
            Iterator it2 = this.e.keySet().iterator();
            while (it2.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it2.next()));
            }
        }
    }

    @Override // o.zx3
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyTimeCycle));
    }

    @Override // o.zx3
    public void h(HashMap hashMap) {
        if (this.h == -1) {
            return;
        }
        if (!Float.isNaN(this.i)) {
            hashMap.put("alpha", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.j)) {
            hashMap.put("elevation", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.k)) {
            hashMap.put("rotation", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.l)) {
            hashMap.put("rotationX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.m)) {
            hashMap.put("rotationY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.q)) {
            hashMap.put("translationX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.r)) {
            hashMap.put("translationY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.s)) {
            hashMap.put("translationZ", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.n)) {
            hashMap.put("transitionPathRotate", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.f603o)) {
            hashMap.put("scaleX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.f603o)) {
            hashMap.put("scaleY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.t)) {
            hashMap.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.h));
        }
        if (this.e.size() > 0) {
            Iterator it2 = this.e.keySet().iterator();
            while (it2.hasNext()) {
                hashMap.put("CUSTOM," + ((String) it2.next()), Integer.valueOf(this.h));
            }
        }
    }
}
