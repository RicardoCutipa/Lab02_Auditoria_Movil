package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import o.cr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public interface CoroutineContext {

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
            cr3.f(coroutineContext2, "context");
            if (coroutineContext2 != EmptyCoroutineContext.INSTANCE) {
                return (CoroutineContext) coroutineContext2.fold(coroutineContext, new jv2() { // from class: kotlin.coroutines.CoroutineContext$plus$1
                    @Override // o.jv2
                    @NotNull
                    public final CoroutineContext invoke(@NotNull CoroutineContext coroutineContext3, @NotNull CoroutineContext.a aVar) {
                        CombinedContext combinedContext;
                        cr3.f(coroutineContext3, "acc");
                        cr3.f(aVar, "element");
                        CoroutineContext minusKey = coroutineContext3.minusKey(aVar.getKey());
                        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                        if (minusKey == emptyCoroutineContext) {
                            return aVar;
                        }
                        c.b bVar = c.r0;
                        c cVar = (c) minusKey.get(bVar);
                        if (cVar == null) {
                            combinedContext = new CombinedContext(minusKey, aVar);
                        } else {
                            CoroutineContext minusKey2 = minusKey.minusKey(bVar);
                            if (minusKey2 == emptyCoroutineContext) {
                                return new CombinedContext(aVar, cVar);
                            }
                            combinedContext = new CombinedContext(new CombinedContext(minusKey2, aVar), cVar);
                        }
                        return combinedContext;
                    }
                });
            }
            return coroutineContext;
        }
    }

    /* loaded from: classes5.dex */
    public interface a extends CoroutineContext {

        /* renamed from: kotlin.coroutines.CoroutineContext$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0496a {
            public static Object a(a aVar, Object obj, jv2 jv2Var) {
                cr3.f(jv2Var, "operation");
                return jv2Var.invoke(obj, aVar);
            }

            public static a b(a aVar, b bVar) {
                cr3.f(bVar, "key");
                if (cr3.a(aVar.getKey(), bVar)) {
                    cr3.d(aVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                    return aVar;
                }
                return null;
            }

            public static CoroutineContext c(a aVar, b bVar) {
                cr3.f(bVar, "key");
                if (cr3.a(aVar.getKey(), bVar)) {
                    return EmptyCoroutineContext.INSTANCE;
                }
                return aVar;
            }

            public static CoroutineContext d(a aVar, CoroutineContext coroutineContext) {
                cr3.f(coroutineContext, "context");
                return DefaultImpls.a(aVar, coroutineContext);
            }
        }

        @Override // kotlin.coroutines.CoroutineContext
        Object fold(Object obj, jv2 jv2Var);

        @Override // kotlin.coroutines.CoroutineContext
        a get(b bVar);

        b getKey();

        @Override // kotlin.coroutines.CoroutineContext
        CoroutineContext minusKey(b bVar);
    }

    /* loaded from: classes5.dex */
    public interface b {
    }

    Object fold(Object obj, jv2 jv2Var);

    a get(b bVar);

    CoroutineContext minusKey(b bVar);

    CoroutineContext plus(CoroutineContext coroutineContext);
}
