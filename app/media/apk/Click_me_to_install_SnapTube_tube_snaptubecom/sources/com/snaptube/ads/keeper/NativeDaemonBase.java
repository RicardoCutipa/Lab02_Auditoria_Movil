package com.snaptube.ads.keeper;

import android.content.Context;
import com.snaptube.ads.keeper.c;
/* loaded from: classes3.dex */
public class NativeDaemonBase {
    protected Context mContext;

    public NativeDaemonBase(Context context) {
        this.mContext = context;
    }

    public void onDaemonDead() {
        DaemonCrashInspector.f().m();
        c.a.a().onDaemonDead();
    }
}
