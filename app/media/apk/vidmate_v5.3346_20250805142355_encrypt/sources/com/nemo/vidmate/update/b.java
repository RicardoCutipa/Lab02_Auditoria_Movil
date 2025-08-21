package com.nemo.vidmate.update;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.view.View;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.update.a;
import com.nemo.vidmate.update.b;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.core.manager.installplugin.encrypt.DecryptManager;
import com.tencent.shadow.dynamic.host.EnterCallback;
import com.tencent.shadow.dynamic.impl.MyPluginManager;
import e3.d;
import f3.h;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import k3.f;
import r5.e;
import y2.g;
/* compiled from: MainProcessInitWorkflow.kt */
/* loaded from: classes.dex */
public final class b extends j3.a {

    /* renamed from: d  reason: collision with root package name */
    public final MyPluginManager f1062d;
    public String e;

    /* renamed from: f  reason: collision with root package name */
    public f f1063f;

    /* renamed from: g  reason: collision with root package name */
    public volatile PluginConfig f1064g;

    /* renamed from: h  reason: collision with root package name */
    public PluginConfig f1065h;

    /* renamed from: i  reason: collision with root package name */
    public final Handler f1066i;

    /* compiled from: MainProcessInitWorkflow.kt */
    /* loaded from: classes.dex */
    public static final class a implements EnterCallback {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ EnterCallback f1068b;

        public a(EnterCallback enterCallback) {
            this.f1068b = enterCallback;
        }

        @Override // com.tencent.shadow.dynamic.host.EnterCallback
        public final void onBeforeEnter() {
        }

        @Override // com.tencent.shadow.dynamic.host.EnterCallback
        public final void onCloseLoadingView() {
            b.this.f1066i.post(new g(1, this.f1068b));
        }

        @Override // com.tencent.shadow.dynamic.host.EnterCallback
        public final void onEnterComplete() {
            b bVar = b.this;
            bVar.f1066i.post(new f3.g(2, this.f1068b, bVar));
        }

        @Override // com.tencent.shadow.dynamic.host.EnterCallback
        public final void onShowLoadingView(View view) {
            b.this.f1066i.post(new h(1, this.f1068b, view));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Application application, MyPluginManager myPluginManager) {
        super(application);
        y4.f.f(application, "context");
        y4.f.f(myPluginManager, "pluginManager");
        this.f1062d = myPluginManager;
        a.C0015a.f1061a = this;
        this.e = "-";
        this.f1063f = new f(application, myPluginManager);
        this.f1066i = new Handler(Looper.getMainLooper());
    }

    @Override // j3.a, com.nemo.vidmate.update.a
    public final void a() {
        d.f1206i.execute(new f3.g(1, this, null));
    }

    @Override // j3.a, com.nemo.vidmate.update.a
    public final void c(final Activity activity, final String str, final EnterCallback enterCallback) {
        y4.f.f(activity, "currentActivity");
        y4.f.f(str, "toActivityName");
        MyApplication myApplication = MyApplication.f1031g;
        d.a().execute(new y2.a(0));
        final HashMap hashMap = new HashMap();
        hashMap.put("KEY_PLUGIN_PART_KEY", "vidmate");
        hashMap.put("KEY_ACTIVITY_CLASSNAME", str);
        d.a().execute(new Runnable() { // from class: j3.e
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                com.nemo.vidmate.update.b bVar = this;
                Activity activity2 = activity;
                HashMap hashMap2 = hashMap;
                EnterCallback enterCallback2 = enterCallback;
                y4.f.f(str2, "$toActivityName");
                y4.f.f(bVar, "this$0");
                y4.f.f(activity2, "$currentActivity");
                y4.f.f(hashMap2, "$map");
                bVar.f1062d.enter(activity2, 1011L, activity2.getIntent(), new b.a(enterCallback2), hashMap2);
            }
        });
    }

