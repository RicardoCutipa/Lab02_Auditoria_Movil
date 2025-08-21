package o;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import kotlin.Result;
/* loaded from: classes.dex */
public final class f51 implements kg0, vu2 {
    public final ig0 a;
    public final jh0 b;

    public f51(ig0 ig0Var, jh0 jh0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(jh0Var, "continuation");
        this.a = ig0Var;
        this.b = jh0Var;
    }

    public void a(Throwable th) {
        try {
            this.a.cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return dd8.a;
    }

    @Override // o.kg0
    public void onFailure(ig0 ig0Var, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(iOException, "e");
        if (!ig0Var.isCanceled()) {
            jh0 jh0Var = this.b;
            Result.a aVar = Result.Companion;
            jh0Var.resumeWith(Result.m508constructorimpl(kotlin.c.a(iOException)));
        }
    }

    @Override // o.kg0
    public void onResponse(ig0 ig0Var, gk6 gk6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(gk6Var, "response");
        this.b.resumeWith(Result.m508constructorimpl(gk6Var));
    }
}
