package com.dywx.hybrid.event;

import com.dywx.hybrid.bridge.EventListener;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import o.h13;
/* loaded from: classes2.dex */
public class EventBase extends BaseUrlHandler {
    public h13.a f;

    @HandlerMethod
    public final void listen(@EventListener h13.a aVar) {
        this.f = aVar;
        onListen();
    }

    public final boolean onEvent(Object obj) {
        h13.a aVar = this.f;
        if (aVar != null) {
            aVar.onEvent(obj);
            return true;
        }
        return false;
    }

    public void onListen() {
    }

    public void onRemoveListen() {
    }

    @HandlerMethod
    public final void removeListen() {
        this.f = null;
        onRemoveListen();
    }
}
