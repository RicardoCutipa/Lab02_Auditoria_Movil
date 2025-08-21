package o;

import android.os.Process;
/* loaded from: classes2.dex */
public abstract class rz implements Runnable {
    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        a();
    }
}
