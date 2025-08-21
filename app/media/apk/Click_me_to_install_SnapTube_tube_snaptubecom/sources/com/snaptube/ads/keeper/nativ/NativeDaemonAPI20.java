package com.snaptube.ads.keeper.nativ;

import android.content.Context;
import com.snaptube.ads.keeper.NativeDaemonBase;
/* loaded from: classes3.dex */
public class NativeDaemonAPI20 extends NativeDaemonBase {
    static {
        try {
            System.loadLibrary("daemon_api20");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public NativeDaemonAPI20(Context context) {
        super(context);
    }

    public native void doDaemon(String str, String str2, String str3);
}
