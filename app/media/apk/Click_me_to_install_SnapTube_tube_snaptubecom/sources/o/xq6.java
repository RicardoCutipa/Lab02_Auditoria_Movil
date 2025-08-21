package o;

import java.util.concurrent.Executor;
/* loaded from: classes2.dex */
public class xq6 implements Executor {
    public final Executor a;

    /* loaded from: classes2.dex */
    public static class a implements Runnable {
        public final Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
            } catch (Exception e) {
                pb4.d("Executor", "Background execution failure.", e);
            }
        }
    }

    public xq6(Executor executor) {
        this.a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.execute(new a(runnable));
    }
}
