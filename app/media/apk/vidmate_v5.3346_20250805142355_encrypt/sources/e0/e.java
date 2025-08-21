package e0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import x.h;
/* compiled from: NetworkStateTracker.java */
/* loaded from: classes.dex */
public final class e extends d<c0.b> {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ int f1171i = 0;

    /* renamed from: f  reason: collision with root package name */
    public final ConnectivityManager f1172f;

    /* renamed from: g  reason: collision with root package name */
    public b f1173g;

    /* renamed from: h  reason: collision with root package name */
    public a f1174h;

    /* compiled from: NetworkStateTracker.java */
    /* loaded from: classes.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                h a6 = h.a();
                int i6 = e.f1171i;
                a6.getClass();
                e eVar = e.this;
                eVar.b(eVar.e());
            }
        }
    }

    /* compiled from: NetworkStateTracker.java */
    /* loaded from: classes.dex */
    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            h a6 = h.a();
            int i6 = e.f1171i;
            String.format("Network capabilities changed: %s", networkCapabilities);
            a6.getClass();
            e eVar = e.this;
            eVar.b(eVar.e());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            h a6 = h.a();
            int i6 = e.f1171i;
            a6.getClass();
            e eVar = e.this;
            eVar.b(eVar.e());
        }
    }

    static {
        h.b("NetworkStateTracker");
    }

    public e(Context context, j0.a aVar) {
        super(context, aVar);
        boolean z5;
        this.f1172f = (ConnectivityManager) this.f1166b.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 24) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            this.f1173g = new b();
        } else {
            this.f1174h = new a();
        }
    }

    @Override // e0.d
    public final c0.b a() {
        return e();
    }

    @Override // e0.d
    public final void c() {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 24) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            try {
                h.a().getClass();
                this.f1172f.registerDefaultNetworkCallback(this.f1173g);
                return;
            } catch (IllegalArgumentException | SecurityException unused) {
                h.a().getClass();
                return;
            }
        }
        h.a().getClass();
        this.f1166b.registerReceiver(this.f1174h, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // e0.d
    public final void d() {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 24) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            try {
                h.a().getClass();
                this.f1172f.unregisterNetworkCallback(this.f1173g);
                return;
            } catch (IllegalArgumentException | SecurityException unused) {
                h.a().getClass();
                return;
            }
        }
        h.a().getClass();
        this.f1166b.unregisterReceiver(this.f1174h);
    }

    public final c0.b e() {
        boolean z5;
        NetworkCapabilities networkCapabilities;
        boolean z6;
        NetworkInfo activeNetworkInfo = this.f1172f.getActiveNetworkInfo();
        boolean z7 = true;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                networkCapabilities = this.f1172f.getNetworkCapabilities(this.f1172f.getActiveNetwork());
            } catch (SecurityException unused) {
                h.a().getClass();
            }
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    z6 = true;
                    return new c0.b(z5, z6, i.a.a(this.f1172f), (activeNetworkInfo != null || activeNetworkInfo.isRoaming()) ? false : false);
                }
            }
        }
        z6 = false;
        return new c0.b(z5, z6, i.a.a(this.f1172f), (activeNetworkInfo != null || activeNetworkInfo.isRoaming()) ? false : false);
    }
}
