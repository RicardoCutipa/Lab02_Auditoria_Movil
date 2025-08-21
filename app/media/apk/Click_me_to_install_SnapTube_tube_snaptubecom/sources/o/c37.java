package o;

import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class c37 {
    public static final /* synthetic */ AtomicLongFieldUpdater a = AtomicLongFieldUpdater.newUpdater(c37.class, AttributeType.NUMBER);
    @NotNull
    private volatile /* synthetic */ long number = 1;

    public final long a() {
        return a.incrementAndGet(this);
    }
}
