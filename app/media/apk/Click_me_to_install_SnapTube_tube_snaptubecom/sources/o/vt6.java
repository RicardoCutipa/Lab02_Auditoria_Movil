package o;

import android.os.AsyncTask;
import android.os.Build;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
import snap.clean.boost.fast.security.master.ktx.Preference;
/* loaded from: classes5.dex */
public final class vt6 {
    public static vt6 t;
    public snap.clean.boost.fast.security.master.task.a a;
    public pm b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final Preference i;
    public final Preference j;
    public final Preference k;
    public volatile boolean l;
    public final CopyOnWriteArrayList m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public final int f673o;
    public final ThreadLocal p;
    public final mt q;
    public static final /* synthetic */ rx3[] s = {ve6.g(new MutablePropertyReference1Impl(vt6.class, "isAppCacheScanWorkerSucceed", "isAppCacheScanWorkerSucceed()Z", 0)), ve6.g(new MutablePropertyReference1Impl(vt6.class, "isOverallScanWorkerSucceed", "isOverallScanWorkerSucceed()Z", 0)), ve6.g(new MutablePropertyReference1Impl(vt6.class, "timeOut", "getTimeOut()J", 0))};
    public static final a r = new a(null);

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final vt6 a() {
            if (vt6.t == null) {
                synchronized (vt6.class) {
                    try {
                        if (vt6.t == null) {
                            vt6.t = new vt6(null);
                        }
                        dd8 dd8Var = dd8.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return vt6.t;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public interface b {
        void a();

        void b();

        void c();

        void d(JunkInfo junkInfo);

        void e();

        void f(List list);

        void g();

        void h(JunkInfo junkInfo);

        void i(float f);

        void j(float f);
    }

    /* loaded from: classes5.dex */
    public static final class c implements n93 {
        public c() {
        }

        @Override // o.n93
        public void a(List list) {
            vt6.this.e = true;
            vt6.this.h = true;
            Iterator it2 = vt6.this.m.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).e();
            }
            vt6.this.B(true);
            vt6.this.q();
        }

        @Override // o.n93
        public void b(float f) {
            Iterator it2 = vt6.this.m.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).j(f);
            }
        }

        @Override // o.n93
        public void c(JunkInfo junkInfo) {
            cr3.f(junkInfo, "junkInfo");
            Iterator it2 = vt6.this.m.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).d(junkInfo);
            }
        }

        @Override // o.n93
        public void d() {
            vt6.this.e = false;
        }

        @Override // o.n93
        public void e() {
            vt6.this.n();
            vt6.this.e = true;
            vt6.this.B(true);
            vt6.this.q();
        }

        @Override // o.n93
        public void onCancel() {
            vt6.this.h = true;
            vt6.this.p();
        }
    }

    /* loaded from: classes5.dex */
    public static final class d implements nd3 {
        public d() {
        }

        @Override // o.nd3
        public void a(List list) {
            vt6.this.c = true;
            vt6.this.f = true;
            Iterator it2 = vt6.this.m.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).c();
            }
            vt6.this.C(true);
            vt6.this.q();
        }

        @Override // o.nd3
        public void b(float f) {
            Iterator it2 = vt6.this.m.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).i(f);
            }
        }

        @Override // o.nd3
        public void c(JunkInfo junkInfo) {
            cr3.f(junkInfo, "junkInfo");
            List list = (List) vt6.this.p.get();
            if (list != null) {
                list.add(junkInfo);
                vt6.this.x(list);
            }
            Iterator it2 = vt6.this.m.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).h(junkInfo);
            }
        }

        @Override // o.nd3
        public void d() {
            for (Map.Entry entry : vt6.this.q.entrySet()) {
                ((t68) entry.getValue()).b();
            }
            vt6.this.c = false;
        }

        @Override // o.nd3
        public void e() {
            vt6.this.n();
            vt6.this.c = true;
            vt6.this.C(true);
            vt6.this.q();
        }

        @Override // o.nd3
        public void f() {
            if (((List) vt6.this.p.get()) == null) {
                vt6.this.p.set(new ArrayList());
            }
        }

        @Override // o.nd3
        public void g() {
            List list = (List) vt6.this.p.get();
            if (list != null) {
                vt6.this.x(list);
            }
        }

        @Override // o.nd3
        public void onCancel() {
            vt6.this.f = true;
            vt6.this.p();
        }
    }

    public /* synthetic */ vt6(nf1 nf1Var) {
        this();
    }

    public static final vt6 r() {
        return r.a();
    }

    public final void A() {
        B(false);
        C(false);
    }

    public final void B(boolean z) {
        this.i.f(this, s[0], Boolean.valueOf(z));
    }

    public final void C(boolean z) {
        this.j.f(this, s[1], Boolean.valueOf(z));
    }

    public final void D() {
        AsyncTask.Status status;
        pm pmVar;
        pm pmVar2 = new pm(new c());
        this.b = pmVar2;
        if (Build.VERSION.SDK_INT >= 30) {
            pmVar2.f(s());
        } else {
            pmVar2.f(60L);
        }
        pm pmVar3 = this.b;
        if (pmVar3 != null) {
            status = pmVar3.getStatus();
        } else {
            status = null;
        }
        if (status == AsyncTask.Status.PENDING && (pmVar = this.b) != null) {
            pmVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public final void E(boolean z) {
        AsyncTask.Status status;
        mt mtVar = this.q;
        mtVar.clear();
        GarbageType garbageType = GarbageType.TYPE_LARGE_FILE_IMAGE;
        mtVar.put(garbageType, new t68(garbageType));
        GarbageType garbageType2 = GarbageType.TYPE_LARGE_FILE_VIDEO;
        mtVar.put(garbageType2, new t68(garbageType2));
        GarbageType garbageType3 = GarbageType.TYPE_LARGE_FILE_AUDIO;
        mtVar.put(garbageType3, new t68(garbageType3));
        snap.clean.boost.fast.security.master.task.a aVar = new snap.clean.boost.fast.security.master.task.a(new d(), z);
        this.a = aVar;
        if (Build.VERSION.SDK_INT >= 30) {
            aVar.f(s());
        } else {
            aVar.f(60L);
        }
        snap.clean.boost.fast.security.master.task.a aVar2 = this.a;
        if (aVar2 != null) {
            status = aVar2.getStatus();
        } else {
            status = null;
        }
        if (status != AsyncTask.Status.PENDING) {
            return;
        }
        snap.clean.boost.fast.security.master.task.a aVar3 = this.a;
        if (aVar3 != null) {
            aVar3.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
        snap.clean.boost.fast.security.master.task.a aVar4 = this.a;
        if (aVar4 != null) {
            aVar4.e(true);
        }
    }

    public final void F(boolean z) {
        Iterator it2 = this.m.iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).b();
        }
        z();
        D();
        E(z);
    }

    public final void m(b bVar) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (!this.m.contains(bVar)) {
            this.m.add(bVar);
        }
    }

    public final void n() {
        o(this.a);
        o(this.b);
        o(null);
    }

    public final void o(AsyncTask asyncTask) {
        if (asyncTask != null && asyncTask.getStatus() == AsyncTask.Status.RUNNING) {
            asyncTask.cancel(true);
        }
    }

    public final void p() {
        if (this.f && this.h && !this.l) {
            this.l = true;
            Iterator it2 = this.m.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).g();
            }
            this.n = false;
        }
    }

    public final void q() {
        if (this.c && this.e) {
            Iterator it2 = this.m.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).a();
            }
            this.n = false;
        }
    }

    public final long s() {
        return ((Number) this.k.d(this, s[2])).longValue();
    }

    public final boolean t() {
        if (u() && v()) {
            return true;
        }
        return false;
    }

    public final boolean u() {
        return ((Boolean) this.i.d(this, s[0])).booleanValue();
    }

    public final boolean v() {
        return ((Boolean) this.j.d(this, s[1])).booleanValue();
    }

    public final boolean w() {
        return this.n;
    }

    public final void x(List list) {
        if (list.size() > this.f673o) {
            Iterator it2 = this.m.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).f(list);
            }
            list.clear();
        }
    }

    public final void y(b bVar) {
        this.m.remove(bVar);
    }

    public final void z() {
        this.n = true;
        this.l = false;
        this.g = false;
        this.h = false;
        this.f = false;
        this.e = false;
        this.c = false;
        this.d = false;
    }

    public vt6() {
        Boolean bool = Boolean.FALSE;
        this.i = new Preference("app_cache_scan_worker_if_succeed", bool, null, 4, null);
        this.j = new Preference("app_overall_scan_worker_if_", bool, null, 4, null);
        this.k = new Preference("key.foreground_scan_time", 300L, null, 4, null);
        this.m = new CopyOnWriteArrayList();
        this.f673o = 32;
        this.p = new ThreadLocal();
        this.q = new mt();
    }
}
