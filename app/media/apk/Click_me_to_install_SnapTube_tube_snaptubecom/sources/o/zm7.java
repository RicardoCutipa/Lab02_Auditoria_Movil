package o;

import androidx.work.WorkerParameters;
/* loaded from: classes.dex */
public class zm7 implements Runnable {
    public c59 a;
    public String b;
    public WorkerParameters.a c;

    public zm7(c59 c59Var, String str, WorkerParameters.a aVar) {
        this.a = c59Var;
        this.b = str;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.s().k(this.b, this.c);
    }
}
