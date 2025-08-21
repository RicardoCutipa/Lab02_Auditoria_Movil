package com.snaptube.dataadapter;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
@Deprecated
/* loaded from: classes3.dex */
public class TraceProxy implements InvocationHandler {
    private final IYouTubeDataAdapter delegate;

    public TraceProxy(IYouTubeDataAdapter iYouTubeDataAdapter) {
        this.delegate = iYouTubeDataAdapter;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            String name = method.getName();
            TraceContext.log("Start " + name);
            return method.invoke(this.delegate, objArr);
        } finally {
        }
    }
}
