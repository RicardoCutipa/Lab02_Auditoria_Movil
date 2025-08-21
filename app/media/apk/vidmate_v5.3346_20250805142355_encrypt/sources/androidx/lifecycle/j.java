package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.lifecycle.e;
/* compiled from: LifecycleService.java */
/* loaded from: classes.dex */
public class j extends Service implements g {

    /* renamed from: a  reason: collision with root package name */
    public final m f186a = new m(this);

    @Override // androidx.lifecycle.g
    public final e a() {
        return this.f186a.f188a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.f186a.a(e.b.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f186a.a(e.b.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m mVar = this.f186a;
        mVar.a(e.b.ON_STOP);
        mVar.a(e.b.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i6) {
        this.f186a.a(e.b.ON_START);
        super.onStart(intent, i6);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        return super.onStartCommand(intent, i6, i7);
    }
}
