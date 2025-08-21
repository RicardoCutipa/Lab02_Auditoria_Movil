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
import o.ku8;
/* loaded from: classes.dex */
public class ay3 extends zx3 {
    public String g;
    public int h = -1;
    public boolean i = false;
    public float j = Float.NaN;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public float m = Float.NaN;
    public float n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f527o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;
    public float t = Float.NaN;
    public float u = Float.NaN;
    public float v = Float.NaN;
    public float w = Float.NaN;

    /* loaded from: classes.dex */
    public static class a {
        public static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyAttribute_android_alpha, 1);
            a.append(R$styleable.KeyAttribute_android_elevation, 2);
            a.append(R$styleable.KeyAttribute_android_rotation, 4);
            a.append(R$styleable.KeyAttribute_android_rotationX, 5);
            a.append(R$styleable.KeyAttribute_android_rotationY, 6);
            a.append(R$styleable.KeyAttribute_android_transformPivotX, 19);
            a.append(R$styleable.KeyAttribute_android_transformPivotY, 20);
            a.append(R$styleable.KeyAttribute_android_scaleX, 7);
            a.append(R$styleable.KeyAttribute_transitionPathRotate, 8);
            a.append(R$styleable.KeyAttribute_transitionEasing, 9);
            a.append(R$styleable.KeyAttribute_motionTarget, 10);
            a.append(R$styleable.KeyAttribute_framePosition, 12);
            a.append(R$styleable.KeyAttribute_curveFit, 13);
            a.append(R$styleable.KeyAttribute_android_scaleY, 14);
            a.append(R$styleable.KeyAttribute_android_translationX, 15);
            a.append(R$styleable.KeyAttribute_android_translationY, 16);
            a.append(R$styleable.KeyAttribute_android_translationZ, 17);
            a.append(R$styleable.KeyAttribute_motionProgress, 18);
        }

        public static void a(ay3 ay3Var, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (a.get(index)) {
                    case 1:
                        ay3Var.j = typedArray.getFloat(index, ay3Var.j);
                        break;
                    case 2:
                        ay3Var.k = typedArray.getDimension(index, ay3Var.k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                    case 4:
                        ay3Var.l = typedArray.getFloat(index, ay3Var.l);
                        break;
                    case 5:
                        ay3Var.m = typedArray.getFloat(index, ay3Var.m);
                        break;
                    case 6:
                        ay3Var.n = typedArray.getFloat(index, ay3Var.n);
                        break;
                    case 7:
                        ay3Var.r = typedArray.getFloat(index, ay3Var.r);
                        break;
                    case 8:
                        ay3Var.q = typedArray.getFloat(index, ay3Var.q);
                        break;
                    case 9:
                        ay3Var.g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.x1) {
                            int resourceId = typedArray.getResourceId(index, ay3Var.b);
                            ay3Var.b = resourceId;
                            if (resourceId == -1) {
                                ay3Var.c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            ay3Var.c = typedArray.getString(index);
                            break;
                        } else {
                            ay3Var.b = typedArray.getResourceId(index, ay3Var.b);
                            break;
                        }
                    case 12:
                        ay3Var.a = typedArray.getInt(index, ay3Var.a);
                        break;
                    case 13:
                        ay3Var.h = typedArray.getInteger(index, ay3Var.h);
                        break;
                    case 14:
                        ay3Var.s = typedArray.getFloat(index, ay3Var.s);
                        break;
                    case 15:
                        ay3Var.t = typedArray.getDimension(index, ay3Var.t);
                        break;
                    case 16:
                        ay3Var.u = typedArray.getDimension(index, ay3Var.u);
                        break;
                    case 17:
                        ay3Var.v = typedArray.getDimension(index, ay3Var.v);
                        break;
                    case 18:
                        ay3Var.w = typedArray.getFloat(index, ay3Var.w);
                        break;
                    case 19:
                        ay3Var.f527o = typedArray.getDimension(index, ay3Var.f527o);
                        break;
                    case 20:
                        ay3Var.p = typedArray.getDimension(index, ay3Var.p);
                        break;
                }
            }
        }
    }

    public ay3() {
        this.d = 1;
        this.e = new HashMap();
    }

    public void R(String str, Object obj) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals("motionProgress")) {
                    c = 0;
                    break;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c = 1;
                    break;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 2;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 3;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = 4;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = 5;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = 6;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 7;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = '\b';
                    break;
                }
                break;
            case -760884510:
                if (str.equals("transformPivotX")) {
                    c = '\t';
                    break;
                }
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    c = '\n';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = 11;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = '\f';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = '\r';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = 14;
                    break;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    c = 15;
                    break;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.w = k(obj);
                return;
            case 1:
                this.g = obj.toString();
                return;
            case 2:
                this.m = k(obj);
                return;
            case 3:
                this.n = k(obj);
                return;
            case 4:
                this.t = k(obj);
                return;
            case 5:
                this.u = k(obj);
                return;
            case 6:
                this.v = k(obj);
                return;
            case 7:
                this.r = k(obj);
                return;
            case '\b':
                this.s = k(obj);
                return;
            case '\t':
                this.f527o = k(obj);
                return;
            case '\n':
                this.p = k(obj);
                return;
            case 11:
                this.l = k(obj);
                return;
            case '\f':
                this.k = k(obj);
                return;
            case '\r':
                this.q = k(obj);
                return;
            case 14:
                this.j = k(obj);
                return;
            case 15:
                this.h = l(obj);
                return;
            case 16:
                this.i = j(obj);
                return;
            default:
                return;
        }
    }

    @Override // o.zx3
    public void a(HashMap hashMap) {
        for (String str : hashMap.keySet()) {
            xk7 xk7Var = (xk7) hashMap.get(str);
            if (xk7Var != null) {
                if (str.startsWith("CUSTOM")) {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((ku8.b) xk7Var).i(this.a, constraintAttribute);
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
                            if (!Float.isNaN(this.m)) {
                                xk7Var.c(this.a, this.m);
                                break;
                            } else {
                                continue;
                            }
                        case 1:
                            if (!Float.isNaN(this.n)) {
                                xk7Var.c(this.a, this.n);
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            if (!Float.isNaN(this.t)) {
                                xk7Var.c(this.a, this.t);
                                break;
                            } else {
                                continue;
                            }
                        case 3:
                            if (!Float.isNaN(this.u)) {
                                xk7Var.c(this.a, this.u);
                                break;
                            } else {
                                continue;
                            }
                        case 4:
                            if (!Float.isNaN(this.v)) {
                                xk7Var.c(this.a, this.v);
                                break;
                            } else {
                                continue;
                            }
                        case 5:
                            if (!Float.isNaN(this.w)) {
                                xk7Var.c(this.a, this.w);
                                break;
                            } else {
                                continue;
                            }
                        case 6:
                            if (!Float.isNaN(this.r)) {
                                xk7Var.c(this.a, this.r);
                                break;
                            } else {
                                continue;
                            }
                        case 7:
                            if (!Float.isNaN(this.s)) {
                                xk7Var.c(this.a, this.s);
                                break;
                            } else {
                                continue;
                            }
                        case '\b':
                            if (!Float.isNaN(this.m)) {
                                xk7Var.c(this.a, this.f527o);
                                break;
                            } else {
                                continue;
                            }
                        case '\t':
                            if (!Float.isNaN(this.n)) {
                                xk7Var.c(this.a, this.p);
                                break;
                            } else {
                                continue;
                            }
                        case '\n':
                            if (!Float.isNaN(this.l)) {
                                xk7Var.c(this.a, this.l);
                                break;
                            } else {
                                continue;
                            }
                        case 11:
                            if (!Float.isNaN(this.k)) {
                                xk7Var.c(this.a, this.k);
                                break;
                            } else {
                                continue;
                            }
                        case '\f':
                            if (!Float.isNaN(this.q)) {
                                xk7Var.c(this.a, this.q);
                                break;
                            } else {
                                continue;
                            }
                        case '\r':
                            if (!Float.isNaN(this.j)) {
                                xk7Var.c(this.a, this.j);
                                break;
                            } else {
                                continue;
                            }
                    }
                }
            }
        }
    }

    @Override // o.zx3
    /* renamed from: b */
    public zx3 clone() {
        return new ay3().c(this);
    }

    @Override // o.zx3
    public zx3 c(zx3 zx3Var) {
        super.c(zx3Var);
        ay3 ay3Var = (ay3) zx3Var;
        this.h = ay3Var.h;
        this.i = ay3Var.i;
        this.j = ay3Var.j;
        this.k = ay3Var.k;
        this.l = ay3Var.l;
        this.m = ay3Var.m;
        this.n = ay3Var.n;
        this.f527o = ay3Var.f527o;
        this.p = ay3Var.p;
        this.q = ay3Var.q;
        this.r = ay3Var.r;
        this.s = ay3Var.s;
        this.t = ay3Var.t;
        this.u = ay3Var.u;
        this.v = ay3Var.v;
        this.w = ay3Var.w;
        return this;
    }

    @Override // o.zx3
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f527o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.w)) {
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
        a.a(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyAttribute));
    }

    @Override // o.zx3
    public void h(HashMap hashMap) {
        if (this.h == -1) {
            return;
        }
        if (!Float.isNaN(this.j)) {
            hashMap.put("alpha", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.k)) {
            hashMap.put("elevation", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.l)) {
            hashMap.put("rotation", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.m)) {
            hashMap.put("rotationX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.n)) {
            hashMap.put("rotationY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.f527o)) {
            hashMap.put("transformPivotX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.p)) {
            hashMap.put("transformPivotY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.t)) {
            hashMap.put("translationX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.u)) {
            hashMap.put("translationY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.v)) {
            hashMap.put("translationZ", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.q)) {
            hashMap.put("transitionPathRotate", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.r)) {
            hashMap.put("scaleX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.s)) {
            hashMap.put("scaleY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.w)) {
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
