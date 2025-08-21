package o;
/* loaded from: classes2.dex */
public class o98 {
    public final String a;
    public final String b;
    public final StackTraceElement[] c;
    public final o98 d;

    public o98(Throwable th, nm7 nm7Var) {
        o98 o98Var;
        this.a = th.getLocalizedMessage();
        this.b = th.getClass().getName();
        this.c = nm7Var.a(th.getStackTrace());
        Throwable cause = th.getCause();
        if (cause != null) {
            o98Var = new o98(cause, nm7Var);
        } else {
            o98Var = null;
        }
        this.d = o98Var;
    }
}
