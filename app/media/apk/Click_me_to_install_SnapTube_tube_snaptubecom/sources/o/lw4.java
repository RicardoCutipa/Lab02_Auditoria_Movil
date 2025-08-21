package o;
/* loaded from: classes.dex */
public class lw4 {
    public Class a;
    public Class b;
    public Class c;

    public lw4() {
    }

    public void a(Class cls, Class cls2, Class cls3) {
        this.a = cls;
        this.b = cls2;
        this.c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        lw4 lw4Var = (lw4) obj;
        if (this.a.equals(lw4Var.a) && this.b.equals(lw4Var.b) && oi8.d(this.c, lw4Var.c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Class cls = this.c;
        if (cls != null) {
            i = cls.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.a + ", second=" + this.b + '}';
    }

    public lw4(Class cls, Class cls2, Class cls3) {
        a(cls, cls2, cls3);
    }
}
