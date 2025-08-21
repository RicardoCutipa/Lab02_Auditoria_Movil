package com.snaptube.premium.ClipMonitor;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.snaptube.base.BaseService;
import com.snaptube.premium.ClipMonitor.ClipMonitorService;
import com.snaptube.premium.utils.CopyLinkDownloadUtils;
import com.snaptube.util.ProductionEnv;
import o.dq3;
import o.fs;
import o.it0;
import o.kd8;
import o.lp2;
import o.o18;
import o.pt0;
import o.qt0;
import o.t57;
import o.vv7;
/* loaded from: classes3.dex */
public class ClipMonitorService extends BaseService {
    public static pt0 b;
    public kd8 a;

    public static pt0 e() {
        if (b == null) {
            b = new pt0();
        }
        return b;
    }

    public static boolean f(Context context) {
        if (vv7.h0(context) && vv7.S()) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void h(Context context) {
        if (t57.e()) {
            Intent intent = new Intent(context, ClipMonitorService.class);
            try {
                context.startService(intent);
            } catch (Throwable th) {
                ProductionEnv.throwExceptForDebugging(new SecurityException("Start service failed, the intent is: " + dq3.a(intent), th));
            }
        }
    }

    public static void i(Context context) {
        if (f(context)) {
            j(context);
        }
    }

    public static void j(final Context context) {
        if (f(context) && vv7.T()) {
            return;
        }
        if (f(context) && lp2.f.a(context).e()) {
            return;
        }
        o18.i(new Runnable() { // from class: o.ot0
            @Override // java.lang.Runnable
            public final void run() {
                ClipMonitorService.h(context);
            }
        });
    }

    public final /* synthetic */ void g(String str) {
        ProductionEnv.d("ClipMonitorService", str);
        CopyLinkDownloadUtils copyLinkDownloadUtils = CopyLinkDownloadUtils.a;
        String i = copyLinkDownloadUtils.i(str);
        if (copyLinkDownloadUtils.b(i, CopyLinkDownloadUtils.Position.CLIPBOARD_MONITOR) && !fs.a.c()) {
            qt0.a().b(i).c(this);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ProductionEnv.d("ClipMonitorService", "ClipMonitorService Create");
        kd8 b2 = kd8.b(this);
        this.a = b2;
        b2.d(new it0() { // from class: o.nt0
            @Override // o.it0
            public final void a(String str) {
                ClipMonitorService.this.g(str);
            }
        });
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.a.a();
        ProductionEnv.d("ClipMonitorService", "ClipMonitorService Destroy");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (!t57.e()) {
            stopSelf();
            return 1;
        }
        return 1;
    }
}
