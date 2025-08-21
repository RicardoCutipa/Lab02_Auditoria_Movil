package o;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
/* loaded from: classes2.dex */
public abstract class k62 {
    public static Executor a() {
        return new xq6(Executors.newSingleThreadExecutor());
    }
}
