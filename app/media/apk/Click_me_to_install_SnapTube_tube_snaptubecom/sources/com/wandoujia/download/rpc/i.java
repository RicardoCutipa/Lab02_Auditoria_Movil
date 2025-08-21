package com.wandoujia.download.rpc;

import android.content.Context;
import android.os.SystemClock;
import com.wandoujia.download.rpc.IBlockDownloadTask;
import com.wandoujia.download.rpc.k;
import com.wandoujia.m3u8download.M3u8DownloadException;
import java.io.File;
import java.util.Map;
import o.ab0;
import o.fk5;
import o.lm3;
import o.p18;
import o.wb1;
import o.yf4;
import o.zf4;
/* loaded from: classes4.dex */
public class i implements IBlockDownloadTask, k.a {
    public Context a;
    public g b;
    public IBlockDownloadTask.BlockStatus c = IBlockDownloadTask.BlockStatus.PENDING;
    public lm3 d;
    public long e;
    public zf4 f;
    public k g;
    public long h;
    public long i;
    public long j;

    /* loaded from: classes4.dex */
    public class a implements yf4 {
        public final /* synthetic */ g a;
        public final /* synthetic */ boolean b;

        public a(g gVar, boolean z) {
            this.a = gVar;
            this.b = z;
        }

        @Override // o.yf4
        public void a(String str) {
            i.this.e = SystemClock.uptimeMillis();
            i.this.t(IBlockDownloadTask.BlockStatus.RUNNING);
        }

        @Override // o.yf4
        public void b(String str, String str2) {
            if (!this.b) {
                i.this.r();
                return;
            }
            if (i.this.g == null) {
                i.this.g = new k(i.this);
            }
            i.this.g.d(str2, this.a.c);
        }

        @Override // o.yf4
        public void c(String str) {
        }

        @Override // o.yf4
        public void d(String str, long j, long j2, long j3) {
            i.this.d.c(this.a.f, j2, null, (int) j, null, j3);
            i.this.h = j2;
            i.this.i = j;
            i.this.j = j3;
        }

        @Override // o.yf4
        public void e(String str, long j) {
            i.this.d.g(this.a.f, j);
        }

        @Override // o.yf4
        public void f(String str, M3u8DownloadException m3u8DownloadException) {
            m3u8DownloadException.printStackTrace();
            i iVar = i.this;
            iVar.t(iVar.s(m3u8DownloadException));
            ab0.a(this.a, m3u8DownloadException);
        }
    }

    public i(Context context, g gVar) {
        this.a = context;
        this.b = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(IBlockDownloadTask.BlockStatus blockStatus) {
        this.c = blockStatus;
        this.d.a(this, this.b.f, blockStatus);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.d.b(this.b.f, uptimeMillis - this.e);
        this.e = uptimeMillis;
    }

    private int u() {
        return Math.min(10, Math.max(1, this.a.getSharedPreferences(fk5.a, 0).getInt("download_threads_per_task", 4)));
    }

    @Override // com.wandoujia.download.rpc.k.a
    public void a(String str) {
        t(IBlockDownloadTask.BlockStatus.FILE_ERROR);
    }

    @Override // com.wandoujia.download.rpc.k.a
    public void b(float f) {
        zf4 zf4Var = this.f;
        if (zf4Var != null) {
            this.d.c(this.b.f, this.h + ((int) (zf4Var.n() * f)), null, (int) this.i, null, this.j);
        }
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int c() {
        return 491;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void d(g gVar, lm3 lm3Var) {
        this.d = lm3Var;
        t(IBlockDownloadTask.BlockStatus.PENDING);
        boolean b = wb1.b(gVar.b);
        if (this.f != null) {
            return;
        }
        zf4 zf4Var = new zf4(gVar.b, gVar.c);
        this.f = zf4Var;
        zf4Var.D(p18.r);
        this.f.C(u());
        this.f.B(!b);
        this.f.E(new a(gVar, b));
        this.f.F();
    }

    @Override // com.wandoujia.download.rpc.k.a
    public void e() {
        this.f.j();
        r();
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void f(Map map) {
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public IBlockDownloadTask.BlockStatus getStatus() {
        return this.c;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int l() {
        return this.b.f;
    }

    public final void r() {
        File file = new File(this.b.c);
        if (file.exists() && file.length() > 0) {
            t(IBlockDownloadTask.BlockStatus.SUCCESS);
        } else {
            t(IBlockDownloadTask.BlockStatus.FILE_ERROR);
        }
    }

    public final IBlockDownloadTask.BlockStatus s(M3u8DownloadException m3u8DownloadException) {
        switch (m3u8DownloadException.getErrorCode()) {
            case 1:
                return IBlockDownloadTask.BlockStatus.FILE_NOT_FOUND;
            case 2:
                return IBlockDownloadTask.BlockStatus.FILE_ERROR;
            case 3:
                return IBlockDownloadTask.BlockStatus.URL_NULL_ERROR;
            case 4:
                return IBlockDownloadTask.BlockStatus.DOWNLOAD_SIZE_UNKNOWN;
            case 5:
                return IBlockDownloadTask.BlockStatus.FILE_ERROR;
            case 6:
                return IBlockDownloadTask.BlockStatus.FILE_ERROR;
            case 7:
                return IBlockDownloadTask.BlockStatus.CRC_VERIFY_ERROR;
            default:
                return IBlockDownloadTask.BlockStatus.UNKNOWN_ERROR;
        }
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void stop() {
        zf4 zf4Var = this.f;
        if (zf4Var != null) {
            zf4Var.G();
        }
    }
}
