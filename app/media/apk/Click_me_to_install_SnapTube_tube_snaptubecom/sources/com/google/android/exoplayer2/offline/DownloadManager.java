package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.offline.Downloader;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import o.dj6;
import o.fr1;
import o.ga4;
import o.id1;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public final class DownloadManager {
    public static final int DEFAULT_MAX_PARALLEL_DOWNLOADS = 3;
    public static final int DEFAULT_MIN_RETRY_COUNT = 5;
    public static final Requirements DEFAULT_REQUIREMENTS = new Requirements(1);
    private static final int MSG_ADD_DOWNLOAD = 6;
    private static final int MSG_CONTENT_LENGTH_CHANGED = 10;
    private static final int MSG_DOWNLOAD_UPDATE = 2;
    private static final int MSG_INITIALIZE = 0;
    private static final int MSG_INITIALIZED = 0;
    private static final int MSG_PROCESSED = 1;
    private static final int MSG_RELEASE = 12;
    private static final int MSG_REMOVE_ALL_DOWNLOADS = 8;
    private static final int MSG_REMOVE_DOWNLOAD = 7;
    private static final int MSG_SET_DOWNLOADS_PAUSED = 1;
    private static final int MSG_SET_MAX_PARALLEL_DOWNLOADS = 4;
    private static final int MSG_SET_MIN_RETRY_COUNT = 5;
    private static final int MSG_SET_NOT_MET_REQUIREMENTS = 2;
    private static final int MSG_SET_STOP_REASON = 3;
    private static final int MSG_TASK_STOPPED = 9;
    private static final int MSG_UPDATE_PROGRESS = 11;
    private static final String TAG = "DownloadManager";
    private int activeTaskCount;
    private final Context context;
    private final WritableDownloadIndex downloadIndex;
    private List<Download> downloads;
    private boolean downloadsPaused;
    private boolean initialized;
    private final c internalHandler;
    private final CopyOnWriteArraySet<Listener> listeners;
    private final Handler mainHandler;
    private int maxParallelDownloads;
    private int minRetryCount;
    private int notMetRequirements;
    private int pendingMessages;
    private final dj6.c requirementsListener;
    private dj6 requirementsWatcher;
    private boolean waitingForRequirements;

    /* loaded from: classes2.dex */
    public interface Listener {
        void onDownloadChanged(DownloadManager downloadManager, Download download);

        void onDownloadRemoved(DownloadManager downloadManager, Download download);

        void onDownloadsPausedChanged(DownloadManager downloadManager, boolean z);

        void onIdle(DownloadManager downloadManager);

        void onInitialized(DownloadManager downloadManager);

        void onRequirementsStateChanged(DownloadManager downloadManager, Requirements requirements, int i);

        void onWaitingForRequirementsChanged(DownloadManager downloadManager, boolean z);
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final Download a;
        public final boolean b;
        public final List c;

        public b(Download download, boolean z, List list) {
            this.a = download;
            this.b = z;
            this.c = list;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends Handler {
        public boolean a;
        public final HandlerThread b;
        public final WritableDownloadIndex c;
        public final DownloaderFactory d;
        public final Handler e;
        public final ArrayList f;
        public final HashMap g;
        public int h;
        public boolean i;
        public int j;
        public int k;
        public int l;

        public c(HandlerThread handlerThread, WritableDownloadIndex writableDownloadIndex, DownloaderFactory downloaderFactory, Handler handler, int i, int i2, boolean z) {
            super(handlerThread.getLooper());
            this.b = handlerThread;
            this.c = writableDownloadIndex;
            this.d = downloaderFactory;
            this.e = handler;
            this.j = i;
            this.k = i2;
            this.i = z;
            this.f = new ArrayList();
            this.g = new HashMap();
        }

        public static int d(Download download, Download download2) {
            return ni8.p(download.startTimeMs, download2.startTimeMs);
        }

        public static Download e(Download download, int i) {
            return new Download(download.request, i, download.startTimeMs, System.currentTimeMillis(), download.contentLength, 0, 0, download.progress);
        }

        public final void A(d dVar) {
            if (dVar != null) {
                ju.g(!dVar.d);
                dVar.f(false);
            }
        }

        public final void B() {
            int i = 0;
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                Download download = (Download) this.f.get(i2);
                d dVar = (d) this.g.get(download.request.id);
                int i3 = download.state;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 5 && i3 != 7) {
                                throw new IllegalStateException();
                            }
                            z(dVar, download);
                        } else {
                            ju.e(dVar);
                            x(dVar, download, i);
                        }
                    } else {
                        A(dVar);
                    }
                } else {
                    dVar = y(dVar, download);
                }
                if (dVar != null && !dVar.d) {
                    i++;
                }
            }
        }

        public final void C() {
            for (int i = 0; i < this.f.size(); i++) {
                Download download = (Download) this.f.get(i);
                if (download.state == 2) {
                    try {
                        this.c.putDownload(download);
                    } catch (IOException e) {
                        ga4.d(DownloadManager.TAG, "Failed to update index.", e);
                    }
                }
            }
            sendEmptyMessageDelayed(11, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }

        public final void b(DownloadRequest downloadRequest, int i) {
            int i2;
            Download f = f(downloadRequest.id, true);
            long currentTimeMillis = System.currentTimeMillis();
            if (f != null) {
                m(DownloadManager.mergeRequest(f, downloadRequest, i, currentTimeMillis));
            } else {
                if (i != 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                m(new Download(downloadRequest, i2, currentTimeMillis, currentTimeMillis, -1L, i, 0));
            }
            B();
        }

        public final boolean c() {
            if (!this.i && this.h == 0) {
                return true;
            }
            return false;
        }

        public final Download f(String str, boolean z) {
            int g = g(str);
            if (g != -1) {
                return (Download) this.f.get(g);
            }
            if (z) {
                try {
                    return this.c.getDownload(str);
                } catch (IOException e) {
                    ga4.d(DownloadManager.TAG, "Failed to load download: " + str, e);
                    return null;
                }
            }
            return null;
        }

        public final int g(String str) {
            for (int i = 0; i < this.f.size(); i++) {
                if (((Download) this.f.get(i)).request.id.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        public final void h(int i) {
            this.h = i;
            DownloadCursor downloadCursor = null;
            try {
                try {
                    this.c.setDownloadingStatesToQueued();
                    downloadCursor = this.c.getDownloads(0, 1, 2, 5, 7);
                    while (downloadCursor.moveToNext()) {
                        this.f.add(downloadCursor.getDownload());
                    }
                } catch (IOException e) {
                    ga4.d(DownloadManager.TAG, "Failed to load index.", e);
                    this.f.clear();
                }
                this.e.obtainMessage(0, new ArrayList(this.f)).sendToTarget();
                B();
            } finally {
                ni8.o(downloadCursor);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z = false;
            int i = 0;
            switch (message.what) {
                case 0:
                    h(message.arg1);
                    i = 1;
                    break;
                case 1:
                    if (message.arg1 != 0) {
                        z = true;
                    }
                    r(z);
                    i = 1;
                    break;
                case 2:
                    u(message.arg1);
                    i = 1;
                    break;
                case 3:
                    w((String) message.obj, message.arg1);
                    i = 1;
                    break;
                case 4:
                    s(message.arg1);
                    i = 1;
                    break;
                case 5:
                    t(message.arg1);
                    i = 1;
                    break;
                case 6:
                    b((DownloadRequest) message.obj, message.arg1);
                    i = 1;
                    break;
                case 7:
                    q((String) message.obj);
                    i = 1;
                    break;
                case 8:
                    p();
                    i = 1;
                    break;
                case 9:
                    l((d) message.obj);
                    break;
                case 10:
                    i((d) message.obj);
                    return;
                case 11:
                    C();
                    return;
                case 12:
                    o();
                    return;
                default:
                    throw new IllegalStateException();
            }
            this.e.obtainMessage(1, i, this.g.size()).sendToTarget();
        }

        public final void i(d dVar) {
            String str = dVar.a.id;
            long j = dVar.i;
            Download download = (Download) ju.e(f(str, false));
            if (j != download.contentLength && j != -1) {
                m(new Download(download.request, download.state, download.startTimeMs, System.currentTimeMillis(), j, download.stopReason, download.failureReason, download.progress));
            }
        }

        public final void j(Download download, Throwable th) {
            int i;
            int i2;
            DownloadRequest downloadRequest = download.request;
            if (th == null) {
                i = 3;
            } else {
                i = 4;
            }
            long j = download.startTimeMs;
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = download.contentLength;
            int i3 = download.stopReason;
            if (th == null) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            Download download2 = new Download(downloadRequest, i, j, currentTimeMillis, j2, i3, i2, download.progress);
            this.f.remove(g(download2.request.id));
            try {
                this.c.putDownload(download2);
            } catch (IOException e) {
                ga4.d(DownloadManager.TAG, "Failed to update index.", e);
            }
            this.e.obtainMessage(2, new b(download2, false, new ArrayList(this.f))).sendToTarget();
        }

        public final void k(Download download) {
            int i = 1;
            if (download.state == 7) {
                if (download.stopReason == 0) {
                    i = 0;
                }
                n(download, i);
                B();
                return;
            }
            this.f.remove(g(download.request.id));
            try {
                this.c.removeDownload(download.request.id);
            } catch (IOException unused) {
                ga4.c(DownloadManager.TAG, "Failed to remove from database");
            }
            this.e.obtainMessage(2, new b(download, true, new ArrayList(this.f))).sendToTarget();
        }

        public final void l(d dVar) {
            String str = dVar.a.id;
            this.g.remove(str);
            boolean z = dVar.d;
            if (!z) {
                int i = this.l - 1;
                this.l = i;
                if (i == 0) {
                    removeMessages(11);
                }
            }
            if (!dVar.g) {
                Throwable th = dVar.h;
                if (th != null) {
                    ga4.d(DownloadManager.TAG, "Task failed: " + dVar.a + ", " + z, th);
                }
                Download download = (Download) ju.e(f(str, false));
                int i2 = download.state;
                if (i2 != 2) {
                    if (i2 != 5 && i2 != 7) {
                        throw new IllegalStateException();
                    }
                    ju.g(z);
                    k(download);
                } else {
                    ju.g(!z);
                    j(download, th);
                }
                B();
                return;
            }
            B();
        }

        public final Download m(Download download) {
            boolean z;
            int i = download.state;
            boolean z2 = true;
            if (i != 3 && i != 4) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            int g = g(download.request.id);
            if (g == -1) {
                this.f.add(download);
                Collections.sort(this.f, new fr1());
            } else {
                if (download.startTimeMs == ((Download) this.f.get(g)).startTimeMs) {
                    z2 = false;
                }
                this.f.set(g, download);
                if (z2) {
                    Collections.sort(this.f, new fr1());
                }
            }
            try {
                this.c.putDownload(download);
            } catch (IOException e) {
                ga4.d(DownloadManager.TAG, "Failed to update index.", e);
            }
            this.e.obtainMessage(2, new b(download, false, new ArrayList(this.f))).sendToTarget();
            return download;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0007, code lost:
            if (r3 != 1) goto L7;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.google.android.exoplayer2.offline.Download n(com.google.android.exoplayer2.offline.Download r2, int r3) {
            /*
                r1 = this;
                r0 = 3
                if (r3 == r0) goto La
                r0 = 4
                if (r3 == r0) goto La
                r0 = 1
                if (r3 == r0) goto La
                goto Lb
            La:
                r0 = 0
            Lb:
                o.ju.g(r0)
                com.google.android.exoplayer2.offline.Download r2 = e(r2, r3)
                com.google.android.exoplayer2.offline.Download r2 = r1.m(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.DownloadManager.c.n(com.google.android.exoplayer2.offline.Download, int):com.google.android.exoplayer2.offline.Download");
        }

        public final void o() {
            for (d dVar : this.g.values()) {
                dVar.f(true);
            }
            try {
                this.c.setDownloadingStatesToQueued();
            } catch (IOException e) {
                ga4.d(DownloadManager.TAG, "Failed to update index.", e);
            }
            this.f.clear();
            this.b.quit();
            synchronized (this) {
                this.a = true;
                notifyAll();
            }
        }

        public final void p() {
            ArrayList arrayList = new ArrayList();
            try {
                DownloadCursor downloads = this.c.getDownloads(3, 4);
                while (downloads.moveToNext()) {
                    arrayList.add(downloads.getDownload());
                }
                downloads.close();
            } catch (IOException unused) {
                ga4.c(DownloadManager.TAG, "Failed to load downloads.");
            }
            for (int i = 0; i < this.f.size(); i++) {
                ArrayList arrayList2 = this.f;
                arrayList2.set(i, e((Download) arrayList2.get(i), 5));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.f.add(e((Download) arrayList.get(i2), 5));
            }
            Collections.sort(this.f, new fr1());
            try {
                this.c.setStatesToRemoving();
            } catch (IOException e) {
                ga4.d(DownloadManager.TAG, "Failed to update index.", e);
            }
            ArrayList arrayList3 = new ArrayList(this.f);
            for (int i3 = 0; i3 < this.f.size(); i3++) {
                this.e.obtainMessage(2, new b((Download) this.f.get(i3), false, arrayList3)).sendToTarget();
            }
            B();
        }

        public final void q(String str) {
            Download f = f(str, true);
            if (f == null) {
                ga4.c(DownloadManager.TAG, "Failed to remove nonexistent download: " + str);
                return;
            }
            n(f, 5);
            B();
        }

        public final void r(boolean z) {
            this.i = z;
            B();
        }

        public final void s(int i) {
            this.j = i;
            B();
        }

        public final void t(int i) {
            this.k = i;
        }

        public final void u(int i) {
            this.h = i;
            B();
        }

        public final void v(Download download, int i) {
            if (i == 0) {
                if (download.state == 1) {
                    n(download, 0);
                }
            } else if (i != download.stopReason) {
                int i2 = download.state;
                m(new Download(download.request, (i2 == 0 || i2 == 2) ? 1 : 1, download.startTimeMs, System.currentTimeMillis(), download.contentLength, i, 0, download.progress));
            }
        }

        public final void w(String str, int i) {
            if (str == null) {
                for (int i2 = 0; i2 < this.f.size(); i2++) {
                    v((Download) this.f.get(i2), i);
                }
                try {
                    this.c.setStopReason(i);
                } catch (IOException e) {
                    ga4.d(DownloadManager.TAG, "Failed to set manual stop reason", e);
                }
            } else {
                Download f = f(str, false);
                if (f != null) {
                    v(f, i);
                } else {
                    try {
                        this.c.setStopReason(str, i);
                    } catch (IOException e2) {
                        ga4.d(DownloadManager.TAG, "Failed to set manual stop reason: " + str, e2);
                    }
                }
            }
            B();
        }

        public final void x(d dVar, Download download, int i) {
            ju.g(!dVar.d);
            if (!c() || i >= this.j) {
                n(download, 0);
                dVar.f(false);
            }
        }

        public final d y(d dVar, Download download) {
            if (dVar != null) {
                ju.g(!dVar.d);
                dVar.f(false);
                return dVar;
            } else if (c() && this.l < this.j) {
                Download n = n(download, 2);
                d dVar2 = new d(n.request, this.d.createDownloader(n.request), n.progress, false, this.k, this);
                this.g.put(n.request.id, dVar2);
                int i = this.l;
                this.l = i + 1;
                if (i == 0) {
                    sendEmptyMessageDelayed(11, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
                dVar2.start();
                return dVar2;
            } else {
                return null;
            }
        }

        public final void z(d dVar, Download download) {
            if (dVar != null) {
                if (!dVar.d) {
                    dVar.f(false);
                    return;
                }
                return;
            }
            d dVar2 = new d(download.request, this.d.createDownloader(download.request), download.progress, true, this.k, this);
            this.g.put(download.request.id, dVar2);
            dVar2.start();
        }
    }

    /* loaded from: classes2.dex */
    public static class d extends Thread implements Downloader.ProgressListener {
        public final DownloadRequest a;
        public final Downloader b;
        public final DownloadProgress c;
        public final boolean d;
        public final int e;
        public volatile c f;
        public volatile boolean g;
        public Throwable h;
        public long i;

        public static int g(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }

        public void f(boolean z) {
            if (z) {
                this.f = null;
            }
            if (!this.g) {
                this.g = true;
                this.b.cancel();
                interrupt();
            }
        }

        @Override // com.google.android.exoplayer2.offline.Downloader.ProgressListener
        public void onProgress(long j, long j2, float f) {
            DownloadProgress downloadProgress = this.c;
            downloadProgress.bytesDownloaded = j2;
            downloadProgress.percentDownloaded = f;
            if (j != this.i) {
                this.i = j;
                c cVar = this.f;
                if (cVar != null) {
                    cVar.obtainMessage(10, this).sendToTarget();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.d) {
                    this.b.remove();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!this.g) {
                        try {
                            this.b.download(this);
                            break;
                        } catch (IOException e) {
                            if (!this.g) {
                                long j2 = this.c.bytesDownloaded;
                                if (j2 != j) {
                                    j = j2;
                                    i = 0;
                                }
                                i++;
                                if (i <= this.e) {
                                    Thread.sleep(g(i));
                                } else {
                                    throw e;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                this.h = th;
            }
            c cVar = this.f;
            if (cVar != null) {
                cVar.obtainMessage(9, this).sendToTarget();
            }
        }

        public d(DownloadRequest downloadRequest, Downloader downloader, DownloadProgress downloadProgress, boolean z, int i, c cVar) {
            this.a = downloadRequest;
            this.b = downloader;
            this.c = downloadProgress;
            this.d = z;
            this.e = i;
            this.f = cVar;
            this.i = -1L;
        }
    }

    public DownloadManager(Context context, id1 id1Var, Cache cache, a.InterfaceC0227a interfaceC0227a) {
        this(context, new DefaultDownloadIndex(id1Var), new DefaultDownloaderFactory(new DownloaderConstructorHelper(cache, interfaceC0227a)));
    }

    public boolean handleMainMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    onDownloadUpdate((b) message.obj);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                onMessageProcessed(message.arg1, message.arg2);
            }
        } else {
            onInitialized((List) message.obj);
        }
        return true;
    }

    public static Download mergeRequest(Download download, DownloadRequest downloadRequest, int i, long j) {
        long j2;
        int i2;
        int i3 = download.state;
        if (i3 != 5 && !download.isTerminalState()) {
            j2 = download.startTimeMs;
        } else {
            j2 = j;
        }
        if (i3 != 5 && i3 != 7) {
            if (i != 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
        } else {
            i2 = 7;
        }
        return new Download(download.request.copyWithMergedRequest(downloadRequest), i2, j2, j, -1L, i, 0);
    }

    private void notifyWaitingForRequirementsChanged() {
        Iterator<Listener> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            it2.next().onWaitingForRequirementsChanged(this, this.waitingForRequirements);
        }
    }

    private void onDownloadUpdate(b bVar) {
        this.downloads = Collections.unmodifiableList(bVar.c);
        Download download = bVar.a;
        boolean updateWaitingForRequirements = updateWaitingForRequirements();
        if (bVar.b) {
            Iterator<Listener> it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                it2.next().onDownloadRemoved(this, download);
            }
        } else {
            Iterator<Listener> it3 = this.listeners.iterator();
            while (it3.hasNext()) {
                it3.next().onDownloadChanged(this, download);
            }
        }
        if (updateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private void onInitialized(List<Download> list) {
        this.initialized = true;
        this.downloads = Collections.unmodifiableList(list);
        boolean updateWaitingForRequirements = updateWaitingForRequirements();
        Iterator<Listener> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            it2.next().onInitialized(this);
        }
        if (updateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private void onMessageProcessed(int i, int i2) {
        this.pendingMessages -= i;
        this.activeTaskCount = i2;
        if (isIdle()) {
            Iterator<Listener> it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                it2.next().onIdle(this);
            }
        }
    }

    public void onRequirementsStateChanged(dj6 dj6Var, int i) {
        Requirements f = dj6Var.f();
        if (this.notMetRequirements != i) {
            this.notMetRequirements = i;
            this.pendingMessages++;
            this.internalHandler.obtainMessage(2, i, 0).sendToTarget();
        }
        boolean updateWaitingForRequirements = updateWaitingForRequirements();
        Iterator<Listener> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            it2.next().onRequirementsStateChanged(this, f, i);
        }
        if (updateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private void setDownloadsPaused(boolean z) {
        if (this.downloadsPaused == z) {
            return;
        }
        this.downloadsPaused = z;
        this.pendingMessages++;
        this.internalHandler.obtainMessage(1, z ? 1 : 0, 0).sendToTarget();
        boolean updateWaitingForRequirements = updateWaitingForRequirements();
        Iterator<Listener> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            it2.next().onDownloadsPausedChanged(this, z);
        }
        if (updateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private boolean updateWaitingForRequirements() {
        boolean z;
        boolean z2 = true;
        if (!this.downloadsPaused && this.notMetRequirements != 0) {
            for (int i = 0; i < this.downloads.size(); i++) {
                if (this.downloads.get(i).state == 0) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (this.waitingForRequirements == z) {
            z2 = false;
        }
        this.waitingForRequirements = z;
        return z2;
    }

    public void addDownload(DownloadRequest downloadRequest) {
        addDownload(downloadRequest, 0);
    }

    public void addListener(Listener listener) {
        this.listeners.add(listener);
    }

    public List<Download> getCurrentDownloads() {
        return this.downloads;
    }

    public DownloadIndex getDownloadIndex() {
        return this.downloadIndex;
    }

    public boolean getDownloadsPaused() {
        return this.downloadsPaused;
    }

    public int getMaxParallelDownloads() {
        return this.maxParallelDownloads;
    }

    public int getMinRetryCount() {
        return this.minRetryCount;
    }

    public int getNotMetRequirements() {
        return this.notMetRequirements;
    }

    public Requirements getRequirements() {
        return this.requirementsWatcher.f();
    }

    public boolean isIdle() {
        if (this.activeTaskCount == 0 && this.pendingMessages == 0) {
            return true;
        }
        return false;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public boolean isWaitingForRequirements() {
        return this.waitingForRequirements;
    }

    public void pauseDownloads() {
        setDownloadsPaused(true);
    }

    public void release() {
        synchronized (this.internalHandler) {
            try {
                c cVar = this.internalHandler;
                if (cVar.a) {
                    return;
                }
                cVar.sendEmptyMessage(12);
                boolean z = false;
                while (true) {
                    c cVar2 = this.internalHandler;
                    if (cVar2.a) {
                        break;
                    }
                    try {
                        cVar2.wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
                this.mainHandler.removeCallbacksAndMessages(null);
                this.downloads = Collections.emptyList();
                this.pendingMessages = 0;
                this.activeTaskCount = 0;
                this.initialized = false;
                this.notMetRequirements = 0;
                this.waitingForRequirements = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeAllDownloads() {
        this.pendingMessages++;
        this.internalHandler.obtainMessage(8).sendToTarget();
    }

    public void removeDownload(String str) {
        this.pendingMessages++;
        this.internalHandler.obtainMessage(7, str).sendToTarget();
    }

    public void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public void resumeDownloads() {
        setDownloadsPaused(false);
    }

    public void setMaxParallelDownloads(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        if (this.maxParallelDownloads == i) {
            return;
        }
        this.maxParallelDownloads = i;
        this.pendingMessages++;
        this.internalHandler.obtainMessage(4, i, 0).sendToTarget();
    }

    public void setMinRetryCount(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        if (this.minRetryCount == i) {
            return;
        }
        this.minRetryCount = i;
        this.pendingMessages++;
        this.internalHandler.obtainMessage(5, i, 0).sendToTarget();
    }

    public void setRequirements(Requirements requirements) {
        if (requirements.equals(this.requirementsWatcher.f())) {
            return;
        }
        this.requirementsWatcher.j();
        dj6 dj6Var = new dj6(this.context, this.requirementsListener, requirements);
        this.requirementsWatcher = dj6Var;
        onRequirementsStateChanged(this.requirementsWatcher, dj6Var.i());
    }

    public void setStopReason(@Nullable String str, int i) {
        this.pendingMessages++;
        this.internalHandler.obtainMessage(3, i, 0, str).sendToTarget();
    }

    public DownloadManager(Context context, WritableDownloadIndex writableDownloadIndex, DownloaderFactory downloaderFactory) {
        this.context = context.getApplicationContext();
        this.downloadIndex = writableDownloadIndex;
        this.maxParallelDownloads = 3;
        this.minRetryCount = 5;
        this.downloadsPaused = true;
        this.downloads = Collections.emptyList();
        this.listeners = new CopyOnWriteArraySet<>();
        Handler w = ni8.w(new Handler.Callback() { // from class: o.zq1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                boolean handleMainMessage;
                handleMainMessage = DownloadManager.this.handleMainMessage(message);
                return handleMainMessage;
            }
        });
        this.mainHandler = w;
        HandlerThread handlerThread = new HandlerThread("DownloadManager file i/o");
        handlerThread.start();
        c cVar = new c(handlerThread, writableDownloadIndex, downloaderFactory, w, this.maxParallelDownloads, this.minRetryCount, this.downloadsPaused);
        this.internalHandler = cVar;
        dj6.c cVar2 = new dj6.c() { // from class: o.cr1
            @Override // o.dj6.c
            public final void a(dj6 dj6Var, int i) {
                DownloadManager.this.onRequirementsStateChanged(dj6Var, i);
            }
        };
        this.requirementsListener = cVar2;
        dj6 dj6Var = new dj6(context, cVar2, DEFAULT_REQUIREMENTS);
        this.requirementsWatcher = dj6Var;
        int i = dj6Var.i();
        this.notMetRequirements = i;
        this.pendingMessages = 1;
        cVar.obtainMessage(0, i, 0).sendToTarget();
    }

    public void addDownload(DownloadRequest downloadRequest, int i) {
        this.pendingMessages++;
        this.internalHandler.obtainMessage(6, i, 0, downloadRequest).sendToTarget();
    }
}
