package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.j;
import androidx.work.impl.background.systemalarm.d;
import h0.l;
import java.util.HashMap;
import java.util.WeakHashMap;
import x.h;
/* loaded from: classes.dex */
public class SystemAlarmService extends j implements d.c {

    /* renamed from: b  reason: collision with root package name */
    public d f250b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f251c;

    static {
        h.b("SystemAlarmService");
    }

    public final void b() {
        this.f251c = true;
        h.a().getClass();
        String str = l.f1799a;
        HashMap hashMap = new HashMap();
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = l.f1800b;
        synchronized (weakHashMap) {
            hashMap.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : hashMap.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                h.a().c(l.f1799a, String.format("WakeLock held for %s", hashMap.get(wakeLock)), new Throwable[0]);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.j, android.app.Service
    public final void onCreate() {
        super.onCreate();
        d dVar = new d(this);
        this.f250b = dVar;
        if (dVar.f277j != null) {
            h.a().getClass();
        } else {
            dVar.f277j = this;
        }
        this.f251c = false;
    }

    @Override // androidx.lifecycle.j, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f251c = true;
        this.f250b.d();
    }

    @Override // androidx.lifecycle.j, android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        super.onStartCommand(intent, i6, i7);
        if (this.f251c) {
            h.a().getClass();
            this.f250b.d();
            d dVar = new d(this);
            this.f250b = dVar;
            if (dVar.f277j != null) {
                h.a().getClass();
            } else {
                dVar.f277j = this;
            }
            this.f251c = false;
        }
        if (intent != null) {
            this.f250b.b(i7, intent);
            return 3;
        }
        return 3;
    }
}
