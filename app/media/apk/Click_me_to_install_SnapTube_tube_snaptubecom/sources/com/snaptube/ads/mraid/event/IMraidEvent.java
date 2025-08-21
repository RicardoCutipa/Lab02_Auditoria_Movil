package com.snaptube.ads.mraid.event;

import android.view.View;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.mraid.download.H5ApkDownloadInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\tH&¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH&¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/snaptube/ads/mraid/event/IMraidEvent;", "", "Lo/dd8;", "onReady", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onExposureChange", "(Landroid/view/View;)V", "", "width", "height", "onSizeChange", "(II)V", "", RemoteConfigConstants$ResponseFieldKey.STATE, "onStateChange", "(Ljava/lang/String;)V", "Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;", "h5ApkDownloadInfo", "onDownload", "(Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;)V", "pkgName", "status", "onInstall", "(Ljava/lang/String;I)V", "action", "errMsg", "onError", "(Ljava/lang/String;Ljava/lang/String;)V", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface IMraidEvent {
    void onDownload(@NotNull H5ApkDownloadInfo h5ApkDownloadInfo);

    void onError(@NotNull String str, @NotNull String str2);

    void onExposureChange(@NotNull View view);

    void onInstall(@NotNull String str, int i);

    void onReady();

    void onSizeChange(int i, int i2);

    void onStateChange(@NotNull String str);
}
