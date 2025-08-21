package o;
/* loaded from: classes.dex */
public class qc4 {
    public static final qc4 b = new qc4();
    public final je4 a = new je4(20);

    public static qc4 b() {
        return b;
    }

    public pc4 a(String str) {
        if (str == null) {
            return null;
        }
        return (pc4) this.a.get(str);
    }

    public void c(String str, pc4 pc4Var) {
        if (str == null) {
            return;
        }
        this.a.put(str, pc4Var);
    }
}
