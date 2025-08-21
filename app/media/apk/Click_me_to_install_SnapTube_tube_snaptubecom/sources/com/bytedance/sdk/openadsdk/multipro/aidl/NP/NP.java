package com.bytedance.sdk.openadsdk.multipro.aidl.NP;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.core.lc.Zd;
import com.bytedance.sdk.openadsdk.lc.AJB;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class NP extends IDislikeClosedListener.Stub {
    private final Zd.EW EW;
    private final String NP;

    public NP(String str, Zd.EW ew) {
        this.NP = str;
        this.EW = ew;
    }

    @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
    public void onItemClickClosed() throws RemoteException {
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.NP.NP.1
            @Override // java.lang.Runnable
            public void run() {
                if (NP.this.EW != null) {
                    NP.this.EW.EW();
                    AJB.EW(6, NP.this.NP);
                }
            }
        });
    }
}
