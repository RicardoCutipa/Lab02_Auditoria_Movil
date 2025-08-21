package o;
/* loaded from: classes.dex */
public abstract class wm3 {

    /* loaded from: classes.dex */
    public class a extends wm3 {
        @Override // o.wm3
        public vm3 a(String str) {
            return null;
        }
    }

    public static wm3 c() {
        return new a();
    }

    public abstract vm3 a(String str);

    public final vm3 b(String str) {
        vm3 a2 = a(str);
        if (a2 == null) {
            return vm3.a(str);
        }
        return a2;
    }
}
