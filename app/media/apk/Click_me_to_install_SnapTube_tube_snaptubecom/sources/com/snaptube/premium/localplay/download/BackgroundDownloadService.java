package com.snaptube.premium.localplay.download;

import android.app.Notification;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.offline.Download;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.offline.DownloadService;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.gr1;
import o.ht1;
import o.hu6;
import o.nf1;
@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0001\u0011\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/snaptube/premium/localplay/download/BackgroundDownloadService;", "Lcom/google/android/exoplayer2/offline/DownloadService;", "Lcom/google/android/exoplayer2/offline/DownloadManager$Listener;", "<init>", "()V", "Lcom/google/android/exoplayer2/offline/DownloadManager;", "getDownloadManager", "()Lcom/google/android/exoplayer2/offline/DownloadManager;", "Lo/hu6;", "getScheduler", "()Lo/hu6;", "", "Lcom/google/android/exoplayer2/offline/Download;", "downloads", "Landroid/app/Notification;", "getForegroundNotification", "(Ljava/util/List;)Landroid/app/Notification;", "com/snaptube/premium/localplay/download/BackgroundDownloadService$b", "a", "Lcom/snaptube/premium/localplay/download/BackgroundDownloadService$b;", "downloadListener", "b", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class BackgroundDownloadService extends DownloadService implements DownloadManager.Listener {
    public static final a b = new a(null);
    public final b a;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements DownloadManager.Listener {
        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onDownloadChanged(DownloadManager downloadManager, Download download) {
            cr3.f(downloadManager, "downloadManager");
            cr3.f(download, NativeAdPresenter.DOWNLOAD);
            String str = download.request.id;
            int i = download.state;
            ProductionEnv.d("BackgroundDownloadService", "onDownloadChanged = " + str + "，" + i);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onDownloadRemoved(DownloadManager downloadManager, Download download) {
            cr3.f(downloadManager, "downloadManager");
            cr3.f(download, NativeAdPresenter.DOWNLOAD);
            String str = download.request.id;
            int i = download.state;
            ProductionEnv.d("BackgroundDownloadService", "onDownloadRemoved = " + str + "，" + i);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public /* synthetic */ void onDownloadsPausedChanged(DownloadManager downloadManager, boolean z) {
            gr1.c(this, downloadManager, z);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onIdle(DownloadManager downloadManager) {
            cr3.f(downloadManager, "downloadManager");
            ProductionEnv.d("BackgroundDownloadService", "onIdle");
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onInitialized(DownloadManager downloadManager) {
            cr3.f(downloadManager, "downloadManager");
            ProductionEnv.d("BackgroundDownloadService", "onInitialized");
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public /* synthetic */ void onRequirementsStateChanged(DownloadManager downloadManager, Requirements requirements, int i) {
            gr1.f(this, downloadManager, requirements, i);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onWaitingForRequirementsChanged(DownloadManager downloadManager, boolean z) {
            cr3.f(downloadManager, "downloadManager");
            ProductionEnv.d("BackgroundDownloadService", "onWaitingForRequirementsChanged = " + z);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BackgroundDownloadService() {
        /*
            r1 = this;
            boolean r0 = o.ai.k()
            if (r0 == 0) goto L9
            r0 = 222(0xde, float:3.11E-43)
            goto La
        L9:
            r0 = 0
        La:
            r1.<init>(r0)
            com.snaptube.premium.localplay.download.BackgroundDownloadService$b r0 = new com.snaptube.premium.localplay.download.BackgroundDownloadService$b
            r0.<init>()
            r1.a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.localplay.download.BackgroundDownloadService.<init>():void");
    }

    @Override // com.google.android.exoplayer2.offline.DownloadService
    public DownloadManager getDownloadManager() {
        DownloadManager i = ht1.i(this);
        i.addListener(this.a);
        i.setMinRetryCount(3);
        cr3.e(i, "getDownloadManager(this)…  minRetryCount = 3\n    }");
        return i;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadService
    public Notification getForegroundNotification(List list) {
        cr3.f(list, "downloads");
        com.snaptube.premium.notification.a aVar = com.snaptube.premium.notification.a.a;
        STNotification sTNotification = STNotification.DOWNLOAD_AND_PLAY;
        aVar.b(this, sTNotification.getChannelId());
        Notification c = new NotificationCompat.e(this, sTNotification.getChannelId()).c();
        cr3.e(c, "Builder(this, STNotifica…channelId)\n      .build()");
        return c;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadService
    public hu6 getScheduler() {
        return null;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
    public /* synthetic */ void onDownloadChanged(DownloadManager downloadManager, Download download) {
        gr1.a(this, downloadManager, download);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
    public /* synthetic */ void onDownloadRemoved(DownloadManager downloadManager, Download download) {
        gr1.b(this, downloadManager, download);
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
}
