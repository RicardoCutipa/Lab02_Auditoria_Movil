package com.vungle.ads.internal.downloader;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.plugin.HostConfigType;
import com.vungle.ads.NoSpaceError;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.AssetDownloader;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.vungle.ads.internal.task.PriorityRunnable;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.b;
import o.a13;
import o.cr3;
import o.ee5;
import o.ef0;
import o.gk6;
import o.hk6;
import o.i14;
import o.m73;
import o.nf1;
import o.se5;
import o.tc6;
import o.tu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 52\u00020\u0001:\u000256B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b$\u0010\u0012J\u0019\u0010&\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\b028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/vungle/ads/internal/downloader/AssetDownloader;", "Lcom/vungle/ads/internal/downloader/Downloader;", "Lcom/vungle/ads/internal/executor/VungleThreadPoolExecutor;", "downloadExecutor", "Lcom/vungle/ads/internal/util/PathProvider;", "pathProvider", "<init>", "(Lcom/vungle/ads/internal/executor/VungleThreadPoolExecutor;Lcom/vungle/ads/internal/util/PathProvider;)V", "Lcom/vungle/ads/internal/downloader/DownloadRequest;", "downloadRequest", "Lcom/vungle/ads/internal/downloader/AssetDownloadListener;", "downloadListener", "Lcom/vungle/ads/internal/downloader/AssetDownloadListener$DownloadError;", "downloadError", "Lo/dd8;", "deliverError", "(Lcom/vungle/ads/internal/downloader/DownloadRequest;Lcom/vungle/ads/internal/downloader/AssetDownloadListener;Lcom/vungle/ads/internal/downloader/AssetDownloadListener$DownloadError;)V", "launchRequest", "(Lcom/vungle/ads/internal/downloader/DownloadRequest;Lcom/vungle/ads/internal/downloader/AssetDownloadListener;)V", "Lo/gk6;", "networkResponse", "Lo/hk6;", "decodeGzipIfNeeded", "(Lo/gk6;)Lo/hk6;", "Ljava/io/File;", "file", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "deliverSuccess", "(Ljava/io/File;Lcom/vungle/ads/internal/downloader/DownloadRequest;Lcom/vungle/ads/internal/downloader/AssetDownloadListener;)V", "", "checkSpaceAvailable", "(Lcom/vungle/ads/internal/downloader/DownloadRequest;)Z", "", "httpUrl", "isValidUrl", "(Ljava/lang/String;)Z", NativeAdPresenter.DOWNLOAD, AdActivity.REQUEST_KEY_EXTRA, "cancel", "(Lcom/vungle/ads/internal/downloader/DownloadRequest;)V", "cancelAll", "()V", "Lcom/vungle/ads/internal/executor/VungleThreadPoolExecutor;", "Lcom/vungle/ads/internal/util/PathProvider;", "Lo/ee5;", "okHttpClient$delegate", "Lo/i14;", "getOkHttpClient", "()Lo/ee5;", "okHttpClient", "", "transitioning", "Ljava/util/List;", "Companion", "OkHttpSingleton", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class AssetDownloader implements Downloader {
    @NotNull
    private static final String CONTENT_ENCODING = "Content-Encoding";
    @NotNull
    private static final String CONTENT_TYPE = "Content-Type";
    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int DOWNLOAD_CHUNK_SIZE = 2048;
    @NotNull
    private static final String GZIP = "gzip";
    private static final int MINIMUM_SPACE_REQUIRED_MB = 20971520;
    @NotNull
    private static final String TAG = "AssetDownloader";
    @NotNull
    private final VungleThreadPoolExecutor downloadExecutor;
    @NotNull
    private final i14 okHttpClient$delegate;
    @NotNull
    private final PathProvider pathProvider;
    @NotNull
    private final List<DownloadRequest> transitioning;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/vungle/ads/internal/downloader/AssetDownloader$Companion;", "", "()V", "CONTENT_ENCODING", "", "CONTENT_TYPE", "DOWNLOAD_CHUNK_SIZE", "", "GZIP", "MINIMUM_SPACE_REQUIRED_MB", "TAG", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/vungle/ads/internal/downloader/AssetDownloader$OkHttpSingleton;", "", "<init>", "()V", "Lcom/vungle/ads/internal/util/PathProvider;", "pathProvider", "Lo/ee5;", "createOkHttpClient", "(Lcom/vungle/ads/internal/util/PathProvider;)Lo/ee5;", HostConfigType.CLIENT, "Lo/ee5;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    /* loaded from: classes4.dex */
    public static final class OkHttpSingleton {
        @NotNull
        public static final OkHttpSingleton INSTANCE = new OkHttpSingleton();
        @Nullable
        private static ee5 client;

        private OkHttpSingleton() {
        }

        @NotNull
        public final ee5 createOkHttpClient(@NotNull PathProvider pathProvider) {
            cr3.f(pathProvider, "pathProvider");
            ee5 ee5Var = client;
            if (ee5Var == null) {
                ee5.a aVar = new ee5.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ee5.a l = aVar.S(60L, timeUnit).e(60L, timeUnit).d(null).k(true).l(true);
                ConfigManager configManager = ConfigManager.INSTANCE;
                if (configManager.isCleverCacheEnabled()) {
                    long cleverCacheDiskSize = configManager.getCleverCacheDiskSize();
                    int cleverCacheDiskPercentage = configManager.getCleverCacheDiskPercentage();
                    String absolutePath = pathProvider.getCleverCacheDir().getAbsolutePath();
                    cr3.e(absolutePath, "pathProvider.getCleverCacheDir().absolutePath");
                    long min = Math.min(cleverCacheDiskSize, (pathProvider.getAvailableBytes(absolutePath) * cleverCacheDiskPercentage) / 100);
                    if (min > 0) {
                        l.d(new ef0(pathProvider.getCleverCacheDir(), min));
                    } else {
                        Logger.Companion.w("OkHttpClientWrapper", "cache disk capacity size <=0, no clever cache active.");
                    }
                }
                ee5 c = l.c();
                client = c;
                return c;
            }
            return ee5Var;
        }
    }

    public AssetDownloader(@NotNull VungleThreadPoolExecutor vungleThreadPoolExecutor, @NotNull PathProvider pathProvider) {
        cr3.f(vungleThreadPoolExecutor, "downloadExecutor");
        cr3.f(pathProvider, "pathProvider");
        this.downloadExecutor = vungleThreadPoolExecutor;
        this.pathProvider = pathProvider;
        this.okHttpClient$delegate = b.b(new tu2() { // from class: com.vungle.ads.internal.downloader.AssetDownloader$okHttpClient$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ee5 invoke() {
                PathProvider pathProvider2;
                AssetDownloader.OkHttpSingleton okHttpSingleton = AssetDownloader.OkHttpSingleton.INSTANCE;
                pathProvider2 = AssetDownloader.this.pathProvider;
                return okHttpSingleton.createOkHttpClient(pathProvider2);
            }
        });
        this.transitioning = new ArrayList();
    }

    private final boolean checkSpaceAvailable(DownloadRequest downloadRequest) {
        PathProvider pathProvider = this.pathProvider;
        String absolutePath = pathProvider.getVungleDir().getAbsolutePath();
        cr3.e(absolutePath, "pathProvider.getVungleDir().absolutePath");
        long availableBytes = pathProvider.getAvailableBytes(absolutePath);
        if (availableBytes < 20971520) {
            new NoSpaceError("Insufficient space " + availableBytes).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
            return false;
        }
        return true;
    }

    private final hk6 decodeGzipIfNeeded(gk6 gk6Var) {
        hk6 a = gk6Var.a();
        if (wq7.x(GZIP, gk6.o(gk6Var, "Content-Encoding", null, 2, null), true) && a != null) {
            return new tc6(gk6.o(gk6Var, "Content-Type", null, 2, null), -1L, se5.d(new a13(a.source())));
        }
        return a;
    }

    private final void deliverError(DownloadRequest downloadRequest, AssetDownloadListener assetDownloadListener, AssetDownloadListener.DownloadError downloadError) {
        if (assetDownloadListener != null) {
            assetDownloadListener.onError(downloadError, downloadRequest);
        }
    }

    private final void deliverSuccess(File file, DownloadRequest downloadRequest, AssetDownloadListener assetDownloadListener) {
        Logger.Companion companion = Logger.Companion;
        companion.d(TAG, "On success " + downloadRequest);
        if (assetDownloadListener != null) {
            assetDownloadListener.onSuccess(file, downloadRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: download$lambda-0  reason: not valid java name */
    public static final void m298download$lambda0(AssetDownloader assetDownloader, DownloadRequest downloadRequest, AssetDownloadListener assetDownloadListener) {
        cr3.f(assetDownloader, "this$0");
        assetDownloader.deliverError(downloadRequest, assetDownloadListener, new AssetDownloadListener.DownloadError(-1, new OutOfMemory("Cannot complete " + downloadRequest + " : Out of Memory"), AssetDownloadListener.DownloadError.ErrorReason.Companion.getINTERNAL_ERROR()));
    }

    private final ee5 getOkHttpClient() {
        return (ee5) this.okHttpClient$delegate.getValue();
    }

    private final boolean isValidUrl(String str) {
        if (str != null && str.length() != 0 && m73.k.f(str) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02ad, code lost:
        new com.vungle.ads.AssetWriteError("Asset save error " + r8).setLogEntry$vungle_ads_release(r25.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02d5, code lost:
        throw new com.vungle.ads.internal.downloader.Downloader.RequestException("File is not existing");
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02d6, code lost:
        r1.flush();
        r0 = r6.getStatus();
        r2 = com.vungle.ads.internal.downloader.AssetDownloadListener.Progress.ProgressStatus.Companion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02e3, code lost:
        if (r0 != r2.getIN_PROGRESS()) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02e5, code lost:
        r6.setStatus(r2.getDONE());
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02f0, code lost:
        if (r13.a() == null) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02f2, code lost:
        r0 = r13.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02f6, code lost:
        if (r0 == null) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02f8, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02fb, code lost:
        if (r12 == null) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02fd, code lost:
        r12.cancel();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0300, code lost:
        r0 = com.vungle.ads.internal.util.FileUtility.INSTANCE;
        r0.closeQuietly(r1);
        r0.closeQuietly(r4);
        r0 = com.vungle.ads.internal.util.Logger.Companion;
        r0.d(com.vungle.ads.internal.downloader.AssetDownloader.TAG, "download status: " + r6.getStatus());
        r1 = r6.getStatus();
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0328, code lost:
        if (r1 != r2.getERROR()) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x032a, code lost:
        r3 = r24;
        r10 = r25;
        r11 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0335, code lost:
        if (r1 != r2.getSTARTED()) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0338, code lost:
        r3.deliverError(r10, r11, r14);
        r2 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x033e, code lost:
        r3 = r24;
        r10 = r25;
        r11 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0348, code lost:
        if (r1 != r2.getCANCELLED()) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x034a, code lost:
        r1 = new java.lang.StringBuilder();
        r2 = r20;
        r1.append(r2);
        r1.append(r10);
        r0.d(com.vungle.ads.internal.downloader.AssetDownloader.TAG, r1.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x035f, code lost:
        r2 = r20;
        r3.deliverSuccess(r9, r10, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0364, code lost:
        r23 = r9;
        r9 = r3;
        r3 = r14;
        r14 = r23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04d7 A[Catch: all -> 0x04c5, TryCatch #16 {all -> 0x04c5, blocks: (B:212:0x049d, B:223:0x04f9, B:218:0x04d7, B:220:0x04dd, B:222:0x04e1), top: B:282:0x049d }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0499 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v24, types: [com.vungle.ads.internal.util.FileUtility] */
    /* JADX WARN: Type inference failed for: r0v97, types: [com.vungle.ads.internal.util.FileUtility] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v36, types: [o.td0, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void launchRequest(com.vungle.ads.internal.downloader.DownloadRequest r25, com.vungle.ads.internal.downloader.AssetDownloadListener r26) {
        /*
            Method dump skipped, instructions count: 1553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.downloader.AssetDownloader.launchRequest(com.vungle.ads.internal.downloader.DownloadRequest, com.vungle.ads.internal.downloader.AssetDownloadListener):void");
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void cancel(@Nullable DownloadRequest downloadRequest) {
        if (downloadRequest != null && !downloadRequest.isCancelled()) {
            downloadRequest.cancel();
        }
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void cancelAll() {
        for (DownloadRequest downloadRequest : this.transitioning) {
            cancel(downloadRequest);
        }
        this.transitioning.clear();
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void download(@Nullable final DownloadRequest downloadRequest, @Nullable final AssetDownloadListener assetDownloadListener) {
        if (downloadRequest == null) {
            return;
        }
        this.transitioning.add(downloadRequest);
        this.downloadExecutor.execute(new PriorityRunnable() { // from class: com.vungle.ads.internal.downloader.AssetDownloader$download$1
            @Override // com.vungle.ads.internal.task.PriorityRunnable
            public int getPriority() {
                return downloadRequest.getPriority();
            }

            @Override // java.lang.Runnable
            public void run() {
                AssetDownloader.this.launchRequest(downloadRequest, assetDownloadListener);
            }
        }, new Runnable() { // from class: o.ku
            @Override // java.lang.Runnable
            public final void run() {
                AssetDownloader.m298download$lambda0(AssetDownloader.this, downloadRequest, assetDownloadListener);
            }
        });
    }
}
