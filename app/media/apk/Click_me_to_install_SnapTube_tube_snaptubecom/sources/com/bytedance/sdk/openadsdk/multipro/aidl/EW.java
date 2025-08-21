package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.multipro.aidl.EW.Zd;
import com.bytedance.sdk.openadsdk.multipro.aidl.EW.bTk;
import com.bytedance.sdk.openadsdk.multipro.aidl.EW.oA;
import com.bytedance.sdk.openadsdk.multipro.aidl.EW.oIF;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
/* loaded from: classes.dex */
public class EW {
    private static final EW NP = new EW();
    private IBinderPool EW;
    private NP lc;
    private long Zd = 0;
    private final ServiceConnection oA = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.EW.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            MP.EW(new dZO("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.EW.2.1
                @Override // java.lang.Runnable
                public void run() {
                    EW.this.EW = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        EW.this.EW.asBinder().linkToDeath(EW.this.bTk, 0);
                    } catch (RemoteException e) {
                        ypP.EW("TTAD.BinderPool", "onServiceConnected throws :", e);
                    }
                    long unused = EW.this.Zd;
                    if (EW.this.lc != null) {
                        EW.this.lc.onServiceConnected();
                    }
                }
            }, 5);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };
    private final IBinder.DeathRecipient bTk = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.EW.3
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MP.EW(new dZO("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.EW.3.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (EW.this.EW.asBinder().isBinderAlive()) {
                            EW.this.EW.asBinder().unlinkToDeath(EW.this.bTk, 0);
                        }
                    } catch (Exception e) {
                        ypP.EW("TTAD.BinderPool", e.getMessage());
                    }
                    EW.this.EW = null;
                    EW.this.Zd();
                }
            }, 5);
        }
    };

    private EW() {
        Zd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zd() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            lc();
        }
    }

    public void NP() {
        try {
            Context EW = PS.EW();
            EW.startService(new Intent(EW, BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    public void lc() {
        try {
            Context EW = PS.EW();
            EW.bindService(new Intent(EW, BinderPoolService.class), this.oA, 1);
            this.Zd = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    public static EW EW() {
        return NP;
    }

    public void EW(NP np) {
        this.lc = np;
        if (this.EW != null) {
            MP.EW(new dZO("onServiceConnected2") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    if (EW.this.lc != null) {
                        EW.this.lc.onServiceConnected();
                    }
                }
            }, 5);
        }
    }

    public IBinder EW(int i) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                try {
                    IBinderPool iBinderPool = this.EW;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i);
                    }
                    return null;
                } catch (RemoteException e) {
                    ypP.EW("TTAD.BinderPool", e.getMessage());
                    WDI.dZO("queryBinder error");
                    return null;
                }
            } else if (i != 0) {
                if (i != 1) {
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
                return oA.EW();
            } else {
                return oIF.EW();
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
