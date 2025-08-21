package o;
/* loaded from: classes5.dex */
public abstract class yt3 {
    public static final vt7 a = new vt7("COMPLETING_ALREADY");
    public static final vt7 b = new vt7("COMPLETING_WAITING_CHILDREN");
    public static final vt7 c = new vt7("COMPLETING_RETRY");
    public static final vt7 d = new vt7("TOO_LATE_TO_CANCEL");
    public static final vt7 e = new vt7("SEALED");
    public static final f22 f = new f22(false);
    public static final f22 g = new f22(true);

    public static final Object g(Object obj) {
        if (obj instanceof kl3) {
            return new ll3((kl3) obj);
        }
        return obj;
    }

    public static final Object h(Object obj) {
        ll3 ll3Var;
        kl3 kl3Var;
        if (obj instanceof ll3) {
            ll3Var = (ll3) obj;
        } else {
            ll3Var = null;
        }
        if (ll3Var != null && (kl3Var = ll3Var.a) != null) {
            return kl3Var;
        }
        return obj;
    }
}
