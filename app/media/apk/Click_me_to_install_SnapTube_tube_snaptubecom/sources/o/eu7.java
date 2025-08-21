package o;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class eu7 implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
