package o;
/* loaded from: classes2.dex */
public final class c78 {
    public final int a;
    public final ih6[] b;
    public final a78 c;
    public final Object d;

    public c78(ih6[] ih6VarArr, com.google.android.exoplayer2.trackselection.c[] cVarArr, Object obj) {
        this.b = ih6VarArr;
        this.c = new a78(cVarArr);
        this.d = obj;
        this.a = ih6VarArr.length;
    }

    public boolean a(c78 c78Var) {
        if (c78Var == null || c78Var.c.a != this.c.a) {
            return false;
        }
        for (int i = 0; i < this.c.a; i++) {
            if (!b(c78Var, i)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(c78 c78Var, int i) {
        if (c78Var == null || !ni8.e(this.b[i], c78Var.b[i]) || !ni8.e(this.c.a(i), c78Var.c.a(i))) {
            return false;
        }
        return true;
    }

    public boolean c(int i) {
        if (this.b[i] != null) {
            return true;
        }
        return false;
    }
}
