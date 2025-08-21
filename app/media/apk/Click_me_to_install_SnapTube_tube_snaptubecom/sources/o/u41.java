package o;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
/* loaded from: classes.dex */
public final class u41 {
    public final Set a = new CopyOnWriteArraySet();
    public volatile Context b;

    public final void a(gf5 gf5Var) {
        cr3.f(gf5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Context context = this.b;
        if (context != null) {
            gf5Var.a(context);
        }
        this.a.add(gf5Var);
    }

    public final void b() {
        this.b = null;
    }

    public final void c(Context context) {
        cr3.f(context, "context");
        this.b = context;
        for (gf5 gf5Var : this.a) {
            gf5Var.a(context);
        }
    }

    public final Context d() {
        return this.b;
    }

    public final void e(gf5 gf5Var) {
        cr3.f(gf5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a.remove(gf5Var);
    }
}
