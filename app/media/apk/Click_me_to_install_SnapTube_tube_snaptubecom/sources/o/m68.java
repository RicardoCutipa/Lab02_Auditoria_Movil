package o;

import com.snaptube.premium.search.plugin.log.TraceContext;
import com.snaptube.premium.search.plugin.log.TraceSearchException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public class m68 implements InvocationHandler {
    public th3 a;

    public m68(th3 th3Var) {
        this.a = th3Var;
    }

    public static TraceSearchException a(Throwable th) {
        TraceSearchException traceSearchException = new TraceSearchException(u18.a(th, null));
        traceSearchException.setTraceItems(TraceContext.getItems());
        return traceSearchException;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        int start = TraceContext.start();
        try {
            TraceContext.log("Start " + method.getName());
            return method.invoke(this.a, objArr);
        } finally {
        }
    }
}
