package o;
/* loaded from: classes3.dex */
public class t69 {
    public String a;
    public String b;
    public String c;

    /* loaded from: classes3.dex */
    public static class a {
        public String a;
        public String b;
        public String c;

        public t69 a() {
            t69 t69Var = new t69();
            t69Var.i(this.a);
            t69Var.h(this.b);
            t69Var.g(this.c);
            return t69Var;
        }

        public a b(String str) {
            this.c = str;
            return this;
        }

        public a c(String str) {
            this.b = str;
            return this;
        }

        public a d(String str) {
            this.a = str;
            return this;
        }
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.b;
    }

    public String f() {
        return this.a;
    }

    public final void g(String str) {
        this.c = str;
    }

    public final void h(String str) {
        this.b = str;
    }

    public final void i(String str) {
        this.a = str;
    }
}
