package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R$styleable;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
/* loaded from: classes.dex */
public class my3 extends zx3 {
    public HashMap A;
    public int g = -1;
    public String h = null;
    public int i;
    public String j;
    public String k;
    public int l;
    public int m;
    public View n;

    /* renamed from: o  reason: collision with root package name */
    public float f608o;
    public boolean p;
    public boolean q;
    public boolean r;
    public float s;
    public float t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public RectF y;
    public RectF z;

    /* loaded from: classes.dex */
    public static class a {
        public static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyTrigger_framePosition, 8);
            a.append(R$styleable.KeyTrigger_onCross, 4);
            a.append(R$styleable.KeyTrigger_onNegativeCross, 1);
            a.append(R$styleable.KeyTrigger_onPositiveCross, 2);
            a.append(R$styleable.KeyTrigger_motionTarget, 7);
            a.append(R$styleable.KeyTrigger_triggerId, 6);
            a.append(R$styleable.KeyTrigger_triggerSlack, 5);
            a.append(R$styleable.KeyTrigger_motion_triggerOnCollision, 9);
            a.append(R$styleable.KeyTrigger_motion_postLayoutCollision, 10);
            a.append(R$styleable.KeyTrigger_triggerReceiver, 11);
            a.append(R$styleable.KeyTrigger_viewTransitionOnCross, 12);
            a.append(R$styleable.KeyTrigger_viewTransitionOnNegativeCross, 13);
            a.append(R$styleable.KeyTrigger_viewTransitionOnPositiveCross, 14);
        }

        public static void a(my3 my3Var, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (a.get(index)) {
                    case 1:
                        my3Var.j = typedArray.getString(index);
                        break;
                    case 2:
                        my3Var.k = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                    case 4:
                        my3Var.h = typedArray.getString(index);
                        break;
                    case 5:
                        my3Var.f608o = typedArray.getFloat(index, my3Var.f608o);
                        break;
                    case 6:
                        my3Var.l = typedArray.getResourceId(index, my3Var.l);
                        break;
                    case 7:
                        if (MotionLayout.x1) {
                            int resourceId = typedArray.getResourceId(index, my3Var.b);
                            my3Var.b = resourceId;
                            if (resourceId == -1) {
                                my3Var.c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            my3Var.c = typedArray.getString(index);
                            break;
                        } else {
                            my3Var.b = typedArray.getResourceId(index, my3Var.b);
                            break;
                        }
                    case 8:
                        int integer = typedArray.getInteger(index, my3Var.a);
                        my3Var.a = integer;
                        my3Var.s = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        my3Var.m = typedArray.getResourceId(index, my3Var.m);
                        break;
                    case 10:
                        my3Var.u = typedArray.getBoolean(index, my3Var.u);
                        break;
                    case 11:
                        my3Var.i = typedArray.getResourceId(index, my3Var.i);
                        break;
                    case 12:
                        my3Var.x = typedArray.getResourceId(index, my3Var.x);
                        break;
                    case 13:
                        my3Var.v = typedArray.getResourceId(index, my3Var.v);
                        break;
                    case 14:
                        my3Var.w = typedArray.getResourceId(index, my3Var.w);
                        break;
                }
            }
        }
    }

    public my3() {
        int i = zx3.f;
        this.i = i;
        this.j = null;
        this.k = null;
        this.l = i;
        this.m = i;
        this.n = null;
        this.f608o = 0.1f;
        this.p = true;
        this.q = true;
        this.r = true;
        this.s = Float.NaN;
        this.u = false;
        this.v = i;
        this.w = i;
        this.x = i;
        this.y = new RectF();
        this.z = new RectF();
        this.A = new HashMap();
        this.d = 5;
        this.e = new HashMap();
    }

    public final void A(String str, View view) {
        boolean z;
        if (str.length() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z || lowerCase.matches(str)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.e.get(str2);
                if (constraintAttribute != null) {
                    constraintAttribute.a(view);
                }
            }
        }
    }

    public final void B(RectF rectF, View view, boolean z) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // o.zx3
    /* renamed from: b */
    public zx3 clone() {
        return new my3().c(this);
    }

    @Override // o.zx3
    public zx3 c(zx3 zx3Var) {
        super.c(zx3Var);
        my3 my3Var = (my3) zx3Var;
        this.g = my3Var.g;
        this.h = my3Var.h;
        this.i = my3Var.i;
        this.j = my3Var.j;
        this.k = my3Var.k;
        this.l = my3Var.l;
        this.m = my3Var.m;
        this.n = my3Var.n;
        this.f608o = my3Var.f608o;
        this.p = my3Var.p;
        this.q = my3Var.q;
        this.r = my3Var.r;
        this.s = my3Var.s;
        this.t = my3Var.t;
        this.u = my3Var.u;
        this.y = my3Var.y;
        this.z = my3Var.z;
        this.A = my3Var.A;
        return this;
    }

    @Override // o.zx3
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyTrigger), context);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void y(float r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.my3.y(float, android.view.View):void");
    }

    public final void z(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            A(str, view);
            return;
        }
        if (this.A.containsKey(str)) {
            method = (Method) this.A.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.A.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.A.put(str, null);
                Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + wd1.d(view));
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            Log.e("KeyTrigger", "Exception in call \"" + this.h + "\"on class " + view.getClass().getSimpleName() + " " + wd1.d(view));
        }
    }

    @Override // o.zx3
    public void a(HashMap hashMap) {
    }

    @Override // o.zx3
    public void d(HashSet hashSet) {
    }
}