    @Override // j3.a, com.nemo.vidmate.update.a
    public final void d() {
        f fVar = this.f1063f;
        PluginConfig pluginConfig = this.f2078c;
        if (pluginConfig == null) {
            return;
        }
        fVar.a(pluginConfig);
    }

    public final void f() {
        ActivityManager activityManager;
        d.f1200b.delete();
        Object systemService = this.f2077b.getSystemService("activity");
        if (systemService instanceof ActivityManager) {
            activityManager = (ActivityManager) systemService;
        } else {
            activityManager = null;
        }
        if (activityManager != null) {
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    int i6 = runningAppProcessInfo.pid;
                    if (i6 != myPid) {
                        Process.killProcess(i6);
                    }
                }
            }
        }
        if (j3.d.a(this.f2078c) == 47000) {
            return;
        }
        try {
            this.f1062d.deletePlugin(this.f2078c, "vidmate");
        } catch (Exception e) {
            boolean z5 = j3.c.f2079a;
            j3.c.f2080b.c("delete_plugin", "type", Logger.STAT_EXCEPTION, "processName", MyApplication.f1032h, "throwable", e);
        }
    }

    public final void g(String str, boolean z5) {
        String str2;
        long j6;
        PluginConfig.EncryptInfo encryptInfo;
        File file;
        if (z5) {
            try {
                f();
            } catch (Exception e) {
                e.printStackTrace();
                boolean z6 = j3.c.f2079a;
                j3.c.f2080b.c("pluginRun", "what", "deleteRunningFailed", "reason", e, "at", e.getStackTrace()[0], "where", "asset", "version", j3.d.b(this.f2078c));
            }
        } else {
            d.f1200b.delete();
        }
        this.f1064g = this.f2078c;
        File file2 = new File(d.f1200b.getParent(), "astpg.apk");
        file2.delete();
        File file3 = new File(d.f1200b.getParent(), "acft.json");
        file3.delete();
        File file4 = new File(d.f1200b.getParent(), "apkTemp");
        file4.delete();
        File file5 = new File(d.f1200b.getParent(), "configTemp.json");
        file5.delete();
        InputStream open = this.f2077b.getAssets().open("config.json");
        try {
            r5.c.c(open, file5);
            e.a(open);
            PluginConfig e6 = j3.c.e(file5);
            if (e6 != null) {
                PluginConfig.FileInfo fileInfo = e6.plugins.get("vidmate");
                if (fileInfo != null && (file = fileInfo.file) != null) {
                    str2 = file.getName();
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    open = this.f2077b.getAssets().open(str2);
                    try {
                        r5.c.c(open, file4);
                        e.a(open);
                        DecryptManager.INSTANCE.decrypt(e6, file4, file2, file5, file3);
                        this.f2078c = this.f1062d.installPlugin(file3, file2, "vidmate", false, null);
                        file3.renameTo(d.f1200b);
                        if (!d.e.exists()) {
                            try {
                                d.e.createNewFile();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        this.e = k3.e.e("asset ", str);
                        g3.c cVar = j3.c.f2080b;
                        Object[] objArr = new Object[8];
                        objArr[0] = "what";
                        objArr[1] = "useAsset";
                        objArr[2] = "from";
                        objArr[3] = str;
                        objArr[4] = "versionFrom";
                        objArr[5] = j3.d.b(this.f1064g);
                        objArr[6] = "decryptTime";
                        PluginConfig pluginConfig = this.f2078c;
                        if (pluginConfig != null && (encryptInfo = pluginConfig.encryptInfo) != null) {
                            j6 = encryptInfo.decryptTime;
                        } else {
                            j6 = 0;
                        }
                        objArr[7] = Long.valueOf(j6);
                        cVar.c("pluginRun", objArr);
                        return;
                    } finally {
                    }
                }
                throw new IllegalStateException("main plugin not found");
            }
            throw new IllegalStateException("can not find plugin file");
        } finally {
        }
    }
}
