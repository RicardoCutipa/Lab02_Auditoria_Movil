package j2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class e implements ServiceConnection {

    /* renamed from: c  reason: collision with root package name */
    public p.f f2008c;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d f2010f;
    @GuardedBy("this")

    /* renamed from: a  reason: collision with root package name */
    public int f2006a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Messenger f2007b = new Messenger(new m1.a(Looper.getMainLooper(), new Handler.Callback(this) { // from class: j2.g

        /* renamed from: a  reason: collision with root package name */
        public final e f2021a;

        {
            this.f2021a = this;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            e eVar = this.f2021a;
            eVar.getClass();
            int i6 = message.arg1;
            Log.isLoggable("MessengerIpcClient", 3);
            synchronized (eVar) {
                j<?> jVar = eVar.e.get(i6);
                if (jVar == null) {
                    StringBuilder sb = new StringBuilder(50);
                    sb.append("Received response for unknown request: ");
                    sb.append(i6);
                    Log.w("MessengerIpcClient", sb.toString());
                    return true;
                }
                eVar.e.remove(i6);
                eVar.c();
                Bundle data = message.getData();
                if (data.getBoolean("unsupported", false)) {
                    jVar.b(new i(4, "Not supported by GmsCore"));
                    return true;
                }
                jVar.a(data);
                return true;
            }
        }
    }));
    @GuardedBy("this")

    /* renamed from: d  reason: collision with root package name */
    public final ArrayDeque f2009d = new ArrayDeque();
    @GuardedBy("this")
    public final SparseArray<j<?>> e = new SparseArray<>();

    /* JADX WARN: Type inference failed for: r2v0, types: [j2.g] */
    public e(d dVar) {
        this.f2010f = dVar;
    }

    public final synchronized void a(int i6, String str) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String valueOf = String.valueOf(str);
            if (valueOf.length() != 0) {
                "Disconnected: ".concat(valueOf);
            }
        }
        int i7 = this.f2006a;
        if (i7 != 0) {
            if (i7 != 1 && i7 != 2) {
                if (i7 != 3) {
                    if (i7 == 4) {
                        return;
                    }
                    int i8 = this.f2006a;
                    StringBuilder sb = new StringBuilder(26);
                    sb.append("Unknown state: ");
                    sb.append(i8);
                    throw new IllegalStateException(sb.toString());
                }
                this.f2006a = 4;
                return;
            }
            Log.isLoggable("MessengerIpcClient", 2);
            this.f2006a = 4;
            d1.a b6 = d1.a.b();
            Context context = this.f2010f.f2001a;
            b6.getClass();
            context.unbindService(this);
            i iVar = new i(i6, str);
            Iterator it = this.f2009d.iterator();
            while (it.hasNext()) {
                ((j) it.next()).b(iVar);
            }
            this.f2009d.clear();
            for (int i9 = 0; i9 < this.e.size(); i9++) {
                this.e.valueAt(i9).b(iVar);
            }
            this.e.clear();
            return;
        }
        throw new IllegalStateException();
    }

    public final synchronized boolean b(h hVar) {
        boolean z5;
        int i6 = this.f2006a;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3 && i6 != 4) {
                        int i7 = this.f2006a;
                        StringBuilder sb = new StringBuilder(26);
                        sb.append("Unknown state: ");
                        sb.append(i7);
                        throw new IllegalStateException(sb.toString());
                    }
                    return false;
                }
                this.f2009d.add(hVar);
                this.f2010f.f2002b.execute(new f(this, 1));
                return true;
            }
            this.f2009d.add(hVar);
            return true;
        }
        this.f2009d.add(hVar);
        if (this.f2006a == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.f2006a = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            d1.a b6 = d1.a.b();
            Context context = this.f2010f.f2001a;
            b6.getClass();
            if (!d1.a.a(context, intent, this, 1)) {
                a(0, "Unable to bind to service");
            } else {
                this.f2010f.f2002b.schedule(new f(this, 0), 30L, TimeUnit.SECONDS);
            }
            return true;
        }
        throw new IllegalStateException();
    }

    public final synchronized void c() {
        if (this.f2006a == 2 && this.f2009d.isEmpty() && this.e.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.f2006a = 3;
            d1.a b6 = d1.a.b();
            Context context = this.f2010f.f2001a;
            b6.getClass();
            context.unbindService(this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.f2010f.f2002b.execute(new r0.e(9, this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.f2010f.f2002b.execute(new z0.j(5, this));
    }
}
