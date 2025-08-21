package com.dywx.hybrid.handler;

import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import o.eq3;
/* loaded from: classes2.dex */
public class IntentHandler extends BaseUrlHandler {
    @HandlerMethod
    public boolean sendBroadcast(@Parameter("intentUri") String str) {
        return eq3.b(this.a, str);
    }

    @HandlerMethod
    public boolean sendLocalBroadcast(@Parameter("intentUri") String str) {
        return eq3.c(this.a, str);
    }

    @HandlerMethod
    public boolean startActivity(@Parameter("intentUri") String str) {
        return eq3.d(this.a, str);
    }

    @HandlerMethod
    public boolean startActivityForResult(@Parameter("intentUri") String str, @Parameter("requestCode") int i) {
        return eq3.e(this.a, str, i);
    }

    @HandlerMethod
    public boolean startService(@Parameter("intentUri") String str) {
        return eq3.f(this.a, str);
    }
}
