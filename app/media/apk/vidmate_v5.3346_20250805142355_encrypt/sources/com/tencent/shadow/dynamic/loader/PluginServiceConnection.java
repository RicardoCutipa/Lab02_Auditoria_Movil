package com.tencent.shadow.dynamic.loader;

import android.content.ComponentName;
import android.os.IBinder;
/* loaded from: classes.dex */
public interface PluginServiceConnection {
    public static final String DESCRIPTOR = "com.tencent.shadow.dynamic.loader.PluginServiceConnection";
    public static final int TRANSACTION_onServiceConnected = 1;
    public static final int TRANSACTION_onServiceDisconnected = 2;

    void onServiceConnected(ComponentName componentName, IBinder iBinder);

    void onServiceDisconnected(ComponentName componentName);
}
