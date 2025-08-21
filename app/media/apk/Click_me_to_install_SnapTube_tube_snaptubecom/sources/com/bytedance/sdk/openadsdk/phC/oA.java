package com.bytedance.sdk.openadsdk.phC;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA implements Zd {
    Handler EW = null;
    private Zd NP;

    public oA(Zd zd) {
        this.NP = zd;
    }

    private Context dZO() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object invoke = method.invoke(null, null);
            return (Application) invoke.getClass().getMethod("getApplication", null).invoke(invoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.phC.Zd
    public ExecutorService EW() {
        Zd zd = this.NP;
        if (zd != null && zd.EW() != null) {
            return this.NP.EW();
        }
        return Executors.newCachedThreadPool();
    }

    @Override // com.bytedance.sdk.openadsdk.phC.Zd
    public Context NP() {
        Zd zd = this.NP;
        if (zd != null && zd.NP() != null) {
            return this.NP.NP();
        }
        return dZO();
    }

    @Override // com.bytedance.sdk.openadsdk.phC.Zd
    public Handler Zd() {
        Zd zd = this.NP;
        if (zd != null && zd.oIF() != null) {
            return this.NP.Zd();
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.EW = handler;
        return handler;
    }

    @Override // com.bytedance.sdk.openadsdk.phC.Zd
    public JSONObject bTk() {
        Zd zd = this.NP;
        if (zd != null) {
            return zd.bTk();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.phC.Zd
    public String lc() {
        Zd zd = this.NP;
        if (zd != null && !TextUtils.isEmpty(zd.lc())) {
            return this.NP.lc();
        }
        return "null";
    }

    @Override // com.bytedance.sdk.openadsdk.phC.Zd
    public String oA() {
        Zd zd = this.NP;
        if (zd != null) {
            return zd.oA();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.phC.Zd
    public Map<String, String> oIF() {
        Zd zd = this.NP;
        if (zd != null && zd.oIF() != null) {
            return this.NP.oIF();
        }
        return new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.phC.Zd
    public JSONObject EW(JSONObject jSONObject) {
        Zd zd = this.NP;
        return zd != null ? zd.EW(jSONObject) : jSONObject;
    }
}
