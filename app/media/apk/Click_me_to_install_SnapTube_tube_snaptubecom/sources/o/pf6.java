package o;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* loaded from: classes2.dex */
public final /* synthetic */ class pf6 implements Continuation {
    public static final Continuation a = new pf6();

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        String a2;
        a2 = ((oo3) task.getResult()).a();
        return a2;
    }
}
