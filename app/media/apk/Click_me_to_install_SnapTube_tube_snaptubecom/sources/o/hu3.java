package o;
/* loaded from: classes4.dex */
public class hu3 {
    public gu3 a;
    public fu3 b;

    /* loaded from: classes4.dex */
    public static class b implements gu3 {
        public b() {
        }

        @Override // o.gu3
        public fu3 create() {
            return new d();
        }
    }

    /* loaded from: classes4.dex */
    public static class c {
        public static final hu3 a = new hu3();
    }

    /* loaded from: classes4.dex */
    public static class d implements fu3 {
        public d() {
        }

        @Override // o.fu3
        public Object a(String str, String str2, String... strArr) {
            return null;
        }
    }

    public static hu3 b() {
        return c.a;
    }

    public final String a(String str) {
        if (str.contains("return")) {
            return "function fun() { " + str + " }";
        }
        return "function fun() { return " + str + " }";
    }

    public fu3 c() {
        if (this.b == null) {
            this.b = this.a.create();
        }
        return this.b;
    }

    public String d(String str) {
        try {
            return c().a(a(str), "fun", new String[0]).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public void e(gu3 gu3Var) {
        this.a = gu3Var;
    }

    public hu3() {
        this.a = new b();
    }
}
