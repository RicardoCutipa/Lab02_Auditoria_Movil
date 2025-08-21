package o;

import android.os.Looper;
import android.os.MessageQueue;
import com.mobiuspace.framework.launchconductor.Policy;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public final class xi1 {
    public static final xi1 a = new xi1();
    public static final Queue b = new LinkedList();
    public static final ThreadPoolExecutor c = new ThreadPoolExecutor(0, Runtime.getRuntime().availableProcessors(), 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new q04("DelayInitLaunch"));
    public static final a d = new a();

    /* loaded from: classes3.dex */
    public static final class a implements MessageQueue.IdleHandler {

        /* renamed from: o.xi1$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public /* synthetic */ class C0573a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Policy.values().length];
                try {
                    iArr[Policy.BACKGROUND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            Policy policy;
            int i;
            if (xi1.b.size() > 0) {
                vg3 vg3Var = (vg3) xi1.b.poll();
                if (vg3Var != null) {
                    policy = vg3Var.x();
                } else {
                    policy = null;
                }
                if (policy == null) {
                    i = -1;
                } else {
                    i = C0573a.a[policy.ordinal()];
                }
                if (i == 1) {
                    xi1.c.execute(vg3Var);
                } else if (vg3Var != null) {
                    vg3Var.run();
                }
            }
            return !xi1.b.isEmpty();
        }
    }

    public final xi1 c(vg3 vg3Var) {
        cr3.f(vg3Var, "task");
        b.add(vg3Var);
        return this;
    }

    public final void d() {
        Looper.myQueue().addIdleHandler(d);
    }
}
