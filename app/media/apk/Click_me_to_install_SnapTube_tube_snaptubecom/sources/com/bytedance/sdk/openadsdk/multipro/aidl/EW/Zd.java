package com.bytedance.sdk.openadsdk.multipro.aidl.EW;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class Zd extends EW {
    public static ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> EW = new ConcurrentHashMap<>();
    private static volatile Zd NP;

    public static Zd EW() {
        if (NP == null) {
            synchronized (Zd.class) {
                try {
                    if (NP == null) {
                        NP = new Zd();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeDisLikeClosedCallback(String str, String str2) throws RemoteException {
        EW(str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerDisLikeClosedListener(String str, IDislikeClosedListener iDislikeClosedListener) throws RemoteException {
        RemoteCallbackList<IDislikeClosedListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iDislikeClosedListener);
        EW.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW, com.bytedance.sdk.openadsdk.IListenerManager
    public void unregisterDisLikeClosedListener(String str) throws RemoteException {
        if (!TextUtils.isEmpty(str)) {
            EW.remove(str);
        }
    }

    private synchronized void EW(String str, String str2) {
        RemoteCallbackList<IDislikeClosedListener> remoteCallbackList;
        try {
            ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> concurrentHashMap = EW;
            if (concurrentHashMap != null && (remoteCallbackList = concurrentHashMap.get(str)) != null) {
                int beginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < beginBroadcast; i++) {
                    IDislikeClosedListener broadcastItem = remoteCallbackList.getBroadcastItem(i);
                    if (broadcastItem != null && "onItemClickClosed".equals(str2)) {
                        broadcastItem.onItemClickClosed();
                    }
                }
                remoteCallbackList.finishBroadcast();
            }
        } catch (Throwable th) {
            ypP.EW("MultiProcess", "dislike '" + str2 + "'  throws Exception :", th);
        }
    }
}
