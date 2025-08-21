package o;

import java.util.concurrent.ThreadFactory;
import rx.d;
/* loaded from: classes5.dex */
public final class n45 extends rx.d {
    public final ThreadFactory a;

    public n45(ThreadFactory threadFactory) {
        this.a = threadFactory;
    }

    @Override // rx.d
    public d.a a() {
        return new p45(this.a);
    }
}
