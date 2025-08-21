package a1;

import a1.b;
import a1.f;
import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import java.util.HashMap;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class w extends f implements Handler.Callback {

    /* renamed from: d  reason: collision with root package name */
    public final Context f88d;
    public final l1.e e;
    @GuardedBy("mConnectionStatus")

    /* renamed from: c  reason: collision with root package name */
    public final HashMap<f.a, v> f87c = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    public final d1.a f89f = d1.a.b();

    /* renamed from: g  reason: collision with root package name */
    public final long f90g = 5000;

    /* renamed from: h  reason: collision with root package name */
    public final long f91h = 300000;

    public w(Context context) {
        this.f88d = context.getApplicationContext();
        this.e = new l1.e(context.getMainLooper(), this);
    }

    @Override // a1.f
    public final boolean a(f.a aVar, b.h hVar, String str) {
        boolean z5;
        if (hVar != null) {
            synchronized (this.f87c) {
                v vVar = this.f87c.get(aVar);
                if (vVar == null) {
                    vVar = new v(this, aVar);
                    aVar.a(this.f88d);
                    vVar.f81a.put(hVar, hVar);
                    vVar.a();
                    this.f87c.put(aVar, vVar);
                } else {
                    this.e.removeMessages(0, aVar);
                    if (!vVar.f81a.containsKey(hVar)) {
                        w wVar = vVar.f86g;
                        d1.a aVar2 = wVar.f89f;
                        vVar.e.a(wVar.f88d);
                        vVar.f81a.put(hVar, hVar);
                        int i6 = vVar.f82b;
                        if (i6 != 1) {
                            if (i6 == 2) {
                                vVar.a();
                            }
                        } else {
                            hVar.onServiceConnected(vVar.f85f, vVar.f84d);
                        }
                    } else {
                        String valueOf = String.valueOf(aVar);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(valueOf);
                        throw new IllegalStateException(sb.toString());
                    }
                }
                z5 = vVar.f83c;
            }
            return z5;
        }
        throw new NullPointerException("ServiceConnection must not be null");
    }

    @Override // a1.f
    public final void b(f.a aVar, b.h hVar) {
        if (hVar != null) {
            synchronized (this.f87c) {
                v vVar = this.f87c.get(aVar);
                if (vVar != null) {
                    if (vVar.f81a.containsKey(hVar)) {
                        d1.a aVar2 = vVar.f86g.f89f;
                        vVar.f81a.remove(hVar);
                        if (vVar.f81a.isEmpty()) {
                            this.e.sendMessageDelayed(this.e.obtainMessage(0, aVar), this.f90g);
                        }
                    } else {
                        String valueOf = String.valueOf(aVar);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 76);
                        sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                        sb.append(valueOf);
                        throw new IllegalStateException(sb.toString());
                    }
                } else {
                    String valueOf2 = String.valueOf(aVar);
                    StringBuilder sb2 = new StringBuilder(valueOf2.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(valueOf2);
                    throw new IllegalStateException(sb2.toString());
                }
            }
            return;
        }
        throw new NullPointerException("ServiceConnection must not be null");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i6 = message.what;
        if (i6 != 0) {
            if (i6 != 1) {
                return false;
            }
            synchronized (this.f87c) {
                f.a aVar = (f.a) message.obj;
                v vVar = this.f87c.get(aVar);
                if (vVar != null && vVar.f82b == 3) {
                    ComponentName componentName = vVar.f85f;
                    if (componentName == null) {
                        aVar.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        componentName = new ComponentName(aVar.f53b, "unknown");
                    }
                    vVar.onServiceDisconnected(componentName);
                }
            }
            return true;
        }
        synchronized (this.f87c) {
            f.a aVar2 = (f.a) message.obj;
            v vVar2 = this.f87c.get(aVar2);
            if (vVar2 != null && vVar2.f81a.isEmpty()) {
                if (vVar2.f83c) {
                    vVar2.f86g.e.removeMessages(1, vVar2.e);
                    w wVar = vVar2.f86g;
                    d1.a aVar3 = wVar.f89f;
                    Context context = wVar.f88d;
                    aVar3.getClass();
                    context.unbindService(vVar2);
                    vVar2.f83c = false;
                    vVar2.f82b = 2;
                }
                this.f87c.remove(aVar2);
            }
        }
        return true;
    }
}
