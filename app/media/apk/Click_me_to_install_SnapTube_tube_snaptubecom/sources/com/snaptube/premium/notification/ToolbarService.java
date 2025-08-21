package com.snaptube.premium.notification;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.snaptube.player_guide.c;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import o.o58;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0002\u0007\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0018\u0010\"\u001a\u00060 R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!¨\u0006#"}, d2 = {"Lcom/snaptube/premium/notification/ToolbarService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Lo/dd8;", "a", "(Landroid/content/Intent;)V", "onCreate", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "b", "()Z", "isManualStop", "d", "(Z)V", c.a, "Z", "isStartForeground", "Lcom/snaptube/premium/notification/ToolbarService$b;", "Lcom/snaptube/premium/notification/ToolbarService$b;", "innerBinder", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ToolbarService extends Service {
    public static final a d = new a(null);
    public boolean a;
    public boolean b;
    public final b c = new b();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final com.snaptube.premium.notification.b a(Context context, long j, boolean z) {
            cr3.f(context, "context");
            Intent intent = new Intent(context, ToolbarService.class);
            intent.putExtra("extra_junk_size", j);
            intent.putExtra("extra_is_force_start", z);
            try {
                o58.e("toolbar_service_start");
                return b(context, intent);
            } catch (Exception e) {
                o58.e("toolsbar_service_start_failed");
                NotificationToolBarHelper.a.R(context, j);
                ProductionEnv.logException("TmpDebugException", e);
                return null;
            }
        }

        public final com.snaptube.premium.notification.b b(Context context, Intent intent) {
            com.snaptube.premium.notification.b bVar = new com.snaptube.premium.notification.b(intent);
            context.getApplicationContext().bindService(intent, bVar, 1);
            return bVar;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public final class b extends Binder {
        public WeakReference a;

        public b() {
        }

        public final void a(ToolbarService toolbarService) {
            cr3.f(toolbarService, NotificationCompat.CATEGORY_SERVICE);
            this.a = new WeakReference(toolbarService);
        }

        public final ToolbarService b() {
            WeakReference weakReference = this.a;
            if (weakReference != null) {
                cr3.c(weakReference);
                return (ToolbarService) weakReference.get();
            }
            return null;
        }
    }

    public final void a(Intent intent) {
        boolean z;
        if (intent != null) {
            z = intent.getBooleanExtra("extra_is_force_start", false);
        } else {
            z = false;
        }
        if (!z && this.b) {
            return;
        }
        this.b = false;
        if (Build.VERSION.SDK_INT >= 26) {
            if (intent != null) {
                if (NavigationManager.A1(this, intent)) {
                    c();
                    return;
                } else {
                    NotificationToolBarHelper.a.R(this, intent.getLongExtra("extra_junk_size", 0L));
                    return;
                }
            }
            return;
        }
        startService(intent);
    }

    public final boolean b() {
        return this.a;
    }

    public final void c() {
        ProductionEnv.debugLog("ToolbarService", "startForegroundNotification");
        try {
            if (this.a) {
                return;
            }
            com.snaptube.premium.notification.a.a.b(this, STNotification.TOOLS_BAR.getChannelId());
            RemoteViews remoteViews = new RemoteViews(getPackageName(), (int) R.layout.notification_toolbar_layout);
            NotificationToolBarHelper.Companion companion = NotificationToolBarHelper.a;
            Notification A = companion.A(this, remoteViews);
            if (A != null) {
                startForeground(10216, A);
                this.a = true;
                companion.L();
            }
        } catch (Exception e) {
            o58.f("toolsbar_service_start_foreground_failed", e.getMessage());
        }
    }

    public final void d(boolean z) {
        this.b = z;
        this.a = false;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                stopForeground(1);
            } else {
                stopForeground(true);
            }
        } catch (Exception e) {
            o58.f("toolsbar_service_stop_failed", e.getMessage());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.c.a(this);
        o58.e("toolbar_service_bind");
        return this.c;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        cr3.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        NotificationToolBarHelper.a.e0(this);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        o58.e("toolsbar_service_create");
        ProductionEnv.debugLog("ToolbarService", "onCreate");
        c();
    }

    @Override // android.app.Service
    public void onDestroy() {
        d(false);
        NotificationToolBarHelper.a.r(false);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ProductionEnv.debugLog("ToolbarService", "onStartCommand");
        c();
        return 1;
    }
}
