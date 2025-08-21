package com.bytedance.sdk.openadsdk.multipro.aidl.NP;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class EW extends IAppOpenAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.EW.Zd.NP EW;

    public EW(com.bytedance.sdk.openadsdk.EW.Zd.NP np) {
        this.EW = np;
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdClicked() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.EW.2
            @Override // java.lang.Runnable
            public void run() {
                if (EW.this.EW != null) {
                    EW.this.EW.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.EW.1
            @Override // java.lang.Runnable
            public void run() {
                if (EW.this.EW != null) {
                    EW.this.EW.EW();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdSkip() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.EW.3
            @Override // java.lang.Runnable
            public void run() {
                if (EW.this.EW != null) {
                    EW.this.EW.NP();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdTimeOver() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.EW.4
            @Override // java.lang.Runnable
            public void run() {
                if (EW.this.EW != null) {
                    EW.this.EW.lc();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onDestroy() throws RemoteException {
        EW();
    }

    private void EW() {
        this.EW = null;
    }
}
