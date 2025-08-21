package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.openadsdk.Mw.NP;
import com.bytedance.sdk.openadsdk.Mw.NP.EW;
import java.lang.reflect.Method;
import java.util.List;
/* loaded from: classes.dex */
public class BusMonitorDependWrapper implements NP {
    private NP EW;
    private Handler NP;

    public BusMonitorDependWrapper(NP np) {
        this.EW = np;
    }

    public static Context getReflectContext() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object invoke = method.invoke(null, null);
            return (Application) invoke.getClass().getMethod("getApplication", null).invoke(invoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Mw.NP
    public Context getContext() {
        NP np = this.EW;
        if (np != null && np.getContext() != null) {
            return this.EW.getContext();
        }
        return getReflectContext();
    }

    @Override // com.bytedance.sdk.openadsdk.Mw.NP
    public Handler getHandler() {
        NP np = this.EW;
        if (np != null && np.getHandler() != null) {
            return this.EW.getHandler();
        }
        if (this.NP == null) {
            HandlerThread handlerThread = new HandlerThread("pag_monitor");
            handlerThread.start();
            this.NP = new Handler(handlerThread.getLooper());
        }
        return this.NP;
    }

    @Override // com.bytedance.sdk.openadsdk.Mw.NP
    public int getOnceLogCount() {
        NP np = this.EW;
        if (np != null) {
            return np.getOnceLogCount();
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.Mw.NP
    public int getOnceLogInterval() {
        NP np = this.EW;
        if (np != null) {
            return np.getOnceLogInterval();
        }
        return 1000;
    }

    @Override // com.bytedance.sdk.openadsdk.Mw.NP
    public int getUploadIntervalTime() {
        int uploadIntervalTime;
        NP np = this.EW;
        if (np == null || (uploadIntervalTime = np.getUploadIntervalTime()) < 1800000) {
            return 1800000;
        }
        return uploadIntervalTime;
    }

    @Override // com.bytedance.sdk.openadsdk.Mw.NP
    public boolean isMonitorOpen() {
        NP np = this.EW;
        if (np != null) {
            return np.isMonitorOpen();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.Mw.NP
    public void onMonitorUpload(List<EW> list) {
        NP np = this.EW;
        if (np != null) {
            np.onMonitorUpload(list);
        }
    }
}
