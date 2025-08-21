package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.multipro.aidl.EW.Zd;
import com.bytedance.sdk.openadsdk.multipro.aidl.EW.bTk;
import com.bytedance.sdk.openadsdk.multipro.aidl.EW.oA;
import com.bytedance.sdk.openadsdk.multipro.aidl.EW.oIF;
/* loaded from: classes.dex */
public class BinderPoolService extends Service {
    public static volatile boolean EW;
    private static boolean lc;
    private final Binder NP = new EW();

    /* loaded from: classes.dex */
    public static class EW extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i) throws RemoteException {
            if (i != 0) {
                if (i != 1) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    return null;
                                }
                                return com.bytedance.sdk.openadsdk.multipro.aidl.EW.NP.EW();
                            }
                            return Zd.EW();
                        }
                        return bTk.NP();
                    }
                    return com.bytedance.sdk.openadsdk.multipro.aidl.EW.lc.EW();
                }
                return oA.EW();
            }
            return oIF.EW();
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.NP;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        PS.NP(getApplicationContext());
        EW = true;
        if (!lc) {
            com.bytedance.sdk.component.utils.oIF.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService.1
                @Override // java.lang.Runnable
                public void run() {
                    dms.YeO().EW(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        lc = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
