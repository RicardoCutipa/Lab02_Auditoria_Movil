package o;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;
/* loaded from: classes.dex */
public abstract class zx3 {
    public static int f = -1;
    public int a;
    public int b;
    public String c;
    public int d;
    public HashMap e;

    public zx3() {
        int i = f;
        this.a = i;
        this.b = i;
        this.c = null;
    }

    public abstract void a(HashMap hashMap);

    @Override // 
    /* renamed from: b */
    public abstract zx3 clone();

    public zx3 c(zx3 zx3Var) {
        this.a = zx3Var.a;
        this.b = zx3Var.b;
        this.c = zx3Var.c;
        this.d = zx3Var.d;
        this.e = zx3Var.e;
        return this;
    }

    public abstract void d(HashSet hashSet);

    public abstract void e(Context context, AttributeSet attributeSet);

    public boolean f(String str) {
        String str2 = this.c;
        if (str2 != null && str != null) {
            return str.matches(str2);
        }
        return false;
    }

    public void g(int i) {
        this.a = i;
    }

    public zx3 i(int i) {
        this.b = i;
        return this;
    }

    public boolean j(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return Boolean.parseBoolean(obj.toString());
    }

    public float k(Object obj) {
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        return Float.parseFloat(obj.toString());
    }

    public int l(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return Integer.parseInt(obj.toString());
    }

    public void h(HashMap hashMap) {
    }
}
