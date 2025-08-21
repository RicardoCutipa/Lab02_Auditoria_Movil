package o;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public abstract class qu {
    public Context b;
    public Handler a = new Handler(Looper.getMainLooper());
    public Set c = new HashSet();

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ nf3 a;

        public a(nf3 nf3Var) {
            this.a = nf3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((j10) fb1.a(qu.this.b)).K0().g(this.a);
        }
    }

    public qu(Context context) {
        this.b = context.getApplicationContext();
    }

    public boolean a(nf3 nf3Var) {
        if (this.c.contains(nf3Var)) {
            this.c.remove(nf3Var);
            return false;
        } else if (!b(nf3Var)) {
            return false;
        } else {
            d(nf3Var);
            return true;
        }
    }

    public abstract boolean b(nf3 nf3Var);

    public void c(nf3 nf3Var) {
        this.c.add(nf3Var);
        this.a.post(new a(nf3Var));
    }

    public abstract void d(nf3 nf3Var);
}
