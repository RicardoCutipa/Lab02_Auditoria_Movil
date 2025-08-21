package com.dywx.hybrid.event;

import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import o.ok6;
/* loaded from: classes2.dex */
public class RefreshEvent extends EventBase {
    public boolean doRefresh(ok6 ok6Var) {
        return onEvent(null);
    }

    @HandlerMethod
    public void onRefreshFinished(@Parameter("success") boolean z) {
    }
}
