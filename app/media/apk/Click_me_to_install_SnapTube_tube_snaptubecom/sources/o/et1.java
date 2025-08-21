package o;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.offline.Download;
import com.google.android.exoplayer2.offline.DownloadCursor;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.offline.DownloadIndex;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.offline.DownloadService;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.upstream.a;
import com.snaptube.premium.localplay.download.BackgroundDownloadService;
import com.snaptube.util.ProductionEnv;
import java.io.IOException;
import java.util.HashMap;
import java.util.Set;
/* loaded from: classes4.dex */
public class et1 {
    public final Context a;
    public final a.InterfaceC0227a b;
    public final DownloadIndex d;
    public final DownloadManager f;
    public b e = null;
    public final HashMap c = new HashMap();

    /* loaded from: classes4.dex */
    public class a implements DownloadManager.Listener {
        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onDownloadChanged(DownloadManager downloadManager, Download download) {
            et1.this.c.put(download.request.id, download);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onDownloadRemoved(DownloadManager downloadManager, Download download) {
            et1.this.c.remove(download.request.id);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public /* synthetic */ void onDownloadsPausedChanged(DownloadManager downloadManager, boolean z) {
            gr1.c(this, downloadManager, z);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public /* synthetic */ void onIdle(DownloadManager downloadManager) {
            gr1.d(this, downloadManager);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public /* synthetic */ void onInitialized(DownloadManager downloadManager) {
            gr1.e(this, downloadManager);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public /* synthetic */ void onRequirementsStateChanged(DownloadManager downloadManager, Requirements requirements, int i) {
            gr1.f(this, downloadManager, requirements, i);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public /* synthetic */ void onWaitingForRequirementsChanged(DownloadManager downloadManager, boolean z) {
            gr1.g(this, downloadManager, z);
        }

        public a() {
        }
    }

    /* loaded from: classes4.dex */
    public final class b implements DownloadHelper.Callback {
        public final DownloadHelper a;
        public final String b;
        public final String c;

        public b(DownloadHelper downloadHelper, String str, String str2) {
            this.a = downloadHelper;
            this.b = str2;
            this.c = str;
        }

        public final DownloadRequest a() {
            return this.a.getDownloadRequest(this.c, ni8.f0(this.b));
        }

        public void b() {
            this.a.prepare(this);
        }

        public void c() {
            this.a.release();
        }

        public final void d() {
            e(a());
        }

        public final void e(DownloadRequest downloadRequest) {
            try {
                if (et1.this.d()) {
                    DownloadService.sendAddDownload(et1.this.a, BackgroundDownloadService.class, downloadRequest, ai.k());
                }
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("StartServiceException", e);
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadHelper.Callback
        public void onPrepareError(DownloadHelper downloadHelper, IOException iOException) {
            ProductionEnv.w("DownloadTracker", "onPrepareError, " + iOException.getMessage());
        }

        @Override // com.google.android.exoplayer2.offline.DownloadHelper.Callback
        public void onPrepared(DownloadHelper downloadHelper) {
            ProductionEnv.d("DownloadTracker", "onPrepared");
            d();
            c();
        }
    }

    public et1(Context context, a.InterfaceC0227a interfaceC0227a, DownloadManager downloadManager) {
        this.a = context.getApplicationContext();
        this.b = interfaceC0227a;
        this.f = downloadManager;
        this.d = downloadManager.getDownloadIndex();
        downloadManager.addListener(new a());
        i();
    }

    public final boolean d() {
        if (!ai.d()) {
            return true;
        }
        return lp2.f.a(this.a).g();
    }

    public Download e(String str) {
        Download download = (Download) this.c.get(str);
        if (download != null && download.state == 3) {
            return download;
        }
        return null;
    }

    public final DownloadHelper f(Uri uri, String str, jh6 jh6Var) {
        int h0 = ni8.h0(uri, str);
        if (h0 != 0) {
            if (h0 != 1) {
                if (h0 != 2) {
                    if (h0 == 3) {
                        return DownloadHelper.forProgressive(this.a, uri);
                    }
                    throw new IllegalStateException("Unsupported type: " + h0);
                }
                return DownloadHelper.forHls(this.a, uri, this.b, jh6Var);
            }
            return DownloadHelper.forSmoothStreaming(this.a, uri, this.b, jh6Var);
        }
        return DownloadHelper.forDash(this.a, uri, this.b, jh6Var);
    }

    public Set g() {
        return this.c.keySet();
    }

    public boolean h(String str) {
        Download download = (Download) this.c.get(str);
        if (download != null && download.state == 3) {
            return true;
        }
        return false;
    }

    public final void i() {
        try {
            DownloadCursor downloads = this.d.getDownloads(new int[0]);
            while (downloads.moveToNext()) {
                Download download = downloads.getDownload();
                this.c.put(download.request.id, download);
            }
            ProductionEnv.i("DownloadTracker", "All downloads " + this.c.keySet());
            downloads.close();
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("LoadDownloadsException", e);
        }
    }

    public void j() {
        try {
            if (d()) {
                DownloadService.sendPauseDownloads(this.a, BackgroundDownloadService.class, ai.k());
            }
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("StartServiceException", e);
        }
    }

    public void k(String str) {
        Download download = (Download) this.c.get(str);
        if (download != null) {
            try {
                if (d()) {
                    DownloadService.sendRemoveDownload(this.a, BackgroundDownloadService.class, download.request.id, ai.k());
                }
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("StartServiceException", e);
            }
        }
    }

    public void l() {
        try {
            if (d()) {
                DownloadService.sendResumeDownloads(this.a, BackgroundDownloadService.class, ai.k());
            }
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("StartServiceException", e);
        }
    }

    public void m(String str, Uri uri) {
        if (((Download) this.c.get(str)) != null) {
            ProductionEnv.w("DownloadTracker", "Already downloading");
            return;
        }
        b bVar = this.e;
        if (bVar != null) {
            bVar.c();
        }
        b bVar2 = new b(f(uri, "", ht1.b(this.a, true)), str, uri.toString());
        this.e = bVar2;
        bVar2.b();
    }
}
