package o;

import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes2.dex */
public class ex2 implements jn7 {
    public final ej8 a;
    public final TaskCompletionSource b;

    public ex2(ej8 ej8Var, TaskCompletionSource taskCompletionSource) {
        this.a = ej8Var;
        this.b = taskCompletionSource;
    }

    @Override // o.jn7
    public boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // o.jn7
    public boolean b(com.google.firebase.installations.local.b bVar) {
        if (bVar.k() && !this.a.f(bVar)) {
            this.b.setResult(lo3.a().b(bVar.b()).d(bVar.c()).c(bVar.h()).a());
            return true;
        }
        return false;
    }
}
