package com.vungle.ads.internal.load;

import com.vungle.ads.MraidJsError;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.load.MraidJsLoader$downloadJs$1$2;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.LogEntry;
import com.vungle.ads.internal.util.Logger;
import java.io.File;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/vungle/ads/internal/load/MraidJsLoader$downloadJs$1$2", "Lcom/vungle/ads/internal/downloader/AssetDownloadListener;", "Lcom/vungle/ads/internal/downloader/AssetDownloadListener$DownloadError;", "error", "Lcom/vungle/ads/internal/downloader/DownloadRequest;", "downloadRequest", "Lo/dd8;", "onError", "(Lcom/vungle/ads/internal/downloader/AssetDownloadListener$DownloadError;Lcom/vungle/ads/internal/downloader/DownloadRequest;)V", "Ljava/io/File;", "file", "onSuccess", "(Ljava/io/File;Lcom/vungle/ads/internal/downloader/DownloadRequest;)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class MraidJsLoader$downloadJs$1$2 implements AssetDownloadListener {
    final /* synthetic */ AdPayload $advertisement;
    final /* synthetic */ VungleThreadPoolExecutor $executor;
    final /* synthetic */ File $jsPath;
    final /* synthetic */ File $mraidJsFile;

    public MraidJsLoader$downloadJs$1$2(VungleThreadPoolExecutor vungleThreadPoolExecutor, AdPayload adPayload, File file, File file2) {
        this.$executor = vungleThreadPoolExecutor;
        this.$advertisement = adPayload;
        this.$jsPath = file;
        this.$mraidJsFile = file2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onError$lambda-0  reason: not valid java name */
    public static final void m312onError$lambda0(AssetDownloadListener.DownloadError downloadError, DownloadRequest downloadRequest, AdPayload adPayload, File file) {
        Integer num;
        String str;
        Throwable cause;
        cr3.f(downloadRequest, "$downloadRequest");
        cr3.f(file, "$jsPath");
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("download mraid js error: ");
                LogEntry logEntry = null;
                if (downloadError != null) {
                    num = Integer.valueOf(downloadError.getServerCode());
                } else {
                    num = null;
                }
                sb.append(num);
                sb.append(". Failed to load ");
                sb.append(downloadRequest.getAsset().getServerPath());
                sb.append(", reason: ");
                if (downloadError != null && (cause = downloadError.getCause()) != null) {
                    str = cause.getMessage();
                } else {
                    str = null;
                }
                sb.append(str);
                String sb2 = sb.toString();
                Logger.Companion.d("MraidJsLoader", sb2);
                MraidJsError mraidJsError = new MraidJsError(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, sb2);
                if (adPayload != null) {
                    logEntry = adPayload.getLogEntry$vungle_ads_release();
                }
                mraidJsError.setLogEntry$vungle_ads_release(logEntry).logErrorNoReturnValue$vungle_ads_release();
                FileUtility.deleteContents(file);
            } catch (Exception e) {
                Logger.Companion.e("MraidJsLoader", "Failed to delete js assets", e);
            }
            MraidJsLoader.INSTANCE.notifyListeners(12);
        } catch (Throwable th) {
            MraidJsLoader.INSTANCE.notifyListeners(12);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onSuccess$lambda-1  reason: not valid java name */
    public static final void m313onSuccess$lambda1(File file, File file2, AdPayload adPayload, File file3) {
        LogEntry logEntry;
        cr3.f(file, "$file");
        cr3.f(file2, "$mraidJsFile");
        cr3.f(file3, "$jsPath");
        try {
            if (file.exists() && file.length() > 0) {
                MraidJsLoader.INSTANCE.notifyListeners(10);
                return;
            }
            Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED;
            MraidJsError mraidJsError = new MraidJsError(reason, "Mraid js downloaded but write failure: " + file2.getAbsolutePath());
            if (adPayload != null) {
                logEntry = adPayload.getLogEntry$vungle_ads_release();
            } else {
                logEntry = null;
            }
            mraidJsError.setLogEntry$vungle_ads_release(logEntry).logErrorNoReturnValue$vungle_ads_release();
            FileUtility.deleteContents(file3);
            MraidJsLoader.INSTANCE.notifyListeners(12);
        } catch (Exception e) {
            Logger.Companion.e("MraidJsLoader", "Failed to delete js assets", e);
            MraidJsLoader.INSTANCE.notifyListeners(12);
        }
    }

    @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
    public void onError(@Nullable final AssetDownloadListener.DownloadError downloadError, @NotNull final DownloadRequest downloadRequest) {
        cr3.f(downloadRequest, "downloadRequest");
        VungleThreadPoolExecutor vungleThreadPoolExecutor = this.$executor;
        final AdPayload adPayload = this.$advertisement;
        final File file = this.$jsPath;
        vungleThreadPoolExecutor.execute(new Runnable() { // from class: o.ew4
            @Override // java.lang.Runnable
            public final void run() {
                MraidJsLoader$downloadJs$1$2.m312onError$lambda0(AssetDownloadListener.DownloadError.this, downloadRequest, adPayload, file);
            }
        });
    }

    @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
    public void onSuccess(@NotNull final File file, @NotNull DownloadRequest downloadRequest) {
        cr3.f(file, "file");
        cr3.f(downloadRequest, "downloadRequest");
        VungleThreadPoolExecutor vungleThreadPoolExecutor = this.$executor;
        final File file2 = this.$mraidJsFile;
        final AdPayload adPayload = this.$advertisement;
        final File file3 = this.$jsPath;
        vungleThreadPoolExecutor.execute(new Runnable() { // from class: o.dw4
            @Override // java.lang.Runnable
            public final void run() {
                MraidJsLoader$downloadJs$1$2.m313onSuccess$lambda1(file, file2, adPayload, file3);
            }
        });
    }
}
