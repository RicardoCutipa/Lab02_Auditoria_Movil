package o;

import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes2.dex */
public class fx2 implements jn7 {
    public final TaskCompletionSource a;

    public fx2(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // o.jn7
    public boolean a(Exception exc) {
        return false;
    }

    @Override // o.jn7
    public boolean b(com.google.firebase.installations.local.b bVar) {
        if (!bVar.l() && !bVar.k() && !bVar.i()) {
            return false;
        }
        this.a.trySetResult(bVar.d());
        return true;
    }
}
