package com.nemo.vidmate.shadow.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.shadow.core.common.BasePluginProcessService;
import com.tencent.shadow.dynamic.host.PluginProcessService;
import com.video.fun.app.R;
import f3.c;
import f4.f;
import java.util.concurrent.TimeUnit;
import l.d;
import o4.a;
/* loaded from: classes.dex */
public class core extends c {

    /* renamed from: d  reason: collision with root package name */
    public static a<Intent> f1050d;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1051c = false;

    public core() {
        BasePluginProcessService.PPSOpt pPSOpt = PluginProcessService.ppsOpt;
        pPSOpt.doOdex = true;
        pPSOpt.useHostResource = true;
        if (f1050d == null) {
            a<Intent> aVar = new a<>();
            f1050d = aVar;
            new f(aVar, new d(8)).g(new y2.d(4, this));
        }
    }

    @Override // f3.c
    public final String c() {
        return "com.nemo.vidmate.pushmsg.VidmateService";
    }

    @Override // f3.c
    public final void d() {
        System.gc();
    }

    @Override // f3.c
    public final void e() {
        if (Build.VERSION.SDK_INT >= 26 && !this.f1051c) {
            Object systemService = getSystemService("notification");
            y4.f.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("vdmInitChannel");
                if (notificationChannel == null) {
                    notificationChannel = new NotificationChannel("vdmInitChannel", "com.nemo.vidmate", 2);
                    notificationChannel.enableVibration(false);
                    notificationChannel.enableLights(false);
                }
                notificationManager.createNotificationChannel(notificationChannel);
            }
            Notification.Builder builder = new Notification.Builder(this, "vdmInitChannel");
            builder.setSmallIcon(R.drawable.aaaa_notification);
            builder.setContentTitle("core loading...");
            try {
                startForeground(933, builder.build());
            } catch (Exception unused) {
            }
            this.f1051c = true;
        }
    }

    @Override // f3.c
    public final void f() {
        try {
            stopForeground(false);
        } catch (Exception unused) {
        }
        ((NotificationManager) getSystemService("notification")).cancel(933);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        if (f1050d != null) {
            f1050d = null;
        }
    }

    @Override // f3.c, android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        if (!PluginProcessService.ppsOpt.isMainProcess) {
            if (intent == null) {
                return 3;
            }
            e();
            String stringExtra = intent.getStringExtra("source");
            if (!TextUtils.isEmpty(stringExtra) && (stringExtra.startsWith("system_on_broadcast") || stringExtra.startsWith("main_activity_on_create"))) {
                v3.d.i(5L, TimeUnit.SECONDS).g(new y2.d(3, intent));
            } else {
                f1050d.e(intent);
            }
            return 3;
        }
        throw new IllegalStateException("isMainProcess is wrong, maybe vidmate.class is invoked by a class running in remote/core/internal, it will change the isMainProcess field".toString());
    }

    @Override // com.tencent.shadow.dynamic.host.PluginProcessService
    public final String partKey() {
        return "core";
    }
}
