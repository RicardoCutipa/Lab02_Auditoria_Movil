package o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import o.hg3;
import o.ig3;
/* loaded from: classes3.dex */
public class fg7 {
    public final Context a;
    public final ComponentName b;
    public volatile ig3 d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public h i;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final ServiceConnection j = new a();
    public final hg3 k = new b();

    /* loaded from: classes3.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            fg7.this.d = ig3.a.f0(iBinder);
            fg7.this.p();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            fg7.this.q();
        }
    }

    /* loaded from: classes3.dex */
    public class b extends hg3.a {

        /* loaded from: classes3.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;

            public a(int i, int i2) {
                this.a = i;
                this.b = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                fg7.this.z();
                int i = this.a;
                if (i == 3) {
                    fg7.this.v();
                } else if (i == 1) {
                    fg7.this.x(true);
                } else if (i == 2) {
                    fg7.this.x(false);
                } else if (i == 0) {
                    fg7.this.w(this.b);
                }
            }
        }

        public b() {
        }

        @Override // o.hg3
        public void q(int i, int i2) {
            fg7.this.c.post(new a(i, i2));
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (fg7.this.o() && fg7.this.d != null && !fg7.this.h) {
                fg7.this.h = true;
                try {
                    fg7.this.d.f(fg7.this.k);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    fg7.this.h = false;
                    fg7.this.u(1, e);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {
        public final /* synthetic */ boolean a;

        public d(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (fg7.this.i != null) {
                fg7.this.i.a(this.a);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Runnable {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (fg7.this.i != null) {
                fg7.this.i.d(this.a);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class f implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ Throwable b;

        public f(int i, Throwable th) {
            this.a = i;
            this.b = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (fg7.this.i != null) {
                fg7.this.i.b(this.a, this.b);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (fg7.this.i != null) {
                fg7.this.i.c();
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface h {
        void a(boolean z);

        void b(int i, Throwable th);

        void c();

        void d(int i);
    }

    public fg7(Context context, ComponentName componentName) {
        this.a = context.getApplicationContext();
        this.b = componentName;
    }

    public final synchronized boolean o() {
        if (this.e) {
            return true;
        }
        this.e = this.a.bindService(new Intent().setComponent(this.b), this.j, 1);
        return this.e;
    }

    public void p() {
        this.c.post(new c());
    }

    public final void q() {
        this.d = null;
        this.e = false;
        this.h = false;
    }

    public final boolean r() {
        if (!this.g) {
            this.f = this.a.getSharedPreferences("com.snaptube.licensing", 0).getBoolean("is_licensed", true);
            this.g = true;
        }
        return this.f;
    }

    public boolean s() {
        return r();
    }

    public final void t(boolean z) {
        this.c.post(new d(z));
    }

    public final void u(int i, Throwable th) {
        this.c.post(new f(i, th));
    }

    public final void v() {
        this.c.post(new g());
    }

    public final void w(int i) {
        this.c.post(new e(i));
    }

    public final void x(boolean z) {
        if (z != r()) {
            this.f = z;
            t(z);
            this.a.getSharedPreferences("com.snaptube.licensing", 0).edit().putBoolean("is_licensed", z).apply();
        }
    }

    public void y(h hVar) {
        this.i = hVar;
    }

    public final synchronized void z() {
        try {
            if (this.d != null) {
                this.a.unbindService(this.j);
            }
            q();
        } catch (Throwable th) {
            throw th;
        }
    }
}
