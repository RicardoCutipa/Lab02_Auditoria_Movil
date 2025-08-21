package com.bytedance.sdk.openadsdk.multipro.aidl.NP;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class Zd extends IRewardAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.EW.oA.EW EW;

    public Zd(com.bytedance.sdk.openadsdk.EW.oA.EW ew) {
        this.EW = ew;
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.Zd.3
            @Override // java.lang.Runnable
            public void run() {
                if (Zd.this.EW != null) {
                    Zd.this.EW.NP();
                }
                Zd.this.EW();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.Zd.1
            @Override // java.lang.Runnable
            public void run() {
                if (Zd.this.EW != null) {
                    Zd.this.EW.EW();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.Zd.2
            @Override // java.lang.Runnable
            public void run() {
                if (Zd.this.EW != null) {
                    Zd.this.EW.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onRewardVerify(final boolean z, final int i, final String str, final int i2, final String str2) throws RemoteException {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.Zd.4
            @Override // java.lang.Runnable
            public void run() {
                if (Zd.this.EW != null) {
                    Zd.this.EW.EW(z, i, str, i2, str2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW() {
        this.EW = null;
    }
}
