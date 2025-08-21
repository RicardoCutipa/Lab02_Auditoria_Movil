package a1;

import a1.f;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public abstract class b<T extends IInterface> {

    /* renamed from: u  reason: collision with root package name */
    public static final x0.d[] f3u = new x0.d[0];

    /* renamed from: a  reason: collision with root package name */
    public y f4a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f5b;

    /* renamed from: c  reason: collision with root package name */
    public final a1.f f6c;

    /* renamed from: d  reason: collision with root package name */
    public final x0.f f7d;
    public final f e;
    @GuardedBy("mServiceBrokerLock")

    /* renamed from: h  reason: collision with root package name */
    public a1.k f10h;

    /* renamed from: i  reason: collision with root package name */
    public c f11i;
    @GuardedBy("mLock")

    /* renamed from: j  reason: collision with root package name */
    public T f12j;
    @GuardedBy("mLock")

    /* renamed from: l  reason: collision with root package name */
    public h f14l;

    /* renamed from: n  reason: collision with root package name */
    public final a f16n;

    /* renamed from: o  reason: collision with root package name */
    public final InterfaceC0000b f17o;

    /* renamed from: p  reason: collision with root package name */
    public final int f18p;

    /* renamed from: q  reason: collision with root package name */
    public final String f19q;

    /* renamed from: f  reason: collision with root package name */
    public final Object f8f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public final Object f9g = new Object();

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList<g<?>> f13k = new ArrayList<>();
    @GuardedBy("mLock")

    /* renamed from: m  reason: collision with root package name */
    public int f15m = 1;

    /* renamed from: r  reason: collision with root package name */
    public x0.b f20r = null;

    /* renamed from: s  reason: collision with root package name */
    public boolean f21s = false;

    /* renamed from: t  reason: collision with root package name */
    public AtomicInteger f22t = new AtomicInteger(0);

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public interface a {
        void a(int i6);

        void b();
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* renamed from: a1.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0000b {
        void c(x0.b bVar);
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public interface c {
        void a(x0.b bVar);
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public class d implements c {
        public d() {
        }

        @Override // a1.b.c
        public final void a(x0.b bVar) {
            boolean z5;
            if (bVar.f4636b == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                b bVar2 = b.this;
                bVar2.g(null, bVar2.h());
                return;
            }
            InterfaceC0000b interfaceC0000b = b.this.f17o;
            if (interfaceC0000b != null) {
                interfaceC0000b.c(bVar);
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public abstract class e extends g<Boolean> {

        /* renamed from: d  reason: collision with root package name */
        public final int f24d;
        public final Bundle e;

        public e(int i6, Bundle bundle) {
            super(Boolean.TRUE);
            this.f24d = i6;
            this.e = bundle;
        }

        @Override // a1.b.g
        public final /* synthetic */ void a(Boolean bool) {
            int i6 = this.f24d;
            PendingIntent pendingIntent = null;
            if (i6 != 0) {
                if (i6 != 10) {
                    b.this.p(1, null);
                    Bundle bundle = this.e;
                    if (bundle != null) {
                        pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                    }
                    c(new x0.b(this.f24d, pendingIntent));
                    return;
                }
                b.this.p(1, null);
                throw new IllegalStateException(String.format("A fatal developer error has occurred. Class name: %s. Start service action: %s. Service Descriptor: %s. ", getClass().getSimpleName(), b.this.k(), b.this.j()));
            } else if (!d()) {
                b.this.p(1, null);
                c(new x0.b(8, null));
            }
        }

        @Override // a1.b.g
        public final void b() {
        }

        public abstract void c(x0.b bVar);

        public abstract boolean d();
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public final class f extends l1.e {
        public f(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
            if (r0 == 5) goto L154;
         */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void handleMessage(android.os.Message r11) {
            /*
                Method dump skipped, instructions count: 486
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: a1.b.f.handleMessage(android.os.Message):void");
        }
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public abstract class g<TListener> {

        /* renamed from: a  reason: collision with root package name */
        public TListener f27a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f28b = false;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Boolean bool) {
            this.f27a = bool;
        }

        public abstract void a(TListener tlistener);

        public abstract void b();
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public final class h implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        public final int f30a;

        public h(int i6) {
            this.f30a = i6;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a1.k jVar;
            int i6;
            boolean z5 = false;
            if (iBinder == null) {
                b bVar = b.this;
                synchronized (bVar.f8f) {
                    if (bVar.f15m == 3) {
                        z5 = true;
                    }
                }
                if (z5) {
                    i6 = 5;
                    bVar.f21s = true;
                } else {
                    i6 = 4;
                }
                f fVar = bVar.e;
                fVar.sendMessage(fVar.obtainMessage(i6, bVar.f22t.get(), 16));
                return;
            }
            synchronized (b.this.f9g) {
                b bVar2 = b.this;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                if (queryLocalInterface != null && (queryLocalInterface instanceof a1.k)) {
                    jVar = (a1.k) queryLocalInterface;
                } else {
                    jVar = new a1.j(iBinder);
                }
                bVar2.f10h = jVar;
            }
            b bVar3 = b.this;
            int i7 = this.f30a;
            f fVar2 = bVar3.e;
            fVar2.sendMessage(fVar2.obtainMessage(7, i7, -1, new k(0)));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            b bVar;
            synchronized (b.this.f9g) {
                bVar = b.this;
                bVar.f10h = null;
            }
            f fVar = bVar.e;
            fVar.sendMessage(fVar.obtainMessage(6, this.f30a, 1));
        }
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public static final class i extends a1.i {

        /* renamed from: a  reason: collision with root package name */
        public b f32a;

        /* renamed from: b  reason: collision with root package name */
        public final int f33b;

        public i(b bVar, int i6) {
            this.f32a = bVar;
            this.f33b = i6;
        }
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public final class j extends e {

        /* renamed from: g  reason: collision with root package name */
        public final IBinder f34g;

        public j(int i6, IBinder iBinder, Bundle bundle) {
            super(i6, bundle);
            this.f34g = iBinder;
        }

        @Override // a1.b.e
        public final void c(x0.b bVar) {
            InterfaceC0000b interfaceC0000b = b.this.f17o;
            if (interfaceC0000b != null) {
                interfaceC0000b.c(bVar);
            }
            b.this.getClass();
            System.currentTimeMillis();
        }

        @Override // a1.b.e
        public final boolean d() {
            IInterface b6;
            try {
                if (!b.this.j().equals(this.f34g.getInterfaceDescriptor()) || (b6 = b.this.b(this.f34g)) == null) {
                    return false;
                }
                if (!b.q(b.this, 2, 4, b6) && !b.q(b.this, 3, 4, b6)) {
                    return false;
                }
                b bVar = b.this;
                bVar.f20r = null;
                a aVar = bVar.f16n;
                if (aVar != null) {
                    aVar.b();
                }
                return true;
            } catch (RemoteException unused) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public final class k extends e {
        public k(int i6) {
            super(i6, null);
        }

        @Override // a1.b.e
        public final void c(x0.b bVar) {
            b.this.getClass();
            b.this.f11i.a(bVar);
            b.this.getClass();
            System.currentTimeMillis();
        }

        @Override // a1.b.e
        public final boolean d() {
            b.this.f11i.a(x0.b.e);
            return true;
        }
    }

    public b(Context context, Looper looper, a1.f fVar, x0.f fVar2, int i6, a aVar, InterfaceC0000b interfaceC0000b, String str) {
        if (context != null) {
            this.f5b = context;
            if (looper != null) {
                if (fVar != null) {
                    this.f6c = fVar;
                    n.h(fVar2, "API availability must not be null");
                    this.f7d = fVar2;
                    this.e = new f(looper);
                    this.f18p = i6;
                    this.f16n = aVar;
                    this.f17o = interfaceC0000b;
                    this.f19q = str;
                    return;
                }
                throw new NullPointerException("Supervisor must not be null");
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("Context must not be null");
    }

    public static boolean q(b bVar, int i6, int i7, IInterface iInterface) {
        boolean z5;
        synchronized (bVar.f8f) {
            if (bVar.f15m != i6) {
                z5 = false;
            } else {
                bVar.p(i7, iInterface);
                z5 = true;
            }
        }
        return z5;
    }

    public final void a() {
        int b6 = this.f7d.b(this.f5b, f());
        if (b6 != 0) {
            p(1, null);
            this.f11i = new d();
            f fVar = this.e;
            fVar.sendMessage(fVar.obtainMessage(3, this.f22t.get(), b6, null));
            return;
        }
        this.f11i = new d();
        p(2, null);
    }

    public abstract T b(IBinder iBinder);

    public final void c() {
        this.f22t.incrementAndGet();
        synchronized (this.f13k) {
            try {
                int size = this.f13k.size();
                for (int i6 = 0; i6 < size; i6++) {
                    g<?> gVar = this.f13k.get(i6);
                    synchronized (gVar) {
                        gVar.f27a = null;
                    }
                }
                this.f13k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f9g) {
            this.f10h = null;
        }
        p(1, null);
    }

    public Account d() {
        return null;
    }

    public Bundle e() {
        return new Bundle();
    }

    public abstract int f();

    public final void g(a1.h hVar, Set<Scope> set) {
        Account account;
        Bundle e6 = e();
        a1.e eVar = new a1.e(this.f18p);
        eVar.f41d = this.f5b.getPackageName();
        eVar.f43g = e6;
        if (set != null) {
            eVar.f42f = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (o()) {
            if (d() != null) {
                account = d();
            } else {
                account = new Account("<<default account>>", "com.google");
            }
            eVar.f44h = account;
            if (hVar != null) {
                eVar.e = hVar.asBinder();
            }
        }
        x0.d[] dVarArr = f3u;
        eVar.f45i = dVarArr;
        eVar.f46j = dVarArr;
        try {
            synchronized (this.f9g) {
                a1.k kVar = this.f10h;
                if (kVar != null) {
                    kVar.k(new i(this, this.f22t.get()), eVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e7) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e7);
            f fVar = this.e;
            fVar.sendMessage(fVar.obtainMessage(6, this.f22t.get(), 1));
        } catch (RemoteException e8) {
            e = e8;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i6 = this.f22t.get();
            f fVar2 = this.e;
            fVar2.sendMessage(fVar2.obtainMessage(1, i6, -1, new j(8, null, null)));
        } catch (SecurityException e9) {
            throw e9;
        } catch (RuntimeException e10) {
            e = e10;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i62 = this.f22t.get();
            f fVar22 = this.e;
            fVar22.sendMessage(fVar22.obtainMessage(1, i62, -1, new j(8, null, null)));
        }
    }

    public Set<Scope> h() {
        return Collections.emptySet();
    }

    public final T i() {
        boolean z5;
        T t6;
        synchronized (this.f8f) {
            if (this.f15m != 5) {
                if (l()) {
                    if (this.f12j != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    n.i("Client is connected but service is null", z5);
                    t6 = this.f12j;
                } else {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
            } else {
                throw new DeadObjectException();
            }
        }
        return t6;
    }

    public abstract String j();

    public abstract String k();

    public final boolean l() {
        boolean z5;
        synchronized (this.f8f) {
            if (this.f15m == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    public final boolean m() {
        boolean z5;
        synchronized (this.f8f) {
            int i6 = this.f15m;
            if (i6 != 2 && i6 != 3) {
                z5 = false;
            }
            z5 = true;
        }
        return z5;
    }

    public void n() {
    }

    public boolean o() {
        return false;
    }

    public final void p(int i6, T t6) {
        boolean z5;
        boolean z6;
        boolean z7;
        y yVar;
        if (i6 == 4) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (t6 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 == z6) {
            z7 = true;
        } else {
            z7 = false;
        }
        n.b(z7);
        synchronized (this.f8f) {
            this.f15m = i6;
            this.f12j = t6;
            n();
            if (i6 != 1) {
                if (i6 != 2 && i6 != 3) {
                    if (i6 == 4) {
                        System.currentTimeMillis();
                    }
                } else {
                    h hVar = this.f14l;
                    if (hVar != null && (yVar = this.f4a) != null) {
                        a1.f fVar = this.f6c;
                        String str = yVar.f93a;
                        if (this.f19q == null) {
                            this.f5b.getClass();
                        }
                        this.f4a.getClass();
                        fVar.getClass();
                        fVar.b(new f.a(129, str, "com.google.android.gms", false), hVar);
                        this.f22t.incrementAndGet();
                    }
                    this.f14l = new h(this.f22t.get());
                    String k6 = k();
                    Object obj = a1.f.f50a;
                    this.f4a = new y(k6);
                    a1.f fVar2 = this.f6c;
                    h hVar2 = this.f14l;
                    String str2 = this.f19q;
                    if (str2 == null) {
                        str2 = this.f5b.getClass().getName();
                    }
                    this.f4a.getClass();
                    if (!fVar2.a(new f.a(129, k6, "com.google.android.gms", false), hVar2, str2)) {
                        int i7 = this.f22t.get();
                        f fVar3 = this.e;
                        fVar3.sendMessage(fVar3.obtainMessage(7, i7, -1, new k(16)));
                    }
                }
            } else {
                h hVar3 = this.f14l;
                if (hVar3 != null) {
                    a1.f fVar4 = this.f6c;
                    String str3 = this.f4a.f93a;
                    if (this.f19q == null) {
                        this.f5b.getClass();
                    }
                    this.f4a.getClass();
                    fVar4.getClass();
                    fVar4.b(new f.a(129, str3, "com.google.android.gms", false), hVar3);
                    this.f14l = null;
                }
            }
        }
    }
}
