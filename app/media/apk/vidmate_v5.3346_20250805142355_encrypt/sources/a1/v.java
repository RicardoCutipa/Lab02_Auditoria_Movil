package a1;

import a1.f;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class v implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f81a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public int f82b = 2;

    /* renamed from: c  reason: collision with root package name */
    public boolean f83c;

    /* renamed from: d  reason: collision with root package name */
    public IBinder f84d;
    public final f.a e;

    /* renamed from: f  reason: collision with root package name */
    public ComponentName f85f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ w f86g;

    public v(w wVar, f.a aVar) {
        this.f86g = wVar;
        this.e = aVar;
    }

    public final void a() {
        this.f82b = 3;
        w wVar = this.f86g;
        d1.a aVar = wVar.f89f;
        Context context = wVar.f88d;
        Intent a6 = this.e.a(context);
        int i6 = this.e.f54c;
        aVar.getClass();
        boolean c6 = d1.a.c(context, a6, this, i6);
        this.f83c = c6;
        if (c6) {
            Message obtainMessage = this.f86g.e.obtainMessage(1, this.e);
            w wVar2 = this.f86g;
            wVar2.e.sendMessageDelayed(obtainMessage, wVar2.f91h);
            return;
        }
        this.f82b = 2;
        try {
            w wVar3 = this.f86g;
            d1.a aVar2 = wVar3.f89f;
            Context context2 = wVar3.f88d;
            aVar2.getClass();
            context2.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f86g.f87c) {
            this.f86g.e.removeMessages(1, this.e);
            this.f84d = iBinder;
            this.f85f = componentName;
            for (ServiceConnection serviceConnection : this.f81a.values()) {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
            this.f82b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f86g.f87c) {
            this.f86g.e.removeMessages(1, this.e);
            this.f84d = null;
            this.f85f = componentName;
            for (ServiceConnection serviceConnection : this.f81a.values()) {
                serviceConnection.onServiceDisconnected(componentName);
            }
            this.f82b = 2;
        }
    }
}
