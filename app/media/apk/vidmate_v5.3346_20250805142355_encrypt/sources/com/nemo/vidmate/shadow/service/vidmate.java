package com.nemo.vidmate.shadow.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.tencent.shadow.dynamic.host.PluginProcessService;
import com.video.fun.app.R;
import e3.b;
import e3.d;
import f3.c;
import f3.i;
import o4.a;
import y4.f;
/* loaded from: classes.dex */
public class vidmate extends c {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f1057d = 0;

    /* renamed from: c  reason: collision with root package name */
    public b f1058c = new b();

    static {
        PluginProcessService.ppsOpt.isMainProcess = true;
    }

    @Override // f3.c
    public final String c() {
        return "";
    }

    @Override // f3.c
    public final void d() {
        d.f1203f = true;
    }

    @Override // f3.c
    public final void e() {
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = getSystemService("notification");
            f.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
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
            builder.setContentTitle("VidMate".toLowerCase() + " loading...");
            try {
                startForeground(935, builder.build());
            } catch (Exception unused) {
            }
        }
    }

    @Override // f3.c
    public final void f() {
        try {
            stopForeground(true);
        } catch (Exception unused) {
        }
    }

    @Override // f3.c, com.tencent.shadow.dynamic.host.PluginProcessService, android.app.Service
    public final IBinder onBind(Intent intent) {
        super.onBind(intent);
        Intent intent2 = new Intent(intent);
        intent2.setClassName(this, "com.nemo.vidmate.ad.vdm.IntersDownloadService");
        a<IBinder> aVar = new a<>();
        PluginProcessService.sPluginLoaderSubject.g(new i(this, intent2, aVar, 1));
        b bVar = this.f1058c;
        bVar.f1196a = aVar;
        return bVar;
    }

    @Override // com.tencent.shadow.dynamic.host.PluginProcessService
    public final String partKey() {
        return "vidmate";
    }
}
