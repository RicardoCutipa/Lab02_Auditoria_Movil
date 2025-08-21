package o;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public interface fd6 {

    /* loaded from: classes5.dex */
    public static final class a {
        public static /* synthetic */ void a(fd6 fd6Var, CancellationException cancellationException, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    cancellationException = null;
                }
                fd6Var.b(cancellationException);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
    }

    void b(CancellationException cancellationException);

    jk0 iterator();

    w17 p();

    w17 q();

    Object s();

    Object z(Continuation continuation);
}
