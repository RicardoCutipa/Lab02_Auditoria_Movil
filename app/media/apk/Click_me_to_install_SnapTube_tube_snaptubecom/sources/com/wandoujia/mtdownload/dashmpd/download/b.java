package com.wandoujia.mtdownload.dashmpd.download;

import com.snaptube.util.ProductionEnv;
import com.wandoujia.mtdownload.dashmpd.download.DashMpdDownloadHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import o.cr3;
import o.dd8;
import o.hn2;
import o.nf1;
import o.q17;
import o.yb1;
/* loaded from: classes4.dex */
public final class b implements Callable {

    /* renamed from: o  reason: collision with root package name */
    public static final a f512o = new a(null);
    public final int a;
    public final String b;
    public final int c;
    public final int d;
    public final hn2 e;
    public final yb1 f;
    public ExecutorService g;
    public Future h;
    public volatile boolean i;
    public int j;
    public int k;
    public long l;
    public InterfaceC0487b m;
    public int n;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* renamed from: com.wandoujia.mtdownload.dashmpd.download.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0487b {
        void a(b bVar, int i, int i2, int i3);

        void b(b bVar, DashMpdException dashMpdException);

        void c(b bVar);
    }

    public b(int i, String str, int i2, int i3, hn2 hn2Var, yb1 yb1Var) {
        cr3.f(hn2Var, "flingRequest");
        cr3.f(yb1Var, "representation");
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = hn2Var;
        this.f = yb1Var;
        this.k = (i3 - i2) + 1;
    }

    public final int a(int i) {
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (r3.n <= 2) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b() {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = r3.n     // Catch: java.lang.Throwable -> L11
            r1 = 1
            int r0 = r0 + r1
            r3.n = r0     // Catch: java.lang.Throwable -> L11
            boolean r0 = r3.i     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L13
            int r0 = r3.n     // Catch: java.lang.Throwable -> L11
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
        throw new UnsupportedOperationException("Method not decompiled: com.wandoujia.mtdownload.dashmpd.download.b.b():boolean");
    }

    public final int c() {
        return this.j;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        String b;
        synchronized (this) {
            if (this.i) {
                return "";
            }
            dd8 dd8Var = dd8.a;
            try {
                int i = this.c;
                int i2 = this.d;
                if (i <= i2) {
                    while (true) {
                        synchronized (this) {
                            if (this.i) {
                                ProductionEnv.d("DashMpdSegmentDownloader", "Task stop i = " + i + " startIndex = " + this.c + " endIndex = " + this.d);
                                return "";
                            }
                            dd8 dd8Var2 = dd8.a;
                            q17 e = e(i);
                            b = e.b();
                            ProductionEnv.d("DashMpdSegmentDownloader", "downloadMediaSegments keyUri = " + b);
                            DashMpdDownloadHelper.a aVar = DashMpdDownloadHelper.c;
                            String f = aVar.f(b);
                            if (f != null && f.length() != 0) {
                                String a2 = e.a();
                                if (a2 == null) {
                                    a2 = aVar.h(this.b, f);
                                    cr3.c(a2);
                                }
                                e.c(a2);
                                if (this.e.a(b)) {
                                    i(a((i - this.c) + 1), (int) aVar.c(a2));
                                } else {
                                    try {
                                        boolean g = aVar.g(a2);
                                        ProductionEnv.d("DashMpdSegmentDownloader", "cacheValidate  = " + g + " i = " + i);
                                        if (!g) {
                                            ProductionEnv.d("DashMpdSegmentDownloader", "download ts i = " + i + " downloadUrl = " + b);
                                            c.a.b(b, a2);
                                        }
                                        this.e.b(b);
                                        long c = (int) aVar.c(a2);
                                        if (c > 0) {
                                            i(a((i - this.c) + 1), c);
                                        } else {
                                            aVar.b(a2);
                                            throw new DashMpdException(2, "download Media Segment failed");
                                        }
                                    } catch (Throwable th) {
                                        this.e.b(b);
                                        throw th;
                                    }
                                }
                                if (i == i2) {
                                    break;
                                }
                                i++;
                            } else {
                                break;
                            }
                        }
                    }
                    throw new DashMpdException(1, "getSaveName error, uri:" + b);
                }
                h();
                return "";
            } catch (DashMpdException e2) {
                g(e2);
                return "";
            } catch (Exception e3) {
                g(new DashMpdException(e3));
                return "";
            }
        }
    }

    public final long d() {
        return this.l;
    }

    public final q17 e(int i) {
        return (q17) this.f.b().get(i);
    }

    public final int f() {
        return this.a;
    }

    public final void g(DashMpdException dashMpdException) {
        synchronized (this) {
            if (b()) {
                ProductionEnv.d("DashMpdSegmentDownloader", this.a + " worker retry", String.valueOf(this.n));
                this.h = null;
                l();
                return;
            }
            dd8 dd8Var = dd8.a;
            InterfaceC0487b interfaceC0487b = this.m;
            if (interfaceC0487b != null) {
                interfaceC0487b.b(this, dashMpdException);
            }
        }
    }

    public final void h() {
        InterfaceC0487b interfaceC0487b = this.m;
        if (interfaceC0487b != null) {
            interfaceC0487b.c(this);
        }
    }

    public final void i(int i, long j) {
        if (i > this.j) {
            this.j = i;
            if (this.l == 0 && j != 0) {
                this.l = j;
            }
            InterfaceC0487b interfaceC0487b = this.m;
            if (interfaceC0487b != null) {
                interfaceC0487b.a(this, this.c, this.k, i);
            }
        }
    }

    public final void j(InterfaceC0487b interfaceC0487b) {
        this.m = interfaceC0487b;
    }

    public final void k(ExecutorService executorService) {
        this.g = executorService;
    }

    public final void l() {
        Future future;
        synchronized (this) {
            try {
                if (this.h == null) {
                    ExecutorService executorService = this.g;
                    if (executorService != null) {
                        future = executorService.submit(this);
                    } else {
                        future = null;
                    }
                    this.h = future;
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        synchronized (this) {
            this.i = true;
            Future future = this.h;
            if (future != null) {
                future.cancel(true);
            }
        }
    }
}
