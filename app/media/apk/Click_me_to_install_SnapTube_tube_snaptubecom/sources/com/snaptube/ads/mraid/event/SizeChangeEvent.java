package com.snaptube.ads.mraid.event;

import com.dywx.hybrid.event.EventBase;
import com.snaptube.ads.mraid.data.SizeEventData;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u000e\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/snaptube/ads/mraid/event/SizeChangeEvent;", "Lcom/dywx/hybrid/event/EventBase;", "<init>", "()V", "", "width", "height", "Lo/dd8;", "onSizeChanged", "(II)V", "", "kotlin.jvm.PlatformType", "g", "Ljava/lang/String;", Format.Fields.TAG, "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class SizeChangeEvent extends EventBase {
    public final String g = SizeChangeEvent.class.getSimpleName();

    public final void onSizeChanged(int i, int i2) {
        onEvent(new SizeEventData(i, i2));
        String str = this.g;
        ProductionEnv.d(str, "onSizeChanged " + i + " " + i2);
    }
}
