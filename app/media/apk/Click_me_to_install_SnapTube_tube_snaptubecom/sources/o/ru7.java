package o;
/* loaded from: classes2.dex */
public class ru7 implements vt0 {
    public static ru7 a;

    public static ru7 a() {
        if (a == null) {
            a = new ru7();
        }
        return a;
    }

    @Override // o.vt0
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
