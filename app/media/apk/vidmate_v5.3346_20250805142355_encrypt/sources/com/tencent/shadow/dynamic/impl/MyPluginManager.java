package com.tencent.shadow.dynamic.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import com.tencent.shadow.dynamic.host.EnterCallback;
import j3.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k3.e;
/* loaded from: classes.dex */
public class MyPluginManager extends q3.b {
    private static final String TAG = "MyPluginManager";
    private ExecutorService executorService;
    private InstalledApk mInstalledPlugin;
    private static final Logger sLogger = LoggerFactory.getLogger(MyPluginManager.class);
    private static volatile String curAbi = "none";

    public MyPluginManager(Context context) {
        super(context);
        this.executorService = Executors.newSingleThreadExecutor();
        this.mInstalledPlugin = null;
    }

    private void bindPPS(String str) {
        bindPluginProcessService(getPluginProcessServiceName(str));
    }

    private boolean checkIsV7a() {
        try {
            System.loadLibrary("abichecker");
            return true;
        } catch (NullPointerException e) {
            e.printStackTrace();
            return false;
        } catch (UnsatisfiedLinkError e6) {
            e6.printStackTrace();
            return false;
        }
    }

    private boolean checkIsV8a() {
        try {
            System.loadLibrary("abicheckerV8a");
            return true;
        } catch (NullPointerException e) {
            e.printStackTrace();
            return false;
        } catch (UnsatisfiedLinkError e6) {
            e6.printStackTrace();
            return false;
        }
    }

    public static String getPluginProcessServiceName(String str) {
        return e.e("com.nemo.vidmate.shadow.service.", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$enter$0(EnterCallback enterCallback) {
        enterCallback.onCloseLoadingView();
        enterCallback.onEnterComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enter$1(Intent intent, Context context, String str, EnterCallback enterCallback) {
        try {
            intent.setClassName(context.getPackageName(), str);
            getPluginLoaderImpl().startPluginActivityInPluginProcess(context, intent);
            if (enterCallback != null) {
                new Handler(Looper.getMainLooper()).post(new f(1, enterCallback));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getBinder$2(String str, Intent intent) {
        bindPPS(str);
        getPluginLoaderImpl().startPluginService(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getBinder$3(String str, Context context, Intent intent, final o4.a aVar, String str2) {
        try {
            bindPPS(str);
            getPluginLoaderImpl().bindPluginService(intent, new ServiceConnection() { // from class: com.tencent.shadow.dynamic.impl.MyPluginManager.1
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    aVar.e(iBinder);
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    aVar.b();
                }
            }, 1);
            sLogger.report(Logger.STAT_START_SERVICE, new HashMap<String, String>(str, str2) { // from class: com.tencent.shadow.dynamic.impl.MyPluginManager.2
                public final /* synthetic */ String val$className;
                public final /* synthetic */ String val$partKey;

                {
                    this.val$partKey = str;
                    this.val$className = str2;
                    put("result", "1");
                    put("partKey", str);
                    put("activity", str2);
                }
            });
        } catch (Exception e) {
            sLogger.report(Logger.STAT_START_SERVICE, new HashMap<String, String>(str, str2) { // from class: com.tencent.shadow.dynamic.impl.MyPluginManager.3
                public final /* synthetic */ String val$className;
                public final /* synthetic */ String val$partKey;

                {
                    this.val$partKey = str;
                    this.val$className = str2;
                    put("result", "0");
                    put("partKey", str);
                    put("activity", str2);
                }
            }, e);
            throw new RuntimeException(e);
        }
    }

    public static void startService(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    @Override // com.tencent.shadow.dynamic.host.PluginManager
    public void enter(final Context context, long j6, final Intent intent, final EnterCallback enterCallback, Map<String, String> map) {
        String str;
        map.get("KEY_PLUGIN_PART_KEY");
        if (map.get("KEY_ACTIVITY_CLASSNAME") == null) {
            str = "com.nemo.vidmate.MainActivity";
        } else {
            str = map.get("KEY_ACTIVITY_CLASSNAME");
        }
        final String str2 = str;
        if (enterCallback != null) {
            enterCallback.onShowLoadingView(null);
        }
        this.executorService.execute(new Runnable() { // from class: com.tencent.shadow.dynamic.impl.a
            @Override // java.lang.Runnable
            public final void run() {
                MyPluginManager.this.lambda$enter$1(intent, context, str2, enterCallback);
            }
        });
    }

    @Override // com.tencent.shadow.core.manager.BasePluginManager
    public String getAbi() {
        if ("none".equals(curAbi)) {
            synchronized (MyPluginManager.class) {
                if ("none".equals(curAbi)) {
                    ArrayList<String> shadowSupportABIs = getShadowSupportABIs();
                    if (shadowSupportABIs.size() == 1) {
                        curAbi = shadowSupportABIs.get(0);
                    } else if (checkIsV7a()) {
                        curAbi = "armeabi-v7a";
                    } else if (checkIsV8a()) {
                        curAbi = "arm64-v8a";
                    } else {
                        curAbi = "armeabi";
                    }
                }
            }
        }
        return curAbi;
    }

    @Override // com.tencent.shadow.dynamic.host.PluginManager
    public o4.a<IBinder> getBinder(final Context context, Intent intent, Map<String, String> map) {
        final String str = map.get("KEY_PLUGIN_PART_KEY");
        final String str2 = map.get("KEY_ACTIVITY_CLASSNAME");
        boolean booleanValue = Boolean.valueOf(map.get("KEY_NEED_BIND")).booleanValue();
        final Intent intent2 = new Intent(intent);
        intent2.setClassName(context.getPackageName(), str2);
        if (!booleanValue) {
            this.executorService.execute(new Runnable() { // from class: com.tencent.shadow.dynamic.impl.b
                @Override // java.lang.Runnable
                public final void run() {
                    MyPluginManager.this.lambda$getBinder$2(str, intent2);
                }
            });
            return null;
        }
        final o4.a<IBinder> aVar = new o4.a<>();
        this.executorService.execute(new Runnable() { // from class: com.tencent.shadow.dynamic.impl.c
            @Override // java.lang.Runnable
            public final void run() {
                MyPluginManager.this.lambda$getBinder$3(str, context, intent2, aVar, str2);
            }
        });
        return aVar;
    }

    @Override // com.tencent.shadow.core.manager.BasePluginManager
    public String getName() {
        return "vidmate";
    }

    public ArrayList<String> getShadowSupportABIs() {
        return new ArrayList<>(Arrays.asList("armeabi-v7a,arm64-v8a,arm-v78a".replaceAll(" ", "").split(",")));
    }
}
