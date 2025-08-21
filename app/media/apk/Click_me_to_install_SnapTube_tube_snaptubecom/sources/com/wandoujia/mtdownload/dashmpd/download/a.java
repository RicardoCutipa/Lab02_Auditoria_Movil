package com.wandoujia.mtdownload.dashmpd.download;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.mtdownload.dashmpd.download.DashMpdDownloadHelper;
import com.wandoujia.mtdownload.dashmpd.download.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import o.cr3;
import o.dd8;
import o.hn2;
import o.nf1;
import o.ob1;
import o.q17;
import o.sb1;
import o.tb1;
import o.vb1;
import o.vu0;
import o.yb1;
import o.z62;
/* loaded from: classes4.dex */
public final class a implements Callable, b.InterfaceC0487b {
    public static final C0486a w = new C0486a(null);
    public final Context a;
    public final String b;
    public final String c;
    public final DashMpdDownloadHelper d;
    public ExecutorService e;
    public int f;
    public Future g;
    public sb1 h;
    public final tb1 i;
    public ob1 j;
    public final ArrayList k;
    public final ArrayList l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public final int f511o;
    public int p;
    public volatile int q;
    public volatile long r;
    public volatile int s;
    public volatile boolean t;
    public int u;
    public final Runnable v;

    /* renamed from: com.wandoujia.mtdownload.dashmpd.download.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0486a {
        public C0486a() {
        }

        public /* synthetic */ C0486a(nf1 nf1Var) {
            this();
        }
    }

    public a(Context context, String str, String str2) {
        cr3.f(context, "context");
        cr3.f(str, "mpdUrl");
        cr3.f(str2, "downloadFilePath");
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = new DashMpdDownloadHelper(str2);
        this.f = 4;
        this.i = new z62();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.f511o = 10;
        this.v = new Runnable() { // from class: o.rb1
            @Override // java.lang.Runnable
            public final void run() {
                com.wandoujia.mtdownload.dashmpd.download.a.r(com.wandoujia.mtdownload.dashmpd.download.a.this);
            }
        };
    }

    public static final void r(a aVar) {
        cr3.f(aVar, "this$0");
        try {
            Thread.sleep(aVar.s);
        } catch (InterruptedException unused) {
        }
        aVar.m();
    }

    @Override // com.wandoujia.mtdownload.dashmpd.download.b.InterfaceC0487b
    public void a(b bVar, int i, int i2, int i3) {
        cr3.f(bVar, "worker");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.r >= 200) {
            synchronized (this) {
                this.r = currentTimeMillis;
                dd8 dd8Var = dd8.a;
            }
            m();
        } else if (currentTimeMillis <= this.r) {
        } else {
            int i4 = (int) (currentTimeMillis - this.r);
            synchronized (this) {
                try {
                    this.s = 200 - i4;
                    ExecutorService executorService = this.e;
                    if (executorService == null) {
                        cr3.w("executorService");
                        executorService = null;
                    }
                    executorService.submit(this.v);
                    this.r += 200;
                    dd8 dd8Var2 = dd8.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.wandoujia.mtdownload.dashmpd.download.b.InterfaceC0487b
    public void b(b bVar, DashMpdException dashMpdException) {
        cr3.f(bVar, "worker");
        cr3.f(dashMpdException, "error");
        ProductionEnv.d("DashMpdDownloader", "onError" + dashMpdException.getMessage());
        synchronized (this) {
            try {
                if (this.t) {
                    return;
                }
                Iterator it2 = this.l.iterator();
                while (it2.hasNext()) {
                    ((b) it2.next()).m();
                }
                k(dashMpdException);
                this.t = true;
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.wandoujia.mtdownload.dashmpd.download.b.InterfaceC0487b
    public void c(b bVar) {
        boolean isEmpty;
        cr3.f(bVar, "worker");
        ProductionEnv.d("DashMpdDownloader", "task: " + bVar.f() + " finished");
        synchronized (this) {
            this.l.remove(bVar);
            isEmpty = this.l.isEmpty();
            dd8 dd8Var = dd8.a;
        }
        if (isEmpty) {
            try {
                ProductionEnv.d("DashMpdDownloader", "all finished, merge segments");
                j();
                synchronized (this) {
                    this.q = this.m;
                }
                ProductionEnv.d("DashMpdDownloader", "task success");
                m();
                l();
            } catch (DashMpdException e) {
                b(bVar, e);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        try {
            synchronized (this) {
                if (this.t) {
                    return "";
                }
                dd8 dd8Var = dd8.a;
                n();
                i();
                h();
                return null;
            }
        } catch (DashMpdException e) {
            k(e);
            return null;
        } catch (Exception e2) {
            k(new DashMpdException(e2));
            return null;
        }
    }

    public final boolean e(int i) {
        int i2 = this.n;
        if (i2 <= 0) {
            return false;
        }
        int i3 = (int) ((i / i2) * this.f511o);
        if (i3 < 1) {
            i3 = 1;
        }
        if (i3 == this.p) {
            return false;
        }
        this.p = i3;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (r3.u <= 2) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f() {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = r3.u     // Catch: java.lang.Throwable -> L11
            r1 = 1
            int r0 = r0 + r1
            r3.u = r0     // Catch: java.lang.Throwable -> L11
            boolean r0 = r3.t     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L13
            int r0 = r3.u     // Catch: java.lang.Throwable -> L11
            r2 = 2
            if (r0 > r2) goto L13
            goto L14
        L11:
            r0 = move-exception
            goto L16
        L13:
            r1 = 0
        L14:
            monitor-exit(r3)
            return r1
        L16:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wandoujia.mtdownload.dashmpd.download.a.f():boolean");
    }

    public final void g() {
        File file = new File(this.c);
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    public final void h() {
        yb1 yb1Var;
        List b;
        int i;
        int i2;
        int i3;
        g();
        String d = this.d.d();
        if (d != null) {
            ob1 ob1Var = this.j;
            if (ob1Var != null) {
                yb1Var = ob1Var.a();
            } else {
                yb1Var = null;
            }
            if (yb1Var != null && (b = yb1Var.b()) != null) {
                int size = b.size();
                this.n = size;
                this.m = size + this.f511o;
                p();
                int size2 = b.size();
                int i4 = size2 / this.f;
                if (i4 == 0) {
                    i = 1;
                } else {
                    i = i4;
                }
                hn2 hn2Var = new hn2();
                int i5 = this.f;
                int i6 = 0;
                while (i6 < i5) {
                    int i7 = i6 * i;
                    if (i7 < size2) {
                        if (i6 == this.f - 1) {
                            i2 = size2 - 1;
                        } else {
                            i2 = (i7 + i) - 1;
                        }
                        int min = (int) Math.min(size2 - 1, i2);
                        synchronized (this) {
                            try {
                                if (this.t) {
                                    return;
                                }
                                i3 = i6;
                                b bVar = new b(i6, d, i7, min, hn2Var, yb1Var);
                                this.k.add(bVar);
                                this.l.add(bVar);
                                ExecutorService executorService = this.e;
                                if (executorService == null) {
                                    cr3.w("executorService");
                                    executorService = null;
                                }
                                bVar.k(executorService);
                                bVar.j(this);
                                bVar.l();
                                dd8 dd8Var = dd8.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        i6 = i3 + 1;
                    } else {
                        return;
                    }
                }
                return;
            }
            throw new DashMpdException(4, "segmentUrls is empty ");
        }
        throw new DashMpdException(1, "getSaveDir fail:" + this.c);
    }

    public final void i() {
        try {
            q(this.b, this.d.c(this.b));
        } catch (Exception e) {
            if (f()) {
                i();
                return;
            }
            throw e;
        }
    }

    public final void j() {
        yb1 yb1Var;
        FileOutputStream fileOutputStream;
        q17 q17Var;
        File file;
        ob1 ob1Var = this.j;
        if (ob1Var != null) {
            FileOutputStream fileOutputStream2 = null;
            if (ob1Var != null) {
                yb1Var = ob1Var.a();
            } else {
                yb1Var = null;
            }
            cr3.c(yb1Var);
            List b = yb1Var.b();
            String str = this.c + ".tmp";
            try {
                try {
                    fileOutputStream = new FileOutputStream(str, true);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (DashMpdException e) {
                e = e;
            } catch (Exception e2) {
                e = e2;
            }
            try {
                int i = 0;
                for (Object obj : b) {
                    int i2 = i + 1;
                    if (i < 0) {
                        vu0.s();
                    }
                    String a = ((q17) obj).a();
                    if (a != null) {
                        file = new File(a);
                    } else {
                        file = null;
                    }
                    FileInputStream fileInputStream = new FileInputStream(file);
                    byte[] c = c.a.c();
                    while (true) {
                        int read = fileInputStream.read(c);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(c, 0, read);
                    }
                    fileInputStream.close();
                    c.a.d(c);
                    if (e(i)) {
                        m();
                    }
                    ProductionEnv.d("DashMpdDownloader", " mergeMediaSegments" + q17Var.a());
                    i = i2;
                }
                DashMpdDownloadHelper.a aVar = DashMpdDownloadHelper.c;
                aVar.j(str, this.c);
                if (aVar.c(this.c) > 0) {
                    aVar.a(this.d.d());
                    c.a.a(fileOutputStream);
                    return;
                }
                aVar.b(str);
                aVar.b(this.c);
                throw new DashMpdException(6, "rename fail");
            } catch (DashMpdException e3) {
                e = e3;
                ProductionEnv.d("DashMpdDownloader", " error " + e.getMessage());
                throw e;
            } catch (Exception e4) {
                e = e4;
                ProductionEnv.d("DashMpdDownloader", " error " + e.getMessage());
                throw new DashMpdException(e);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                c.a.a(fileOutputStream2);
                throw th;
            }
        }
        throw new DashMpdException(0, "dashManifest is invalid");
    }

    public final void k(DashMpdException dashMpdException) {
        if (this.t) {
            ProductionEnv.d("DashMpdDownloader", "notifyError Task stop");
            return;
        }
        sb1 sb1Var = this.h;
        if (sb1Var != null) {
            sb1Var.e(this.b, dashMpdException);
        }
    }

    public final void l() {
        sb1 sb1Var = this.h;
        if (sb1Var != null) {
            sb1Var.g(this.b);
        }
    }

    public final void m() {
        synchronized (this) {
            try {
                if (!this.t && this.q < this.m) {
                    Iterator it2 = this.k.iterator();
                    long j = 0;
                    long j2 = 0;
                    while (it2.hasNext()) {
                        b bVar = (b) it2.next();
                        j += bVar.c();
                        if (j2 <= 0) {
                            j2 = bVar.d();
                        }
                    }
                    this.q = (int) j;
                    ProductionEnv.d("DashMpdDownloader", "notifyProgress totalSize = " + this.m + " downloadSize = " + this.q + " currentMergerSize = " + this.p + " downloadSegmentLength= " + j2);
                    sb1 sb1Var = this.h;
                    if (sb1Var != null) {
                        sb1Var.d(this.b, this.m, this.q + this.p, j2);
                    }
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        sb1 sb1Var = this.h;
        if (sb1Var != null) {
            sb1Var.a(this.b);
        }
    }

    public final void o() {
        sb1 sb1Var = this.h;
        if (sb1Var != null) {
            sb1Var.c(this.b);
        }
    }

    public final void p() {
        sb1 sb1Var = this.h;
        if (sb1Var != null) {
            sb1Var.f(this.b, this.m);
        }
    }

    public final void q(String str, String str2) {
        ob1 a = this.i.a(str, str2);
        if (a != null) {
            this.j = a;
            vb1.a.a(a);
            return;
        }
        throw new DashMpdException(8, "parse dashManifest is null mpdUrl = " + str);
    }

    public final void s(sb1 sb1Var) {
        cr3.f(sb1Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.h = sb1Var;
    }

    public final void t(int i) {
        this.f = i;
    }

    public final void u(ExecutorService executorService) {
        cr3.f(executorService, NotificationCompat.CATEGORY_SERVICE);
        this.e = executorService;
    }

    public final void v() {
        synchronized (this) {
            try {
                if (this.g == null) {
                    ExecutorService executorService = this.e;
                    if (executorService == null) {
                        cr3.w("executorService");
                        executorService = null;
                    }
                    this.g = executorService.submit(this);
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w() {
        synchronized (this) {
            try {
                Future future = this.g;
                if (future != null) {
                    future.cancel(true);
                }
                Iterator it2 = this.l.iterator();
                while (it2.hasNext()) {
                    ((b) it2.next()).m();
                }
                this.t = true;
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        o();
    }
}
