package o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import com.google.android.exoplayer2.scheduler.Requirements;
import o.dj6;
/* loaded from: classes2.dex */
public final class dj6 {
    public final Context a;
    public final c b;
    public final Requirements c;
    public final Handler d = new Handler(ni8.P());
    public b e;
    public int f;
    public d g;

    /* loaded from: classes2.dex */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                dj6.this.e();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a(dj6 dj6Var, int i);
    }

    /* loaded from: classes2.dex */
    public final class d extends ConnectivityManager.NetworkCallback {
        public boolean a;
        public boolean b;

        public d() {
        }

        public final /* synthetic */ void c() {
            if (dj6.this.g != null) {
                dj6.this.e();
            }
        }

        public final /* synthetic */ void d() {
            if (dj6.this.g != null) {
                dj6.this.g();
            }
        }

        public final void e() {
            dj6.this.d.post(new Runnable() { // from class: o.ej6
                @Override // java.lang.Runnable
                public final void run() {
                    dj6.d.this.c();
                }
            });
        }

        public final void f() {
            dj6.this.d.post(new Runnable() { // from class: o.fj6
                @Override // java.lang.Runnable
                public final void run() {
                    dj6.d.this.d();
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            e();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z) {
            if (!z) {
                f();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean hasCapability = networkCapabilities.hasCapability(16);
            if (this.a && this.b == hasCapability) {
                if (hasCapability) {
                    f();
                    return;
                }
                return;
            }
            this.a = true;
            this.b = hasCapability;
            e();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            e();
        }
    }

    public dj6(Context context, c cVar, Requirements requirements) {
        this.a = context.getApplicationContext();
        this.b = cVar;
        this.c = requirements;
    }

    public final void e() {
        int c2 = this.c.c(this.a);
        if (this.f != c2) {
            this.f = c2;
            this.b.a(this, c2);
        }
    }

    public Requirements f() {
        return this.c;
    }

    public final void g() {
        if ((this.f & 3) == 0) {
            return;
        }
        e();
    }

    public final void h() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ju.e((ConnectivityManager) this.a.getSystemService("connectivity"));
        d dVar = new d();
        this.g = dVar;
        try {
            connectivityManager.registerDefaultNetworkCallback(dVar);
        } catch (Exception unused) {
        }
    }

    public int i() {
        this.f = this.c.c(this.a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.c.j()) {
            if (ni8.a >= 24) {
                h();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.c.d()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.c.h()) {
            if (ni8.a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        b bVar = new b();
        this.e = bVar;
        this.a.registerReceiver(bVar, intentFilter, null, this.d);
        return this.f;
    }

    public void j() {
        this.a.unregisterReceiver((BroadcastReceiver) ju.e(this.e));
        this.e = null;
        if (ni8.a >= 24 && this.g != null) {
            k();
        }
    }

    public final void k() {
        try {
            ((ConnectivityManager) this.a.getSystemService("connectivity")).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) ju.e(this.g));
        } catch (Exception unused) {
        }
        this.g = null;
    }
}
