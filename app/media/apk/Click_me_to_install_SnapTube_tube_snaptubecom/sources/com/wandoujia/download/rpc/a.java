package com.wandoujia.download.rpc;

import android.content.Context;
import android.os.SystemClock;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.ui.AdActivity;
import com.wandoujia.download.rpc.IBlockDownloadTask;
import com.wandoujia.mtdownload.dashmpd.download.DashMpdException;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import o.ab0;
import o.cr3;
import o.fk5;
import o.lm3;
import o.nf1;
import o.p18;
import o.sb1;
/* loaded from: classes4.dex */
public final class a implements IBlockDownloadTask {
    public static final C0481a g = new C0481a(null);
    public final Context a;
    public final g b;
    public IBlockDownloadTask.BlockStatus c;
    public lm3 d;
    public long e;
    public com.wandoujia.mtdownload.dashmpd.download.a f;

    /* renamed from: com.wandoujia.download.rpc.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0481a {
        public C0481a() {
        }

        public /* synthetic */ C0481a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements sb1 {
        public final /* synthetic */ g b;

        public b(g gVar) {
            this.b = gVar;
        }

        @Override // o.sb1
        public void a(String str) {
            a.this.e = SystemClock.uptimeMillis();
            a.this.i(IBlockDownloadTask.BlockStatus.RUNNING);
        }

        @Override // o.sb1
        public void c(String str) {
        }

        @Override // o.sb1
        public void d(String str, long j, long j2, long j3) {
            ProductionEnv.d("DashMpdBlockDownloadTask", "onProgress length = " + j + " downloadLength = " + j2 + " downloadSegmentLength = " + j3);
            lm3 lm3Var = a.this.d;
            if (lm3Var != null) {
                lm3Var.c(this.b.f, j2, null, (int) j, null, j3);
            }
        }

        @Override // o.sb1
        public void e(String str, DashMpdException dashMpdException) {
            cr3.f(dashMpdException, "error");
            dashMpdException.printStackTrace();
            a aVar = a.this;
            aVar.i(aVar.h(dashMpdException));
            ab0.c(this.b, dashMpdException, null, null, 12, null);
        }

        @Override // o.sb1
        public void f(String str, int i) {
            lm3 lm3Var = a.this.d;
            if (lm3Var != null) {
                lm3Var.g(this.b.f, i);
            }
        }

        @Override // o.sb1
        public void g(String str) {
            File file = new File(this.b.c);
            if (!file.exists() || file.length() <= 0) {
                a.this.i(IBlockDownloadTask.BlockStatus.FILE_ERROR);
            } else {
                a.this.i(IBlockDownloadTask.BlockStatus.SUCCESS);
            }
        }
    }

    public a(Context context, g gVar) {
        cr3.f(context, "context");
        cr3.f(gVar, AdActivity.REQUEST_KEY_EXTRA);
        this.a = context;
        this.b = gVar;
        this.c = IBlockDownloadTask.BlockStatus.PENDING;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int c() {
        return 491;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void d(g gVar, lm3 lm3Var) {
        cr3.f(gVar, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(lm3Var, "blockListener");
        this.d = lm3Var;
        i(IBlockDownloadTask.BlockStatus.PENDING);
        if (this.f != null) {
            return;
        }
        Context context = this.a;
        String str = gVar.b;
        cr3.e(str, "request.downloadUrl");
        String str2 = gVar.c;
        cr3.e(str2, "request.filePath");
        com.wandoujia.mtdownload.dashmpd.download.a aVar = new com.wandoujia.mtdownload.dashmpd.download.a(context, str, str2);
        this.f = aVar;
        ExecutorService executorService = p18.r;
        cr3.e(executorService, "DOWN_LOAD_EXECUTOR");
        aVar.u(executorService);
        com.wandoujia.mtdownload.dashmpd.download.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.t(j());
        }
        com.wandoujia.mtdownload.dashmpd.download.a aVar3 = this.f;
        if (aVar3 != null) {
            aVar3.s(new b(gVar));
        }
        com.wandoujia.mtdownload.dashmpd.download.a aVar4 = this.f;
        if (aVar4 != null) {
            aVar4.v();
        }
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void f(Map map) {
        cr3.f(map, Format.Fields.HEADERS);
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public IBlockDownloadTask.BlockStatus getStatus() {
        return this.c;
    }

    public final IBlockDownloadTask.BlockStatus h(DashMpdException dashMpdException) {
        switch (dashMpdException.getErrorNo()) {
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

    public final void i(IBlockDownloadTask.BlockStatus blockStatus) {
        this.c = blockStatus;
        lm3 lm3Var = this.d;
        if (lm3Var != null) {
            lm3Var.a(this, this.b.f, blockStatus);
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        lm3 lm3Var2 = this.d;
        if (lm3Var2 != null) {
            lm3Var2.b(this.b.f, uptimeMillis - this.e);
        }
        this.e = uptimeMillis;
    }

    public final int j() {
        return (int) Math.min(10.0d, Math.max(1.0d, this.a.getSharedPreferences(fk5.a, 0).getInt("download_threads_per_task", 4)));
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public int l() {
        return this.b.f;
    }

    @Override // com.wandoujia.download.rpc.IBlockDownloadTask
    public void stop() {
        com.wandoujia.mtdownload.dashmpd.download.a aVar = this.f;
        if (aVar != null) {
            aVar.w();
        }
    }
}
