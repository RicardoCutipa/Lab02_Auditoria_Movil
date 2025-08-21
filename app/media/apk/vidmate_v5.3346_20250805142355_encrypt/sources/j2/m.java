package j2;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f2041a;
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    public final d.b f2042b = new d.b();

    public m(ThreadPoolExecutor threadPoolExecutor) {
        this.f2041a = threadPoolExecutor;
    }
}
