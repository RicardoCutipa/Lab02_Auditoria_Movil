package com.bytedance.sdk.openadsdk.core.act;

import android.content.ComponentName;
import androidx.annotation.NonNull;
import o.q91;
import o.s91;
/* loaded from: classes.dex */
public class ActServiceConnection extends s91 {
    private NP mConnectionCallback;

    public ActServiceConnection(NP np) {
        this.mConnectionCallback = np;
    }

    @Override // o.s91
    public void onCustomTabsServiceConnected(@NonNull ComponentName componentName, @NonNull q91 q91Var) {
        NP np = this.mConnectionCallback;
        if (np != null) {
            np.EW(q91Var);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        NP np = this.mConnectionCallback;
        if (np != null) {
            np.EW();
        }
    }
}
