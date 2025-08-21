package com.snaptube.ads.mraid.event;

import com.dywx.hybrid.event.EventBase;
import com.mbridge.msdk.c.h;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/snaptube/ads/mraid/event/ReadyEvent;", "Lcom/dywx/hybrid/event/EventBase;", "<init>", "()V", "Lo/dd8;", "onReady", "", "g", "Ljava/lang/String;", Format.Fields.TAG, "", h.a, "Z", "success", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ReadyEvent extends EventBase {
    public final String g;
    public boolean h;

    public ReadyEvent() {
        String simpleName = EventBase.class.getSimpleName();
        cr3.e(simpleName, "EventBase::class.java.simpleName");
        this.g = simpleName;
    }

    public final void onReady() {
        if (!this.h) {
            this.h = onEvent(null);
        }
        String str = this.g;
        boolean z = this.h;
        ProductionEnv.d(str, "onEvent res=" + z);
    }
}
