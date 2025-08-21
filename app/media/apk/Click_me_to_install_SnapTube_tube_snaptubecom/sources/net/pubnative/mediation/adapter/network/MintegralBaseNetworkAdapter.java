package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.MintegralIdInfo;
import net.pubnative.mediation.adapter.MintegralUtils;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.exception.AdException;
import o.cr3;
import o.d61;
import o.dd8;
import o.nn1;
import o.vu2;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000bH&¢\u0006\u0004\b\u0012\u0010\u0010R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/pubnative/mediation/adapter/network/MintegralBaseNetworkAdapter;", "Lnet/pubnative/mediation/adapter/PubnativeNetworkAdapter;", "", "data", "<init>", "(Ljava/util/Map;)V", "Landroid/content/Context;", "context", "Lo/dd8;", AdActivity.REQUEST_KEY_EXTRA, "(Landroid/content/Context;)V", "", "message", "log", "(Ljava/lang/String;)V", "getProvider", "()Ljava/lang/String;", "getNetworkName", "getTag", "Lnet/pubnative/mediation/adapter/MintegralIdInfo;", "mintegralIdInfo", "Lnet/pubnative/mediation/adapter/MintegralIdInfo;", "getMintegralIdInfo", "()Lnet/pubnative/mediation/adapter/MintegralIdInfo;", "setMintegralIdInfo", "(Lnet/pubnative/mediation/adapter/MintegralIdInfo;)V", "ads_mintegral_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public abstract class MintegralBaseNetworkAdapter extends PubnativeNetworkAdapter {
    public MintegralIdInfo mintegralIdInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MintegralBaseNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "data");
    }

    @NotNull
    public final MintegralIdInfo getMintegralIdInfo() {
        MintegralIdInfo mintegralIdInfo = this.mintegralIdInfo;
        if (mintegralIdInfo != null) {
            return mintegralIdInfo;
        }
        cr3.w("mintegralIdInfo");
        return null;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getNetworkName() {
        String provider = getProvider();
        String str = getAdForm().name;
        return provider + "_" + str;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getProvider() {
        return "mintegral";
    }

    @NotNull
    public abstract String getTag();

    public final void log(@NotNull String str) {
        cr3.f(str, "message");
        String tag = getTag();
        AdForm adForm = getAdForm();
        String placementAlias = getPlacementAlias();
        String str2 = this.placementId;
        ProductionEnv.d(tag, adForm + " " + placementAlias + " " + str2 + " " + str);
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public void request(@NotNull Context context) {
        cr3.f(context, "context");
        log(AdActivity.REQUEST_KEY_EXTRA);
        logAdRequestEvent(context);
        MintegralIdInfo adPosIdInfo = MintegralUtils.getAdPosIdInfo(this.placementId);
        if (adPosIdInfo == null) {
            invokeFailed(getRequestException("pos_info_illegal", 4));
            return;
        }
        String pid = adPosIdInfo.getPid();
        String unitId = adPosIdInfo.getUnitId();
        log(" pid=" + pid + " unitId=" + unitId);
        setMintegralIdInfo(adPosIdInfo);
        xd0.d(d61.a(nn1.c()), null, null, new MintegralBaseNetworkAdapter$request$1(context, this, null), 3, null).g0(new vu2() { // from class: net.pubnative.mediation.adapter.network.MintegralBaseNetworkAdapter$request$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Throwable th) {
                CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
                Throwable cause = cancellationException != null ? cancellationException.getCause() : null;
                AdException adException = cause instanceof AdException ? cause : null;
                if (adException != null) {
                    MintegralBaseNetworkAdapter.this.invokeFailed(adException);
                }
            }
        });
    }

    public final void setMintegralIdInfo(@NotNull MintegralIdInfo mintegralIdInfo) {
        cr3.f(mintegralIdInfo, "<set-?>");
        this.mintegralIdInfo = mintegralIdInfo;
    }
}
