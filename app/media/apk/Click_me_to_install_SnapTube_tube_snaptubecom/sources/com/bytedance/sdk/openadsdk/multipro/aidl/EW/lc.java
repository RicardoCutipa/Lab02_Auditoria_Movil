package com.bytedance.sdk.openadsdk.multipro.aidl.EW;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import java.util.HashMap;
/* loaded from: classes.dex */
public class lc extends EW {
    private static final HashMap<String, RemoteCallbackList<ICommonPermissionListener>> EW = new HashMap<>();
    private static volatile lc NP;

    public static lc EW() {
        if (NP == null) {
            synchronized (lc.class) {
                try {
                    if (NP == null) {
                        NP = new lc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW, com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastPermissionListener(String str, String str2) throws RemoteException {
        RemoteCallbackList<ICommonPermissionListener> remove = EW.remove(str);
        if (remove == null) {
            return;
        }
        int beginBroadcast = remove.beginBroadcast();
        for (int i = 0; i < beginBroadcast; i++) {
            ICommonPermissionListener broadcastItem = remove.getBroadcastItem(i);
            if (broadcastItem != null) {
                if (str2 == null) {
                    broadcastItem.onGranted();
                } else {
                    broadcastItem.onDenied(str2);
                }
            }
        }
        remove.finishBroadcast();
        remove.kill();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerPermissionListener(String str, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
        if (iCommonPermissionListener == null) {
            return;
        }
        RemoteCallbackList<ICommonPermissionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iCommonPermissionListener);
        EW.put(str, remoteCallbackList);
    }
}
