package com.snaptube.ads.mraid.event;

import com.dywx.hybrid.event.EventBase;
import com.snaptube.ads.mraid.data.InstallEventData;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\n \u000b*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/snaptube/ads/mraid/event/InstallEvent;", "Lcom/dywx/hybrid/event/EventBase;", "<init>", "()V", "", "pkgName", "", "status", "Lo/dd8;", "onInstallStatusChange", "(Ljava/lang/String;I)V", "kotlin.jvm.PlatformType", "g", "Ljava/lang/String;", Format.Fields.TAG, "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class InstallEvent extends EventBase {
    public final String g = InstallEvent.class.getSimpleName();

    public final void onInstallStatusChange(@NotNull String str, int i) {
        cr3.f(str, "pkgName");
        boolean onEvent = onEvent(new InstallEventData(str, i));
        String str2 = this.g;
        ProductionEnv.d(str2, "onInstallStatusChange...status=" + i + "  event result=" + onEvent);
    }
}
