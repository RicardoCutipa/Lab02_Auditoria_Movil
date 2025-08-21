package o;

import android.content.Context;
import android.util.SparseArray;
/* loaded from: classes4.dex */
public class tm1 {
    public SparseArray a;
    public el5 b;
    public el5 c;
    public el5 d;
    public String f;
    public int e = -1;
    public boolean g = false;

    public tm1(Context context, String str) {
        this.f = str;
        if (this.a == null) {
            this.a = new SparseArray();
        }
        i();
    }

    public void a(el5 el5Var) {
        if (!this.g) {
            this.g = true;
            if (this.a == null) {
                this.a = new SparseArray();
            }
            i();
        }
        if (this.a.get(el5Var.b) != null) {
            return;
        }
        int i = el5Var.c;
        if (i > this.e) {
            this.d = el5Var;
            this.e = i;
        }
        this.a.put(el5Var.b, el5Var);
    }

    public final el5 b(el5 el5Var, int i) {
        el5 el5Var2 = new el5();
        el5Var2.a = el5Var.a;
        el5Var2.f = i;
        el5Var2.c = el5Var.c + 1;
        el5Var2.d = el5Var.e;
        if (i == 1) {
            el5Var2.b = this.c.b + 1;
        } else {
            el5Var2.b = this.b.b - 1;
        }
        return el5Var2;
    }

    public final el5 c() {
        el5 el5Var;
        int d = d();
        if (d >= 0) {
            el5Var = g(d);
        } else {
            el5Var = null;
        }
        if (el5Var != null) {
            return el5Var;
        }
        el5 el5Var2 = this.d;
        if (el5Var2 != null) {
            return b(el5Var2, 1);
        }
        return e();
    }

    public final int d() {
        el5 el5Var = this.c;
        if (el5Var != null) {
            int indexOfKey = this.a.indexOfKey(el5Var.b);
            if (indexOfKey < 0) {
                return -1;
            }
            return indexOfKey + 1;
        }
        return 0;
    }

    public el5 e() {
        el5 el5Var = new el5();
        el5Var.a = this.f;
        el5Var.f = 0;
        el5Var.c = 0;
        el5Var.b = 0;
        return el5Var;
    }

    public el5 f(int i) {
        el5 c;
        if (i == 0) {
            c = h();
            this.b = c;
        } else {
            c = c();
            this.c = c;
        }
        if (this.b == null || this.c == null) {
            this.b = c;
            this.c = c;
        }
        return c;
    }

    public final el5 g(int i) {
        if (i >= 0 && this.a.size() > i) {
            return (el5) this.a.valueAt(i);
        }
        return null;
    }

    public final el5 h() {
        if (this.b == null) {
            el5 j = j();
            this.b = j;
            return j;
        }
        return e();
    }

    public final void i() {
        if (this.a.size() == 0) {
            return;
        }
        el5 el5Var = (el5) this.a.valueAt(0);
        SparseArray sparseArray = this.a;
        el5 el5Var2 = (el5) sparseArray.valueAt(sparseArray.size() - 1);
        if (el5Var2.c > el5Var.c) {
            this.d = el5Var2;
        } else {
            this.d = el5Var;
        }
        this.e = this.d.c;
    }

    public final el5 j() {
        el5 g = g(0);
        if (g == null) {
            return e();
        }
        return g;
    }

    public void k(el5 el5Var) {
        this.a.clear();
        el5Var.c = 0;
        el5Var.b = 0;
        this.b = el5Var;
        this.c = el5Var;
        this.d = el5Var;
        this.e = 0;
        a(el5Var);
    }
}
