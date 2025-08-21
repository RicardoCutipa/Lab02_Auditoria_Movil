package com.wandoujia.download.rpc;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.listener.NetworkStatusStub;
import com.wandoujia.download.rpc.IBlockDownloadTask;
import com.wandoujia.mtdownload.Dispatcher;
import com.wandoujia.mtdownload.impl.StopRequestException;
import java.util.Map;
import o.ab0;
import o.lb4;
import o.lm3;
import o.uu;
import o.vu;
import o.z35;
/* loaded from: classes4.dex */
public class j extends uu implements IBlockDownloadTask, Dispatcher.e, Dispatcher.d {
    public static HandlerThread r;
    public static Handler s;
    public static final lb4 t = new c();
    public final Context b;
    public final vu c;
    public final NetworkStatusStub d;
    public Dispatcher e;
    public g f;
    public lm3 g;
    public long h;
    public Map i;
    public long j;
    public com.wandoujia.mtdownload.c k;
    public StopRequestException m;

    /* renamed from: o  reason: collision with root package name */
    public long f507o;
    public long p;
    public boolean q;
    public IBlockDownloadTask.BlockStatus l = IBlockDownloadTask.BlockStatus.PENDING;
    public boolean n = true;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.f507o = SystemClock.uptimeMillis();
            j jVar = j.this;
            jVar.e = new Dispatcher(jVar.b, j.this.f.b, j.this.f.c, j.this.p, j.this.q);
            j.this.e.A(j.t);
            j.this.e.z(j.this.i);
            j.this.e.C(j.this);
            j.this.e.B(j.this);
            j.this.e.D(j.this.j, j.this.k);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.e.J(false);
            j.this.g = null;
            j.this.e = null;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements lb4 {
        @Override // o.lb4
        public void log(String str) {
        }
    }

    public j(Context context, NetworkStatusStub networkStatusStub, vu vuVar, long j, boolean z) {
        this.b = context;
        this.d = networkStatusStub;
        this.c = vuVar;
        this.p = j;
        this.q = z;
        synchronized (j.class) {
            try {
                if (r == null) {
                    HandlerThread handlerThread = new HandlerThread("mtdownload-dispatcher");
                    r = handlerThread;
                    handlerThread.start();
                    s = new Handler(r.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final IBlockDownloadTask.BlockStatus D(StopRequestException stopRequestException) {
        int finalStatus = stopRequestException.getFinalStatus();
        if (finalStatus != 495 && finalStatus != 498) {
            if (finalStatus == 492) {
                return IBlockDownloadTask.BlockStatus.FILE_ERROR;
            }
            if (finalStatus == 198) {
                return IBlockDownloadTask.BlockStatus.INSUFFICIENT_STORAGE;
            }
            if (finalStatus >= 600 && finalStatus <= 699) {
                return IBlockDownloadTask.BlockStatus.UMP_ERROR;
            }
            return IBlockDownloadTask.BlockStatus.HTTP_ERROR;
        } else if (this.d.a() == NetworkStatusStub.NetworkStatus.NETWORK_NO_CONNECTION) {
            return IBlockDownloadTask.BlockStatus.QUEUED_FOR_WIFI_OR_USB;
        } else {
            if (!z35.z(this.b)) {
                return IBlockDownloadTask.BlockStatus.INTERNET_NO_ACCESS;
            }
            return IBlockDownloadTask.BlockStatus.CONNECTION_TIMEOUT;
        }
    }

    public void E(long j, com.wandoujia.mtdownload.c cVar) {
        this.j = j;
        this.k = new com.wandoujia.mtdownload.c(cVar);
    }

    public final void F(IBlockDownloadTask.BlockStatus blockStatus) {
        this.l = blockStatus;
        this.g.a(this, this.f.f, blockStatus);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.g.b(this.f.f, uptimeMillis - this.f507o);
        this.f507o = uptimeMillis;
    }

    public final void G() {
        if (this.l == IBlockDownloadTask.BlockStatus.PENDING) {
            F(IBlockDownloadTask.BlockStatus.RUNNING);
        }
    }

    @Override // com.wandoujia.mtdownload.Dispatcher.e
    public void a(Dispatcher dispatcher, StopRequestException stopRequestException) {
        this.m = stopRequestException;
        ProductionEnv.w("MultiThreadBlockDownloa", stopRequestException);
        F(D(stopRequestException));
        ab0.a(this.f, stopRequestException);
    }

    @Override // com.wandoujia.mtdownload.Dispatcher.e
    public void b(Dispatcher dispatcher, int i) {
        G();
        this.g.h(i);
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int c() {
        StopRequestException stopRequestException = this.m;
        if (stopRequestException != null) {
            return stopRequestException.getFinalStatus();
        }
        return 491;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void d(g gVar, lm3 lm3Var) {
        this.f = gVar;
        this.g = lm3Var;
        F(IBlockDownloadTask.BlockStatus.PENDING);
        this.c.g(this);
    }

    @Override // com.wandoujia.mtdownload.Dispatcher.e
    public void e(Dispatcher dispatcher) {
        G();
        this.g.e();
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void f(Map map) {
        this.i = map;
    }

    @Override // com.wandoujia.mtdownload.Dispatcher.e
    public void g(Dispatcher dispatcher) {
        F(IBlockDownloadTask.BlockStatus.SUCCESS);
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public IBlockDownloadTask.BlockStatus getStatus() {
        return this.l;
    }

    @Override // com.wandoujia.mtdownload.Dispatcher.e
    public void h(Dispatcher dispatcher, long j) {
        G();
        this.g.g(this.f.f, j);
    }

    @Override // com.wandoujia.mtdownload.Dispatcher.e
    public void j(Dispatcher dispatcher) {
        o();
    }

    @Override // com.wandoujia.mtdownload.Dispatcher.e
    public void k(Dispatcher dispatcher) {
        G();
        this.g.d();
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int l() {
        return this.f.f;
    }

    @Override // com.wandoujia.mtdownload.Dispatcher.d
    public void m(Dispatcher dispatcher, com.wandoujia.mtdownload.c cVar) {
        if (this.n) {
            this.n = false;
            F(IBlockDownloadTask.BlockStatus.RUNNING);
        }
        long d = cVar.d();
        this.g.c(this.f.f, d, null, (int) (d - this.h), cVar, 0L);
        this.h = d;
    }

    @Override // o.uu
    public void n() {
        s.post(new b());
    }

    @Override // o.uu
    public void q() {
        s.post(new a());
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void stop() {
        this.c.f(this);
    }
}
