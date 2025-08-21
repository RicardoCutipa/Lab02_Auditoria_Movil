package o;
/* loaded from: classes4.dex */
public final class rb4 {
    public static final rb4 a = new rb4();
    public static final q[] b = {new wc2(), new tn3()};

    public static final boolean a(String str) {
        q[] qVarArr;
        for (q qVar : b) {
            if (qVar.b(str)) {
                return qVar.a(str);
            }
        }
        return false;
    }
}
