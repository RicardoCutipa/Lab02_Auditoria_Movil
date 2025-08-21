package o;

import android.content.Context;
/* loaded from: classes.dex */
public class l78 {
    public static l78 e;
    public t80 a;
    public i90 b;
    public w35 c;
    public ep7 d;

    public l78(Context context, rx7 rx7Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = new t80(applicationContext, rx7Var);
        this.b = new i90(applicationContext, rx7Var);
        this.c = new w35(applicationContext, rx7Var);
        this.d = new ep7(applicationContext, rx7Var);
    }

    public static synchronized l78 c(Context context, rx7 rx7Var) {
        l78 l78Var;
        synchronized (l78.class) {
            try {
                if (e == null) {
                    e = new l78(context, rx7Var);
                }
                l78Var = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return l78Var;
    }

    public t80 a() {
        return this.a;
    }

    public i90 b() {
        return this.b;
    }

    public w35 d() {
        return this.c;
    }

    public ep7 e() {
        return this.d;
    }
}
