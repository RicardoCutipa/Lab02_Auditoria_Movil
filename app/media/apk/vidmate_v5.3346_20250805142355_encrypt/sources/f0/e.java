package f0;

import androidx.work.impl.foreground.SystemForegroundService;
/* compiled from: SystemForegroundService.java */
/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1302a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f1303b;

    public e(SystemForegroundService systemForegroundService, int i6) {
        this.f1303b = systemForegroundService;
        this.f1302a = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1303b.e.cancel(this.f1302a);
    }
}
