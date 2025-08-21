package com.bytedance.sdk.openadsdk.multipro.aidl.NP;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class lc extends IFullScreenVideoAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.EW.lc.NP EW;

    public lc(com.bytedance.sdk.openadsdk.EW.lc.NP np) {
        this.EW = np;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.lc.3
            @Override // java.lang.Runnable
            public void run() {
                if (lc.this.EW != null) {
                    lc.this.EW.NP();
                }
                lc.this.EW();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.lc.1
            @Override // java.lang.Runnable
            public void run() {
                if (lc.this.EW != null) {
                    lc.this.EW.EW();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.lc.2
            @Override // java.lang.Runnable
            public void run() {
                if (lc.this.EW != null) {
                    lc.this.EW.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW() {
        this.EW = null;
    }
}
