package f0;

import android.app.Notification;
import androidx.work.impl.foreground.SystemForegroundService;
/* compiled from: SystemForegroundService.java */
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1299a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Notification f1300b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f1301c;

    public d(SystemForegroundService systemForegroundService, int i6, Notification notification) {
        this.f1301c = systemForegroundService;
        this.f1299a = i6;
        this.f1300b = notification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1301c.e.notify(this.f1299a, this.f1300b);
    }
}
