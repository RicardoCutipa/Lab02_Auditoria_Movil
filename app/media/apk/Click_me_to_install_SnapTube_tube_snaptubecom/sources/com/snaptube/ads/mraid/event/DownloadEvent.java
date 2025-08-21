package com.snaptube.ads.mraid.event;

import com.dywx.hybrid.event.EventBase;
import com.snaptube.ads.mraid.download.H5ApkDownloadInfo;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/snaptube/ads/mraid/event/DownloadEvent;", "Lcom/dywx/hybrid/event/EventBase;", "<init>", "()V", "Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;", "downloadInfo", "Lo/dd8;", "onDownloadEvent", "(Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;)V", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class DownloadEvent extends EventBase {
    public final void onDownloadEvent(@NotNull H5ApkDownloadInfo h5ApkDownloadInfo) {
        cr3.f(h5ApkDownloadInfo, "downloadInfo");
        try {
            onEvent(h5ApkDownloadInfo);
        } catch (Throwable th) {
            ProductionEnv.errorLog(DownloadEvent.class.getCanonicalName(), th);
        }
    }
}
