package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.j;
import androidx.work.impl.foreground.a;
import j0.b;
import java.util.UUID;
import x.h;
import y.c;
/* loaded from: classes.dex */
public class SystemForegroundService extends j implements a.InterfaceC0006a {

    /* renamed from: b  reason: collision with root package name */
    public Handler f286b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f287c;

    /* renamed from: d  reason: collision with root package name */
    public a f288d;
    public NotificationManager e;

    static {
        h.b("SystemFgService");
    }

    public final void b() {
        this.f286b = new Handler(Looper.getMainLooper());
        this.e = (NotificationManager) getApplicationContext().getSystemService("notification");
        a aVar = new a(getApplicationContext());
        this.f288d = aVar;
        if (aVar.f298j != null) {
            h.a().getClass();
        } else {
            aVar.f298j = this;
        }
    }

    @Override // androidx.lifecycle.j, android.app.Service
    public final void onCreate() {
        super.onCreate();
        b();
    }

    @Override // androidx.lifecycle.j, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        a aVar = this.f288d;
        aVar.f298j = null;
        synchronized (aVar.f293d) {
            aVar.f297i.c();
        }
        c cVar = aVar.f291b.f4718f;
        synchronized (cVar.f4694k) {
            cVar.f4693j.remove(aVar);
        }
    }

    @Override // androidx.lifecycle.j, android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        super.onStartCommand(intent, i6, i7);
        if (this.f287c) {
            h.a().getClass();
            a aVar = this.f288d;
            aVar.f298j = null;
            synchronized (aVar.f293d) {
                aVar.f297i.c();
            }
            c cVar = aVar.f291b.f4718f;
            synchronized (cVar.f4694k) {
                cVar.f4693j.remove(aVar);
            }
            b();
            this.f287c = false;
        }
        if (intent != null) {
            a aVar2 = this.f288d;
            aVar2.getClass();
            String action = intent.getAction();
            if ("ACTION_START_FOREGROUND".equals(action)) {
                h a6 = h.a();
                String.format("Started foreground service %s", intent);
                a6.getClass();
                String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
                ((b) aVar2.f292c).a(new f0.b(aVar2, aVar2.f291b.f4716c, stringExtra));
                aVar2.f(intent);
                return 3;
            } else if ("ACTION_NOTIFY".equals(action)) {
                aVar2.f(intent);
                return 3;
            } else if ("ACTION_CANCEL_WORK".equals(action)) {
                h a7 = h.a();
                String.format("Stopping foreground work for %s", intent);
                a7.getClass();
                String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
                if (stringExtra2 != null && !TextUtils.isEmpty(stringExtra2)) {
                    y.j jVar = aVar2.f291b;
                    UUID fromString = UUID.fromString(stringExtra2);
                    jVar.getClass();
                    ((b) jVar.f4717d).a(new h0.a(jVar, fromString));
                    return 3;
                }
                return 3;
            } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
                h.a().getClass();
                a.InterfaceC0006a interfaceC0006a = aVar2.f298j;
                if (interfaceC0006a != null) {
                    SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC0006a;
                    systemForegroundService.f287c = true;
                    h.a().getClass();
                    if (Build.VERSION.SDK_INT >= 26) {
                        systemForegroundService.stopForeground(true);
                    }
                    systemForegroundService.stopSelf();
                    return 3;
                }
                return 3;
            } else {
                return 3;
            }
        }
        return 3;
    }
}
