package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import o.cr3;
/* loaded from: classes5.dex */
public interface c extends CoroutineContext.a {
    public static final b r0 = b.a;

    /* loaded from: classes5.dex */
    public static final class a {
        public static CoroutineContext.a a(c cVar, CoroutineContext.b bVar) {
            cr3.f(bVar, "key");
            if (bVar instanceof kotlin.coroutines.b) {
                kotlin.coroutines.b bVar2 = (kotlin.coroutines.b) bVar;
                if (!bVar2.a(cVar.getKey())) {
                    return null;
                }
                CoroutineContext.a b = bVar2.b(cVar);
                if (!(b instanceof CoroutineContext.a)) {
                    return null;
                }
                return b;
            } else if (c.r0 != bVar) {
                return null;
            } else {
                cr3.d(cVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return cVar;
            }
        }

        public static CoroutineContext b(c cVar, CoroutineContext.b bVar) {
            cr3.f(bVar, "key");
            if (bVar instanceof kotlin.coroutines.b) {
                kotlin.coroutines.b bVar2 = (kotlin.coroutines.b) bVar;
                if (bVar2.a(cVar.getKey()) && bVar2.b(cVar) != null) {
                    return EmptyCoroutineContext.INSTANCE;
                }
                return cVar;
            } else if (c.r0 == bVar) {
                return EmptyCoroutineContext.INSTANCE;
            } else {
                return cVar;
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements CoroutineContext.b {
        public static final /* synthetic */ b a = new b();
    }

    void d(Continuation continuation);

    Continuation g(Continuation continuation);
}
