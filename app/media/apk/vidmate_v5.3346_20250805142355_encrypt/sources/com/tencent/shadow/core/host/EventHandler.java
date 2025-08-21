package com.tencent.shadow.core.host;

import java.util.Map;
/* compiled from: EventHandler.kt */
/* loaded from: classes.dex */
public interface EventHandler {

    /* compiled from: EventHandler.kt */
    /* loaded from: classes.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object onCall$default(EventHandler eventHandler, String str, Map map, int i6, Object obj) {
            if (obj == null) {
                if ((i6 & 2) != 0) {
                    map = null;
                }
                return eventHandler.onCall(str, map);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCall");
        }
    }

    Object onCall(String str, Map<String, ? extends Object> map);
}
