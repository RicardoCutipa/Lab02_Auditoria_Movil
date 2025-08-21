package com.tencent.shadow.dynamic.host;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import java.util.Map;
import o4.a;
/* loaded from: classes.dex */
public interface PluginManager {
    void enter(Context context, long j6, Intent intent, EnterCallback enterCallback, Map<String, String> map);

    a<IBinder> getBinder(Context context, Intent intent, Map<String, String> map);

    void registerPpsDisconnected(IPPSDisconnectedListener iPPSDisconnectedListener);
}
