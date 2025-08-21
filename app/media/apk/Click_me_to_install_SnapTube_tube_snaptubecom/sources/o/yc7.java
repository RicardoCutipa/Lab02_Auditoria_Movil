package o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import o.cy2;
import o.s21;
/* loaded from: classes.dex */
public final class yc7 {
    public static volatile yc7 d;
    public final c a;
    public final Set b = new HashSet();
    public boolean c;

    /* loaded from: classes.dex */
    public class a implements cy2.b {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.cy2.b
        /* renamed from: a */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.a.getSystemService("connectivity");
        }
    }

    /* loaded from: classes.dex */
    public class b implements s21.a {
        public b() {
        }

        @Override // o.s21.a
        public void a(boolean z) {
            ArrayList<s21.a> arrayList;
            oi8.b();
            synchronized (yc7.this) {
                arrayList = new ArrayList(yc7.this.b);
            }
            for (s21.a aVar : arrayList) {
                aVar.a(z);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        boolean a();

        void b();
    }

    /* loaded from: classes.dex */
    public static final class d implements c {
        public boolean a;
        public final s21.a b;
        public final cy2.b c;
        public final ConnectivityManager.NetworkCallback d = new a();

        /* loaded from: classes.dex */
        public class a extends ConnectivityManager.NetworkCallback {

            /* renamed from: o.yc7$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class RunnableC0577a implements Runnable {
                public final /* synthetic */ boolean a;

                public RunnableC0577a(boolean z) {
                    this.a = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.a);
                }
            }

            public a() {
            }

            public void a(boolean z) {
                oi8.b();
                d dVar = d.this;
                boolean z2 = dVar.a;
                dVar.a = z;
                if (z2 != z) {
                    dVar.b.a(z);
                }
            }

            public final void b(boolean z) {
                oi8.v(new RunnableC0577a(z));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                b(false);
            }
        }

        public d(cy2.b bVar, s21.a aVar) {
            this.c = bVar;
            this.b = aVar;
        }

        @Override // o.yc7.c
        public boolean a() {
            Network activeNetwork;
            boolean z;
            activeNetwork = ((ConnectivityManager) this.c.get()).getActiveNetwork();
            if (activeNetwork != null) {
                z = true;
            } else {
                z = false;
            }
            this.a = z;
            try {
                ((ConnectivityManager) this.c.get()).registerDefaultNetworkCallback(this.d);
                return true;
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e);
                }
                return false;
            }
        }

        @Override // o.yc7.c
        public void b() {
            ((ConnectivityManager) this.c.get()).unregisterNetworkCallback(this.d);
        }
    }

    /* loaded from: classes.dex */
    public static final class e implements c {
        public static final Executor g = AsyncTask.SERIAL_EXECUTOR;
        public final Context a;
        public final s21.a b;
        public final cy2.b c;
        public volatile boolean d;
        public volatile boolean e;
        public final BroadcastReceiver f = new a();

        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                e.this.e();
            }
        }

        /* loaded from: classes.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.d = eVar.c();
                try {
                    e eVar2 = e.this;
                    eVar2.a.registerReceiver(eVar2.f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    e.this.e = true;
                } catch (SecurityException e) {
                    if (Log.isLoggable("ConnectivityMonitor", 5)) {
                        Log.w("ConnectivityMonitor", "Failed to register", e);
                    }
                    e.this.e = false;
                }
            }
        }

        /* loaded from: classes.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!e.this.e) {
                    return;
                }
                e.this.e = false;
                e eVar = e.this;
                eVar.a.unregisterReceiver(eVar.f);
            }
        }

        /* loaded from: classes.dex */
        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z = e.this.d;
                e eVar = e.this;
                eVar.d = eVar.c();
                if (z != e.this.d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.d);
                    }
                    e eVar2 = e.this;
                    eVar2.d(eVar2.d);
                }
            }
        }

        /* renamed from: o.yc7$e$e  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0578e implements Runnable {
            public final /* synthetic */ boolean a;

            public RunnableC0578e(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.b.a(this.a);
            }
        }

        public e(Context context, cy2.b bVar, s21.a aVar) {
            this.a = context.getApplicationContext();
            this.c = bVar;
            this.b = aVar;
        }

        @Override // o.yc7.c
        public boolean a() {
            g.execute(new b());
            return true;
        }

        @Override // o.yc7.c
        public void b() {
            g.execute(new c());
        }

        public boolean c() {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.c.get()).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    return true;
                }
                return false;
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
                }
                return true;
            }
        }

        public void d(boolean z) {
            oi8.v(new RunnableC0578e(z));
        }

        public void e() {
            g.execute(new d());
        }
    }

    public yc7(Context context) {
        c eVar;
        cy2.b a2 = cy2.a(new a(context));
        b bVar = new b();
        if (Build.VERSION.SDK_INT >= 24) {
            eVar = new d(a2, bVar);
        } else {
            eVar = new e(context, a2, bVar);
        }
        this.a = eVar;
    }

    public static yc7 a(Context context) {
        if (d == null) {
            synchronized (yc7.class) {
                try {
                    if (d == null) {
                        d = new yc7(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public final void b() {
        if (!this.c && !this.b.isEmpty()) {
            this.c = this.a.a();
        }
    }

    public final void c() {
        if (this.c && this.b.isEmpty()) {
            this.a.b();
            this.c = false;
        }
    }

    public synchronized void d(s21.a aVar) {
        this.b.add(aVar);
        b();
    }

    public synchronized void e(s21.a aVar) {
        this.b.remove(aVar);
        c();
    }
}
