package com.snaptube.ads.mraid.event;

import android.graphics.Rect;
import android.view.View;
import com.dywx.hybrid.event.EventBase;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.mraid.data.ExposureEvenData;
import com.snaptube.ads.mraid.data.RectangleData;
import com.snaptube.ads.mraid.data.ViewportData;
import com.snaptube.ads.mraid.utils.CmnUtils;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/snaptube/ads/mraid/event/ExposureChangeEvent;", "Lcom/dywx/hybrid/event/EventBase;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "onExposureChangeEvent", "(Landroid/view/View;)V", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ExposureChangeEvent extends EventBase {
    public final void onExposureChangeEvent(@NotNull View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        try {
            int visibilityPercents = CmnUtils.INSTANCE.getVisibilityPercents(view);
            Rect rect = new Rect();
            view.getLocalVisibleRect(rect);
            onEvent(new ExposureEvenData(visibilityPercents, new ViewportData(view.getWidth(), view.getHeight()), new RectangleData(rect.centerX(), rect.centerY(), rect.width(), rect.height())));
        } catch (Throwable th) {
            ProductionEnv.errorLog(ExposureChangeEvent.class.getCanonicalName(), th);
        }
    }
}
