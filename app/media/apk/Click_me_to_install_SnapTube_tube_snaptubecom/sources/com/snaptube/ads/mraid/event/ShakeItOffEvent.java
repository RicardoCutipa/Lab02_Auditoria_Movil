package com.snaptube.ads.mraid.event;

import android.content.Context;
import com.dywx.hybrid.event.EventBase;
import com.snaptube.ads.mraid.utils.SensorManagerHelper;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/snaptube/ads/mraid/event/ShakeItOffEvent;", "Lcom/dywx/hybrid/event/EventBase;", "Lcom/snaptube/ads/mraid/utils/SensorManagerHelper$OnShakeListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lo/dd8;", "onListen", "()V", "onRemoveListen", "onShake", "Lcom/snaptube/ads/mraid/utils/SensorManagerHelper;", "g", "Lo/i14;", "getSensorManagerHelper", "()Lcom/snaptube/ads/mraid/utils/SensorManagerHelper;", "sensorManagerHelper", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ShakeItOffEvent extends EventBase implements SensorManagerHelper.OnShakeListener {
    public final i14 g;

    public ShakeItOffEvent(@NotNull final Context context) {
        cr3.f(context, "context");
        this.g = b.a(LazyThreadSafetyMode.PUBLICATION, new tu2() { // from class: com.snaptube.ads.mraid.event.ShakeItOffEvent$sensorManagerHelper$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final SensorManagerHelper invoke() {
                return new SensorManagerHelper(context);
            }
        });
    }

    private final SensorManagerHelper getSensorManagerHelper() {
        return (SensorManagerHelper) this.g.getValue();
    }

    @Override // com.dywx.hybrid.event.EventBase
    public void onListen() {
        super.onListen();
        getSensorManagerHelper().setOnShakeListener(this);
        getSensorManagerHelper().start();
    }

    @Override // com.dywx.hybrid.event.EventBase
    public void onRemoveListen() {
        super.onRemoveListen();
        getSensorManagerHelper().stop();
    }

    @Override // com.snaptube.ads.mraid.utils.SensorManagerHelper.OnShakeListener
    public void onShake() {
        onEvent(null);
    }
}
