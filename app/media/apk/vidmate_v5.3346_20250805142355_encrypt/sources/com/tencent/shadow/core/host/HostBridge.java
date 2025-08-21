package com.tencent.shadow.core.host;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;
/* compiled from: HostBridge.kt */
/* loaded from: classes.dex */
public class HostBridge {
    private final Type type;

    public HostBridge(Type type) {
        this.type = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object call$default(HostBridge hostBridge, String str, Map map, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                map = null;
            }
            return hostBridge.call(str, map);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: call");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object safeCall$default(HostBridge hostBridge, String str, Map map, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 2) != 0) {
                map = null;
            }
            return hostBridge.safeCall(str, map);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: safeCall");
    }

    public final Object call(String str, Map<String, ? extends Object> map) {
        if (this.type == Type.Host) {
            EventHandler clientHandler = HostBridgeHub.INSTANCE.getClientHandler();
            if (clientHandler != null) {
                return clientHandler.onCall(str, map);
            }
            return null;
        }
        EventHandler hostHandler = HostBridgeHub.INSTANCE.getHostHandler();
        if (hostHandler != null) {
            return hostHandler.onCall(str, map);
        }
        throw new IllegalStateException("host EventHandler not set");
    }

    public final Type getType() {
        return this.type;
    }

    public Object safeCall(String str, Map<String, ? extends Object> map) {
        try {
            return call(str, map);
        } catch (Exception e) {
            if (e instanceof InvocationTargetException) {
                return ((InvocationTargetException) e).getTargetException();
            }
            return e;
        }
    }
}
