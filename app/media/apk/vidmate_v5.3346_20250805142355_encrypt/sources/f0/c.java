package f0;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
/* compiled from: SystemForegroundService.java */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1295a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Notification f1296b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1297c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f1298d;

    public c(SystemForegroundService systemForegroundService, int i6, Notification notification, int i7) {
        this.f1298d = systemForegroundService;
        this.f1295a = i6;
        this.f1296b = notification;
        this.f1297c = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1298d.startForeground(this.f1295a, this.f1296b, this.f1297c);
        } else {
            this.f1298d.startForeground(this.f1295a, this.f1296b);
        }
    }
}
