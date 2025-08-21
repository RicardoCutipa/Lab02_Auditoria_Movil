package com.tencent.shadow.core.runtime;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import android.util.Log;
import com.tencent.shadow.core.common.BasePluginProcessService;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.host.EventHandler;
import com.tencent.shadow.core.host.HostBridgeHub;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.HashMap;
/* loaded from: classes.dex */
public abstract class ShadowService extends ShadowContext {
    public Service mPps;

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("nothing to dump");
    }

    public final ShadowApplication getApplication() {
        return this.mShadowApplication;
    }

    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onLowMemory() {
    }

    public void onRebind(Intent intent) {
    }

    @Deprecated
    public void onStart(Intent intent, int i6) {
    }

    public int onStartCommand(Intent intent, int i6, int i7) {
        return 2;
    }

    public void onTaskRemoved(Intent intent) {
    }

    public void onTrimMemory(int i6) {
    }

    public boolean onUnbind(Intent intent) {
        return false;
    }

    public Service pps() {
        return BasePluginProcessService.getInstance();
    }

    @Deprecated
    public final void setForeground(boolean z5) {
    }

    public final void setHostContextAsBase(Context context) {
        attachBaseContext(context);
    }

    public final void startForeground(int i6, Notification notification) {
        try {
            pps().startForeground(i6, notification);
        } catch (Exception e) {
            EventHandler clientHandler = HostBridgeHub.INSTANCE.getClientHandler();
            if (clientHandler != null) {
                HashMap hashMap = new HashMap();
                hashMap.put(Logger.STAT_EXCEPTION, Log.getStackTraceString(e));
                clientHandler.onCall("reportShadowException", hashMap);
            }
        }
    }

    public final void stopForeground(int i6) {
    }

    public final void stopForeground(boolean z5) {
        String str;
        Service pps = pps();
        try {
            pps.stopForeground(z5);
        } catch (Exception e) {
            if (pps != null) {
                str = pps.getClass().getSimpleName();
            } else {
                str = "";
            }
            Log.w("shadow", "stopForeground err=" + e + " service=" + str);
        }
    }

    public final void stopSelf() {
        stopService(new Intent(this, getClass()));
    }

    public final boolean stopSelfResult(int i6) {
        stopSelf();
        return true;
    }

    public final void stopSelf(int i6) {
        stopSelf();
    }
}
