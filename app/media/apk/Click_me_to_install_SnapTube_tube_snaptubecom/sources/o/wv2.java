package o;

import com.trello.rxlifecycle.OutsideLifecycleException;
import java.util.concurrent.CancellationException;
/* loaded from: classes4.dex */
public abstract class wv2 {
    public static final pu2 a = new a();
    public static final pu2 b = new b();
    public static final pu2 c = new c();

    /* loaded from: classes4.dex */
    public class a implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(Throwable th) {
            if (th instanceof OutsideLifecycleException) {
                return Boolean.TRUE;
            }
            b62.c(th);
            return Boolean.FALSE;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(Object obj) {
            return rx.c.B(new CancellationException());
        }
    }

    /* loaded from: classes4.dex */
    public class b implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(Boolean bool) {
            return bool;
        }
    }
}
