package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.snaptube.ads.base.PriceType;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.exception.AdExceptionExtKt;
import net.pubnative.mediation.exception.AdSingleRequestException;
import o.cr3;
import o.d61;
import o.dd8;
import o.nn1;
import o.vu2;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/pubnative/mediation/adapter/network/PangleBaseNetworkAdapter;", "Lnet/pubnative/mediation/adapter/PubnativeNetworkAdapter;", "", "data", "<init>", "(Ljava/util/Map;)V", "Landroid/content/Context;", "context", "Lo/dd8;", AdActivity.REQUEST_KEY_EXTRA, "(Landroid/content/Context;)V", "", "getProvider", "()Ljava/lang/String;", "load", "Lcom/snaptube/ads/base/PriceType;", "getPriceType", "()Lcom/snaptube/ads/base/PriceType;", "Ljava/util/Map;", "getData", "()Ljava/util/Map;", "ads_pangle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public abstract class PangleBaseNetworkAdapter extends PubnativeNetworkAdapter {
    @NotNull
    private final Map<?, ?> data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleBaseNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "data");
        this.data = map;
    }

    @NotNull
    public final Map<?, ?> getData() {
        return this.data;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public abstract /* synthetic */ String getNetworkName();

    @NotNull
    public PriceType getPriceType() {
        return PriceType.WATERFALL;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getProvider() {
        return "pangle";
    }

    public abstract void load(@NotNull Context context);

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public void request(@NotNull Context context) {
        cr3.f(context, "context");
        logAdRequestEvent(context);
        xd0.d(d61.a(nn1.b()), null, null, new PangleBaseNetworkAdapter$request$1(context, this, null), 3, null).g0(new vu2() { // from class: net.pubnative.mediation.adapter.network.PangleBaseNetworkAdapter$request$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v7, types: [net.pubnative.mediation.exception.AdException] */
            public final void invoke(@Nullable Throwable th) {
                CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
                Throwable cause = cancellationException != null ? cancellationException.getCause() : null;
                AdSingleRequestException adSingleRequestException = cause instanceof AdException ? (AdException) cause : null;
                if (adSingleRequestException != null) {
                    PangleBaseNetworkAdapter pangleBaseNetworkAdapter = PangleBaseNetworkAdapter.this;
                    AdSingleRequestException adSingleRequestException2 = adSingleRequestException instanceof AdSingleRequestException ? adSingleRequestException : null;
                    if (adSingleRequestException2 != null) {
                        String placementAlias = pangleBaseNetworkAdapter.getPlacementAlias();
                        cr3.e(placementAlias, "placementAlias");
                        String placementId = pangleBaseNetworkAdapter.getPlacementId();
                        cr3.e(placementId, "getPlacementId()");
                        AdExceptionExtKt.attachBaseInfo(adSingleRequestException2, placementAlias, placementId);
                    }
                    pangleBaseNetworkAdapter.invokeFailed(adSingleRequestException);
                }
            }
        });
    }
}
