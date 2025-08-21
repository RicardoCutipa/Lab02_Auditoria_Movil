package o;

import java.util.List;
/* loaded from: classes3.dex */
public class ga2 {
    public static final ThreadLocal c = new a();
    public String a;
    public List b;

    /* loaded from: classes3.dex */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ga2 initialValue() {
            return new ga2();
        }
    }

    public static ga2 a() {
        return (ga2) c.get();
    }

    public static void d() {
        c.remove();
    }

    public String b() {
        return this.a;
    }

    public List c() {
        return this.b;
    }

    public void e(String str) {
        this.a = str;
    }

    public void f(List list) {
        if (this.b != null) {
            return;
        }
        this.b = list;
    }
}
