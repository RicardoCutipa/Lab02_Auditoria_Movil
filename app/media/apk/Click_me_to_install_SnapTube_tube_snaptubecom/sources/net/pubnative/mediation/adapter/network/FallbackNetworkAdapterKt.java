package net.pubnative.mediation.adapter.network;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.b;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\"!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ljava/util/concurrent/CopyOnWriteArrayList;", "", "waitingRenderAds$delegate", "Lo/i14;", "getWaitingRenderAds", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "waitingRenderAds", "ads_release"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class FallbackNetworkAdapterKt {
    @NotNull
    private static final i14 waitingRenderAds$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.adapter.network.FallbackNetworkAdapterKt$waitingRenderAds$2
        @Override // o.tu2
        @NotNull
        public final CopyOnWriteArrayList<String> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final CopyOnWriteArrayList<String> getWaitingRenderAds() {
        return (CopyOnWriteArrayList) waitingRenderAds$delegate.getValue();
    }
}
