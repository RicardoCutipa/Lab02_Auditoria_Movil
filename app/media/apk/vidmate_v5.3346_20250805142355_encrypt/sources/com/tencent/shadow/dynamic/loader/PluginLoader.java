package com.tencent.shadow.dynamic.loader;

import android.content.ComponentName;
import android.content.Intent;
/* loaded from: classes.dex */
public interface PluginLoader {
    public static final String DESCRIPTOR = "com.tencent.shadow.dynamic.loader.PluginLoader";
    public static final int TRANSACTION_bindPluginService = 7;
    public static final int TRANSACTION_convertActivityIntent = 4;
    public static final int TRANSACTION_startActivityInPluginProcess = 9;
    public static final int TRANSACTION_startPluginActivityInPluginProcess = 10;
    public static final int TRANSACTION_startPluginService = 5;
    public static final int TRANSACTION_stopPluginService = 6;
    public static final int TRANSACTION_unbindService = 8;

    boolean bindPluginService(Intent intent, PluginServiceConnection pluginServiceConnection, int i6);

    Intent convertActivityIntent(Intent intent);

    void startActivityInPluginProcess(Intent intent);

    void startPluginActivityInPluginProcess(Intent intent);

    ComponentName startPluginService(Intent intent);

    boolean stopPluginService(Intent intent);

    void unbindService(PluginServiceConnection pluginServiceConnection);
}
