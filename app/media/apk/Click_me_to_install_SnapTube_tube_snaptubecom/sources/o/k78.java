package o;
/* loaded from: classes4.dex */
public class k78 {
    public i78 a;

    /* loaded from: classes4.dex */
    public static class b implements i78 {
        public b() {
        }

        @Override // o.i78
        public g78 a() {
            return new yx1();
        }
    }

    /* loaded from: classes4.dex */
    public static class c {
        public static final k78 a = new k78();
    }

    public static k78 b() {
        return c.a;
    }

    public g78 a() {
        return this.a.a().setEventName("ExtractVideoInfo").setAction("inner_fail");
    }

    public g78 c() {
        return this.a.a();
    }

    public g78 d() {
        return this.a.a().setEventName("Extract").setAction("inner_fail");
    }

    public void e(i78 i78Var) {
        this.a = i78Var;
    }

    public k78() {
        this.a = new b();
    }
}
