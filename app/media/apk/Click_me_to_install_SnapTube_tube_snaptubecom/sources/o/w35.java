package o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.core.net.ConnectivityManagerCompat;
/* loaded from: classes.dex */
public class w35 extends g31 {
    public static final String j = gb4.f("NetworkStateTracker");
    public final ConnectivityManager g;
    public b h;
    public a i;

    /* loaded from: classes.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                gb4.c().a(w35.j, "Network broadcast received", new Throwable[0]);
                w35 w35Var = w35.this;
                w35Var.d(w35Var.g());
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            gb4.c().a(w35.j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            w35 w35Var = w35.this;
            w35Var.d(w35Var.g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            gb4.c().a(w35.j, "Network connection lost", new Throwable[0]);
            w35 w35Var = w35.this;
            w35Var.d(w35Var.g());
        }
    }

    public w35(Context context, rx7 rx7Var) {
        super(context, rx7Var);
        this.g = (ConnectivityManager) this.b.getSystemService("connectivity");
        if (j()) {
            this.h = new b();
        } else {
            this.i = new a();
        }
    }

    public static boolean j() {
        if (Build.VERSION.SDK_INT >= 24) {
            return true;
        }
        return false;
    }

    @Override // o.g31
    public void e() {
        if (j()) {
            try {
                gb4.c().a(j, "Registering network callback", new Throwable[0]);
                this.g.registerDefaultNetworkCallback(this.h);
                return;
            } catch (IllegalArgumentException | SecurityException e) {
                gb4.c().b(j, "Received exception while registering network callback", e);
                return;
            }
        }
        gb4.c().a(j, "Registering broadcast receiver", new Throwable[0]);
        this.b.registerReceiver(this.i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // o.g31
    public void f() {
        if (j()) {
            try {
                gb4.c().a(j, "Unregistering network callback", new Throwable[0]);
                this.g.unregisterNetworkCallback(this.h);
                return;
            } catch (IllegalArgumentException | SecurityException e) {
                gb4.c().b(j, "Received exception while unregistering network callback", e);
                return;
            }
        }
        gb4.c().a(j, "Unregistering broadcast receiver", new Throwable[0]);
        this.b.unregisterReceiver(this.i);
    }

    public t35 g() {
        boolean z;
        NetworkInfo activeNetworkInfo = this.g.getActiveNetworkInfo();
        boolean z2 = false;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            z = true;
        } else {
            z = false;
        }
        boolean i = i();
        boolean a2 = ConnectivityManagerCompat.a(this.g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z2 = true;
        }
        return new t35(z, i, a2, z2);
    }

    @Override // o.g31
    /* renamed from: h */
    public t35 b() {
        return g();
    }

    public boolean i() {
        Network activeNetwork;
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                activeNetwork = this.g.getActiveNetwork();
                NetworkCapabilities networkCapabilities = this.g.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasCapability(16)) {
                        return true;
                    }
                }
                return false;
            } catch (SecurityException e) {
                gb4.c().b(j, "Unable to validate active network", e);
                return false;
            }
        }
        return false;
    }
}
