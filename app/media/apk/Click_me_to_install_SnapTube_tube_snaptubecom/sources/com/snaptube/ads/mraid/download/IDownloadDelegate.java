package com.snaptube.ads.mraid.download;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J7\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/snaptube/ads/mraid/download/IDownloadDelegate;", "", "", "packageName", "url", "tumbnailUrl", "installer", "Lo/dd8;", "insertAdApkDownloadTask", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "pauseDownloadTask", "(Ljava/lang/String;)Z", "startDownloadTask", "installDownloadedApk", "Lcom/snaptube/ads/mraid/download/IDownloadInfoChange;", "downloadInfoChange", "notifyDownloadInfoChange", "(Lcom/snaptube/ads/mraid/download/IDownloadInfoChange;)V", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface IDownloadDelegate {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void insertAdApkDownloadTask$default(IDownloadDelegate iDownloadDelegate, String str, String str2, String str3, String str4, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str3 = null;
                }
                if ((i & 8) != 0) {
                    str4 = null;
                }
                iDownloadDelegate.insertAdApkDownloadTask(str, str2, str3, str4);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insertAdApkDownloadTask");
        }
    }

    void insertAdApkDownloadTask(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4);

    boolean installDownloadedApk(@NotNull String str);

    void notifyDownloadInfoChange(@NotNull IDownloadInfoChange iDownloadInfoChange);

    boolean pauseDownloadTask(@NotNull String str);

    boolean startDownloadTask(@NotNull String str);
}
