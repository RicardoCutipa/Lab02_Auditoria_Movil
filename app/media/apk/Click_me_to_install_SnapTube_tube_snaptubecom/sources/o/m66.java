package o;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
/* loaded from: classes3.dex */
public class m66 extends kc1 {
    public final fc1 g;
    public final ExecutorService h;

    public m66(String str) {
        this(str, q18.f);
    }

    @Override // o.kc1
    public Object d(dk dkVar) {
        if (this.d) {
            return super.d(dkVar);
        }
        throw new ExecutionException(new IllegalStateException("The client has been shut down."));
    }

    public m66(String str, ExecutorService executorService) {
        this.g = new dh2(str);
        this.h = executorService;
    }
}
