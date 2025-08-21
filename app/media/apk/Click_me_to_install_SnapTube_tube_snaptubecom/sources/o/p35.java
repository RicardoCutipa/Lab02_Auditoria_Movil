package o;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import o.n35;
/* loaded from: classes.dex */
public final class p35 implements n35 {
    public final ConnectivityManager b;
    public final n35.b c;
    public final a d;

    /* loaded from: classes.dex */
    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            cr3.f(network, "network");
            p35.this.d(network, true);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            cr3.f(network, "network");
            p35.this.d(network, false);
        }
    }

    public p35(ConnectivityManager connectivityManager, n35.b bVar) {
        cr3.f(connectivityManager, "connectivityManager");
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.b = connectivityManager;
        this.c = bVar;
        a aVar = new a();
        this.d = aVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), aVar);
    }

    @Override // o.n35
    public boolean a() {
        Network[] allNetworks = this.b.getAllNetworks();
        cr3.e(allNetworks, "connectivityManager.allNetworks");
        for (Network network : allNetworks) {
            cr3.e(network, "it");
            if (c(network)) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(Network network) {
        NetworkCapabilities networkCapabilities = this.b.getNetworkCapabilities(network);
        if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
            return true;
        }
        return false;
    }

    public final void d(Network network, boolean z) {
        boolean c;
        Network[] allNetworks = this.b.getAllNetworks();
        cr3.e(allNetworks, "connectivityManager.allNetworks");
        int length = allNetworks.length;
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Network network2 = allNetworks[i];
            if (cr3.a(network2, network)) {
                c = z;
            } else {
                cr3.e(network2, "it");
                c = c(network2);
            }
            if (c) {
                z2 = true;
                break;
            }
            i++;
        }
        this.c.a(z2);
    }

    @Override // o.n35
    public void shutdown() {
        this.b.unregisterNetworkCallback(this.d);
    }
}
