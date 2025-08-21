package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.HashMap;
/* loaded from: classes.dex */
public class jy3 extends ky3 {
    public String h = null;
    public int i = zx3.f;
    public int j = 0;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public float m = Float.NaN;
    public float n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f591o = Float.NaN;
    public float p = Float.NaN;
    public int q = 0;
    public float r = Float.NaN;
    public float s = Float.NaN;

    /* loaded from: classes.dex */
    public static class a {
        public static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyPosition_motionTarget, 1);
            a.append(R$styleable.KeyPosition_framePosition, 2);
            a.append(R$styleable.KeyPosition_transitionEasing, 3);
            a.append(R$styleable.KeyPosition_curveFit, 4);
            a.append(R$styleable.KeyPosition_drawPath, 5);
            a.append(R$styleable.KeyPosition_percentX, 6);
            a.append(R$styleable.KeyPosition_percentY, 7);
            a.append(R$styleable.KeyPosition_keyPositionType, 9);
            a.append(R$styleable.KeyPosition_sizePercent, 8);
            a.append(R$styleable.KeyPosition_percentWidth, 11);
            a.append(R$styleable.KeyPosition_percentHeight, 12);
            a.append(R$styleable.KeyPosition_pathMotionArc, 10);
        }

        public static void b(jy3 jy3Var, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (a.get(index)) {
                    case 1:
                        if (MotionLayout.x1) {
                            int resourceId = typedArray.getResourceId(index, jy3Var.b);
                            jy3Var.b = resourceId;
                            if (resourceId == -1) {
                                jy3Var.c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            jy3Var.c = typedArray.getString(index);
                            break;
                        } else {
                            jy3Var.b = typedArray.getResourceId(index, jy3Var.b);
                            break;
                        }
                    case 2:
                        jy3Var.a = typedArray.getInt(index, jy3Var.a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            jy3Var.h = typedArray.getString(index);
                            break;
                        } else {
                            jy3Var.h = n02.c[typedArray.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        jy3Var.g = typedArray.getInteger(index, jy3Var.g);
                        break;
                    case 5:
                        jy3Var.j = typedArray.getInt(index, jy3Var.j);
                        break;
                    case 6:
                        jy3Var.m = typedArray.getFloat(index, jy3Var.m);
                        break;
                    case 7:
                        jy3Var.n = typedArray.getFloat(index, jy3Var.n);
                        break;
                    case 8:
                        float f = typedArray.getFloat(index, jy3Var.l);
                        jy3Var.k = f;
                        jy3Var.l = f;
                        break;
                    case 9:
                        jy3Var.q = typedArray.getInt(index, jy3Var.q);
                        break;
                    case 10:
                        jy3Var.i = typedArray.getInt(index, jy3Var.i);
                        break;
                    case 11:
                        jy3Var.k = typedArray.getFloat(index, jy3Var.k);
                        break;
                    case 12:
                        jy3Var.l = typedArray.getFloat(index, jy3Var.l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                }
            }
            if (jy3Var.a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public jy3() {
        this.d = 2;
    }

    @Override // o.zx3
    /* renamed from: b */
    public zx3 clone() {
        return new jy3().c(this);
    }

    @Override // o.zx3
    public zx3 c(zx3 zx3Var) {
        super.c(zx3Var);
        jy3 jy3Var = (jy3) zx3Var;
        this.h = jy3Var.h;
        this.i = jy3Var.i;
        this.j = jy3Var.j;
        this.k = jy3Var.k;
        this.l = Float.NaN;
        this.m = jy3Var.m;
        this.n = jy3Var.n;
        this.f591o = jy3Var.f591o;
        this.p = jy3Var.p;
        this.r = jy3Var.r;
        this.s = jy3Var.s;
        return this;
    }

    @Override // o.zx3
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyPosition));
    }

    public void m(int i) {
        this.q = i;
    }

    public void n(String str, Object obj) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c = 0;
                    break;
                }
                break;
            case -1127236479:
                if (str.equals("percentWidth")) {
                    c = 1;
                    break;
                }
                break;
            case -1017587252:
                if (str.equals("percentHeight")) {
                    c = 2;
                    break;
                }
                break;
            case -827014263:
                if (str.equals("drawPath")) {
                    c = 3;
                    break;
                }
                break;
            case -200259324:
                if (str.equals("sizePercent")) {
                    c = 4;
                    break;
                }
                break;
            case 428090547:
                if (str.equals("percentX")) {
                    c = 5;
                    break;
                }
                break;
            case 428090548:
                if (str.equals("percentY")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.h = obj.toString();
                return;
            case 1:
                this.k = k(obj);
                return;
            case 2:
                this.l = k(obj);
                return;
            case 3:
                this.j = l(obj);
                return;
            case 4:
                float k = k(obj);
                this.k = k;
                this.l = k;
                return;
            case 5:
                this.m = k(obj);
                return;
            case 6:
                this.n = k(obj);
                return;
            default:
                return;
        }
    }

    @Override // o.zx3
    public void a(HashMap hashMap) {
    }
}
