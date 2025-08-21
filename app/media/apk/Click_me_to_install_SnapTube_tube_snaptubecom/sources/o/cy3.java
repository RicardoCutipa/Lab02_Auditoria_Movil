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
/* loaded from: classes.dex */
public class cy3 extends zx3 {
    public String g = null;
    public int h = 0;
    public int i = -1;
    public String j = null;
    public float k = Float.NaN;
    public float l = 0.0f;
    public float m = 0.0f;
    public float n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public int f543o = -1;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;
    public float t = Float.NaN;
    public float u = Float.NaN;
    public float v = Float.NaN;
    public float w = Float.NaN;
    public float x = Float.NaN;
    public float y = Float.NaN;
    public float z = Float.NaN;

    /* loaded from: classes.dex */
    public static class a {
        public static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyCycle_motionTarget, 1);
            a.append(R$styleable.KeyCycle_framePosition, 2);
            a.append(R$styleable.KeyCycle_transitionEasing, 3);
            a.append(R$styleable.KeyCycle_curveFit, 4);
            a.append(R$styleable.KeyCycle_waveShape, 5);
            a.append(R$styleable.KeyCycle_wavePeriod, 6);
            a.append(R$styleable.KeyCycle_waveOffset, 7);
            a.append(R$styleable.KeyCycle_waveVariesBy, 8);
            a.append(R$styleable.KeyCycle_android_alpha, 9);
            a.append(R$styleable.KeyCycle_android_elevation, 10);
            a.append(R$styleable.KeyCycle_android_rotation, 11);
            a.append(R$styleable.KeyCycle_android_rotationX, 12);
            a.append(R$styleable.KeyCycle_android_rotationY, 13);
            a.append(R$styleable.KeyCycle_transitionPathRotate, 14);
            a.append(R$styleable.KeyCycle_android_scaleX, 15);
            a.append(R$styleable.KeyCycle_android_scaleY, 16);
            a.append(R$styleable.KeyCycle_android_translationX, 17);
            a.append(R$styleable.KeyCycle_android_translationY, 18);
            a.append(R$styleable.KeyCycle_android_translationZ, 19);
            a.append(R$styleable.KeyCycle_motionProgress, 20);
            a.append(R$styleable.KeyCycle_wavePhase, 21);
        }

        public static void b(cy3 cy3Var, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (a.get(index)) {
                    case 1:
                        if (MotionLayout.x1) {
                            int resourceId = typedArray.getResourceId(index, cy3Var.b);
                            cy3Var.b = resourceId;
                            if (resourceId == -1) {
                                cy3Var.c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            cy3Var.c = typedArray.getString(index);
                            break;
                        } else {
                            cy3Var.b = typedArray.getResourceId(index, cy3Var.b);
                            break;
                        }
                    case 2:
                        cy3Var.a = typedArray.getInt(index, cy3Var.a);
                        break;
                    case 3:
                        cy3Var.g = typedArray.getString(index);
                        break;
                    case 4:
                        cy3Var.h = typedArray.getInteger(index, cy3Var.h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            cy3Var.j = typedArray.getString(index);
                            cy3Var.i = 7;
                            break;
                        } else {
                            cy3Var.i = typedArray.getInt(index, cy3Var.i);
                            break;
                        }
                    case 6:
                        cy3Var.k = typedArray.getFloat(index, cy3Var.k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            cy3Var.l = typedArray.getDimension(index, cy3Var.l);
                            break;
                        } else {
                            cy3Var.l = typedArray.getFloat(index, cy3Var.l);
                            break;
                        }
                    case 8:
                        cy3Var.f543o = typedArray.getInt(index, cy3Var.f543o);
                        break;
                    case 9:
                        cy3Var.p = typedArray.getFloat(index, cy3Var.p);
                        break;
                    case 10:
                        cy3Var.q = typedArray.getDimension(index, cy3Var.q);
                        break;
                    case 11:
                        cy3Var.r = typedArray.getFloat(index, cy3Var.r);
                        break;
                    case 12:
                        cy3Var.t = typedArray.getFloat(index, cy3Var.t);
                        break;
                    case 13:
                        cy3Var.u = typedArray.getFloat(index, cy3Var.u);
                        break;
                    case 14:
                        cy3Var.s = typedArray.getFloat(index, cy3Var.s);
                        break;
                    case 15:
                        cy3Var.v = typedArray.getFloat(index, cy3Var.v);
                        break;
                    case 16:
                        cy3Var.w = typedArray.getFloat(index, cy3Var.w);
                        break;
                    case 17:
                        cy3Var.x = typedArray.getDimension(index, cy3Var.x);
                        break;
                    case 18:
                        cy3Var.y = typedArray.getDimension(index, cy3Var.y);
                        break;
                    case 19:
                        cy3Var.z = typedArray.getDimension(index, cy3Var.z);
                        break;
                    case 20:
                        cy3Var.n = typedArray.getFloat(index, cy3Var.n);
                        break;
                    case 21:
                        cy3Var.m = typedArray.getFloat(index, cy3Var.m) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                }
            }
        }
    }

    public cy3() {
        this.d = 4;
        this.e = new HashMap();
    }

    public void Y(HashMap hashMap) {
        vt8 vt8Var;
        vt8 vt8Var2;
        for (String str : hashMap.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.e.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.d() == ConstraintAttribute.AttributeType.FLOAT_TYPE && (vt8Var = (vt8) hashMap.get(str)) != null) {
                    vt8Var.e(this.a, this.i, this.j, this.f543o, this.k, this.l, this.m, constraintAttribute.e(), constraintAttribute);
                }
            } else {
                float Z = Z(str);
                if (!Float.isNaN(Z) && (vt8Var2 = (vt8) hashMap.get(str)) != null) {
                    vt8Var2.d(this.a, this.i, this.j, this.f543o, this.k, this.l, this.m, Z);
                }
            }
        }
    }

    public float Z(String str) {
        str.hashCode();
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
            case 156108012:
                if (str.equals("waveOffset")) {
                    c = '\f';
                    break;
                }
                break;
            case 1530034690:
                if (str.equals("wavePhase")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return this.t;
            case 1:
                return this.u;
            case 2:
                return this.x;
            case 3:
                return this.y;
            case 4:
                return this.z;
            case 5:
                return this.n;
            case 6:
                return this.v;
            case 7:
                return this.w;
            case '\b':
                return this.r;
            case '\t':
                return this.q;
            case '\n':
                return this.s;
            case 11:
                return this.p;
            case '\f':
                return this.l;
            case '\r':
                return this.m;
            default:
                if (!str.startsWith("CUSTOM")) {
                    Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                    return Float.NaN;
                }
                return Float.NaN;
        }
    }

    @Override // o.zx3
    public void a(HashMap hashMap) {
        wd1.g("KeyCycle", "add " + hashMap.size() + " values", 2);
        for (String str : hashMap.keySet()) {
            xk7 xk7Var = (xk7) hashMap.get(str);
            if (xk7Var != null) {
                str.hashCode();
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
                    case 156108012:
                        if (str.equals("waveOffset")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 1530034690:
                        if (str.equals("wavePhase")) {
                            c = '\r';
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        xk7Var.c(this.a, this.t);
                        continue;
                    case 1:
                        xk7Var.c(this.a, this.u);
                        continue;
                    case 2:
                        xk7Var.c(this.a, this.x);
                        continue;
                    case 3:
                        xk7Var.c(this.a, this.y);
                        continue;
                    case 4:
                        xk7Var.c(this.a, this.z);
                        continue;
                    case 5:
                        xk7Var.c(this.a, this.n);
                        continue;
                    case 6:
                        xk7Var.c(this.a, this.v);
                        continue;
                    case 7:
                        xk7Var.c(this.a, this.w);
                        continue;
                    case '\b':
                        xk7Var.c(this.a, this.r);
                        continue;
                    case '\t':
                        xk7Var.c(this.a, this.q);
                        continue;
                    case '\n':
                        xk7Var.c(this.a, this.s);
                        continue;
                    case 11:
                        xk7Var.c(this.a, this.p);
                        continue;
                    case '\f':
                        xk7Var.c(this.a, this.l);
                        continue;
                    case '\r':
                        xk7Var.c(this.a, this.m);
                        continue;
                    default:
                        if (!str.startsWith("CUSTOM")) {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + str);
                            break;
                        } else {
                            continue;
                        }
                }
            }
        }
    }

    @Override // o.zx3
    /* renamed from: b */
    public zx3 clone() {
        return new cy3().c(this);
    }

    @Override // o.zx3
    public zx3 c(zx3 zx3Var) {
        super.c(zx3Var);
        cy3 cy3Var = (cy3) zx3Var;
        this.g = cy3Var.g;
        this.h = cy3Var.h;
        this.i = cy3Var.i;
        this.j = cy3Var.j;
        this.k = cy3Var.k;
        this.l = cy3Var.l;
        this.m = cy3Var.m;
        this.n = cy3Var.n;
        this.f543o = cy3Var.f543o;
        this.p = cy3Var.p;
        this.q = cy3Var.q;
        this.r = cy3Var.r;
        this.s = cy3Var.s;
        this.t = cy3Var.t;
        this.u = cy3Var.u;
        this.v = cy3Var.v;
        this.w = cy3Var.w;
        this.x = cy3Var.x;
        this.y = cy3Var.y;
        this.z = cy3Var.z;
        return this;
    }

    @Override // o.zx3
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.z)) {
            hashSet.add("translationZ");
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
        a.b(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyCycle));
    }
}
